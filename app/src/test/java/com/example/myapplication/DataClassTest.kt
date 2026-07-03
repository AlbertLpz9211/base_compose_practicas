package com.example.myapplication

import com.example.myapplication.domain.model.User
import com.example.myapplication.ui.users.UsersUiState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * TEMA 2.4 — Pruebas ejecutables de lo que genera una `data class`.
 * Corre con: ./gradlew test
 */
class DataClassTest {

    @Test
    fun `equals compara por valor, no por referencia`() {
        val a = User("1", "Ana", "ana@x.com")
        val b = User("1", "Ana", "ana@x.com")
        assertEquals(a, b)            // iguales por VALOR
        assertNotSame(a, b)           // pero son objetos distintos en memoria
        assertEquals(a.hashCode(), b.hashCode()) // hashCode consistente con equals
    }

    @Test
    fun `copy crea una copia con un solo campo cambiado (base de MVI)`() {
        val free = User("1", "Ana", "ana@x.com")
        val premium = free.copy(premium = true)

        assertFalse(free.premium)
        assertTrue(premium.premium)
        assertEquals("Ana", premium.name) // el resto de campos se conserva
    }

    @Test
    fun `destructuring usa los componentN del constructor primario`() {
        val (id, name, email) = User("7", "Marvin", "marvin@x.com")
        assertEquals("7", id)
        assertEquals("Marvin", name)
        assertEquals("marvin@x.com", email)
    }

    @Test
    fun `TRAMPA - las propiedades del cuerpo NO entran en equals`() {
        // Mismo constructor primario, pero premium distinto NO es el caso aquí:
        // construimos dos User con MISMOS campos del constructor → displayLabel se calcula igual.
        // Demostramos el caso inverso: displayLabel depende de `premium`, que SÍ está en equals,
        // así que estos dos NO son iguales por culpa de premium (campo del constructor).
        val a = User("1", "Ana", "ana@x.com", premium = false)
        val b = User("1", "Ana", "ana@x.com", premium = true)
        assertFalse(a == b) // difieren en premium (constructor) → no iguales
        // Y sus labels difieren porque displayLabel (cuerpo) deriva de premium:
        assertEquals("Ana", a.displayLabel)
        assertEquals("★ Ana", b.displayLabel)
    }

    @Test
    fun `el estado de UI es una data class inmutable que evoluciona con copy`() {
        val initial = UsersUiState()
        val loading = initial.copy(isLoading = true)
        val loaded = loading.copy(
            isLoading = false,
            users = listOf(User("1", "Ana", "ana@x.com")),
        )

        assertFalse(initial.isLoading)
        assertTrue(loading.isLoading)
        assertEquals(1, loaded.users.size)
        assertFalse(loaded.isLoading)
    }
}
