package com.example.myapplication

import android.R
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("MainActivity", "onCreate")
        enableEdgeToEdge()
        val nombres = listOf("Alberto", "Juan", "Pedro", "Maria", "Jose", "Marvin")
        setContent {
            MyApplicationTheme {
                val windowSizeClass = calculateWindowSizeClass(this)
                AdaptiveApp(windowSizeClass = windowSizeClass)
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("MainActivity", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("MainActivity", "onResume")
    }

    override fun onStop() {
        super.onStop()
        Log.d("MainActivity", "onStop")
        }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("MainActivity", "onDestroy")
    }
    override fun onPause() {
        super.onPause()
        Log.d("MainActivity", "onPause")
    }
}

@Composable
fun Tipografias(texto: String){
    Text(text = "Hola Mundo",
        style = MaterialTheme.typography.headlineLarge,
        modifier = Modifier.padding(250.dp,150.dp,100.dp,100.dp)
    )
    Text(text = "$texto",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(20.dp,100.dp,40.dp,40.dp)
    )
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier): Unit {
    Text(
        text = "Este es un preview",
        modifier = modifier
    )
}

@Composable
fun CreandoCualquierCosa(texto: String, modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.BottomStart) {
        Text(text = "Hola $texto!, jugando con Android ?")
    }
}

@Composable
fun CreandoCualquieCosa2(texto: String, modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Text(text = "Hola $texto, te unes a UNG ?", color = Color.Red)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        //Greeting("Android")
        DemoUnidades()
    }
}

@Composable
fun DemoUnidades(){
    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {
        Text(text = "1dp", modifier = Modifier.padding(1.dp))
        Text(text = "2dp", modifier = Modifier.padding(2.dp))
        Text(text = "10dp", modifier = Modifier.padding(10.dp))
    }
    Spacer(modifier = Modifier.height(8.dp))

    Text(
        text = "subtitulo con descripcion",
        fontSize = 14.sp
    )
    Button(
        onClick = { /*TODO*/ },
        modifier = Modifier
            .padding(48.dp)
            .fillMaxSize()

    ) {
        Text(text = "Hola puchurrame")
    }
}