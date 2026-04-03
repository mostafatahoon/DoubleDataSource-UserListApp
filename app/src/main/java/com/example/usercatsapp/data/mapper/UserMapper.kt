package com.example.usercatsapp.data.mapper

import com.example.usercatsapp.data.datasource.local.entity.UserEntity
import com.example.usercatsapp.data.datasource.remote.dto.UserDto
import com.example.usercatsapp.domain.model.User
import javax.inject.Inject

class UserMapper @Inject constructor() {

    // hna mn entity(room)-> domine model (model)
    fun fromEntityToDomain(userEntity: UserEntity): User {
        return User(
            id = userEntity.id,
            firstName = userEntity.firstName,
            lastName = userEntity.lastName

        )


    }

    // hna mn domine model (model) -> entity(room)
    fun fromDomainToEntity(user: User): UserEntity {
        return UserEntity(
            id = user.id,
            firstName = user.firstName,
            lastName = user.lastName

        )


    }
    //hna mn Dto->entity
    fun fromDtoToEntity(userDto: UserDto): UserEntity{
        return UserEntity(
            id = userDto.id,
            firstName = userDto.firstName,
            lastName = userDto.lastName

        )
    }
}
