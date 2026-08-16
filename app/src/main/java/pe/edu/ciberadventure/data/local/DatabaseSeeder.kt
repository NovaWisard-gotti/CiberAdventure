package pe.edu.ciberadventure.data.local

import pe.edu.ciberadventure.data.local.entity.Lesson
import pe.edu.ciberadventure.data.local.seed.AcademySeed
import pe.edu.ciberadventure.data.local.seed.BadgeSeed
import pe.edu.ciberadventure.data.local.seed.CyberSeed
import pe.edu.ciberadventure.data.local.seed.MessageSeed
import pe.edu.ciberadventure.data.local.seed.MissionSeed
import pe.edu.ciberadventure.data.local.seed.NewsSeed
import pe.edu.ciberadventure.data.local.seed.PasswordSeed
import pe.edu.ciberadventure.data.local.seed.PermissionSeed
import pe.edu.ciberadventure.data.local.seed.PrivacySeed

/**
 * Puebla la base de datos con contenido inicial la primera vez que se abre
 * la app. Cada tabla de contenido se llena solo si está vacía, así que
 * ejecutar el seeder más de una vez es seguro (idempotente).
 */
class DatabaseSeeder(private val db: AppDatabase) {

    suspend fun seedIfNeeded() {
        seedAcademyAndLessons()
        seedPrivacy()
        seedPasswords()
        seedMessages()
        seedNews()
        seedPermissions()
        seedCyber()
        seedMission()
        seedBadges()
    }

    private suspend fun seedAcademyAndLessons() {
        val academyDao = db.academyDao()
        if (academyDao.countModules() == 0) {
            academyDao.insertModules(AcademySeed.modules())
        }
        // Las lecciones dependen del moduleId real generado por Room, así que
        // se resuelven después de insertar los módulos (lectura puntual, no Flow).
        val insertedModules = AcademySeed.modules().mapNotNull { academyDao.getModuleByKey(it.key) }
        for (module in insertedModules) {
            if (academyDao.countLessons(module.moduleId) == 0) {
                val lessons = AcademySeed.lessonsFor(module.key).map { (order, pair) ->
                    Lesson(moduleId = module.moduleId, orderIndex = order, title = pair.first, content = pair.second)
                }
                if (lessons.isNotEmpty()) {
                    academyDao.insertLessons(lessons)
                }
            }
        }
    }

    private suspend fun seedPrivacy() {
        val dao = db.privacyDao()
        if (dao.countScenarios() == 0) dao.insertScenarios(PrivacySeed.list())
    }

    private suspend fun seedPasswords() {
        val dao = db.passwordDao()
        if (dao.countChallenges() == 0) dao.insertChallenges(PasswordSeed.list())
    }

    private suspend fun seedMessages() {
        val dao = db.messageDao()
        if (dao.countMessages() == 0) dao.insertMessages(MessageSeed.list())
    }

    private suspend fun seedNews() {
        val dao = db.newsDao()
        if (dao.countNews() == 0) dao.insertNews(NewsSeed.list())
    }

    private suspend fun seedPermissions() {
        val dao = db.permissionDao()
        if (dao.countScenarios() == 0) dao.insertScenarios(PermissionSeed.list())
    }

    private suspend fun seedCyber() {
        val dao = db.cyberDao()
        if (dao.countScenarios() == 0) dao.insertScenarios(CyberSeed.list())
    }

    private suspend fun seedMission() {
        val dao = db.missionDao()
        if (dao.countQuestions() == 0) dao.insertQuestions(MissionSeed.list())
    }

    private suspend fun seedBadges() {
        val dao = db.badgeDao()
        if (dao.countBadges() == 0) dao.insertBadges(BadgeSeed.list())
    }
}
