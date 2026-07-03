package com.example.myapplication.domain.usecase

import com.example.myapplication.domain.model.User
import com.example.myapplication.domain.repository.UserRepository

/**
 * Use Case de una sola responsabilidad (manual §6.1 Domain Layer).
 * `operator fun invoke` permite llamarlo como una función: getUsers().
 */
class GetUsersUseCase(
    private val repository: UserRepository,
) {
    suspend operator fun invoke(): List<User> = repository.getUsers()
}
