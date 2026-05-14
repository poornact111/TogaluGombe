package com.example.togalugombe.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "plays")
data class PlayEntity(
    @PrimaryKey val id: String,
    val nameEn: String,
    val nameKn: String,
    val description: String,
    val totalScenes: Int,
    val coverImageUrl: String
)
