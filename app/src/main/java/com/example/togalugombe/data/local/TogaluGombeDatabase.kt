package com.example.togalugombe.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.togalugombe.data.local.dao.HistoryVideoDao
import com.example.togalugombe.data.local.dao.PlayDao
import com.example.togalugombe.data.local.dao.PuppetDao
import com.example.togalugombe.data.local.dao.SceneDao
import com.example.togalugombe.data.local.entity.HistoryVideoEntity
import com.example.togalugombe.data.local.entity.PlayEntity
import com.example.togalugombe.data.local.entity.PuppetEntity
import com.example.togalugombe.data.local.entity.SceneEntity
import com.example.togalugombe.data.local.entity.ArtistEntity
import com.example.togalugombe.data.local.dao.ArtistDao

@Database(
    entities = [
        PlayEntity::class,
        SceneEntity::class,
        PuppetEntity::class,
        HistoryVideoEntity::class,
        ArtistEntity::class
    ],
    version = 2,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class TogaluGombeDatabase : RoomDatabase() {
    abstract fun playDao(): PlayDao
    abstract fun sceneDao(): SceneDao
    abstract fun puppetDao(): PuppetDao
    abstract fun historyVideoDao(): HistoryVideoDao
    abstract fun artistDao(): ArtistDao

    companion object {
        @Volatile
        private var INSTANCE: TogaluGombeDatabase? = null

        fun getDatabase(context: android.content.Context): TogaluGombeDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = androidx.room.Room.databaseBuilder(
                    context.applicationContext,
                    TogaluGombeDatabase::class.java,
                    "togalu_gombe_database"
                ).fallbackToDestructiveMigration()
                 .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
