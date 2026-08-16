# Manual Técnico — CiberAdventure

## 1. Stack y versiones exactas

| Componente | Versión | Notas |
|---|---|---|
| Kotlin | 1.9.24 | |
| Android Gradle Plugin (AGP) | 8.5.2 | |
| Gradle | 8.7 | Definido en `gradle/wrapper/gradle-wrapper.properties` |
| KSP | 1.9.24-1.0.20 | Debe coincidir con la versión de Kotlin |
| Jetpack Compose BOM | 2024.06.00 | Fija las versiones de todas las libs de Compose |
| Compose Compiler Extension | 1.5.14 | Compatible con Kotlin 1.9.24 |
| Room | 2.6.1 | `room-runtime`, `room-ktx`, `room-compiler` (KSP), `room-testing` |
| Navigation Compose | 2.7.7 | |
| Lifecycle (ViewModel/Runtime Compose) | 2.8.4 | |
| Coroutines | 1.8.1 | |
| DataStore Preferences | 1.1.1 | Solo para recordar el perfil activo |
| JUnit4 | 4.13.2 | |
| Robolectric | 4.13 | Pruebas de Room sin emulador |
| JDK | 17 | `sourceCompatibility`/`targetCompatibility` = 17 |
| minSdk | 24 | Android 7.0 |
| targetSdk / compileSdk | 34 | |

Todas las versiones están **fijadas explícitamente** (sin `+` ni `latest`)
en `app/build.gradle.kts` y `build.gradle.kts`, precisamente para evitar
incompatibilidades entre Kotlin/KSP/Room/Compose/AGP.

## 2. Arquitectura

**MVVM + Repository Pattern**, con inyección de dependencias manual
(`AppContainer`), sin Hilt (decisión deliberada: menor superficie de
fragilidad de compilación para un proyecto de este tamaño).

```
ui/screens/*  (Composables)
     │  observa StateFlow
     ▼
ui/screens/*ViewModel  (androidx.lifecycle.ViewModel)
     │  llama a
     ▼
data/repository/*Repository   (uno por módulo + GameplayCoordinator)
     │  usa
     ▼
data/local/dao/*Dao  (Room)  ──────────────►  data/local/AppDatabase (Room/SQLite)
     ▲
     │  lógica pura, sin Android
domain/logic/*  (PasswordStrengthEvaluator, ScoringEngine,
                 ModuleUnlockLogic, BadgeEvaluator)
```

- Los **Composables no ejecutan SQL** ni contienen reglas de negocio: solo
  leen `StateFlow` expuesto por el ViewModel y llaman a sus funciones.
- Los **ViewModel** no conocen detalles de Room (no importan `Dao` ni
  `Entity` "en crudo" más allá de los tipos de datos); dependen de
  repositorios.
- La lógica de negocio "seria" (evaluar una contraseña, calcular puntaje,
  decidir si un módulo está desbloqueado, decidir qué insignia otorgar) vive
  en `domain/logic`, como clases/objetos de Kotlin puro, sin dependencias de
  Android — por eso se pueden testear en JVM puro sin Robolectric.
- `GameplayCoordinator` centraliza la única transacción compleja del
  sistema: registrar un intento implica actualizar `ModuleProgress`, sumar
  puntos y nivel a `UserProfile`, y evaluar insignias nuevas. Todo ocurre
  dentro de `db.withTransaction { ... }` para que un cierre inesperado o un
  doble toque rápido no deje el estado a medias.

## 3. Estructura de paquetes

```
pe.edu.ciberadventure/
├── CiberAdventureApp.kt          Application: crea AppContainer y siembra la DB
├── MainActivity.kt               Host de Compose + NavGraph
├── data/
│   ├── local/
│   │   ├── entity/                20 @Entity de Room
│   │   ├── dao/                   10 @Dao
│   │   ├── converters/            Converters.kt (List<String> ↔ String)
│   │   ├── seed/                  Contenido semilla (Kotlin, 9 archivos)
│   │   ├── AppDatabase.kt
│   │   └── DatabaseSeeder.kt
│   └── repository/                 10 repositorios + GameplayCoordinator
├── domain/
│   └── logic/                      4 clases de lógica pura y testeable
├── di/
│   └── AppContainer.kt             Contenedor manual de dependencias
├── ui/
│   ├── theme/                      Color.kt, Type.kt, Theme.kt
│   ├── components/                 8 componentes reutilizables
│   ├── navigation/                 Routes.kt, NavGraph.kt
│   └── screens/                    14 pantallas, cada una con su ViewModel
└── util/                           PreferencesManager, GenericViewModelFactory
```

93 archivos Kotlin, ~5.600 líneas de código en `app/src/main`.

## 4. ViewModels

Cada pantalla con estado propio tiene un `ViewModel` que expone un único
`StateFlow<UiState>` (patrón "un solo objeto de estado por pantalla"), con
métodos de intención explícitos (`submitAnswer`, `continueNext`,
`onPasswordChanged`, etc.). Se crean con `GenericViewModelFactory`, una
factory mínima que recibe un lambda constructor — evita depender de Hilt o
de `SavedStateHandle` innecesariamente para este alcance.

Ejemplo (`PrivacyPlayViewModel`): al enviar una respuesta, llama a
`PrivacyRepository.submitAttempt(...)`, que internamente inserta el intento y
delega en `GameplayCoordinator.registerContentAttempt(...)` para actualizar
progreso/puntos/insignias de forma transaccional.

## 5. Repositorios

| Repositorio | Responsabilidad |
|---|---|
| `UserRepository` | Perfiles: crear, listar, observar. |
| `AcademyRepository` | Módulos, lecciones, progreso y estado de desbloqueo. |
| `PrivacyRepository` / `MessageRepository` / `NewsRepository` / `PermissionRepository` / `CyberRepository` | Un patrón casi idéntico: obtener contenido, obtener el siguiente ítem no respondido, registrar un intento. |
| `PasswordRepository` | Igual, pero usa `PasswordStrengthEvaluator` y **no persiste el texto de la contraseña**. |
| `MissionRepository` | Preguntas de la misión, sesión de juego, resumen de sesión. |
| `BadgeRepository` | Observa insignias con su estado (obtenida/no obtenida). |
| `GameplayCoordinator` | Transacción compartida: progreso + puntos + nivel + insignias. |

## 6. Room / persistencia

- Base de datos `ciberadventure.db`, versión de esquema 1, `exportSchema = true`.
- 20 entidades, 10 DAOs, `TypeConverters` para listas de `String` (delimitador
  `"|~|"`, evita añadir una dependencia de JSON solo para esto).
- Restricciones reales aplicadas con índices únicos de Room:
  - `academy_module.key` único.
  - `badge.key` único.
  - `module_progress(userId, moduleId)` único (un progreso por usuario y módulo).
  - `user_badge(userId, badgeId)` único (**premios únicos**, reforzado además
    por `OnConflictStrategy.IGNORE` en `BadgeDao.awardBadge`).
- Claves foráneas con `onDelete = CASCADE` en todas las tablas de intentos y
  de progreso, referenciando a `user_profile` y a la tabla de contenido
  correspondiente.
- `DatabaseSeeder` puebla las tablas de contenido **solo si están vacías**
  (`if (dao.count() == 0)`), por lo que ejecutar el seeder más de una vez es
  seguro (idempotente) — cubierto por prueba automática.

## 7. Permisos y manifiesto

`AndroidManifest.xml` **no declara `android.permission.INTERNET`** ni ningún
otro permiso. El módulo de Permisos de apps es una simulación puramente
visual (Composables que imitan un diálogo de permiso), sin invocar
`ActivityCompat.requestPermissions` ni ninguna API real de permisos de
Android.

## 8. Privacidad (detalle técnico)

- `UserProfile.alias` se recorta a 20 caracteres y nunca se pide nombre
  completo, dirección, teléfono ni correo (validado en
  `UserRepository.createProfile` y cubierto por prueba automática).
- `PasswordAttempt` **no tiene columna para el texto de la contraseña**:
  solo guarda `passwordLength`, `strengthScore`, `containedForbiddenData` y
  `passed`. El texto que el usuario escribe vive únicamente en memoria
  (`PasswordPlayViewModel.state.passwordInput`) mientras juega ese reto.
- Toda la base de datos vive en almacenamiento privado de la app
  (`context.applicationContext` + Room, sin `MODE_WORLD_READABLE` ni rutas
  externas).

## 9. Compilación

Comandos estándar (ver también `docs/BUILD_REPORT.md` para el resultado real
en el entorno de generación de este proyecto):

```bash
./gradlew clean
./gradlew testDebugUnitTest
./gradlew lintDebug
./gradlew assembleDebug
```

Requisitos del entorno: JDK 17, Android SDK (compileSdk/targetSdk 34,
minSdk 24 con su plataforma correspondiente instalada), acceso a red la
primera vez (para que Gradle descargue dependencias y, si falta, el propio
`gradle-wrapper.jar`).

## 10. Pruebas

70 pruebas JUnit4 en `app/src/test/java/pe/edu/ciberadventure/`:

- `domain/PasswordStrengthEvaluatorTest.kt` (8): motor del medidor de contraseñas.
- `domain/ScoringEngineTest.kt` (11): puntaje, niveles, precisión, casos límite (división entre cero, puntos negativos).
- `domain/ModuleUnlockLogicTest.kt` (5): desbloqueo progresivo y caso especial de la Misión.
- `domain/BadgeEvaluatorTest.kt` (9): los 5 tipos de criterio de insignia, incluyendo unicidad.
- `data/SeedContentTest.kt` (18): conteos exactos del contenido semilla e integridad (índices válidos, claves únicas, balance de casos falsos/verdaderos).
- `data/DatabaseSeederTest.kt` (5): Room real en memoria vía Robolectric — conteos tras sembrar, idempotencia.
- `data/GameplayCoordinatorTest.kt` (8): Room real — puntos, niveles, progreso, insignias únicas, transacciones, usuarios independientes.
- `data/RepositoryEdgeCasesTest.kt` (6): casos límite — usuario nuevo, contenido agotado, alias demasiado largo o vacío, sesión de misión inexistente.

Las pruebas de dominio corren en JVM puro (sin Android ni Robolectric); las
de Room usan `Room.inMemoryDatabaseBuilder` + Robolectric (`sdk = [34]`),
evitando la necesidad de un emulador.

## 11. Mantenimiento y ampliaciones futuras

- **Añadir contenido**: agregar elementos a las listas en
  `data/local/seed/*.kt`; el `DatabaseSeeder` los insertará automáticamente
  en instalaciones nuevas (las ya instaladas requerirían una migración de
  Room si se desea forzar la reinserción, o limpiar datos de la app).
- **Añadir un módulo nuevo**: crear su par Entity+Attempt, su Dao, su
  Repository, agregarlo a `AppDatabase`, `ModuleKeys`, `AcademySeed`, y una
  pantalla + ViewModel siguiendo el patrón de los módulos existentes.
- **Migraciones de esquema**: al cambiar entidades en producción, reemplazar
  `fallbackToDestructiveMigration()` en `AppDatabase` por una `Migration`
  real que preserve los datos existentes.
