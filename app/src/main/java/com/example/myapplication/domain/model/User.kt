package com.example.myapplication.domain.model

/**
 * TEMA 2.4 — DATA CLASSES (el corazón de este proyecto de práctica).
 *
 * Una `data class` le pide al compilador que genere automáticamente:
 *   - equals()      → igualdad POR VALOR (no por referencia)
 *   - hashCode()    → consistente con equals (clave para usarla en Set/Map y en listas de Compose)
 *   - toString()    → "User(id=1, name=Ana, premium=false)" en vez de "User@3f0ee7cb"
 *   - copy()        → crea una copia cambiando solo los campos que indiques (BASE de MVI/UDF)
 *   - componentN()  → habilita el destructuring: val (id, name) = user
 *
 * Por eso las data classes son la base de:
 *   - los MODELOS DE DOMINIO (este `User`)
 *   - los MODELOS DE ESTADO de UI (ver UsersUiState) → en MVI el estado es inmutable y se
 *     evoluciona SIEMPRE con copy().
 */
data class User(
    val id: String,
    val name: String,
    val email: String,
    // Valor por defecto: permite construir User("1", "Ana", "a@x.com") sin pasar premium.
    val premium: Boolean = false,
) {
    // ⚠️ TRAMPA DE ENTREVISTA (manual §2.4):
    // equals()/hashCode() SOLO usan las propiedades del CONSTRUCTOR PRIMARIO.
    // Esta propiedad vive en el CUERPO, así que NO entra en equals ni en copy.
    // Dos User con mismo id/name/email serán iguales aunque tengan distinto `displayLabel`.
    val displayLabel: String = if (premium) "★ $name" else name
}
