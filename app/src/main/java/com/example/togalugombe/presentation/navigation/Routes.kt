package com.example.togalugombe.presentation.navigation

import kotlinx.serialization.Serializable

// Bottom Navigation Routes
@Serializable object LiveAssistRoute
@Serializable object PuppetScanRoute
@Serializable object ArtistConnectRoute
@Serializable object HistoryFeedRoute

// Live Assist sub-routes
@Serializable object PlaySelectionRoute
@Serializable data class SceneViewerRoute(val playId: String)

// Puppet Gallery sub-routes
@Serializable object PuppetGalleryRoute
@Serializable data class PuppetDetailRoute(val puppetId: String)

// Puppet Scan sub-routes
@Serializable object PuppetScanCameraRoute
@Serializable data class PuppetResultRoute(
    val nameEn: String,
    val nameKn: String,
    val powers: String,
    val associatedPlay: String
)

// History Feed sub-routes
@Serializable object VideoFeedRoute
@Serializable data class VideoPlayerRoute(val videoId: String)

// Artist Connect sub-routes
@Serializable object ArtisanListRoute
@Serializable data class ArtisanDetailRoute(val artisanId: String)
@Serializable data class WorkshopDetailRoute(val artisanId: String, val workshopIndex: Int)
@Serializable data class ProductDetailRoute(val artisanId: String, val productIndex: Int)

// Onboarding / Splash
@Serializable object SplashRoute
@Serializable object OnboardingRoute
@Serializable object MainRoute
