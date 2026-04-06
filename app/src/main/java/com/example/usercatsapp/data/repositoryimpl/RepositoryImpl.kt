package com.example.usercatsapp.data.repositoryimpl

import android.util.Log
import com.example.usercatsapp.data.datasource.local.dao.UserDao
import com.example.usercatsapp.data.datasource.remote.N8nApiService
import com.example.usercatsapp.data.datasource.remote.UserApiService
import com.example.usercatsapp.data.mapper.UserMapper
import com.example.usercatsapp.domain.model.User
import com.example.usercatsapp.domain.repository.UserRepository
import com.example.usercatsapp.utils.NetworkHelper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class RepositoryImpl @Inject constructor(
    private val dao: UserDao,
    private val userApiService: UserApiService,
    private val n8nApiService: N8nApiService,
    private val networkHelper: NetworkHelper,
    private val mapper: UserMapper
) : UserRepository {
    override fun getUsers(): Flow<List<User>> = flow {
        if (networkHelper.isNetworkConnected()) {
            try {
                val usersFromApi = userApiService.getUsers()
                Log.d("REPO", "got ${usersFromApi.users.size} users from API")
                dao.clearUsers()
                dao.insertUsers(usersFromApi.users.map { mapper.fromDtoToEntity(it) })
                Log.d("REPO", "Room updated with API data")
            } catch (e: Exception) {
                Log.e("REPO", "Error fetching users: ${e.message}")
            }
        }
        
        emitAll(
            dao.getUsers().map { entities ->
                Log.d("REPO", "Room emitting ${entities.size} users")
                entities.map { mapper.fromEntityToDomain(it) }
            }
        )
    }

    override suspend fun sendData(data: Map<String, String>): Result<Unit> {
        return try {
            val response = n8nApiService.sendData(data)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Failed to send data: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}