package com.example.togalugombe.domain.repository

import com.example.togalugombe.domain.model.Artist
import com.example.togalugombe.domain.util.Resource
import kotlinx.coroutines.flow.Flow

interface ArtistRepository {
    fun getArtists(): Flow<Resource<List<Artist>>>
    suspend fun getArtistById(artistId: String): Resource<Artist>
    suspend fun syncArtists(): Resource<Unit>
}
