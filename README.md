# 🛡️ CiberAdventure

Aplicación Android educativa **offline** que enseña a niñas y niños (aprox. 8–12 años)
a protegerse en internet: privacidad, contraseñas seguras, mensajes sospechosos,
noticias falsas, permisos de aplicaciones y convivencia digital — a través de
una Academia con 6 módulos, retos interactivos, progreso persistente, insignias,
una Misión Digital final y un certificado local.

> ⚠️ **Estado de compilación:** este proyecto fue generado en un entorno **sin
> acceso a red, sin Android SDK, sin Gradle y sin compilador de Kotlin
> instalados**. Todo el código fuente, las pruebas, los datos semilla y la
> documentación están completos y fueron revisados manualmente línea por
> línea, pero **no ha sido posible ejecutar `./gradlew` ni generar un APK
> verificado en este entorno**. Ver [`docs/BUILD_REPORT.md`](docs/BUILD_REPORT.md)
> para el detalle exacto de qué se intentó, qué falló y por qué, y las
> instrucciones para compilarlo en un entorno con Android SDK.

---

## Índice de la entrega

```
CiberAdventure/
├── app/                        Código fuente Android (Kotlin + Jetpack Compose)
├── database/
│   ├── schema.sql               DDL completo (20 tablas, índices, FKs)
│   └── sample_data.sql          Muestra representativa del contenido semilla
├── docs/
│   ├── MEMORIA_DESCRIPTIVA.md
│   ├── MANUAL_USUARIO.md
│   ├── MANUAL_TECNICO.md
│   ├── BASE_DE_DATOS.md
│   ├── BUILD_REPORT.md
│   └── pdf/                     Versión PDF de los tres documentos principales
├── deliverables/                APK (si compila), ZIP del código fuente, PDFs
├── tools/                       Script auxiliar de generación de PDF
├── .github/workflows/           GitHub Action para compilar al hacer push
├── gradlew / gradlew.bat        Wrapper de Gradle (ver nota sobre el .jar)
├── build.gradle.kts / settings.gradle.kts / gradle.properties
└── README.md                    Este archivo
```

## Qué es CiberAdventure

- **7 módulos de Academia**: Privacidad, Contraseñas, Mensajes sospechosos,
  Noticias falsas, Permisos de apps, Convivencia digital, y la **Misión
  Digital** final que combina los seis anteriores.
- **153 ítems de contenido semilla**: 35 escenarios de privacidad, 25
  mensajes, 20 noticias, 20 retos de contraseñas, 18 escenarios de permisos,
  15 situaciones de convivencia digital, 10 preguntas de misión final y 10
  insignias — todo verificado por pruebas automáticas de conteo.
- **Progreso real y persistente** con Room/SQLite: puntos, niveles,
  desbloqueo progresivo de módulos, historial de intentos, insignias únicas
  y un certificado local al completar la Academia.
- **100% offline**: sin `INTERNET` en el manifiesto, sin backend, sin
  cuentas, sin anuncios, sin analítica, sin compras.
- **Privacidad por diseño**: solo se pide un alias y un avatar (nunca nombre
  completo, dirección, teléfono ni email); las contraseñas que el jugador
  escribe en el "constructor de contraseñas" **no se guardan en texto plano**,
  solo sus métricas.
- **Permisos de apps simulados**: el módulo de Permisos muestra diálogos
  ficticios dentro de la propia UI; la app **nunca solicita permisos reales**
  de cámara, micrófono, ubicación o contactos.

## Stack técnico (versiones fijas, ver `docs/MANUAL_TECNICO.md`)

Kotlin 1.9.24 · Jetpack Compose (BOM 2024.06.00) · Material 3 · Navigation
Compose 2.7.7 · MVVM + Repository Pattern · Room 2.6.1 · Coroutines/Flow ·
AGP 8.5.2 · KSP 1.9.24-1.0.20 · JDK 17 · minSdk 24 · targetSdk 34.

## Cómo compilarlo (en un entorno con Android SDK)

```bash
git clone <tu-repositorio>
cd CiberAdventure
./gradlew clean testDebugUnitTest lintDebug assembleDebug
```

El APK de depuración queda en `app/build/outputs/apk/debug/app-debug.apk`.
Si tu máquina no tiene `gradle/wrapper/gradle-wrapper.jar` (este entorno no
pudo descargarlo por no tener red), genera el wrapper una vez con Gradle
instalado localmente:

```bash
gradle wrapper --gradle-version 8.7
```

o simplemente abre la carpeta en **Android Studio**, que descarga el wrapper
automáticamente al sincronizar el proyecto.

## Pruebas

70 pruebas unitarias JVM (JUnit4, algunas con Robolectric + Room en memoria)
en `app/src/test/`, cubriendo lógica de dominio (medidor de contraseñas,
puntaje, niveles, desbloqueo de módulos, insignias), integridad del contenido
semilla, y persistencia real de Room (transacciones, restricciones únicas,
progreso, casos límite). Ver `docs/BUILD_REPORT.md` para el detalle.

## Licencia y alcance

Proyecto educativo de alcance medio, sin fines comerciales. El certificado
que genera la app es un reconocimiento interno del juego, **no un título
oficial** (aclarado explícitamente en la propia pantalla).
