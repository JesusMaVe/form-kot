# Professor Profile Manager

Aplicación Android construida con **Jetpack Compose** para gestionar el directorio de profesores de una institución académica. Permite registrar, visualizar, editar y eliminar perfiles de profesores con persistencia local mediante **Jetpack Datastore**.

## Características

- **Registro de profesores** con nombre, correo, teléfono, centro y departamento
- **Lista de profesores** con búsqueda visual por departamento y correo
- **Perfil detallado** con información de contacto y académica agrupada
- **Edición inline** de cualquier profesor registrado
- **Eliminación** con un toque desde la lista
- **Persistencia local** con Jetpack Datastore (Preferences)
- **Diseño Material 3** con iconografía profesional y jerarquía visual clara

## Arquitectura

```
MVVM + Repository Pattern

┌─────────────────┐     ┌──────────────────┐     ┌────────────────────┐
│     Screen      │────▶│    ViewModel     │────▶│    Repository      │
│   (Compose UI)  │◀────│ (State + Logic)  │◀────│ (Data Access)      │
└─────────────────┘     └──────────────────┘     └────────────────────┘
                                                          │
                                                   ┌──────▼──────────────┐
                                                   │   Datastore         │
                                                   │  (Preferences)      │
                                                   └─────────────────────┘
```

## Estructura del proyecto

```
app/src/main/java/com/example/form/
├── data/
│   ├── model/
│   │   └── Professor.kt              # Data class con id, nombre, correo, etc.
│   ├── datastore/
│   │   └── ProfessorPreferences.kt   # Wrapper de Datastore Preferences
│   └── repository/
│       └── ProfessorRepository.kt    # CRUD operations
├── ui/
│   ├── theme/
│   │   ├── Color.kt                  # Tokens de color del design system
│   │   ├── Type.kt                   # Tipografía Lexend
│   │   └── Theme.kt                  # MaterialTheme configurado
│   ├── list/
│   │   ├── ProfessorListScreen.kt    # Pantalla principal con lista
│   │   ├── ProfessorListViewModel.kt
│   │   └── ProfessorListViewModelFactory.kt
│   ├── profile/
│   │   ├── ProfessorProfileScreen.kt # Detalle del profesor
│   │   ├── ProfessorProfileViewModel.kt
│   │   └── ProfessorProfileViewModelFactory.kt
│   └── register/
│       ├── ProfessorRegisterScreen.kt # Formulario de registro/edición
│       ├── ProfessorRegisterViewModel.kt
│       └── ProfessorRegisterViewModelFactory.kt
├── navigation/
│   └── AppNavigation.kt              # NavHost con rutas
└── MainActivity.kt                   # Entry point
```

## Tech Stack

| Componente | Tecnología |
|---|---|
| UI | Jetpack Compose + Material 3 |
| Navegación | Navigation Compose |
| Arquitectura | MVVM + Repository |
| Persistencia | Jetpack Datastore Preferences |
| Serialización | kotlinx.serialization (JSON) |
| Lenguaje | Kotlin 2.2.10 |
| Min SDK | 24 (Android 7.0) |
| Target SDK | 36 |

## Requisitos

- Android Studio Meerkat o superior
- JDK 11+
- Android SDK 36

## Build

```bash
# Debug APK
./gradlew assembleDebug

# Release APK
./gradlew assembleRelease

# Instalar en dispositivo conectado
./gradlew installDebug
```

## Diseño

La interfaz sigue un sistema de **Refined Corporate Modernism** optimizado para entornos educativos:

- **Tipografía:** Lexend (diseñada para fluidez de lectura)
- **Color primario:** Azul institucional (#6476A9)
- **Espaciado:** Base 8px, márgenes 20px
- **Formas:** 8px radius estándar, 12px en botones y cards
- **Iconografía:** Material Icons Extended
