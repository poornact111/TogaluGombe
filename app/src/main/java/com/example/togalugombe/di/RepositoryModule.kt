package com.example.togalugombe.di

import com.example.togalugombe.data.repository.PlayRepositoryImpl
import com.example.togalugombe.data.repository.SceneRepositoryImpl
import com.example.togalugombe.domain.repository.PlayRepository
import com.example.togalugombe.domain.repository.SceneRepository
import com.example.togalugombe.domain.repository.PuppetRepository
import com.example.togalugombe.data.repository.PuppetRepositoryImpl
import com.example.togalugombe.domain.repository.HistoryVideoRepository
import com.example.togalugombe.data.repository.HistoryVideoRepositoryImpl
import com.example.togalugombe.domain.repository.ArtistRepository
import com.example.togalugombe.data.repository.ArtistRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindPlayRepository(
        playRepositoryImpl: PlayRepositoryImpl
    ): PlayRepository

    @Binds
    abstract fun bindSceneRepository(
        sceneRepositoryImpl: SceneRepositoryImpl
    ): SceneRepository

    @Binds
    abstract fun bindPuppetRepository(
        puppetRepositoryImpl: PuppetRepositoryImpl
    ): PuppetRepository

    @Binds
    abstract fun bindHistoryVideoRepository(
        historyVideoRepositoryImpl: HistoryVideoRepositoryImpl
    ): HistoryVideoRepository

    @Binds
    abstract fun bindArtistRepository(
        artistRepositoryImpl: ArtistRepositoryImpl
    ): ArtistRepository
}
