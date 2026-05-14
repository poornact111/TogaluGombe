package com.example.togalugombe.presentation.navigation

import kotlinx.serialization.Serializable

sealed class Screen {
    @Serializable
    data object LiveAssist : Screen()

    @Serializable
    data class SceneViewer(val playId: String) : Screen()

    @Serializable
    data object PuppetScan : Screen()

    @Serializable
    data object PuppetGallery : Screen()

    @Serializable
    data class PuppetDetail(val puppetId: String) : Screen()

    @Serializable
    data object ArtistConnect : Screen()

    @Serializable
    data class ArtistProfile(val artistId: String) : Screen()

    @Serializable
    data object HistoryFeed : Screen()

    @Serializable
    data class VideoPlayer(val videoId: String) : Screen()
}
