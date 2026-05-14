package com.example.togalugombe.domain.usecase

import com.example.togalugombe.domain.model.Puppet
import com.example.togalugombe.domain.repository.PuppetRepository
import com.example.togalugombe.domain.util.Resource
import javax.inject.Inject

class GetPuppetByIdUseCase @Inject constructor(
    private val repository: PuppetRepository
) {
    suspend operator fun invoke(puppetId: String): Resource<Puppet> {
        return repository.getPuppetById(puppetId)
    }
}
