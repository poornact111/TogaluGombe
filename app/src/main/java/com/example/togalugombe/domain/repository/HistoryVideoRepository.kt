package com.example.togalugombe.domain.repository

import com.example.togalugombe.domain.model.HistoryVideo
import com.example.togalugombe.domain.util.Resource
import kotlinx.coroutines.flow.Flow

interface HistoryVideoRepository {
    fun getVideos(): Flow<Resource<List<HistoryVideo>>>
    suspend fun syncVideos(): Resource<Unit>
    suspend fun getVideoById(videoId: String): Resource<HistoryVideo>
}
