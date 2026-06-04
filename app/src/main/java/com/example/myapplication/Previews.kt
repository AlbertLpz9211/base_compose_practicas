package com.example.myapplication

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.example.myapplication.ui.theme.MyApplicationTheme

// ── Previews de los layouts de demo (Sección 4) ──────────────────────────────

@Preview(name = "Teléfono — Portrait (Compact)", device = Devices.PHONE, showSystemUi = true)
@Composable
private fun CompactLayoutPreview() {
    MyApplicationTheme { CompactLayout() }
}

@Preview(name = "Teléfono — Landscape (Medium)", widthDp = 891, heightDp = 412)
@Composable
private fun MediumLayoutPreview() {
    MyApplicationTheme { MediumLayout() }
}

@Preview(name = "Tablet — Landscape (Expanded)", device = Devices.TABLET, showSystemUi = true)
@Composable
private fun ExpandedLayoutPreview() {
    MyApplicationTheme { ExpandedLayout() }
}

// ── Previews de límites de breakpoint ────────────────────────────────────────
// Boundary value analysis: visualizar el comportamiento exacto en los umbrales.

@Preview(name = "599dp — justo BAJO el umbral medium (debe ser Compact)", widthDp = 599, heightDp = 800)
@Composable
private fun JustBelowMediumPreview() {
    MyApplicationTheme { CompactLayout() }
}

@Preview(name = "601dp — justo SOBRE el umbral medium (debe ser Medium)", widthDp = 601, heightDp = 800)
@Composable
private fun JustAboveMediumPreview() {
    MyApplicationTheme { MediumLayout() }
}

// ── Preview dark mode ─────────────────────────────────────────────────────────

@Preview(
    name = "Tablet — Dark Mode",
    device = Devices.TABLET,
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES or
             android.content.res.Configuration.UI_MODE_TYPE_NORMAL,
    showSystemUi = true
)
@Composable
private fun ExpandedDarkPreview() {
    MyApplicationTheme(darkTheme = true) { ExpandedLayout() }
}

// ── Preview font scale — test de accesibilidad ───────────────────────────────
// fontScale = 1.5f simula accesibilidad al 150%. Solo sp se ve afectado.

@Preview(name = "Teléfono — Font Scale 150% (accesibilidad)", device = Devices.PHONE, fontScale = 1.5f)
@Composable
private fun FontScalePreview() {
    MyApplicationTheme { CompactLayout() }
}

// ── PreviewParameter — múltiples datos con un solo @Preview ──────────────────

class ProductoPreviewProvider : PreviewParameterProvider<Producto> {
    override val values = sequenceOf(
        Producto("Teclado Mecánico", "Switches Cherry MX Red, RGB, TKL", "$1,299"),
        Producto("Monitor 4K UltraWide 34\"", "144Hz, 1ms, HDR600, panel IPS nano", "$8,999"),
        Producto("X", ".", "$1")
    )
}

@Preview(name = "Card — múltiples productos (compact)", widthDp = 360)
@Composable
private fun AdaptiveCardConDatosPreview(
    @PreviewParameter(ProductoPreviewProvider::class) producto: Producto
) {
    MyApplicationTheme {
        AdaptiveProductCard(
            producto = producto,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
