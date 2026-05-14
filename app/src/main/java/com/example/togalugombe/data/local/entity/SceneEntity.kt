package com.example.togalugombe.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "scenes")
data class SceneEntity(
    @PrimaryKey val id: String,
    val playId: String,
    val sceneNumber: Int,
    val titleEn: String,
    val titleKn: String,
    val summaryEn: String,
    val summaryKn: String,
    val charactersPresent: String, // JSON array stored as string
    val emotionalTone: String
)
