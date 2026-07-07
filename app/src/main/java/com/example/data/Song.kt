package com.example.data

data class Song(
    val id: String,
    val title: String,
    val artist: String,
    val album: String,
    val coverImage: String,
    val audioUrl: String,
    val duration: Long // duration in seconds
) {
    companion object {
        val DUMMY_SONGS = listOf(
            Song(
                id = "1",
                title = "Horizon Waves",
                artist = "Sola Resonance",
                album = "Neon Echoes",
                coverImage = "https://images.unsplash.com/photo-1514525253161-7a46d19cd819?w=400&auto=format&fit=crop&q=80",
                audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3",
                duration = 372
            ),
            Song(
                id = "2",
                title = "Cyber Ambient",
                artist = "Vektor Stream",
                album = "Grid Run",
                coverImage = "https://images.unsplash.com/photo-1470225620780-dba8ba36b745?w=400&auto=format&fit=crop&q=80",
                audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-2.mp3",
                duration = 423
            ),
            Song(
                id = "3",
                title = "Solar Wind",
                artist = "Stella Drift",
                album = "Cosmic Winds",
                coverImage = "https://images.unsplash.com/photo-1511671782779-c97d3d27a1d4?w=400&auto=format&fit=crop&q=80",
                audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-3.mp3",
                duration = 324
            ),
            Song(
                id = "4",
                title = "Lunar Gravity",
                artist = "Orbit Loop",
                album = "Cosmic Winds",
                coverImage = "https://images.unsplash.com/photo-1459749411175-04bf5292ceea?w=400&auto=format&fit=crop&q=80",
                audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-4.mp3",
                duration = 302
            ),
            Song(
                id = "5",
                title = "Subway Mirage",
                artist = "Street Echo",
                album = "Concrete Jungle",
                coverImage = "https://images.unsplash.com/photo-1506157786151-b8491531f063?w=400&auto=format&fit=crop&q=80",
                audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-5.mp3",
                duration = 354
            ),
            Song(
                id = "6",
                title = "Acoustic Horizon",
                artist = "Folk Nomad",
                album = "Wood & Wire",
                coverImage = "https://images.unsplash.com/photo-1511379938547-c1f69419868d?w=400&auto=format&fit=crop&q=80",
                audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-6.mp3",
                duration = 316
            ),
            Song(
                id = "7",
                title = "Electric Prism",
                artist = "Lumen Synth",
                album = "Neon Echoes",
                coverImage = "https://images.unsplash.com/photo-1508700115892-45ecd05ae2ad?w=400&auto=format&fit=crop&q=80",
                audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-7.mp3",
                duration = 388
            ),
            Song(
                id = "8",
                title = "Retro Drive",
                artist = "Sola Resonance",
                album = "Neon Echoes",
                coverImage = "https://images.unsplash.com/photo-1498038432885-c6f3f1b912ee?w=400&auto=format&fit=crop&q=80",
                audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-8.mp3",
                duration = 318
            ),
            Song(
                id = "9",
                title = "Deep Space",
                artist = "Stella Drift",
                album = "Cosmic Winds",
                coverImage = "https://images.unsplash.com/photo-1518609878373-06d740f60d8b?w=400&auto=format&fit=crop&q=80",
                audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-9.mp3",
                duration = 345
            ),
            Song(
                id = "10",
                title = "Vintage Groove",
                artist = "Vinyl Syndicate",
                album = "Dusty Grooves",
                coverImage = "https://images.unsplash.com/photo-1487180142328-054b783fc471?w=400&auto=format&fit=crop&q=80",
                audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-10.mp3",
                duration = 412
            ),
            Song(
                id = "11",
                title = "Lo-Fi Rain",
                artist = "Chill Station",
                album = "Concrete Jungle",
                coverImage = "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400&auto=format&fit=crop&q=80",
                audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-11.mp3",
                duration = 398
            ),
            Song(
                id = "12",
                title = "Sunset Chill",
                artist = "Vektor Stream",
                album = "Dusty Grooves",
                coverImage = "https://images.unsplash.com/photo-1446057032654-9d8885b7a391?w=400&auto=format&fit=crop&q=80",
                audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-12.mp3",
                duration = 450
            ),
            Song(
                id = "13",
                title = "Desert Nomad",
                artist = "Folk Nomad",
                album = "Wood & Wire",
                coverImage = "https://images.unsplash.com/photo-1511735111819-9a3f7709049c?w=400&auto=format&fit=crop&q=80",
                audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-13.mp3",
                duration = 362
            ),
            Song(
                id = "14",
                title = "Midnight Coffee",
                artist = "Chill Station",
                album = "Concrete Jungle",
                coverImage = "https://images.unsplash.com/photo-1461749280684-dccba630e2f6?w=400&auto=format&fit=crop&q=80",
                audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-14.mp3",
                duration = 310
            ),
            Song(
                id = "15",
                title = "Neon Boulevard",
                artist = "Lumen Synth",
                album = "Neon Echoes",
                coverImage = "https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=400&auto=format&fit=crop&q=80",
                audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-15.mp3",
                duration = 340
            )
        )
    }
}
