package com.example.usercatsapp.data.repositoryimpl


import com.example.usercatsapp.data.datasource.local.dao.UserDao
import com.example.usercatsapp.data.datasource.remote.ApiService
import com.example.usercatsapp.data.mapper.UserMapper
import com.example.usercatsapp.domain.model.User
import com.example.usercatsapp.domain.repository.UserRepository
import com.example.usercatsapp.utils.NetworkHelper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class RepositoryImpl @Inject constructor (
   private val dao: UserDao,
    private val apiService: ApiService,
    private val networkHelper: NetworkHelper,
    private val mapper: UserMapper


): UserRepository {
    override fun getUsers(): Flow<List<User>> = flow {
        // 1. Kick off API fetch in background first
        if (networkHelper.isNetworkConnected()) {
            try {
                val usersFromApi = apiService.getUsers()
                dao.clearUsers()
                dao.insertUsers(usersFromApi.users.map { mapper.fromDtoToEntity(it) })
            } catch (e: Exception) {
                // Room data still shown as fallback
            }
        }

        // 2. Now emit Room's live flow (which already has fresh data if API succeeded)
        emitAll(
            dao.getUsers().map { entities ->
                entities.map { mapper.fromEntityToDomain(it) }
            }
        )
    }
    }
