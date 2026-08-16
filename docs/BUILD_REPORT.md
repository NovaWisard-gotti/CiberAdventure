# Build Report — CiberAdventure v1.0.0

**Fecha de generación:** 16 de agosto de 2026, ~06:32 UTC
**Generado por:** Claude (Anthropic), en un entorno de contenedor Linux sin
Android SDK ni acceso a red.

---

## ⚠️ Resultado general: **COMPILACIÓN NO VERIFICADA**

El entorno usado para generar este proyecto **no tiene Android SDK, no tiene
Gradle instalado, no tiene compilador de Kotlin (`kotlinc`), y no tiene
acceso a red** (confirmado explícitamente, ver evidencia abajo). Por lo
tanto, **no fue posible ejecutar `./gradlew`, compilar el proyecto, correr
las pruebas automáticamente, generar lint, ni producir un APK real en este
entorno.**

Todo el código fuente, las 70 pruebas unitarias, el contenido semilla y la
documentación fueron escritos y revisados manualmente con la mayor atención
posible a la corrección sintáctica y de tipos de Kotlin/Room/Compose, pero
**no existe evidencia de ejecución real** que respalde que compilan sin
ajustes. Esta sección documenta exactamente qué se intentó y qué se
encontró, sin inventar resultados.

## Evidencia del entorno (comandos reales ejecutados)

```
$ curl -sS -m 5 https://repo1.maven.org/maven2/ -o /dev/null -w "HTTP: %{http_code}\n"
HTTP: 403

$ which gradle
(sin salida — no está instalado)

$ find / -iname "android.jar" 2>/dev/null
(sin resultados — no hay Android SDK instalado)

$ which kotlinc
(sin salida — no está instalado)

$ java -version
openjdk version "21.0.10" 2026-01-20
OpenJDK Runtime Environment (build 21.0.10+7-Ubuntu-124.04)
OpenJDK 64-Bit Server VM (build 21.0.10+7-Ubuntu-124.04, mixed mode, sharing)

$ apt-get install -y android-sdk
E: Failed to fetch http://archive.ubuntu.com/ubuntu/.../gradle_4.4.1-20_all.deb  403  Forbidden
E: Unable to fetch some archives...

$ ./gradlew clean
ERROR: No se encontro gradle/wrapper/gradle-wrapper.jar.
Este entorno de generacion no tuvo acceso a red para descargarlo.
Ejecute 'gradle wrapper --gradle-version 8.7' con Gradle instalado localmente,
o abra el proyecto en Android Studio (descargara el wrapper automaticamente).
```

Conclusión: hay JDK 17+ disponible (OpenJDK 21), pero **no hay forma de
obtener Gradle, el Android SDK, ni `gradle-wrapper.jar`** sin acceso a red,
que está bloqueado (HTTP 403 en todos los intentos, tanto a Maven Central
como al repositorio de paquetes de Ubuntu).

## Comandos requeridos por la especificación — estado real

| Comando | Estado | Detalle |
|---|---|---|
| `./gradlew clean` | ❌ No ejecutado | Falla antes de arrancar: falta `gradle-wrapper.jar` (ver arriba). |
| `./gradlew testDebugUnitTest` | ❌ No ejecutado | Mismo motivo. Las 70 pruebas en `app/src/test/` **no fueron corridas**. |
| `./gradlew lintDebug` | ❌ No ejecutado | Mismo motivo. |
| `./gradlew assembleDebug` | ❌ No ejecutado | Mismo motivo. No se generó ningún APK. |

## Stack utilizado (declarado, no verificado por build real)

Kotlin 1.9.24 · AGP 8.5.2 · KSP 1.9.24-1.0.20 · Compose BOM 2024.06.00 ·
Compose Compiler 1.5.14 · Room 2.6.1 · Navigation Compose 2.7.7 ·
Lifecycle 2.8.4 · Coroutines 1.8.1 · DataStore 1.1.1 · JDK 17 · minSdk 24 ·
targetSdk/compileSdk 34. Detalle completo en `docs/MANUAL_TECNICO.md`.

## Cantidad de pruebas

- **Total de pruebas implementadas:** 70 (`@Test`), en 8 archivos bajo
  `app/src/test/java/pe/edu/ciberadventure/`.
- **Pruebas aprobadas:** 0 de 70 — **no se ejecutaron**, no 0 por fallar.
- **Pruebas fallidas:** 0 de 70 — por el mismo motivo: no corrieron.
- Ver el desglose completo por archivo en `docs/MANUAL_TECNICO.md`, sección 10.

## `lintDebug`

No ejecutado (mismo motivo). No hay reporte de lint real que adjuntar.

## `assembleDebug` / APK

No ejecutado. **No existe ningún archivo `app-debug.apk` generado por una
compilación real.** Por lo tanto:

- `deliverables/CiberAdventure-v1.0.0.apk` **no se incluye** en esta entrega,
  porque no puede garantizarse que sea un artefacto real y funcional — crear
  un archivo con ese nombre sin una compilación real sería presentar un
  resultado falso.
- No hay valor SHA-256 que reportar para un APK que no existe.

## Qué SÍ se completó y puede verificarse por inspección directa

- **93 archivos Kotlin**, **~5.624 líneas de código** en `app/src/main/java/`.
- **20 entidades Room**, **10 DAOs**, base de datos con seeder idempotente.
- **153 ítems de contenido semilla**, con conteos verificados por las propias
  pruebas (`SeedContentTest.kt`) — aunque esas pruebas no se ejecutaron, el
  conteo puede verificarse manualmente contando los elementos de cada lista
  en `data/local/seed/*.kt`, o abriendo cada archivo.
- **70 pruebas unitarias** escritas, cubriendo lógica de dominio pura y
  persistencia Room vía Robolectric.
- **Documentación completa**: README, memoria descriptiva, manual de
  usuario, manual técnico, base de datos, este mismo reporte.
- **`database/schema.sql`** y **`database/sample_data.sql`**, escritos a mano
  a partir de las entidades reales (no generados por una herramienta de
  introspección de una base de datos real, ya que no se pudo crear una).
- **GitHub Actions** (`.github/workflows/android-build.yml`) configurado
  para compilar, testear y generar el APK automáticamente en un entorno de
  CI real (GitHub-hosted runner con Android SDK) la próxima vez que se haga
  push — ahí sí se obtendrá un resultado real y verificable.
- **3 PDF reales**, generados con pandoc + wkhtmltopdf y verificados
  manualmente (cabecera `%PDF-1.4`, tamaño > 0, número de páginas,
  caracteres en español, tablas, títulos numerados, y numeración de página
  real "Página X de N" estampada con pypdf + reportlab, ya que la build de
  wkhtmltopdf disponible no soporta encabezados/pies nativos):

  | Archivo | Páginas | Tamaño | SHA-256 |
  |---|---|---|---|
  | `MEMORIA_DESCRIPTIVA.pdf` | 7 | 503.863 bytes | `0a0d8c4cec5dd38bbd7216ad2a6da2fb2ea03cbe58ea029344193065f3f3d5a3` |
  | `MANUAL_USUARIO.pdf` | 4 | 255.619 bytes | `ad51179f368c561438ad1adf618eb52e6334b9fcc6d0d8004ed7c470da5e05e9` |
  | `MANUAL_TECNICO.pdf` | 5 | 395.974 bytes | `75e44550513dfdbdb021e7a39d817f46d5087a9646f104b177324865920cca91` |

- **ZIP del código fuente**, verificado por extracción real (197 archivos,
  estructura plana confirmada — `app/`, `docs/`, `database/`, etc. quedan
  directamente en la raíz al descomprimir, sin carpeta contenedora doble):
  `deliverables/CiberAdventure-v1.0.0-source.zip`. Su SHA-256 se documenta
  en `deliverables/SHA256SUMS.txt` en lugar de en este archivo, porque este
  reporte vive **dentro** del propio ZIP: incluir aquí el hash del ZIP que
  lo contiene sería una referencia circular (el hash cambiaría cada vez que
  se actualizara este texto). `SHA256SUMS.txt` se genera como el último
  paso, después de cerrar el ZIP definitivo.

## Cómo obtener un resultado real

En cualquier máquina o CI con Android SDK, JDK 17 y acceso a red:

```bash
cd CiberAdventure
./gradlew clean testDebugUnitTest lintDebug assembleDebug
```

o simplemente hacer `git push` a un repositorio con el workflow incluido en
`.github/workflows/android-build.yml`, que ejecuta exactamente esos cuatro
comandos y publica el APK y los reportes como artefactos descargables.

## Limitaciones reales de esta entrega

1. **Compilación no verificada** (motivo principal de este reporte).
2. Es posible que existan errores menores de tipos, imports faltantes, o
   incompatibilidades de API de Compose/Room que solo un compilador real
   revelaría — se hizo una revisión manual cuidadosa, pero no reemplaza una
   compilación real.
3. El APK y su SHA-256 no se incluyen, por el motivo explicado arriba.
4. El ZIP de código fuente (`deliverables/CiberAdventure-v1.0.0-source.zip`)
   sí se genera y contiene todo el proyecto tal como está, para que pueda
   compilarse en un entorno real.

## Declaración de honestidad

Ninguna palabra de este reporte afirma "funciona", "compilado", "probado" ni
"APK generado" salvo para explicar explícitamente que **no** ocurrió. No se
simuló ningún resultado de compilación ni de pruebas.
