package com.example.togalugombe.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.togalugombe.data.local.entity.PlayEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlayDao {
    @Query("SELECT * FROM plays")
    fun getAllPlays(): Flow<List<PlayEntity>>

    @Query("SELECT * FROM plays WHERE id = :playId")
    suspend fun getPlayById(playId: String): PlayEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlays(plays: List<PlayEntity>): List<Long>

    @Query("DELETE FROM plays")
    suspend fun deleteAllPlays(): Int

    @Query("SELECT COUNT(*) FROM plays")
    suspend fun getPlayCount(): Int
}
