package com.example.myapplication.ui.users

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.myapplication.data.repository.UserRepositoryImpl
import com.example.myapplication.domain.usecase.GetUsersUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel MVVM/MVI (manual §5, §6.2, §6.3).
 *
 * - Expone un ÚNICO StateFlow<UsersUiState> inmutable (single source of truth).
 * - Evoluciona el estado SIEMPRE con `reduce { copy(...) }` → la única vía de mutación.
 *   Aquí se ve por qué el tema 2.4 (copy) es "clave en MVI": el estado es una data class
 *   y cada transición es una copia con un campo cambiado.
 * - No referencia Context/Views (manual §5.2: evita el memory leak clásico).
 */
class UsersViewModel(
    private val getUsers: GetUsersUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(UsersUiState())
    val state: StateFlow<UsersUiState> = _state.asStateFlow()

    init { load() }

    fun load() {
        viewModelScope.launch {
            reduce { copy(isLoading = true, error = null) }
            runCatching { getUsers() }
                .onSuccess { list -> reduce { copy(isLoading = false, users = list) } }
                .onFailure { e -> reduce { copy(isLoading = false, error = e.message) } }
        }
    }

    /** Reducer puro: única puerta de cambio del estado → predecible y testeable (manual §6.3). */
    private inline fun reduce(block: UsersUiState.() -> UsersUiState) {
        _state.value = _state.value.block()
    }

    companion object {
        /**
         * DI manual con una Factory (sin Hilt para que el proyecto corra sin plugins extra).
         * En producción esto sería @HiltViewModel + @Inject (manual §9).
         */
        val Factory = viewModelFactory {
            initializer {
                UsersViewModel(GetUsersUseCase(UserRepositoryImpl()))
            }
        }
    }
}
