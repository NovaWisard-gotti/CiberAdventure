# Base de Datos — CiberAdventure

## 1. Motor y versión

- **Motor**: SQLite embebido (el que trae Android), a través de **Room 2.6.1**.
- **Nombre del archivo**: `ciberadventure.db`, en almacenamiento privado de
  la app (no accesible a otras apps sin root).
- **Versión de esquema Room**: 1 (`exportSchema = true`).
- **Sin backend ni sincronización**: toda la base de datos es local.

## 2. Resumen de tablas (20)

| Tabla | Filas de contenido semilla | Descripción |
|---|---|---|
| `user_profile` | 0 (se crean en uso) | Perfiles locales (alias + avatar). |
| `academy_module` | 7 | Los 6 módulos de contenido + Misión Digital. |
| `lesson` | 12 | Lecciones breves, repartidas en los 6 módulos de contenido. |
| `module_progress` | 0 (se crea por usuario) | Progreso de un usuario en un módulo. |
| `privacy_scenario` | 35 | Escenarios de privacidad. |
| `privacy_attempt` | 0 | Intentos de un usuario sobre un escenario de privacidad. |
| `password_challenge` | 20 | Retos del constructor de contraseñas. |
| `password_attempt` | 0 | Intentos (sin texto de contraseña) de un reto. |
| `fake_message` | 25 | Mensajes ficticios (14 riesgosos, 11 legítimos). |
| `message_attempt` | 0 | Intentos de clasificación de un mensaje. |
| `fake_news` | 20 | Titulares ficticios (10 falsos, 10 verosímiles). |
| `news_attempt` | 0 | Intentos de clasificación de una noticia. |
| `permission_scenario` | 18 | Apps ficticias que piden un permiso simulado. |
| `permission_attempt` | 0 | Intentos de juicio sobre un permiso. |
| `cyber_scenario` | 15 | Situaciones de convivencia digital / ciberacoso. |
| `cyber_attempt` | 0 | Intentos de respuesta ante una situación. |
| `final_mission` | 10 | Preguntas de la Misión Digital final. |
| `final_mission_attempt` | 0 | Intentos, agrupados por `sessionId`. |
| `badge` | 10 | Catálogo de insignias. |
| `user_badge` | 0 | Insignias efectivamente otorgadas a cada usuario. |

## 3. Campos, tipos, PK y FK

Ver el detalle exacto (con tipos SQLite reales) en
[`../database/schema.sql`](../database/schema.sql). Resumen de claves:

- **PK** autoincremental (`INTEGER PRIMARY KEY AUTOINCREMENT`) en todas las
  tablas.
- **FK** con `ON DELETE CASCADE` en todas las tablas de progreso/intentos,
  apuntando a `user_profile(userId)` y a la tabla de contenido
  correspondiente — así, si un perfil se elimina, todo su historial se
  elimina en cascada automáticamente.
- **Índices únicos**:
  - `academy_module(key)`
  - `badge(key)`
  - `module_progress(userId, moduleId)`
  - `user_badge(userId, badgeId)` ← garantiza insignias únicas por usuario.
- **Índices simples** en todas las columnas `userId` / `*Id` de las tablas
  de intentos, para acelerar las consultas de estadísticas.

## 4. Relaciones (DER)

```mermaid
erDiagram
    USER_PROFILE ||--o{ MODULE_PROGRESS : tiene
    USER_PROFILE ||--o{ PRIVACY_ATTEMPT : responde
    USER_PROFILE ||--o{ PASSWORD_ATTEMPT : responde
    USER_PROFILE ||--o{ MESSAGE_ATTEMPT : responde
    USER_PROFILE ||--o{ NEWS_ATTEMPT : responde
    USER_PROFILE ||--o{ PERMISSION_ATTEMPT : responde
    USER_PROFILE ||--o{ CYBER_ATTEMPT : responde
    USER_PROFILE ||--o{ FINAL_MISSION_ATTEMPT : responde
    USER_PROFILE ||--o{ USER_BADGE : obtiene

    ACADEMY_MODULE ||--o{ LESSON : contiene
    ACADEMY_MODULE ||--o{ MODULE_PROGRESS : referencia

    PRIVACY_SCENARIO ||--o{ PRIVACY_ATTEMPT : referencia
    PASSWORD_CHALLENGE ||--o{ PASSWORD_ATTEMPT : referencia
    FAKE_MESSAGE ||--o{ MESSAGE_ATTEMPT : referencia
    FAKE_NEWS ||--o{ NEWS_ATTEMPT : referencia
    PERMISSION_SCENARIO ||--o{ PERMISSION_ATTEMPT : referencia
    CYBER_SCENARIO ||--o{ CYBER_ATTEMPT : referencia
    FINAL_MISSION ||--o{ FINAL_MISSION_ATTEMPT : referencia
    BADGE ||--o{ USER_BADGE : referencia

    USER_PROFILE {
        int userId PK
        string alias
        string avatarEmoji
        int totalPoints
        int currentLevel
        bool missionCompleted
        bool certificateIssued
    }
    ACADEMY_MODULE {
        int moduleId PK
        string key
        string title
        int minPointsToUnlock
    }
    LESSON {
        int lessonId PK
        int moduleId FK
        string title
        string content
    }
    MODULE_PROGRESS {
        int progressId PK
        int userId FK
        int moduleId FK
        int itemsAttempted
        int itemsCorrect
        bool isCompleted
    }
    PRIVACY_SCENARIO {
        int scenarioId PK
        string situationText
        string options
        int correctOptionIndex
    }
    PASSWORD_CHALLENGE {
        int challengeId PK
        string promptText
        string forbiddenHints
    }
    FAKE_MESSAGE {
        int messageId PK
        string messageText
        bool isRisky
    }
    FAKE_NEWS {
        int newsId PK
        string headline
        bool isFake
    }
    PERMISSION_SCENARIO {
        int scenarioId PK
        string fakeAppName
        string permissionRequested
        bool isJustified
    }
    CYBER_SCENARIO {
        int scenarioId PK
        string situationText
        int correctOptionIndex
    }
    FINAL_MISSION {
        int missionQuestionId PK
        int orderIndex
        string moduleRefKey
    }
    BADGE {
        int badgeId PK
        string key
        string criteriaType
    }
    USER_BADGE {
        int id PK
        int userId FK
        int badgeId FK
        int earnedAt
    }
```

## 5. Restricciones reforzadas

| Regla de negocio | Cómo se refuerza |
|---|---|
| Una insignia solo se otorga una vez por usuario | Índice único `(userId, badgeId)` + `OnConflictStrategy.IGNORE` en el DAO |
| Un progreso único por usuario y módulo | Índice único `(userId, moduleId)` + `OnConflictStrategy.IGNORE` |
| Claves de módulo/insignia sin duplicados | Índices únicos en `academy_module.key` y `badge.key` |
| Borrar un perfil borra todo su historial | `ON DELETE CASCADE` en todas las FK hacia `user_profile` |
| Actualizar puntos/progreso es atómico | `db.withTransaction { ... }` en `GameplayCoordinator`, evita estados a medias ante un doble toque rápido o cierre inesperado |

## 6. Datos semilla

Ver [`../database/sample_data.sql`](../database/sample_data.sql) para una
muestra representativa en SQL, y `app/src/main/java/pe/edu/ciberadventure/data/local/seed/`
para el contenido íntegro (fuente de verdad real, insertado por
`DatabaseSeeder` la primera vez que se abre la app).

## 7. Consultas importantes

```sql
-- Progreso general de un usuario en todos los módulos
SELECT am.title, mp.itemsAttempted, mp.totalItems, mp.isCompleted
FROM module_progress mp JOIN academy_module am ON am.moduleId = mp.moduleId
WHERE mp.userId = ?;

-- Porcentaje de acierto en Privacidad
SELECT
  COUNT(*) AS total,
  SUM(CASE WHEN isCorrect = 1 THEN 1 ELSE 0 END) AS correctos
FROM privacy_attempt WHERE userId = ?;

-- Insignias obtenidas por un usuario
SELECT b.title, b.description, ub.earnedAt
FROM user_badge ub JOIN badge b ON b.badgeId = ub.badgeId
WHERE ub.userId = ? ORDER BY ub.earnedAt DESC;

-- Resumen de una sesión de la Misión Digital
SELECT COUNT(*) AS total, SUM(CASE WHEN isCorrect = 1 THEN 1 ELSE 0 END) AS correctas
FROM final_mission_attempt WHERE userId = ? AND sessionId = ?;
```
