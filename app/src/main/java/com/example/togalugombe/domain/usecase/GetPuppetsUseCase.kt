package com.example.togalugombe.domain.usecase

import com.example.togalugombe.domain.model.Puppet
import com.example.togalugombe.domain.repository.PuppetRepository
import com.example.togalugombe.domain.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPuppetsUseCase @Inject constructor(
    private val repository: PuppetRepository
) {
    operator fun invoke(): Flow<Resource<List<Puppet>>> {
        return repository.getPuppets()
    }
}
