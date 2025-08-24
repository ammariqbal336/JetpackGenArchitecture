package com.example.jetpackgeneral.domain.repository

import com.example.jetpackgeneral.domain.model.User

interface UserRepository {
    suspend fun getUsers(): List<User>
}