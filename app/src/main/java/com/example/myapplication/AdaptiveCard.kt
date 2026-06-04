package com.example.myapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

data class Producto(
    val nombre: String,
    val descripcion: String,
    val precio: String
)

@Composable
fun AdaptiveProductCard(
    producto: Producto,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
    ) {
        // maxWidth es el ancho que el parent asignó a este componente,
        // no el ancho de la ventana completa — por eso BoxWithConstraints
        // es correcto aquí en lugar de WindowSizeClass.
        if (maxWidth > 400.dp) {
            CardHorizontal(producto = producto)
        } else {
            CardVertical(producto = producto)
        }
    }
}

@Composable
private fun CardHorizontal(producto: Producto) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ImagenPlaceholder(size = 120)
        Column(modifier = Modifier.weight(1f)) {
            InfoProducto(producto = producto)
        }
    }
}

@Composable
private fun CardVertical(producto: Producto) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        ImagenPlaceholder(
            modifier = Modifier.fillMaxWidth(),
            size = 120
        )
        Spacer(modifier = Modifier.height(12.dp))
        InfoProducto(producto = producto)
    }
}

@Composable
private fun ImagenPlaceholder(
    size: Int,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .then(if (modifier == Modifier) Modifier.size(size.dp) else Modifier.height(size.dp))
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "IMG", fontSize = 12.sp)
    }
}

@Composable
private fun InfoProducto(producto: Producto) {
    Text(text = producto.nombre, style = MaterialTheme.typography.titleMedium)
    Spacer(modifier = Modifier.height(4.dp))
    Text(
        text = producto.descripcion,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 2
    )
    Spacer(modifier = Modifier.height(8.dp))
    Text(
        text = producto.precio,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.primary
    )
}

private val productoEjemplo = Producto(
    nombre = "Teclado Mecánico",
    descripcion = "Switches Cherry MX Red, RGB por tecla, layout TKL",
    precio = "$1,299.00"
)

@Preview(name = "Card — ancho estrecho < 400dp (layout vertical)", widthDp = 320)
@Composable
private fun AdaptiveCardCompactPreview() {
    MyApplicationTheme {
        AdaptiveProductCard(producto = productoEjemplo, modifier = Modifier.fillMaxWidth())
    }
}

@Preview(name = "Card — ancho amplio > 400dp (layout horizontal)", widthDp = 600)
@Composable
private fun AdaptiveCardExpandedPreview() {
    MyApplicationTheme {
        AdaptiveProductCard(producto = productoEjemplo, modifier = Modifier.fillMaxWidth())
    }
}
