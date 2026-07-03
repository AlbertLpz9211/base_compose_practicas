package com.example.myapplication.ui.users

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.domain.model.User
import com.example.myapplication.ui.theme.MyApplicationTheme

/**
 * Composable STATEFUL: conecta el ViewModel con la UI.
 * Recolecta el estado de forma consciente del ciclo de vida (manual §3.11) y baja
 * el estado al composable stateless. UDF: estado abajo, eventos arriba (onReload).
 */
@Composable
fun UsersRoute(
    modifier: Modifier = Modifier,
    viewModel: UsersViewModel = viewModel(factory = UsersViewModel.Factory),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    UsersScreen(state = state, onReload = viewModel::load, modifier = modifier)
}

/**
 * Composable STATELESS (manual §7.3): recibe el estado y los callbacks.
 * Es reutilizable, previsualizable y testeable sin ViewModel.
 */
@Composable
fun UsersScreen(
    state: UsersUiState,
    onReload: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(text = "Usuarios (demo Data Classes §2.4)", style = MaterialTheme.typography.titleLarge)

        when {
            state.isLoading -> CircularProgressIndicator()
            state.error != null -> Text(
                text = "Error: ${state.error}",
                color = MaterialTheme.colorScheme.error,
            )
            else -> LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                // `key = { it.id }`: identidad estable de cada item (manual §7.4).
                items(state.users, key = { it.id }) { user ->
                    UserCard(user)
                }
            }
        }

        Button(onClick = onReload) { Text("Recargar") }
    }
}

@Composable
private fun UserCard(user: User, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp)) {
            // displayLabel viene del cuerpo de la data class (§2.4): "★ Nombre" si es premium.
            Text(text = user.displayLabel, style = MaterialTheme.typography.titleMedium)
            Text(text = user.email, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun UsersScreenPreview() {
    MyApplicationTheme {
        // El preview funciona porque el composable es stateless: le inyectamos un estado fijo.
        UsersScreen(
            state = UsersUiState(
                users = listOf(
                    User("1", "Alberto", "alberto@ung.edu", premium = true),
                    User("2", "Juan", "juan@ung.edu"),
                ),
            ),
            onReload = {},
        )
    }
}
