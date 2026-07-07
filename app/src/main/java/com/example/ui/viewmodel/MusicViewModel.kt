package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.MusicRepository
import com.example.data.Song
import com.example.playback.PlaybackManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MusicViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.getDatabase(application)
    private val repository = MusicRepository(database.musicDao())
    private val playbackManager = PlaybackManager.getInstance(application)

    // Expose flows from playback manager
    val currentSong: StateFlow<Song?> = playbackManager.currentSong
    val isPlaying: StateFlow<Boolean> = playbackManager.isPlaying
    val progress: StateFlow<Long> = playbackManager.progress
    val duration: StateFlow<Long> = playbackManager.duration

    // UI-only States
    private val _isShuffleEnabled = MutableStateFlow(false)
    val isShuffleEnabled = _isShuffleEnabled.asStateFlow()

    private val _isRepeatEnabled = MutableStateFlow(false)
    val isRepeatEnabled = _isRepeatEnabled.asStateFlow()

    // Database states
    val likedSongIds: StateFlow<Set<String>> = repository.likedSongIds
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptySet()
        )

    val recentlyPlayedSongs: StateFlow<List<Song>> = repository.recentlyPlayedSongIds
        .combine(likedSongIds) { ids, _ ->
            // Map the saved IDs back to our Dummy Songs
            ids.mapNotNull { id -> Song.DUMMY_SONGS.find { it.id == id } }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Liked Songs
    val likedSongs: StateFlow<List<Song>> = likedSongIds
        .map { ids -> Song.DUMMY_SONGS.filter { ids.contains(it.id) } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Search state
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    val filteredSongs: StateFlow<List<Song>> = _searchQuery
        .combine(likedSongIds) { query, _ ->
            if (query.isBlank()) {
                Song.DUMMY_SONGS
            } else {
                Song.DUMMY_SONGS.filter {
                    it.title.contains(query, ignoreCase = true) ||
                    it.artist.contains(query, ignoreCase = true) ||
                    it.album.contains(query, ignoreCase = true)
                }
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = Song.DUMMY_SONGS
        )

    // Sections for Home Screen
    val recentlyAddedSongs = Song.DUMMY_SONGS.take(5)
    val popularSongs = Song.DUMMY_SONGS.drop(5)

    init {
        // Observe playing song changes to automatically add to recently played
        viewModelScope.launch {
            currentSong.collect { song ->
                song?.let {
                    repository.addRecentlyPlayed(it.id)
                }
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun playSong(song: Song, list: List<Song> = listOf(song)) {
        playbackManager.playSong(song, list)
    }

    fun togglePlayPause() {
        playbackManager.togglePlayPause()
    }

    fun seekTo(positionMs: Long) {
        playbackManager.seekTo(positionMs)
    }

    fun playNext() {
        playbackManager.playNext()
    }

    fun playPrevious() {
        playbackManager.playPrevious()
    }

    fun toggleLike(songId: String) {
        viewModelScope.launch {
            val currentlyLiked = likedSongIds.value.contains(songId)
            repository.toggleLike(songId, currentlyLiked)
        }
    }

    fun toggleShuffle() {
        _isShuffleEnabled.value = !_isShuffleEnabled.value
    }

    fun toggleRepeat() {
        _isRepeatEnabled.value = !_isRepeatEnabled.value
    }

    override fun onCleared() {
        super.onCleared()
        // We let playback manager survive across viewmodels if the activity is not destroyed,
        // but let's release playback manager when application is terminated (or activity is finished).
    }

    // Helper extension function
    private fun <T, R> StateFlow<T>.map(transform: (T) -> R): StateFlow<R> {
        val mutableFlow = MutableStateFlow(transform(this.value))
        viewModelScope.launch {
            this@map.collect {
                mutableFlow.value = transform(it)
            }
        }
        return mutableFlow.asStateFlow()
    }
}

class MusicViewModelFactory(private val application: Application) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MusicViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MusicViewModel(application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
