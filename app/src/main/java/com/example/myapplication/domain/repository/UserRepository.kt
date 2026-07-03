package com.example.myapplication.domain.repository

import com.example.myapplication.domain.model.User

/**
 * Capa de DOMINIO: define el CONTRATO. No sabe nada de Room, Retrofit ni de dónde salen los datos
 * (regla de dependencia de Clean Architecture, manual §6.4). La capa de datos lo implementa.
 */
interface UserRepository {
    suspend fun getUsers(): List<User>
}
