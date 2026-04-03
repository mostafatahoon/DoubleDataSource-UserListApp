package com.example.usercatsapp.data.datasource.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.usercatsapp.data.datasource.local.dao.UserDao
import com.example.usercatsapp.data.datasource.local.entity.UserEntity

@Database(entities = [UserEntity::class], version = 1)
abstract class AppDatabase: RoomDatabase() {
 abstract fun dao(): UserDao

}