package com.example.togalugombe.di

import android.content.Context
import com.example.togalugombe.data.local.TogaluGombeDatabase
import com.example.togalugombe.data.local.dao.ArtistDao
import com.example.togalugombe.data.local.dao.HistoryVideoDao
import com.example.togalugombe.data.local.dao.PlayDao
import com.example.togalugombe.data.local.dao.PuppetDao
import com.example.togalugombe.data.local.dao.SceneDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): TogaluGombeDatabase {
        return TogaluGombeDatabase.getDatabase(context)
    }

    @Provides
    fun providePlayDao(database: TogaluGombeDatabase): PlayDao = database.playDao()

    @Provides
    fun provideSceneDao(database: TogaluGombeDatabase): SceneDao = database.sceneDao()

    @Provides
    fun providePuppetDao(database: TogaluGombeDatabase): PuppetDao = database.puppetDao()

    @Provides
    fun provideHistoryVideoDao(database: TogaluGombeDatabase): HistoryVideoDao = database.historyVideoDao()

    @Provides
    fun provideArtistDao(database: TogaluGombeDatabase): ArtistDao = database.artistDao()
}
