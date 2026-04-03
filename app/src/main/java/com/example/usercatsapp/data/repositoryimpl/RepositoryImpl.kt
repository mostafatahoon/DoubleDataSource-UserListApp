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
     //ب send الداتا علشان اعملها collect في ال viewmodel
    emitAll(
        dao.getUsers().map { entities ->
            entities.map { mapper.fromEntityToDomain(it) }
        }


    )
        if (networkHelper.isNetworkConnected()){
            try {


                //لو عندو نت
                val userFromApi = apiService.getUsers()
                //فضي قبل تجيب الداتا من ال api
                dao.clearUsers()
                //حول من api ل room entity
                dao.insertUsers(userFromApi.users.map { mapper.fromDtoToEntity(it) })
            }catch (e: Exception){
             // مش محتاج handle كده كده الداتا معروضه من room
            }

        }


    }
}