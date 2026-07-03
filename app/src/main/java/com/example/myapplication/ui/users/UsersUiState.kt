package com.example.myapplication.ui.users

import com.example.myapplication.domain.model.User

/**
 * TEMA 2.4 aplicado al ESTADO DE UI (MVI / UDF, manual §6.3).
 *
 * Un único objeto inmutable que describe TODA la pantalla. Se trata como un valor:
 * nunca se muta en sitio; cada cambio produce un NUEVO estado vía copy().
 * Como es `data class`, Compose puede comparar estados por valor (equals) y decidir
 * si recomponer o no (manual §7.4 sobre estabilidad).
 */
data class UsersUiState(
    val isLoading: Boolean = false,
    val users: List<User> = emptyList(),
    val error: String? = null,
)
