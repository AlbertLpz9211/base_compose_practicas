package com.example.myapplication.kotlin

/**
 * TEMA 2.1 — NULL SAFETY: el sistema de tipos que elimina el NullPointerException.
 *
 * Kotlin distingue EN EL TIPO si algo puede ser nulo:
 *   - `String`  → nunca es null. El compilador lo garantiza.
 *   - `String?` → puede ser null. El compilador te OBLIGA a tratar el caso.
 *
 * La idea senior: en Kotlin el NPE deja de ser un bug de runtime y pasa a ser un
 * error de compilación... salvo que tú apagues el sistema de tipos con `!!`.
 */

/**
 * Safe call (`?.`) + operador Elvis (`?:`): si `text` es null → devolvemos 0.
 * `text.length` por sí solo NO compilaría, porque text puede ser null.
 */
fun lengthOf(text: String?): Int =
    text?.length ?: 1

/**
 * SMART CAST: tras comprobar `!= null`, el compilador "estrecha" el tipo.
 * Dentro del `if`, `name` deja de ser `String?` y pasa a ser `String`,
 * por eso podemos llamar a `.uppercase()` sin `?.`.
 */
fun greetUppercase(name: String?): String {
    if (name != null) {
        return name.uppercase() // aquí name es String (no nullable)
    }
    return "ANÓNIMO"
}

/**
 * ❌ MALA PRÁCTICA: el operador `!!` (not-null assertion).
 * Convierte un `T?` en `T` lanzando NPE si era null. Es "apágame el sistema de tipos":
 * pierdes toda la garantía que te daba Kotlin y vuelves al mundo del NPE de Java.
 */
fun readTokenBad(token: String?): String =
    token!! // 💥 NPE en runtime si token es null

/**
 * ✅ BIEN: manejar el caso nulo explícitamente. Aquí devolvemos un fallback,
 * pero igual de válido sería `?: return Result.failure(...)` o lanzar un error de dominio.
 */
fun readTokenGood(token: String?): String =
    token ?: "NO_TOKEN"

/**
 * ✅ CUÁNDO el fail-fast es legítimo: cuando un invariante externo garantiza no-nulidad
 * y prefieres reventar pronto con un MENSAJE claro en vez de un NPE anónimo.
 * `requireNotNull` documenta el invariante y lanza IllegalArgumentException con tu mensaje.
 * Es preferible a `!!` porque explica POR QUÉ no debería ser null.
 */
fun requireToken(token: String?): String =
    requireNotNull(token) { "El token debe existir tras el login" }
