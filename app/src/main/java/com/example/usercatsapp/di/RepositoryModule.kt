package com.example.usercatsapp.di

import com.example.usercatsapp.data.datasource.local.dao.UserDao
import com.example.usercatsapp.data.datasource.remote.ApiService
import com.example.usercatsapp.data.mapper.UserMapper
import com.example.usercatsapp.data.repositoryimpl.RepositoryImpl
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
       apiService: ApiService,
       networkHelper: NetworkHelper,
       mapper: UserMapper

    ): UserRepository{
      return RepositoryImpl(dao,apiService,networkHelper,mapper)
    }

}