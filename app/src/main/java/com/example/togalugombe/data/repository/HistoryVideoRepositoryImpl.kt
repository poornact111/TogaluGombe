package com.example.togalugombe.data.repository

import com.example.togalugombe.data.local.dao.HistoryVideoDao
import com.example.togalugombe.data.local.entity.HistoryVideoEntity
import com.example.togalugombe.domain.model.HistoryVideo
import com.example.togalugombe.domain.repository.HistoryVideoRepository
import com.example.togalugombe.domain.util.Resource
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HistoryVideoRepositoryImpl @Inject constructor(
    private val videoDao: HistoryVideoDao,
    private val firestore: FirebaseFirestore
) : HistoryVideoRepository {

    override fun getVideos(): Flow<Resource<List<HistoryVideo>>> {
        return videoDao.getAllVideos().map { entities ->
            val videos = entities.map { it.toDomain() }
            Resource.Success(videos) as Resource<List<HistoryVideo>>
        }.catch { e ->
            emit(Resource.Error(e.message ?: "Failed to get history videos", e))
        }
    }

    override suspend fun syncVideos(): Resource<Unit> {
        try {
            videoDao.insertVideos(com.example.togalugombe.data.local.DummyData.videos)
            return Resource.Success(Unit)
        } catch (e: Exception) {
            return Resource.Error(e.message ?: "Failed to insert dummy videos", e)
        }
    }

    override suspend fun getVideoById(videoId: String): Resource<HistoryVideo> {
        return try {
            val entity = videoDao.getVideoById(videoId)
            if (entity != null) {
                Resource.Success(entity.toDomain())
            } else {
                Resource.Error("Video not found")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Error finding video", e)
        }
    }

    private fun HistoryVideoEntity.toDomain(): HistoryVideo {
        return HistoryVideo(
            id = id,
            titleEn = titleEn,
            titleKn = titleKn,
            videoUrl = videoUrl,
            thumbnailUrl = thumbnailUrl,
            durationSeconds = durationSeconds,
            topicTag = topicTag,
            captionUrlEn = captionUrlEn,
            captionUrlKn = captionUrlKn
        )
    }
}
