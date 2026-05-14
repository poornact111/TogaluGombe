package com.example.togalugombe.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.togalugombe.data.local.entity.HistoryVideoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface HistoryVideoDao {
    @Query("SELECT * FROM history_videos")
    fun getAllVideos(): Flow<List<HistoryVideoEntity>>

    @Query("SELECT * FROM history_videos WHERE id = :videoId")
    suspend fun getVideoById(videoId: String): HistoryVideoEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVideos(videos: List<HistoryVideoEntity>): List<Long>

    @Query("UPDATE history_videos SET isCached = 1, lastWatchedTimestamp = :timestamp WHERE id = :videoId")
    suspend fun markAsWatched(videoId: String, timestamp: Long): Int

    @Query("SELECT * FROM history_videos WHERE isCached = 1 ORDER BY lastWatchedTimestamp DESC LIMIT 3")
    fun getRecentlyWatched(): Flow<List<HistoryVideoEntity>>

    @Query("DELETE FROM history_videos")
    suspend fun deleteAllVideos(): Int

    @Query("SELECT COUNT(*) FROM history_videos")
    suspend fun getVideoCount(): Int
}
