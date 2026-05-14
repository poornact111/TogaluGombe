package com.example.togalugombe.domain.usecase

import com.example.togalugombe.domain.model.HistoryVideo
import com.example.togalugombe.domain.repository.HistoryVideoRepository
import com.example.togalugombe.domain.util.Resource
import javax.inject.Inject

class GetHistoryVideoByIdUseCase @Inject constructor(
    private val repository: HistoryVideoRepository
) {
    suspend operator fun invoke(videoId: String): Resource<HistoryVideo> {
        return repository.getVideoById(videoId)
    }
}
