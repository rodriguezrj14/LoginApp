package com.example.loginactivity.repository

import com.example.loginactivity.model.User
import kotlinx.coroutines.delay

class AuthRepository {

    suspend fun login(username: String, password: String): Result<User> {
        delay(1500)
        return Result.success((User(username, password)))
    }

}