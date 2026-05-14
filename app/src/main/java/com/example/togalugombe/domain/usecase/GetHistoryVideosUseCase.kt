package com.example.togalugombe.domain.usecase

import com.example.togalugombe.domain.model.HistoryVideo
import com.example.togalugombe.domain.repository.HistoryVideoRepository
import com.example.togalugombe.domain.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetHistoryVideosUseCase @Inject constructor(
    private val repository: HistoryVideoRepository
) {
    operator fun invoke(): Flow<Resource<List<HistoryVideo>>> {
        return repository.getVideos()
    }
}
