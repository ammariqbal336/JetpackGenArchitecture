package com.example.jetpackgeneral.data.repository

import com.example.jetpackgeneral.data.remote.ApiService
import com.example.jetpackgeneral.domain.model.User
import com.example.jetpackgeneral.domain.repository.UserRepository

class UserRepositoryImpl(
    private val api: ApiService
) : UserRepository{
    override suspend fun getUsers(): List<User> {
        return api.getUsers().map { dto ->
            User(dto.id, dto.name, dto.email)
        }
    }
}