package com.example.togalugombe.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.togalugombe.data.local.entity.PuppetEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PuppetDao {
    @Query("SELECT * FROM puppets")
    fun getAllPuppets(): Flow<List<PuppetEntity>>

    @Query("SELECT * FROM puppets WHERE id = :puppetId")
    suspend fun getPuppetById(puppetId: String): PuppetEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPuppets(puppets: List<PuppetEntity>): List<Long>

    @Query("DELETE FROM puppets")
    suspend fun deleteAllPuppets(): Int

    @Query("SELECT COUNT(*) FROM puppets")
    suspend fun getPuppetCount(): Int
}
