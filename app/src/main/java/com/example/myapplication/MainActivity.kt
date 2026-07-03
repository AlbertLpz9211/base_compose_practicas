package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.users.UsersRoute

/**
 * Single-Activity pattern (manual §4.1): una sola Activity que monta Compose.
 * La pantalla y su estado viven en el feature `ui/users` (ViewModel + UiState),
 * no aquí. Esta clase solo ensambla el theme y el Scaffold.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    UsersRoute(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
