package com.example.usercatsapp.di

import com.example.usercatsapp.data.datasource.local.dao.UserDao
import com.example.usercatsapp.data.datasource.remote.N8nApiService
import com.example.usercatsapp.data.datasource.remote.UserApiService
import com.example.usercatsapp.data.mapper.UserMapper
import com.example.usercatsapp.data.repositoryimpl.RepositoryImpl
import com.example.usercatsapp.domain.repository.AuthRepository
import com.example.usercatsapp.domain.repository.AuthRepositoryImpl
import com.example.usercatsapp.domain.repository.UserRepository
import com.example.usercatsapp.utils.NetworkHelper
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideUserRepository(
       dao: UserDao,
       userApiService: UserApiService,
       n8nApiService: N8nApiService,
       networkHelper: NetworkHelper,
       mapper: UserMapper
    ): UserRepository {
      return RepositoryImpl(dao, userApiService, n8nApiService, networkHelper, mapper)
    }

    @Provides
    @Singleton
    fun provideAuthRepository(
        n8nApiService: N8nApiService
    ): AuthRepository {
        return AuthRepositoryImpl(n8nApiService)
    }
}