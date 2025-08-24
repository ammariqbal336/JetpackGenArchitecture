package com.example.jetpackgeneral.domain.usecase

import com.example.jetpackgeneral.domain.model.User
import com.example.jetpackgeneral.domain.repository.UserRepository

class GetUsersUseCase(private val repository: UserRepository) {

    suspend operator fun invoke(): List<User> {
        return repository.getUsers()
    }

}