package com.example.togalugombe.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "artists")
data class ArtistEntity(
    @PrimaryKey val id: String,
    val nameEn: String,
    val nameKn: String,
    val bioEn: String,
    val bioKn: String,
    val locationEn: String,
    val locationKn: String,
    val contactInfo: String,
    val avatarUrl: String,
    val galleryUrls: String // Comma separated
)
