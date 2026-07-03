package com.example.myapplication.kotlin

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

/**
 * TEMA 2.1 — Pruebas ejecutables de null safety. Corre con: ./gradlew test
 */
class _2_1_NullSafetyTest {

    @Test
    fun `safe call mas Elvis devuelve 0 cuando es null`() {
        assertEquals(5, lengthOf("hola!"))
        assertEquals(0, lengthOf(null)) // no revienta: el Elvis cubre el null
    }

    @Test
    fun `smart cast permite usar el String tras comprobar no-nulo`() {
        assertEquals("ANA", greetUppercase("Ana"))
        assertEquals("ANÓNIMO", greetUppercase(null))
    }

    @Test
    fun `el operador !! lanza NPE en runtime cuando es null`() {
        assertEquals("abc", readTokenBad("abc"))
        assertThrows(NullPointerException::class.java) {
            readTokenBad(null) // 💥 aquí se demuestra por qué !! es peligroso
        }
    }

    @Test
    fun `la version correcta maneja el null con un fallback`() {
        assertEquals("abc", readTokenGood("abc"))
        assertEquals("NO_TOKEN", readTokenGood(null)) // no revienta
    }

    @Test
    fun `requireNotNull falla rapido con un mensaje claro`() {
        assertEquals("xyz", requireToken("xyz"))
        val ex = assertThrows(IllegalArgumentException::class.java) {
            requireToken(null)
        }
        assertEquals("El token debe existir tras el login", ex.message)
    }
}
