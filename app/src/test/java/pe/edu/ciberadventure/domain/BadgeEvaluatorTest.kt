package pe.edu.ciberadventure.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import pe.edu.ciberadventure.data.local.entity.Badge
import pe.edu.ciberadventure.data.local.entity.BadgeCriteriaType
import pe.edu.ciberadventure.data.local.seed.ModuleKeys
import pe.edu.ciberadventure.domain.logic.BadgeEvaluator
import pe.edu.ciberadventure.domain.logic.ModuleCompletionStat

class BadgeEvaluatorTest {

    private fun badge(id: Long, type: BadgeCriteriaType, value: Int = 0, moduleKey: String? = null) = Badge(
        badgeId = id,
        key = "B$id",
        title = "Insignia $id",
        description = "desc",
        iconEmoji = "🏅",
        criteriaType = type,
        criteriaValue = value,
        criteriaModuleKey = moduleKey
    )

    @Test
    fun `otorga insignia de modulo completo cuando el modulo correspondiente esta completo`() {
        val badges = listOf(badge(1, BadgeCriteriaType.MODULE_COMPLETE, moduleKey = ModuleKeys.PRIVACY))
        val stats = listOf(ModuleCompletionStat(ModuleKeys.PRIVACY, isCompleted = true, itemsAttempted = 35, itemsCorrect = 20))

        val result = BadgeEvaluator.evaluateNewlyEarned(badges, emptySet(), totalPoints = 0, missionCompleted = false, moduleStats = stats)
        assertEquals(1, result.size)
        assertEquals(1L, result.first().badgeId)
    }

    @Test
    fun `no otorga insignia de modulo completo si el modulo no esta completo`() {
        val badges = listOf(badge(1, BadgeCriteriaType.MODULE_COMPLETE, moduleKey = ModuleKeys.PRIVACY))
        val stats = listOf(ModuleCompletionStat(ModuleKeys.PRIVACY, isCompleted = false, itemsAttempted = 10, itemsCorrect = 5))

        val result = BadgeEvaluator.evaluateNewlyEarned(badges, emptySet(), totalPoints = 0, missionCompleted = false, moduleStats = stats)
        assertTrue(result.isEmpty())
    }

    @Test
    fun `no vuelve a otorgar una insignia ya obtenida (premios unicos)`() {
        val badges = listOf(badge(1, BadgeCriteriaType.MODULE_COMPLETE, moduleKey = ModuleKeys.PRIVACY))
        val stats = listOf(ModuleCompletionStat(ModuleKeys.PRIVACY, isCompleted = true, itemsAttempted = 35, itemsCorrect = 35))

        val result = BadgeEvaluator.evaluateNewlyEarned(badges, alreadyEarnedBadgeIds = setOf(1L), totalPoints = 0, missionCompleted = false, moduleStats = stats)
        assertTrue(result.isEmpty())
    }

    @Test
    fun `otorga insignia de puntos totales al alcanzar el umbral`() {
        val badges = listOf(badge(2, BadgeCriteriaType.TOTAL_POINTS, value = 100))
        val result = BadgeEvaluator.evaluateNewlyEarned(badges, emptySet(), totalPoints = 100, missionCompleted = false, moduleStats = emptyList())
        assertEquals(1, result.size)
    }

    @Test
    fun `no otorga insignia de puntos totales si aun no se alcanza el umbral`() {
        val badges = listOf(badge(2, BadgeCriteriaType.TOTAL_POINTS, value = 100))
        val result = BadgeEvaluator.evaluateNewlyEarned(badges, emptySet(), totalPoints = 99, missionCompleted = false, moduleStats = emptyList())
        assertTrue(result.isEmpty())
    }

    @Test
    fun `otorga insignia de racha perfecta cuando hay suficientes aciertos consecutivos sin errores`() {
        val badges = listOf(badge(3, BadgeCriteriaType.PERFECT_MODULE, value = 5))
        val stats = listOf(ModuleCompletionStat(ModuleKeys.MESSAGES, isCompleted = false, itemsAttempted = 5, itemsCorrect = 5))
        val result = BadgeEvaluator.evaluateNewlyEarned(badges, emptySet(), totalPoints = 0, missionCompleted = false, moduleStats = stats)
        assertEquals(1, result.size)
    }

    @Test
    fun `no otorga racha perfecta si hubo algun error en los intentos`() {
        val badges = listOf(badge(3, BadgeCriteriaType.PERFECT_MODULE, value = 5))
        val stats = listOf(ModuleCompletionStat(ModuleKeys.MESSAGES, isCompleted = false, itemsAttempted = 5, itemsCorrect = 4))
        val result = BadgeEvaluator.evaluateNewlyEarned(badges, emptySet(), totalPoints = 0, missionCompleted = false, moduleStats = stats)
        assertTrue(result.isEmpty())
    }

    @Test
    fun `otorga insignia de mision completada solo cuando missionCompleted es verdadero`() {
        val badges = listOf(badge(4, BadgeCriteriaType.MISSION_COMPLETE))
        val resultFalse = BadgeEvaluator.evaluateNewlyEarned(badges, emptySet(), totalPoints = 0, missionCompleted = false, moduleStats = emptyList())
        val resultTrue = BadgeEvaluator.evaluateNewlyEarned(badges, emptySet(), totalPoints = 0, missionCompleted = true, moduleStats = emptyList())
        assertTrue(resultFalse.isEmpty())
        assertEquals(1, resultTrue.size)
    }

    @Test
    fun `otorga insignia de graduado solo cuando los 6 modulos estan completos`() {
        val badges = listOf(badge(5, BadgeCriteriaType.ALL_MODULES))
        val fiveCompleted = (1..5).map { ModuleCompletionStat("MOD$it", isCompleted = true, itemsAttempted = 1, itemsCorrect = 1) } +
            ModuleCompletionStat("MOD6", isCompleted = false, itemsAttempted = 0, itemsCorrect = 0)
        val sixCompleted = (1..6).map { ModuleCompletionStat("MOD$it", isCompleted = true, itemsAttempted = 1, itemsCorrect = 1) }

        val resultFive = BadgeEvaluator.evaluateNewlyEarned(badges, emptySet(), totalPoints = 0, missionCompleted = false, moduleStats = fiveCompleted)
        val resultSix = BadgeEvaluator.evaluateNewlyEarned(badges, emptySet(), totalPoints = 0, missionCompleted = false, moduleStats = sixCompleted)

        assertTrue(resultFive.isEmpty())
        assertEquals(1, resultSix.size)
    }
}
