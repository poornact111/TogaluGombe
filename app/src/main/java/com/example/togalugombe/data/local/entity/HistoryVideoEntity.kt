package com.example.togalugombe.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "history_videos")
data class HistoryVideoEntity(
    @PrimaryKey val id: String,
    val titleEn: String,
    val titleKn: String,
    val videoUrl: String,
    val thumbnailUrl: String,
    val durationSeconds: Int,
    val topicTag: String,
    val captionUrlEn: String,
    val captionUrlKn: String,
    val isCached: Boolean = false,
    val lastWatchedTimestamp: Long = 0L
)
