package com.example.usercatsapp.data.datasource.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.usercatsapp.data.datasource.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("Select * from users" )
    fun getUsers():Flow<List<UserEntity>>
    // دي هستعملها في الrepoimpl علشان افضي قبل ما اعمل fetch  من ال api
    @Query("DELETE  FROM users")
    suspend fun clearUsers()

    // دي هعمل بيها update لو لقيت حاجه شبه بعض بدلهم
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUsers(users: List<UserEntity>)
}