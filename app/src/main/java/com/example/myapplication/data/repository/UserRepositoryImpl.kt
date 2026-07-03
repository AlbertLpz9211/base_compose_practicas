package com.example.myapplication.data.repository

import com.example.myapplication.domain.model.User
import com.example.myapplication.domain.repository.UserRepository
import kotlinx.coroutines.delay

/**
 * Capa de DATOS: implementa el contrato del dominio (manual §6.4).
 * Aquí sería Room/Retrofit; para esta práctica usamos una fuente en memoria con un `delay`
 * que simula latencia de red, de modo que el estado Loading sea visible.
 */
class UserRepositoryImpl : UserRepository {

    override suspend fun getUsers(): List<User> {
        delay(800) // simula I/O (en real correría en Dispatchers.IO, manual §3.2)
        return listOf(
            User(id = "1", name = "Alberto", email = "alberto@ung.edu", premium = true),
            User(id = "2", name = "Juan", email = "juan@ung.edu"),
            User(id = "3", name = "Maria", email = "maria@ung.edu", premium = true),
            User(id = "4", name = "Pedro", email = "pedro@ung.edu"),
            User(id = "5", name = "Marvin", email = "marvin@ung.edu"),
        )
    }
}
