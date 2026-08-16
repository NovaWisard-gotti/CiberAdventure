-- ============================================================================
-- CiberAdventure — Esquema de base de datos (SQLite / Room, versión 1)
-- Generado a partir de las entidades reales de Room en:
--   app/src/main/java/pe/edu/ciberadventure/data/local/entity/
-- Motor: SQLite embebido (a través de Room 2.6.1). Base de datos LOCAL,
-- sin sincronización remota ni backend.
-- ============================================================================

PRAGMA foreign_keys = ON;

-- ---------------------------------------------------------------------------
-- user_profile: perfiles locales del dispositivo (sin datos identificables)
-- ---------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS user_profile (
    userId              INTEGER PRIMARY KEY AUTOINCREMENT,
    alias               TEXT    NOT NULL,
    avatarEmoji         TEXT    NOT NULL DEFAULT '🦊',
    createdAt           INTEGER NOT NULL,
    totalPoints         INTEGER NOT NULL DEFAULT 0,
    currentLevel        INTEGER NOT NULL DEFAULT 1,
    missionCompleted    INTEGER NOT NULL DEFAULT 0,     -- boolean (0/1)
    missionScore        INTEGER NOT NULL DEFAULT 0,
    missionCompletedAt  INTEGER,
    certificateIssued   INTEGER NOT NULL DEFAULT 0,     -- boolean (0/1)
    certificateIssuedAt INTEGER
);

-- ---------------------------------------------------------------------------
-- academy_module: los 7 módulos de la Academia (6 de contenido + Misión)
-- ---------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS academy_module (
    moduleId            INTEGER PRIMARY KEY AUTOINCREMENT,
    "key"               TEXT    NOT NULL,
    title               TEXT    NOT NULL,
    description         TEXT    NOT NULL,
    iconKey             TEXT    NOT NULL,
    orderIndex          INTEGER NOT NULL,
    minPointsToUnlock   INTEGER NOT NULL
);
CREATE UNIQUE INDEX IF NOT EXISTS index_academy_module_key ON academy_module("key");

-- ---------------------------------------------------------------------------
-- lesson: lecciones breves dentro de cada módulo
-- ---------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS lesson (
    lessonId    INTEGER PRIMARY KEY AUTOINCREMENT,
    moduleId    INTEGER NOT NULL,
    orderIndex  INTEGER NOT NULL,
    title       TEXT    NOT NULL,
    content     TEXT    NOT NULL,
    FOREIGN KEY (moduleId) REFERENCES academy_module(moduleId) ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS index_lesson_moduleId ON lesson(moduleId);

-- ---------------------------------------------------------------------------
-- module_progress: progreso de cada usuario en cada módulo
-- ---------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS module_progress (
    progressId       INTEGER PRIMARY KEY AUTOINCREMENT,
    userId           INTEGER NOT NULL,
    moduleId         INTEGER NOT NULL,
    lessonsCompleted INTEGER NOT NULL DEFAULT 0,
    totalLessons     INTEGER NOT NULL DEFAULT 0,
    itemsAttempted   INTEGER NOT NULL DEFAULT 0,
    itemsCorrect     INTEGER NOT NULL DEFAULT 0,
    totalItems       INTEGER NOT NULL DEFAULT 0,
    isCompleted      INTEGER NOT NULL DEFAULT 0,
    lastAccessed     INTEGER NOT NULL,
    FOREIGN KEY (userId)   REFERENCES user_profile(userId)     ON DELETE CASCADE,
    FOREIGN KEY (moduleId) REFERENCES academy_module(moduleId) ON DELETE CASCADE
);
CREATE UNIQUE INDEX IF NOT EXISTS index_module_progress_userId_moduleId ON module_progress(userId, moduleId);

-- ---------------------------------------------------------------------------
-- privacy_scenario / privacy_attempt
-- ---------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS privacy_scenario (
    scenarioId         INTEGER PRIMARY KEY AUTOINCREMENT,
    situationText      TEXT    NOT NULL,
    options            TEXT    NOT NULL,   -- lista serializada, delimitador '|~|'
    correctOptionIndex INTEGER NOT NULL,
    explanation        TEXT    NOT NULL,
    category           TEXT    NOT NULL,
    difficulty         INTEGER NOT NULL DEFAULT 1
);

CREATE TABLE IF NOT EXISTS privacy_attempt (
    attemptId           INTEGER PRIMARY KEY AUTOINCREMENT,
    userId               INTEGER NOT NULL,
    scenarioId           INTEGER NOT NULL,
    selectedOptionIndex  INTEGER NOT NULL,
    isCorrect            INTEGER NOT NULL,
    timestamp            INTEGER NOT NULL,
    FOREIGN KEY (userId)     REFERENCES user_profile(userId)         ON DELETE CASCADE,
    FOREIGN KEY (scenarioId) REFERENCES privacy_scenario(scenarioId) ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS index_privacy_attempt_userId     ON privacy_attempt(userId);
CREATE INDEX IF NOT EXISTS index_privacy_attempt_scenarioId ON privacy_attempt(scenarioId);

-- ---------------------------------------------------------------------------
-- password_challenge / password_attempt (NO se guarda la contraseña en texto)
-- ---------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS password_challenge (
    challengeId       INTEGER PRIMARY KEY AUTOINCREMENT,
    promptText        TEXT    NOT NULL,
    characterContext  TEXT    NOT NULL,
    forbiddenHints    TEXT    NOT NULL,   -- lista serializada, delimitador '|~|'
    minLength         INTEGER NOT NULL DEFAULT 8,
    difficulty        INTEGER NOT NULL DEFAULT 1
);

CREATE TABLE IF NOT EXISTS password_attempt (
    attemptId              INTEGER PRIMARY KEY AUTOINCREMENT,
    userId                 INTEGER NOT NULL,
    challengeId            INTEGER NOT NULL,
    passwordLength         INTEGER NOT NULL,
    strengthScore          INTEGER NOT NULL,
    containedForbiddenData INTEGER NOT NULL,
    passed                 INTEGER NOT NULL,
    timestamp              INTEGER NOT NULL,
    FOREIGN KEY (userId)      REFERENCES user_profile(userId)          ON DELETE CASCADE,
    FOREIGN KEY (challengeId) REFERENCES password_challenge(challengeId) ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS index_password_attempt_userId      ON password_attempt(userId);
CREATE INDEX IF NOT EXISTS index_password_attempt_challengeId ON password_attempt(challengeId);

-- ---------------------------------------------------------------------------
-- fake_message / message_attempt
-- ---------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS fake_message (
    messageId    INTEGER PRIMARY KEY AUTOINCREMENT,
    senderName   TEXT    NOT NULL,
    messageText  TEXT    NOT NULL,
    isRisky      INTEGER NOT NULL,
    redFlags     TEXT    NOT NULL,
    category     TEXT    NOT NULL,
    difficulty   INTEGER NOT NULL DEFAULT 1
);

CREATE TABLE IF NOT EXISTS message_attempt (
    attemptId       INTEGER PRIMARY KEY AUTOINCREMENT,
    userId          INTEGER NOT NULL,
    messageId       INTEGER NOT NULL,
    userJudgedRisky INTEGER NOT NULL,
    isCorrect       INTEGER NOT NULL,
    timestamp       INTEGER NOT NULL,
    FOREIGN KEY (userId)    REFERENCES user_profile(userId)   ON DELETE CASCADE,
    FOREIGN KEY (messageId) REFERENCES fake_message(messageId) ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS index_message_attempt_userId    ON message_attempt(userId);
CREATE INDEX IF NOT EXISTS index_message_attempt_messageId ON message_attempt(messageId);

-- ---------------------------------------------------------------------------
-- fake_news / news_attempt
-- ---------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS fake_news (
    newsId        INTEGER PRIMARY KEY AUTOINCREMENT,
    headline      TEXT    NOT NULL,
    bodyText      TEXT    NOT NULL,
    isFake        INTEGER NOT NULL,
    redFlags      TEXT    NOT NULL,
    topicCategory TEXT    NOT NULL,
    difficulty    INTEGER NOT NULL DEFAULT 1
);

CREATE TABLE IF NOT EXISTS news_attempt (
    attemptId      INTEGER PRIMARY KEY AUTOINCREMENT,
    userId         INTEGER NOT NULL,
    newsId         INTEGER NOT NULL,
    userJudgedFake INTEGER NOT NULL,
    isCorrect      INTEGER NOT NULL,
    timestamp      INTEGER NOT NULL,
    FOREIGN KEY (userId) REFERENCES user_profile(userId) ON DELETE CASCADE,
    FOREIGN KEY (newsId) REFERENCES fake_news(newsId)     ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS index_news_attempt_userId ON news_attempt(userId);
CREATE INDEX IF NOT EXISTS index_news_attempt_newsId  ON news_attempt(newsId);

-- ---------------------------------------------------------------------------
-- permission_scenario / permission_attempt (permisos SIMULADOS, no reales)
-- ---------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS permission_scenario (
    scenarioId          INTEGER PRIMARY KEY AUTOINCREMENT,
    fakeAppName         TEXT    NOT NULL,
    fakeAppDescription  TEXT    NOT NULL,
    permissionRequested TEXT    NOT NULL,  -- CAMARA | MICROFONO | UBICACION | CONTACTOS
    isJustified         INTEGER NOT NULL,
    explanation         TEXT    NOT NULL,
    difficulty          INTEGER NOT NULL DEFAULT 1
);

CREATE TABLE IF NOT EXISTS permission_attempt (
    attemptId           INTEGER PRIMARY KEY AUTOINCREMENT,
    userId              INTEGER NOT NULL,
    scenarioId          INTEGER NOT NULL,
    userJudgedJustified INTEGER NOT NULL,
    isCorrect           INTEGER NOT NULL,
    timestamp           INTEGER NOT NULL,
    FOREIGN KEY (userId)     REFERENCES user_profile(userId)           ON DELETE CASCADE,
    FOREIGN KEY (scenarioId) REFERENCES permission_scenario(scenarioId) ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS index_permission_attempt_userId     ON permission_attempt(userId);
CREATE INDEX IF NOT EXISTS index_permission_attempt_scenarioId ON permission_attempt(scenarioId);

-- ---------------------------------------------------------------------------
-- cyber_scenario / cyber_attempt (convivencia digital / ciberacoso)
-- ---------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS cyber_scenario (
    scenarioId         INTEGER PRIMARY KEY AUTOINCREMENT,
    situationText      TEXT    NOT NULL,
    options            TEXT    NOT NULL,
    correctOptionIndex INTEGER NOT NULL,
    explanation        TEXT    NOT NULL,
    difficulty         INTEGER NOT NULL DEFAULT 1
);

CREATE TABLE IF NOT EXISTS cyber_attempt (
    attemptId           INTEGER PRIMARY KEY AUTOINCREMENT,
    userId              INTEGER NOT NULL,
    scenarioId          INTEGER NOT NULL,
    selectedOptionIndex INTEGER NOT NULL,
    isCorrect           INTEGER NOT NULL,
    timestamp           INTEGER NOT NULL,
    FOREIGN KEY (userId)     REFERENCES user_profile(userId)     ON DELETE CASCADE,
    FOREIGN KEY (scenarioId) REFERENCES cyber_scenario(scenarioId) ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS index_cyber_attempt_userId     ON cyber_attempt(userId);
CREATE INDEX IF NOT EXISTS index_cyber_attempt_scenarioId ON cyber_attempt(scenarioId);

-- ---------------------------------------------------------------------------
-- final_mission / final_mission_attempt (Misión Digital final)
-- ---------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS final_mission (
    missionQuestionId  INTEGER PRIMARY KEY AUTOINCREMENT,
    orderIndex         INTEGER NOT NULL,
    moduleRefKey       TEXT    NOT NULL,
    situationText      TEXT    NOT NULL,
    options            TEXT    NOT NULL,
    correctOptionIndex INTEGER NOT NULL,
    explanation        TEXT    NOT NULL
);

CREATE TABLE IF NOT EXISTS final_mission_attempt (
    attemptId           INTEGER PRIMARY KEY AUTOINCREMENT,
    userId               INTEGER NOT NULL,
    missionQuestionId    INTEGER NOT NULL,
    sessionId            INTEGER NOT NULL,
    selectedOptionIndex  INTEGER NOT NULL,
    isCorrect            INTEGER NOT NULL,
    timestamp            INTEGER NOT NULL,
    FOREIGN KEY (userId)            REFERENCES user_profile(userId)             ON DELETE CASCADE,
    FOREIGN KEY (missionQuestionId) REFERENCES final_mission(missionQuestionId) ON DELETE CASCADE
);
CREATE INDEX IF NOT EXISTS index_final_mission_attempt_userId            ON final_mission_attempt(userId);
CREATE INDEX IF NOT EXISTS index_final_mission_attempt_missionQuestionId ON final_mission_attempt(missionQuestionId);
CREATE INDEX IF NOT EXISTS index_final_mission_attempt_sessionId         ON final_mission_attempt(sessionId);

-- ---------------------------------------------------------------------------
-- badge / user_badge (premios únicos por usuario)
-- ---------------------------------------------------------------------------
CREATE TABLE IF NOT EXISTS badge (
    badgeId           INTEGER PRIMARY KEY AUTOINCREMENT,
    "key"             TEXT    NOT NULL,
    title             TEXT    NOT NULL,
    description       TEXT    NOT NULL,
    iconEmoji         TEXT    NOT NULL,
    criteriaType      TEXT    NOT NULL,  -- MODULE_COMPLETE | PERFECT_MODULE | TOTAL_POINTS | MISSION_COMPLETE | ALL_MODULES
    criteriaValue     INTEGER NOT NULL DEFAULT 0,
    criteriaModuleKey TEXT
);
CREATE UNIQUE INDEX IF NOT EXISTS index_badge_key ON badge("key");

CREATE TABLE IF NOT EXISTS user_badge (
    id       INTEGER PRIMARY KEY AUTOINCREMENT,
    userId   INTEGER NOT NULL,
    badgeId  INTEGER NOT NULL,
    earnedAt INTEGER NOT NULL,
    FOREIGN KEY (userId)  REFERENCES user_profile(userId) ON DELETE CASCADE,
    FOREIGN KEY (badgeId) REFERENCES badge(badgeId)       ON DELETE CASCADE
);
CREATE UNIQUE INDEX IF NOT EXISTS index_user_badge_userId_badgeId ON user_badge(userId, badgeId);

-- ============================================================================
-- Consultas de ejemplo importantes
-- ============================================================================

-- 1) Progreso general de un usuario en todos los módulos
-- SELECT am.title, mp.itemsAttempted, mp.totalItems, mp.isCompleted
-- FROM module_progress mp JOIN academy_module am ON am.moduleId = mp.moduleId
-- WHERE mp.userId = ?;

-- 2) Porcentaje de acierto por módulo (privacidad, como ejemplo)
-- SELECT
--   COUNT(*) AS total,
--   SUM(CASE WHEN isCorrect = 1 THEN 1 ELSE 0 END) AS correctos
-- FROM privacy_attempt WHERE userId = ?;

-- 3) Insignias obtenidas por un usuario, con su detalle
-- SELECT b.title, b.description, ub.earnedAt
-- FROM user_badge ub JOIN badge b ON b.badgeId = ub.badgeId
-- WHERE ub.userId = ? ORDER BY ub.earnedAt DESC;

-- 4) Resumen de una sesión de la Misión Digital
-- SELECT COUNT(*) AS total, SUM(CASE WHEN isCorrect = 1 THEN 1 ELSE 0 END) AS correctas
-- FROM final_mission_attempt WHERE userId = ? AND sessionId = ?;
