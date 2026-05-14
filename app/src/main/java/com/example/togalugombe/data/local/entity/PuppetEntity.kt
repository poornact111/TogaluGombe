package com.example.togalugombe.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "puppets")
data class PuppetEntity(
    @PrimaryKey val id: String,
    val nameEn: String,
    val nameKn: String,
    val powersEn: String,
    val powersKn: String,
    val symbolism: String,
    val associatedPlays: String, // JSON array stored as string
    val imageUrls: String,       // JSON array stored as string
    val perforationDetail: String
)
