package com.example.usercatsapp.data.repositoryimpl


import android.util.Log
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

        if (networkHelper.isNetworkConnected()) {
            try {
                val usersFromApi = apiService.getUsers()
                Log.d("REPO", "got ${usersFromApi.users.size} users from API")
                dao.clearUsers()
                dao.insertUsers(usersFromApi.users.map { mapper.fromDtoToEntity(it) })
                Log.d("REPO", "Room updated with API data")
            } catch (e: Exception) {
                 //مش محتاج اهندل حاجه علشان كده كده هعرض room
            }
        }


        emitAll(
            dao.getUsers().map { entities ->
                Log.d("REPO", "Room emitting ${entities.size} users")

                entities.map { mapper.fromEntityToDomain(it) }
            }
        )
    }
    }
