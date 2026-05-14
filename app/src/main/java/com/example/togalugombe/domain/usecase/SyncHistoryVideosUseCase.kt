package com.example.togalugombe.domain.usecase

import com.example.togalugombe.domain.repository.HistoryVideoRepository
import com.example.togalugombe.domain.util.Resource
import javax.inject.Inject

class SyncHistoryVideosUseCase @Inject constructor(
    private val repository: HistoryVideoRepository
) {
    suspend operator fun invoke(): Resource<Unit> {
        return repository.syncVideos()
    }
}
