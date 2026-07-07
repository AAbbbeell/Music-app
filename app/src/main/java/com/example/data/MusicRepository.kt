package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MusicRepository(private val musicDao: MusicDao) {

    val likedSongIds: Flow<Set<String>> = musicDao.getLikedSongIds().map { it.toSet() }

    val recentlyPlayedSongIds: Flow<List<String>> = musicDao.getRecentlyPlayedSongIds()

    suspend fun toggleLike(songId: String, isCurrentlyLiked: Boolean) {
        if (isCurrentlyLiked) {
            musicDao.deleteLikedSong(songId)
        } else {
            musicDao.insertLikedSong(LikedSong(songId))
        }
    }

    suspend fun addRecentlyPlayed(songId: String) {
        musicDao.deleteRecentlyPlayedBySongId(songId)
        musicDao.insertRecentlyPlayed(RecentlyPlayed(songId = songId))
    }
}
