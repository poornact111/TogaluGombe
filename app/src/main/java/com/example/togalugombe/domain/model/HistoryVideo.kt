package com.example.togalugombe.domain.model

data class HistoryVideo(
    val id: String,
    val titleEn: String,
    val titleKn: String,
    val videoUrl: String,
    val thumbnailUrl: String,
    val durationSeconds: Int,
    val topicTag: String,
    val captionUrlEn: String,
    val captionUrlKn: String
)
