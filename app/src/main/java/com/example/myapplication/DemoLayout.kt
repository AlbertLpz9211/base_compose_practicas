package com.example.myapplication

import android.graphics.Paint
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CompactLayout(){
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Text(text = "COMPACT", fontSize = 16.sp, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Telefono - ancho <600dp", fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Layout: una columna", fontSize = 14.sp)
    }
}

@Composable
fun MediumLayout(){
    Row (
    modifier = Modifier.fillMaxSize().padding(all = 24.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.Center
    ){
    Text("MEDIUM", fontSize = 16.sp, color = MaterialTheme.colorScheme.secondary)
    Spacer(modifier = Modifier.width(8.dp))
    Text("Tablet ancho 600dp - pequeña o en Landscape", fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    Spacer(modifier = Modifier.width(8.dp))
}
}

@Composable
fun ExpandedLayout(){
    Row(modifier = Modifier.fillMaxHeight()){
        Box(modifier = Modifier.fillMaxHeight().weight(2f).padding())
    }
}