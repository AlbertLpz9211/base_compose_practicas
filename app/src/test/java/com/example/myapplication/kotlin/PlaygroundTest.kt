package com.example.myapplication.kotlin

import org.junit.Test

/**
 * Lanzador del PLAYGROUND del Tema 2.
 *
 * En un módulo Android no se puede correr `fun main()` con ▶, así que usamos un
 * test como "scratchpad": corre en la JVM local y los `println` salen en el panel
 * de resultados.
 *
 * Cómo correrlo:
 *   - Pulsa el ▶ verde a la izquierda de `fun playground()`.
 *   - O por terminal:  ./gradlew testDebugUnitTest --tests "*PlaygroundTest"
 *
 * No tiene asserts a propósito: es para EXPERIMENTAR y leer salida, no para validar.
 * Las comprobaciones "de verdad" van en tests con assert (p. ej. DataClassTest).
 */
class PlaygroundTest {

    @Test
    fun playground() {
        runPlayground()
    }
}
