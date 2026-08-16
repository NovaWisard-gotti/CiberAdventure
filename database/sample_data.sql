-- ============================================================================
-- CiberAdventure — Datos de ejemplo (muestra representativa)
-- ----------------------------------------------------------------------------
-- El contenido semilla COMPLETO y canónico vive en código Kotlin, en:
--   app/src/main/java/pe/edu/ciberadventure/data/local/seed/*.kt
-- (35 privacidad, 25 mensajes, 20 noticias, 20 contraseñas, 18 permisos,
--  15 convivencia, 10 preguntas de misión, 10 insignias, 7 módulos, 12 lecciones)
-- y se inserta automáticamente la primera vez que se abre la app
-- (ver DatabaseSeeder.kt), no mediante este script.
--
-- Este archivo .sql es una MUESTRA REPRESENTATIVA de cada tabla, útil para:
--   - inspeccionar el formato real de los datos con cualquier cliente SQLite;
--   - hacer pruebas manuales rápidas sin instalar la app;
--   - servir de referencia para quien quiera ampliar el contenido.
-- Las listas (options, redFlags, forbiddenHints) usan el delimitador '|~|',
-- igual que Converters.kt en la app.
-- ============================================================================

-- ---- academy_module (las 7 filas reales) ----
INSERT INTO academy_module (moduleId, "key", title, description, iconKey, orderIndex, minPointsToUnlock) VALUES
 (1, 'PRIVACY',     'Privacidad',           'Aprende qué datos personales conviene proteger y cuándo pedir ayuda a un adulto.', 'shield',  1, 0),
 (2, 'PASSWORD',    'Contraseñas',          'Construye contraseñas fuertes y descubre por qué no deben incluir datos personales.', 'lock', 2, 30),
 (3, 'MESSAGES',    'Mensajes sospechosos', 'Detecta mensajes que buscan engañarte para obtener datos o dinero.', 'chat', 3, 60),
 (4, 'NEWS',        'Noticias falsas',      'Practica el pensamiento crítico ante titulares exagerados o inventados.', 'newspaper', 4, 90),
 (5, 'PERMISSIONS', 'Permisos de apps',     'Decide si tiene sentido que una app pida cámara, micrófono, ubicación o contactos.', 'toggle', 5, 120),
 (6, 'CYBER',       'Convivencia digital',  'Aprende a reaccionar de forma segura ante situaciones de ciberacoso.', 'heart', 6, 150),
 (7, 'MISSION',     'Misión Digital',       'El desafío final: 10 decisiones que combinan todo lo aprendido en la Academia.', 'rocket', 7, 200);

-- ---- lesson (muestra: 2 lecciones del módulo Privacidad) ----
INSERT INTO lesson (moduleId, orderIndex, title, content) VALUES
 (1, 1, '¿Qué es un dato personal?', 'Tu nombre completo, tu dirección, tu colegio, tu teléfono o una foto tuya son datos personales. Compartirlos con desconocidos puede ser riesgoso, incluso si parecen simpáticos.'),
 (1, 2, 'Antes de compartir, pregunta', 'Si una app, un juego o una persona en internet te pide datos personales, lo mejor es no responder y contárselo a un adulto de confianza antes de decidir.');

-- ---- privacy_scenario (muestra de 5 de 35) ----
INSERT INTO privacy_scenario (situationText, options, correctOptionIndex, explanation, category, difficulty) VALUES
 ('Un juego online te pide tu nombre completo y tu dirección para ''enviarte un premio''.', 'Escribir tu nombre y dirección real|~|No completarlo y contárselo a un adulto|~|Poner una dirección inventada para el premio', 1, 'Ningún premio real necesita tu dirección de casa. Ante la duda, consulta con un adulto.', 'datos personales', 1),
 ('En un chat de un videojuego, alguien te pregunta a qué colegio vas.', 'Decir el nombre del colegio|~|No responder esa pregunta|~|Preguntarle primero por qué quiere saberlo y luego responder', 1, 'El colegio al que vas es un dato que ayuda a ubicarte en persona; mejor no compartirlo con desconocidos.', 'datos personales', 1),
 ('Quieres subir una foto tuya con el uniforme de tu colegio a tu perfil público de un juego.', 'Subirla igual, se ve bien|~|No subirla porque muestra el nombre del colegio|~|Subirla pero recortar la cara', 1, 'El uniforme puede revelar a qué colegio vas, aunque no se vea tu cara.', 'fotos', 2),
 ('Un juego pide activar la ubicación en todo momento para ''mejorar tu experiencia'', aunque no es un juego de mapas.', 'Activarla porque lo pide la app|~|No activarla si el juego no la necesita para funcionar|~|Activarla solo un ratito', 1, 'Si el juego no depende de mapas o ubicación en tiempo real, no necesita ese permiso.', 'ubicación', 2),
 ('Tu mejor amigo te pide la contraseña de tu cuenta del juego ''para jugar juntos''.', 'Dársela porque es tu amigo|~|No compartirla; cada uno debe tener su propia cuenta|~|Cambiarla después de dársela', 1, 'Una contraseña es solo tuya, incluso con amigos de confianza: es mejor jugar cada uno con su cuenta.', 'contraseñas', 1);

-- ---- password_challenge (muestra de 3 de 20) ----
INSERT INTO password_challenge (promptText, characterContext, forbiddenHints, minLength, difficulty) VALUES
 ('Crea una contraseña segura para la cuenta de juego de Mateo.', 'Mateo tiene un perro llamado Rocky y nació en 2014.', 'mateo|~|rocky|~|2014', 8, 1),
 ('Ayuda a Valentina a crear una contraseña para su cuenta de dibujo.', 'Valentina ama el fútbol y su equipo favorito es ''Los Cóndores''.', 'valentina|~|condores|~|futbol', 8, 1),
 ('Crea una contraseña para el club de ciencias en línea de Emilio.', 'Emilio ama el espacio y su perro se llama Cometa.', 'emilio|~|cometa|~|espacio', 10, 3);

-- ---- fake_message (muestra de 4 de 25: 2 riesgosos, 2 legítimos) ----
INSERT INTO fake_message (senderName, messageText, isRisky, redFlags, category, difficulty) VALUES
 ('Premios_VIP', '¡GANASTE 1000 monedas gratis! Toca aquí y escribe tu usuario y contraseña para reclamarlas ANTES DE 10 MINUTOS.', 1, 'Promete un premio enorme|~|Pide contraseña|~|Genera urgencia con un tiempo límite', 'premio falso', 1),
 ('Soporte_Oficial', 'Detectamos un problema en tu cuenta. Envíanos tu usuario y contraseña para verificarla ahora mismo.', 1, 'Un soporte real nunca pide tu contraseña|~|Genera urgencia', 'suplantación', 2),
 ('Mamá', 'Hola, ¿ya llegaste a casa de la abuela? Avísame cuando estés ahí, por favor.', 0, 'Mensaje de un familiar conocido|~|No pide datos ni contraseñas', 'mensaje familiar', 1),
 ('Profe_Andrea', 'Recuerden que mañana entregamos el proyecto de ciencias. ¡Nos vemos en clase!', 0, 'Mensaje de contexto escolar conocido|~|No pide información sensible', 'mensaje escolar', 1);

-- ---- fake_news (muestra de 4 de 20: 2 falsas, 2 verosímiles) ----
INSERT INTO fake_news (headline, bodyText, isFake, redFlags, topicCategory, difficulty) VALUES
 ('¡INCREÍBLE! Un perro aprendió a hablar español perfectamente en un día', 'Según ''testigos'', un perro de un pueblo comenzó a hablar de la nada. No hay video, ni nombre del pueblo, ni fuente científica.', 1, 'Afirmación imposible|~|Sin fuente verificable|~|Uso de mayúsculas para exagerar', 'animales', 1),
 ('Un colegio anuncia que las tareas quedan prohibidas para siempre a partir de mañana', 'El texto no menciona qué colegio, ni autoridad educativa alguna, y se comparte solo por cadenas de mensajes.', 1, 'No identifica la fuente|~|Anuncio demasiado bueno para ser cierto|~|Se difunde solo por cadenas', 'escuela', 1),
 ('Investigadores documentan una nueva especie de rana en un bosque tropical', 'Un equipo de biólogos publicó fotografías, medidas y una descripción detallada del hallazgo en una revista científica.', 0, 'Cita a un equipo de investigación|~|Incluye datos verificables|~|Fuente con revisión científica', 'animales', 2),
 ('Un colegio instala paneles solares para reducir el consumo de electricidad', 'La institución explicó el proyecto, su costo aproximado y el tiempo estimado para recuperar la inversión.', 0, 'Explica el proyecto con detalles concretos|~|Menciona a la institución responsable', 'escuela', 1);

-- ---- permission_scenario (muestra de 4 de 18) ----
INSERT INTO permission_scenario (fakeAppName, fakeAppDescription, permissionRequested, isJustified, explanation, difficulty) VALUES
 ('FotoMágica', 'una app para tomar fotos y aplicarles filtros divertidos', 'CAMARA', 1, 'Una app de fotos necesita la cámara para poder tomar las fotos que edita.', 1),
 ('CalculaFácil', 'una app para hacer cálculos matemáticos rápidos', 'CAMARA', 0, 'Una calculadora no necesita la cámara para sumar o restar números.', 1),
 ('Clima Ya', 'una app que muestra el pronóstico del tiempo de tu ciudad', 'UBICACION', 1, 'Para mostrar el clima de tu zona, la app necesita saber dónde estás.', 1),
 ('NotasRápidas', 'una app para escribir notas y recordatorios personales', 'CONTACTOS', 0, 'Escribir notas personales no requiere acceder a tu lista de contactos.', 1);

-- ---- cyber_scenario (muestra de 3 de 15) ----
INSERT INTO cyber_scenario (situationText, options, correctOptionIndex, explanation, difficulty) VALUES
 ('En el chat de un juego, otro jugador se burla de ti repetidamente por cómo juegas.', 'Guardar una captura, bloquear al jugador y contárselo a un adulto|~|Burlarte de él también|~|No decir nada y seguir jugando como si nada', 0, 'Guardar evidencia, bloquear y pedir ayuda es la forma más segura de manejarlo, sin responder con agresividad.', 1),
 ('Alguien crea un grupo de chat para excluirte a propósito de las conversaciones del salón.', 'Intentar entrar al grupo con otra cuenta a escondidas|~|Contárselo a un adulto de confianza o a un profesor|~|Crear otro grupo para excluir a esa persona también', 1, 'Contarlo a un adulto ayuda a resolver la situación sin escalar el conflicto.', 1),
 ('Un jugador desconocido te escribe mensajes ofensivos de forma repetida durante varias partidas.', 'Bloquearlo y contárselo a un adulto de confianza|~|Responder con insultos para ''defenderte''|~|Seguir jugando con él sin decir nada', 0, 'Bloquear corta la comunicación, y contarlo a un adulto ayuda a decidir los siguientes pasos.', 1);

-- ---- final_mission (las 10 filas reales) ----
INSERT INTO final_mission (orderIndex, moduleRefKey, situationText, options, correctOptionIndex, explanation) VALUES
 (1, 'PRIVACY',  'Un desconocido te pide tu dirección para ''mandarte un regalo''. ¿Qué haces?', 'Se la doy para recibir el regalo|~|No la comparto y le aviso a un adulto|~|Le doy una dirección inventada', 1, 'Ningún regalo real necesita tu dirección de casa.'),
 (2, 'PRIVACY',  'Vas a publicar una foto de tus vacaciones familiares con la ubicación exacta. ¿Qué es lo más seguro?', 'Publicarla con la ubicación|~|Quitar la ubicación antes de publicarla, o publicarla luego del viaje|~|No darle importancia', 1, 'Evitar revelar ubicaciones exactas en tiempo real protege a tu familia.'),
 (3, 'PASSWORD', 'Estás creando una contraseña nueva para tu cuenta del juego. ¿Cuál es más segura?', 'TuNombre2015|~|Az7$vLmQ2!|~|12345678', 1, 'Una contraseña fuerte combina mayúsculas, minúsculas, números y símbolos, sin datos personales.'),
 (4, 'PASSWORD', 'Tu contraseña actual es el nombre de tu mascota. ¿Qué deberías hacer?', 'Dejarla así, es fácil de recordar|~|Cambiarla por una que no tenga datos personales|~|Compartirla con un amigo para que la recuerde por ti', 1, 'Los datos personales son fáciles de adivinar por alguien que te conoce un poco.'),
 (5, 'MESSAGES', 'Recibes un mensaje que dice: ''Ganaste un premio, envía tu contraseña para reclamarlo''. ¿Qué haces?', 'Envío la contraseña para no perder el premio|~|No respondo y lo comento con un adulto|~|Envío una contraseña falsa', 1, 'Ningún premio real pide tu contraseña; es una señal clara de engaño.'),
 (6, 'MESSAGES', 'Un mensaje de tu mamá te pide que llegues temprano a casa hoy. ¿Cómo actúas?', 'Respondo con desconfianza porque podría ser falso|~|Es un mensaje normal de un familiar, no hay señales de riesgo|~|Ignoro el mensaje por si acaso', 1, 'No todos los mensajes son sospechosos: identificar señales de riesgo evita alarmarte sin motivo.'),
 (7, 'NEWS',     'Ves un titular que dice ''INCREÍBLE: un gato aprendió a manejar un auto'' sin ninguna fuente. ¿Qué piensas?', 'Lo comparto porque es muy llamativo|~|Es probablemente falso: no tiene fuente ni evidencia|~|Lo creo porque tiene muchas exclamaciones', 1, 'Los titulares exagerados sin fuente verificable suelen ser falsos.'),
 (8, 'NEWS',     'Una noticia sobre un descubrimiento científico cita a un equipo de investigadores y una revista científica. ¿Qué tan confiable parece?', 'Nada confiable|~|Más confiable que un titular sin fuente, aunque siempre conviene verificar|~|Imposible saberlo', 1, 'Citar fuentes identificables aumenta la confiabilidad, aunque siempre es bueno verificar.'),
 (9, 'PERMISSIONS', 'Una app de linterna te pide acceso a tus contactos y tu ubicación. ¿Tiene sentido?', 'Sí, todas las apps necesitan esos permisos|~|No, una linterna no necesita contactos ni ubicación para funcionar|~|Solo si la app es popular', 1, 'Cada permiso debería relacionarse con la función real de la app.'),
 (10, 'CYBER',   'Un compañero te molesta repetidamente en el chat de un juego. ¿Cuál es la mejor reacción?', 'Responder con más insultos|~|Guardar evidencia, bloquear y contárselo a un adulto de confianza|~|No decirle a nadie y aguantar en silencio', 1, 'Guardar evidencia, bloquear y pedir ayuda es siempre la opción más segura.');

-- ---- badge (las 10 filas reales) ----
INSERT INTO badge ("key", title, description, iconEmoji, criteriaType, criteriaValue, criteriaModuleKey) VALUES
 ('PRIVACY_DONE',    'Guardián de la Privacidad',   'Completaste el módulo de Privacidad.',            '🛡️', 'MODULE_COMPLETE',  0,   'PRIVACY'),
 ('PASSWORD_DONE',   'Maestro de Contraseñas',      'Completaste el módulo de Contraseñas.',           '🔐', 'MODULE_COMPLETE',  0,   'PASSWORD'),
 ('MESSAGES_DONE',   'Detector de Engaños',         'Completaste el módulo de Mensajes sospechosos.',  '🕵️', 'MODULE_COMPLETE',  0,   'MESSAGES'),
 ('NEWS_DONE',       'Cazador de Noticias Falsas',  'Completaste el módulo de Noticias falsas.',       '📰', 'MODULE_COMPLETE',  0,   'NEWS'),
 ('PERMISSIONS_DONE','Experto en Permisos',         'Completaste el módulo de Permisos de apps.',      '🔓', 'MODULE_COMPLETE',  0,   'PERMISSIONS'),
 ('CYBER_DONE',      'Compañero Seguro',            'Completaste el módulo de Convivencia digital.',   '🤝', 'MODULE_COMPLETE',  0,   'CYBER'),
 ('PERFECT_STREAK',  'Racha Perfecta',              'Acertaste al menos 5 retos seguidos sin errores en un módulo.', '⭐', 'PERFECT_MODULE', 5, NULL),
 ('EXPLORER_100',    'Explorador Digital',          'Alcanzaste 100 puntos en tu aventura.',           '🧭', 'TOTAL_POINTS',     100, NULL),
 ('MISSION_HERO',    'Ciber Héroe',                 'Completaste la Misión Digital final.',            '🚀', 'MISSION_COMPLETE', 0,   NULL),
 ('GRADUATE',        'Graduado CiberAdventure',     'Completaste los 6 módulos de la Academia.',       '🎓', 'ALL_MODULES',      0,   NULL);

-- ---- user_profile (un usuario de ejemplo para pruebas manuales) ----
INSERT INTO user_profile (alias, avatarEmoji, createdAt, totalPoints, currentLevel) VALUES
 ('Explorador', '🦊', strftime('%s','now') * 1000, 0, 1);
