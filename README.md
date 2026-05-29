# AppPractice

Proyecto Android creado con fines didácticos. La idea es ir incorporando nuevas funcionalidades y conceptos conforme avance el aprendizaje, de modo que el repositorio sirva como referencia práctica de los temas trabajados.

## Tecnologías

- **Kotlin**
- **Jetpack Compose** + Material 3
- **Android Gradle Plugin** 9.x con Version Catalog
- `minSdk` 24 / `targetSdk` 36

## Contenido actual

- Ciclo de vida de una `Activity` (`onCreate`, `onStart`, `onResume`, `onPause`, `onStop`, `onDestroy`)
- Fundamentos de Compose: `Text`, `Button`, `Column`, `Box`, `Spacer`
- Tipografías con `MaterialTheme.typography`
- Unidades de medida: `dp` y `sp`
- Tema personalizado con `ColorScheme`

## Próximas features

Las funcionalidades se irán añadiendo con el tiempo. Algunos temas planeados:

- [ ] Navegación con Jetpack Navigation Compose
- [ ] Estado y `ViewModel`
- [ ] Listas con `LazyColumn`
- [ ] Llamadas a API REST con Retrofit
- [ ] Persistencia local con Room
- [ ] Inyección de dependencias con Hilt

## Requisitos

- Android Studio Meerkat o superior
- JDK 11+
- Dispositivo o emulador con Android 7.0+ (API 24)

## Cómo ejecutar

1. Clona el repositorio
2. Abre el proyecto en Android Studio
3. Ejecuta la configuración `app` sobre un emulador o dispositivo físico
