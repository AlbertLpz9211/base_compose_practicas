package com.example.myapplication.kotlin

/**
 * TEMA 2.2 — SCOPE FUNCTIONS: let, run, with, apply, also.
 *
 * Cinco funciones que ejecutan un bloque "en el contexto" de un objeto.
 * Confundirlas es típico en entrevistas. Solo cambian DOS cosas:
 *
 *   ┌─────────┬──────────────────────┬─────────────────────────┐
 *   │ Función │ Acceso al objeto     │ Qué DEVUELVE            │
 *   ├─────────┼──────────────────────┼─────────────────────────┤
 *   │ let     │ it                   │ resultado del lambda    │
 *   │ run     │ this                 │ resultado del lambda    │
 *   │ with    │ this                 │ resultado del lambda    │
 *   │ apply   │ this                 │ el RECEPTOR (el objeto) │
 *   │ also    │ it                   │ el RECEPTOR (el objeto) │
 *   └─────────┴──────────────────────┴─────────────────────────┘
 *
 * Regla mental:
 *   - ¿Quieres devolver EL OBJETO configurado? → apply (this) / also (it).
 *   - ¿Quieres devolver UN RESULTADO calculado? → let (it) / run (this) / with (this).
 *   - ¿Trabajas sobre un valor que puede ser null? → x?.let { ... }.
 */

/** Modelo de juguete solo para los ejemplos de este tema. */
class HttpRequest {
    var url: String = ""
    var method: String = "GET"
    val headers: MutableMap<String, String> = mutableMapOf()
    override fun toString() = "$method $url headers=$headers"
}

/**
 * apply → configurar un objeto y DEVOLVERLO. Acceso con `this` (implícito).
 * Es el patrón Builder fluido: rellenas campos y al final tienes el mismo objeto.
 */
fun buildRequest(): HttpRequest =
    HttpRequest().apply {
        url = "https://api.example.com/users"   // this.url
        method = "POST"
        headers["Authorization"] = "Bearer xyz"
    }

/**
 * also → EFECTO SECUNDARIO (log, validación) SIN romper la cadena. Acceso con `it`,
 * devuelve el receptor. Útil para "espiar" un valor en medio de una cadena.
 */
fun buildRequestLogged(): HttpRequest =
    buildRequest()
        .also { println("    [log] preparando petición: $it") } // it = request, devuelve request

/**
 * let → ejecutar SOLO si no es null y TRANSFORMAR. Acceso con `it`, devuelve el resultado.
 * El idiom `?.let { }` es la forma canónica de operar sobre un nullable.
 */
fun displayName(rawName: String?): String =
    rawName?.let { it.trim().ifEmpty { "Anónimo" } } ?: "Anónimo"

/**
 * run → AGRUPAR lógica con `this` y devolver un resultado calculado.
 * Como `with`, pero `run` es una función de extensión (se encadena con `?.`).
 */
class Rectangle(val width: Int, val height: Int)

fun areaOf(rect: Rectangle): Int =
    rect.run { width * height }   // this.width * this.height

/**
 * with → como `run` pero NO es extensión: recibe el objeto como argumento.
 * Idiomático para agrupar varias llamadas sobre un objeto ya existente.
 */
fun describe(rect: Rectangle): String =
    with(rect) {
        "Rectángulo ${width}x$height, área=${width * height}"
    }

/**
 * ❌ MALA PRÁCTICA: anidar scope functions hasta volverlo ilegible.
 * Aquí `it`/`this` se solapan y nadie entiende a qué objeto se refiere cada uno.
 *
 *   request.apply { headers["A"] = url.let { u -> u.also { ... } } ... }
 *
 * ✅ Regla: si anidas más de DOS niveles, extrae una función con nombre.
 */
