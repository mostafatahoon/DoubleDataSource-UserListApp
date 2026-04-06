package com.example.usercatsapp.domain.usecase

import com.example.usercatsapp.domain.repository.UserRepository
import javax.inject.Inject

class SendDataUseCase @Inject constructor(
    private val repository: UserRepository
) {
    suspend operator fun invoke(data: Map<String, String>): Result<Unit> {
        return repository.sendData(data)
    }
}