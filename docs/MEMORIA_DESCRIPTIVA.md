# Memoria Descriptiva — CiberAdventure

**Versión:** 1.0.0
**Fecha:** Agosto de 2026
**Plataforma:** Android nativo (Kotlin + Jetpack Compose)

---

## 1. Identificación

| Campo | Detalle |
|---|---|
| Nombre del proyecto | CiberAdventure |
| Tipo | Aplicación educativa Android, offline, de complejidad media |
| Público objetivo | Niñas y niños de aproximadamente 8 a 12 años |
| Paquete de aplicación | `pe.edu.ciberadventure` |
| Versión | 1.0.0 (versionCode 1) |
| Licencia de uso | Educativo, sin fines comerciales |

## 2. Problema

Niñas y niños acceden cada vez más jóvenes a dispositivos, juegos en línea,
chats y redes sociales, sin haber recibido necesariamente una educación
explícita sobre privacidad digital, contraseñas seguras, reconocimiento de
engaños (phishing), verificación de información, sentido crítico ante
permisos de aplicaciones, o cómo reaccionar ante situaciones de ciberacoso.
La mayoría de los recursos educativos disponibles son estáticos (folletos,
charlas puntuales) y no ofrecen práctica repetida ni retroalimentación
inmediata.

## 3. Justificación

El aprendizaje por práctica repetida, con retroalimentación inmediata y
progreso visible, es más efectivo que la exposición pasiva a contenido
teórico. Una aplicación tipo "juego serio" (serious game) permite:

- practicar decisiones en escenarios simulados y de bajo riesgo real;
- recibir explicaciones inmediatas de por qué una decisión es más segura;
- avanzar a un ritmo propio, con contenido desbloqueado progresivamente;
- repasar en varias sesiones, reforzando la retención;
- hacerlo completamente offline y sin recolectar datos personales, algo
  especialmente relevante tratándose de un público infantil.

## 4. Objetivo general

Desarrollar una aplicación Android educativa, offline y con persistencia
real de datos, que enseñe a niñas y niños competencias básicas de seguridad
digital (privacidad, contraseñas, detección de engaños, pensamiento crítico
ante noticias, permisos de aplicaciones y convivencia digital) mediante
mecánicas de juego variadas, progreso persistente y retroalimentación
pedagógica inmediata.

## 5. Objetivos específicos

1. Implementar 6 módulos de contenido con al menos una mecánica de juego
   distinta de un simple cuestionario de opción múltiple en la mayoría de
   los casos (clasificación sí/no, constructor con medidor en vivo,
   simulación de diálogos de permisos).
2. Proveer 153 ítems de contenido semilla distribuidos según lo especificado
   (35/25/20/20/18/15/10/10), de forma que la app no se sienta vacía en el
   primer uso y ofrezca contenido para varias sesiones.
3. Implementar persistencia real con Room/SQLite: 20 entidades, progreso por
   módulo y por usuario, puntos, niveles, insignias únicas y estadísticas.
4. Implementar un sistema de desbloqueo progresivo de módulos basado en
   puntos, y un desafío final ("Misión Digital") que solo se desbloquea al
   completar los 6 módulos de contenido.
5. Generar un certificado local (no oficial) al completar toda la Academia.
6. No solicitar ningún dato personal identificable ni ningún permiso real
   de Android (cámara, micrófono, ubicación, contactos): los escenarios de
   permisos son completamente simulados dentro de la interfaz.
7. Cubrir la lógica de dominio y la persistencia con una batería amplia de
   pruebas automáticas (70 pruebas implementadas).

## 6. Público

Niñas y niños de 8 a 12 años, en un contexto familiar o escolar, usando un
teléfono o tablet Android propio o compartido. Se asume supervisión adulta
ocasional, pero la app está diseñada para poder explorarse de forma
autónoma y seguirse usando en varias sesiones sin perder el progreso.

## 7. Alcance

La aplicación implementada incluye:

- Selección/creación de perfil local (alias + avatar, sin datos reales).
- Panel principal ("Academia") con 7 módulos: 6 de contenido + Misión Digital.
- Lecciones breves por módulo (12 lecciones en total) antes de practicar.
- Seis mecánicas de juego: escenarios de opción múltiple (Privacidad,
  Convivencia digital), constructor de contraseñas con medidor de fortaleza
  en vivo, clasificación binaria (Mensajes: seguro/sospechoso; Noticias:
  real/falsa), y simulación de diálogos de permisos de apps ficticias.
- Sistema de puntos, niveles, progreso por módulo y desbloqueo progresivo.
- Sistema de insignias (10), otorgadas una sola vez por usuario, evaluadas
  automáticamente tras cada intento.
- Misión Digital final: 10 preguntas que combinan los 6 módulos.
- Pantalla de estadísticas con gráfico de precisión por módulo (Canvas).
- Certificado local, desbloqueado solo al completar los 6 módulos.
- Persistencia completa en SQLite local a través de Room; el progreso
  sobrevive al cierre de la aplicación.

## 8. Exclusiones

Explícitamente fuera de alcance, por diseño:

- Cualquier conexión a internet, backend, API REST o sincronización remota.
- Registro de cuentas, autenticación, login o recuperación de contraseña
  reales.
- Solicitud de permisos reales de Android (cámara, micrófono, ubicación,
  contactos): el módulo de Permisos es 100% simulado en la interfaz.
- Chat entre menores, mensajería en línea, perfiles públicos o cualquier
  forma de comunicación entre usuarios reales de la app.
- Publicidad, compras dentro de la app, analítica o rastreo de ningún tipo.
- Diagnósticos psicológicos o clínicos: el módulo de convivencia digital es
  educativo y orientado a hábitos seguros, no a evaluación clínica.
- Emisión de un título o certificación oficial: el certificado generado es
  un reconocimiento interno del juego, aclarado explícitamente en pantalla.

## 9. Requisitos funcionales

| # | Requisito |
|---|---|
| RF-01 | El sistema debe permitir crear uno o más perfiles locales identificados solo por alias y avatar. |
| RF-02 | El sistema debe presentar 6 módulos de contenido más un módulo de Misión Digital. |
| RF-03 | Cada módulo debe desbloquearse progresivamente según el puntaje total del usuario. |
| RF-04 | La Misión Digital solo debe desbloquearse si los 6 módulos de contenido están completos. |
| RF-05 | El sistema debe presentar lecciones breves antes de los retos de cada módulo. |
| RF-06 | El sistema debe registrar cada intento de reto (correcto o incorrecto) de forma persistente. |
| RF-07 | El sistema debe calcular puntos, nivel y precisión (%) a partir de los intentos registrados. |
| RF-08 | El sistema debe evaluar y otorgar insignias automáticamente, sin duplicados por usuario. |
| RF-09 | El constructor de contraseñas debe evaluar en vivo la fortaleza de lo escrito, sin guardar el texto de la contraseña. |
| RF-10 | El módulo de Permisos debe simular diálogos de apps ficticias sin invocar permisos reales de Android. |
| RF-11 | El sistema debe generar un certificado local al completar los 6 módulos, indicando que no es un título oficial. |
| RF-12 | El sistema debe mostrar estadísticas de precisión por módulo, incluyendo un gráfico simple. |
| RF-13 | El sistema debe funcionar completamente sin conexión a internet. |

## 10. Requisitos no funcionales

| # | Requisito |
|---|---|
| RNF-01 | La app no debe declarar el permiso `INTERNET` ni ningún permiso real de hardware. |
| RNF-02 | Los datos deben persistir localmente en SQLite (Room) y sobrevivir al cierre de la app. |
| RNF-03 | La interfaz debe usar tipografía y botones de tamaño accesible para público infantil (mín. 56dp de alto en botones principales). |
| RNF-04 | Todos los elementos interactivos deben tener `contentDescription` para lectores de pantalla (TalkBack). |
| RNF-05 | La arquitectura debe seguir MVVM + Repository Pattern, evitando lógica de negocio dentro de Composables. |
| RNF-06 | El código debe compilar con versiones fijas y mutuamente compatibles de Kotlin, KSP, Room, Compose y AGP. |
| RNF-07 | La cobertura de pruebas debe incluir tanto lógica de dominio pura como persistencia real de Room. |

## 11. Casos de uso principales

1. **Crear perfil y comenzar la Academia** — el usuario crea un alias/avatar
   y accede al panel principal con el primer módulo desbloqueado.
2. **Completar una lección y practicar un reto** — el usuario lee una
   lección, abre el módulo de retos, responde y recibe retroalimentación
   inmediata con explicación.
3. **Construir una contraseña segura** — el usuario escribe una contraseña
   para un personaje ficticio y ve en vivo el medidor de fortaleza y los
   criterios cumplidos/pendientes.
4. **Clasificar un mensaje o noticia** — el usuario decide si un mensaje es
   "sospechoso" o "seguro" (o una noticia "real" o "falsa") y recibe las
   señales de alerta correspondientes.
5. **Desbloquear e iniciar la Misión Digital** — tras completar los 6
   módulos y alcanzar el puntaje mínimo, el usuario juega las 10 preguntas
   finales combinadas.
6. **Obtener el certificado** — al completar la Academia, el usuario visita
   la pantalla de certificado y lo ve generado con su alias y la fecha.
7. **Revisar estadísticas e insignias** — el usuario consulta su progreso,
   precisión por módulo e insignias obtenidas en cualquier momento.

## 12. Pantallas

Selección/creación de perfil · Panel principal (Academia) · Detalle de
módulo (lecciones + acceso a retos) · Reto de Privacidad · Reto de
Contraseñas · Reto de Mensajes · Reto de Noticias · Reto de Permisos · Reto
de Convivencia digital · Introducción a la Misión Digital · Juego de la
Misión Digital · Resultado de la Misión · Estadísticas · Insignias ·
Certificado.

## 13. Flujo de navegación

```
Selección de perfil
   └─▶ Panel principal (Academia)
         ├─▶ Detalle de módulo (lecciones)
         │       └─▶ Retos del módulo ─▶ (repite hasta agotar contenido)
         ├─▶ Introducción Misión Digital (si desbloqueada)
         │       └─▶ Juego de la Misión (10 preguntas) ─▶ Resultado
         │               └─▶ Certificado (si los 6 módulos están completos)
         ├─▶ Estadísticas
         └─▶ Insignias
```

## 14. Arquitectura

MVVM + Repository Pattern, con inyección de dependencias manual
(`AppContainer`, sin Hilt). Ver detalle completo en `docs/MANUAL_TECNICO.md`.
Capas: `data` (Room: entidades, DAOs, base de datos, seeder, repositorios),
`domain` (lógica pura: evaluador de contraseñas, motor de puntaje, lógica de
desbloqueo, evaluador de insignias), `ui` (Composables + ViewModels por
pantalla, tema, componentes reutilizables, navegación).

## 15. Modelo de datos

20 entidades Room. Ver detalle completo en `docs/BASE_DE_DATOS.md` y
`database/schema.sql`.

## 16. Reglas de negocio

- Un módulo se considera completado cuando el usuario respondió todos los
  ítems de contenido de ese módulo **y** leyó todas sus lecciones.
- La Misión Digital solo se desbloquea con los 6 módulos de contenido
  completos, además del puntaje mínimo configurado.
- Una respuesta incorrecta nunca resta puntos; solo no otorga los puntos de
  acierto (sin mecánicas de castigo).
- Una contraseña que contenga alguno de los datos personales del personaje
  ficticio (nombre, mascota, fecha, etc.) nunca se considera aprobada,
  independientemente de su complejidad aparente.
- Una insignia solo puede otorgarse una vez por usuario (restricción única
  a nivel de base de datos, reforzada además en la lógica de dominio).
- El certificado solo puede emitirse si los 6 módulos de contenido están
  marcados como completos.

## 17. Diseño UX

Botones grandes (mínimo 56dp de alto), tarjetas con esquinas redondeadas,
iconos y emojis como refuerzo visual (nunca como único portador de
información), poco texto por pantalla, paleta de colores agradable con
suficiente contraste, estados vacíos y de carga implementados en todas las
pantallas con datos, confirmaciones antes de acciones irreversibles donde
corresponde, navegación hacia atrás consistente en toda la app.

## 18. Privacidad

Ver detalle completo en la sección de privacidad de `docs/MANUAL_TECNICO.md`.
En resumen: sin `INTERNET`, sin datos identificables solicitados, sin
permisos reales de hardware, contraseñas de práctica no almacenadas en texto
plano, y todos los datos permanecen en el almacenamiento privado del
dispositivo.

## 19. Pruebas

70 pruebas unitarias JVM en `app/src/test/`, distribuidas en 8 archivos:
lógica de dominio pura (evaluador de contraseñas, motor de puntaje, lógica
de desbloqueo, evaluador de insignias), integridad de contenido semilla
(conteos exactos, rangos válidos), y persistencia real con Room en memoria
vía Robolectric (seeder idempotente, coordinador transaccional de progreso
y puntos, restricciones únicas, casos límite). Ver `docs/BUILD_REPORT.md`
para el estado de ejecución real en este entorno.

## 20. Limitaciones

- El proyecto fue generado en un entorno sin Android SDK, Gradle ni acceso a
  red, por lo que la compilación y ejecución de las pruebas **no pudieron
  verificarse en este entorno** (ver `docs/BUILD_REPORT.md`). El código fue
  revisado manualmente pero no se garantiza una compilación sin ajustes
  menores en un entorno real.
- No hay sincronización entre dispositivos: el progreso vive únicamente en
  el dispositivo donde se instaló la app.
- El certificado es un archivo/pantalla local, no exportable a PDF desde la
  propia app en esta versión.
- El contenido semilla es fijo (no editable desde la interfaz); ampliarlo
  requiere modificar el código fuente.

## 21. Posibles mejoras futuras

- Exportar el certificado como imagen o PDF compartible.
- Añadir más idiomas (actualmente solo español).
- Añadir un modo "para docentes" con reportes agregados (sin day identificar
  a estudiantes individualmente más allá del alias local).
- Añadir sonidos y animaciones adicionales de retroalimentación.
- Permitir ampliar el contenido semilla mediante archivos JSON locales
  editables, sin recompilar la app.

## 22. Conclusiones

CiberAdventure cumple el objetivo de ofrecer una experiencia educativa de
complejidad media, jugable durante varias sesiones, con persistencia real,
progreso significativo y mecánicas variadas más allá del cuestionario de
opción múltiple tradicional. La arquitectura MVVM + Repository con Room
provee una base sólida y testeable; la ausencia de conexión a internet y de
recolección de datos personales la hace apropiada para el público infantil
al que está dirigida. La principal limitación de esta entrega es la
imposibilidad de verificar la compilación en el entorno de generación, quedando
pendiente esa verificación en un entorno con Android SDK real.
