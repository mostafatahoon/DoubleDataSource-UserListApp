package com.example.usercatsapp.domain.usecase

import com.example.usercatsapp.domain.model.User
import com.example.usercatsapp.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class GetUsersUseCase @Inject constructor (private val repository: UserRepository) {

     operator fun invoke(): Flow<List<User>>{
        return repository.getUsers()

    }
}