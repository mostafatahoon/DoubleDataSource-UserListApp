package com.example.usercatsapp.di

import android.content.Context
import androidx.room.Room

import com.example.usercatsapp.data.datasource.local.AppDatabase
import com.example.usercatsapp.data.datasource.local.dao.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideUserDatabase(@ApplicationContext context: Context): AppDatabase{
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "UsersDatabase"
        ).build()

    }

    @Provides
    @Singleton
    fun provideUserDao(database: AppDatabase): UserDao{
        return database.dao()

    }



}