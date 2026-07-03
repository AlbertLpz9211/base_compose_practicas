package com.example.myapplication.kotlin

import java.lang.Integer.sum

/**
 * PLAYGROUND para experimentar con el Tema 2 en tiempo real.
 *
 * ⚠️ OJO: `:app` es un módulo ANDROID, no Kotlin/JVM puro. Por eso NO se puede
 * ejecutar un `fun main()` con el botón ▶ (Gradle falla con
 * "SourceSet with name 'main' not found"). El módulo Android no expone el
 * source set `main` de JVM que esa run-configuration necesita.
 *
 * Cómo correrlo entonces:
 *   - Abre `PlaygroundTest` (en app/src/test/.../kotlin/) y pulsa el ▶ junto al
 *     test `playground`. La salida aparece en la pestaña "Run/Test" de abajo.
 *   - O por terminal:  ./gradlew testDebugUnitTest --tests "*PlaygroundTest"
 *
 * Edita las demos aquí, vuelve a correr el test y verás el resultado nuevo.
 */
fun runPlayground() {
    // --- 2.1 Null safety: prueba cambiando los valores ---
    println("== 2.1 Null safety ==")
    println("lengthOf(\"hola\")  = " + lengthOf("hola"))   // 4
    println("lengthOf(null)      = " + lengthOf(null))     // 0

    println("greetUppercase(\"Ana\") = " + greetUppercase("Ana"))  // ANA
    println("greetUppercase(null)    = " + greetUppercase(null))   // ANÓNIMO

    println("readTokenGood(null) = " + readTokenGood(null)) // NO_TOKEN

    // El !! revienta con null. Lo envolvemos en try/catch para verlo sin que pare el programa:
    try {
        readTokenBad(null)
    } catch (e: NullPointerException) {
        println("readTokenBad(null) → lanzó NullPointerException (eso es lo que hace !!)")
    }

    // requireNotNull falla con TU mensaje:
    try {
        requireToken(null)
    } catch (e: IllegalArgumentException) {
        println("requireToken(null) → " + e.message)
    }

    // --- 2.2 Scope functions: let / run / with / apply / also ---
    println()
    println("== 2.2 Scope functions ==")

    // apply: configura y DEVUELVE el objeto (Builder fluido)
    println("buildRequest()         = " + buildRequest())

    // also: efecto secundario (log) sin romper la cadena, devuelve el mismo objeto
    val logged = buildRequestLogged()
    println("buildRequestLogged()   = " + logged)

    // let: solo si no es null + transforma
    println("displayName(\"  Ana \")  = " + displayName("  Ana "))   // "Ana"
    println("displayName(\"   \")     = " + displayName("   "))      // "Anónimo" (ifEmpty)
    println("displayName(null)      = " + displayName(null))        // "Anónimo" (?:)

    // run: agrupa lógica con this y devuelve un resultado
    println("areaOf(3x4)            = " + areaOf(Rectangle(3, 4)))  // 12

    // with: como run, pero recibe el objeto como argumento
    println("describe(3x4)          = " + describe(Rectangle(3, 4)))

    //imprimir la suma de 2 + 3
    println("2 + 3 = " + sum(2, 3))
}
