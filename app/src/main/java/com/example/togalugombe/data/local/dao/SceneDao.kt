package com.example.togalugombe.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.togalugombe.data.local.entity.SceneEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SceneDao {
    @Query("SELECT * FROM scenes WHERE playId = :playId ORDER BY sceneNumber ASC")
    fun getScenesForPlay(playId: String): Flow<List<SceneEntity>>

    @Query("SELECT * FROM scenes WHERE id = :sceneId")
    suspend fun getSceneById(sceneId: String): SceneEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertScenes(scenes: List<SceneEntity>): List<Long>

    @Query("DELETE FROM scenes WHERE playId = :playId")
    suspend fun deleteScenesForPlay(playId: String): Int

    @Query("SELECT COUNT(*) FROM scenes WHERE playId = :playId")
    suspend fun getSceneCountForPlay(playId: String): Int
}
