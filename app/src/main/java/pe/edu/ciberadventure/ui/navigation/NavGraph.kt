package pe.edu.ciberadventure.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import pe.edu.ciberadventure.data.local.seed.ModuleKeys
import pe.edu.ciberadventure.di.AppContainer
import pe.edu.ciberadventure.ui.screens.academy.ModuleHomeScreen
import pe.edu.ciberadventure.ui.screens.badges.BadgesScreen
import pe.edu.ciberadventure.ui.screens.certificate.CertificateScreen
import pe.edu.ciberadventure.ui.screens.cyber.CyberPlayScreen
import pe.edu.ciberadventure.ui.screens.home.HomeScreen
import pe.edu.ciberadventure.ui.screens.messages.MessagesPlayScreen
import pe.edu.ciberadventure.ui.screens.mission.MissionIntroScreen
import pe.edu.ciberadventure.ui.screens.mission.MissionPlayScreen
import pe.edu.ciberadventure.ui.screens.mission.MissionResultScreen
import pe.edu.ciberadventure.ui.screens.news.NewsPlayScreen
import pe.edu.ciberadventure.ui.screens.password.PasswordPlayScreen
import pe.edu.ciberadventure.ui.screens.permissions.PermissionsPlayScreen
import pe.edu.ciberadventure.ui.screens.privacy.PrivacyPlayScreen
import pe.edu.ciberadventure.ui.screens.profile.ProfileSelectScreen
import pe.edu.ciberadventure.ui.screens.profile.ProfileStatsScreen

@Composable
fun CiberAdventureNavGraph(container: AppContainer) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.PROFILE_SELECT) {

        composable(Routes.PROFILE_SELECT) {
            ProfileSelectScreen(container = container, onProfileReady = { userId ->
                navController.navigate(Routes.home(userId)) {
                    popUpTo(Routes.PROFILE_SELECT) { inclusive = true }
                }
            })
        }

        composable(
            route = Routes.HOME,
            arguments = listOf(navArgument("userId") { type = NavType.LongType })
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getLong("userId") ?: return@composable
            HomeScreen(
                userId = userId,
                container = container,
                onOpenModule = { moduleKey ->
                    if (moduleKey == ModuleKeys.MISSION) {
                        navController.navigate(Routes.missionIntro(userId))
                    } else {
                        navController.navigate(Routes.moduleHome(userId, moduleKey))
                    }
                },
                onOpenStats = { navController.navigate(Routes.profileStats(userId)) },
                onOpenBadges = { navController.navigate(Routes.badges(userId)) },
                onSwitchProfile = {
                    navController.navigate(Routes.PROFILE_SELECT) { popUpTo(0) }
                }
            )
        }

        composable(
            route = Routes.MODULE_HOME,
            arguments = listOf(
                navArgument("userId") { type = NavType.LongType },
                navArgument("moduleKey") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getLong("userId") ?: return@composable
            val moduleKey = backStackEntry.arguments?.getString("moduleKey") ?: return@composable
            ModuleHomeScreen(
                userId = userId,
                moduleKey = moduleKey,
                container = container,
                onBack = { navController.popBackStack() },
                onStartChallenges = {
                    val route = when (moduleKey) {
                        ModuleKeys.PRIVACY -> Routes.privacyPlay(userId)
                        ModuleKeys.PASSWORD -> Routes.passwordPlay(userId)
                        ModuleKeys.MESSAGES -> Routes.messagesPlay(userId)
                        ModuleKeys.NEWS -> Routes.newsPlay(userId)
                        ModuleKeys.PERMISSIONS -> Routes.permissionsPlay(userId)
                        ModuleKeys.CYBER -> Routes.cyberPlay(userId)
                        else -> null
                    }
                    if (route != null) navController.navigate(route)
                }
            )
        }

        composable(Routes.PRIVACY_PLAY, arguments = listOf(navArgument("userId") { type = NavType.LongType })) { entry ->
            val userId = entry.arguments?.getLong("userId") ?: return@composable
            PrivacyPlayScreen(userId, container) { navController.popBackStack() }
        }
        composable(Routes.PASSWORD_PLAY, arguments = listOf(navArgument("userId") { type = NavType.LongType })) { entry ->
            val userId = entry.arguments?.getLong("userId") ?: return@composable
            PasswordPlayScreen(userId, container) { navController.popBackStack() }
        }
        composable(Routes.MESSAGES_PLAY, arguments = listOf(navArgument("userId") { type = NavType.LongType })) { entry ->
            val userId = entry.arguments?.getLong("userId") ?: return@composable
            MessagesPlayScreen(userId, container) { navController.popBackStack() }
        }
        composable(Routes.NEWS_PLAY, arguments = listOf(navArgument("userId") { type = NavType.LongType })) { entry ->
            val userId = entry.arguments?.getLong("userId") ?: return@composable
            NewsPlayScreen(userId, container) { navController.popBackStack() }
        }
        composable(Routes.PERMISSIONS_PLAY, arguments = listOf(navArgument("userId") { type = NavType.LongType })) { entry ->
            val userId = entry.arguments?.getLong("userId") ?: return@composable
            PermissionsPlayScreen(userId, container) { navController.popBackStack() }
        }
        composable(Routes.CYBER_PLAY, arguments = listOf(navArgument("userId") { type = NavType.LongType })) { entry ->
            val userId = entry.arguments?.getLong("userId") ?: return@composable
            CyberPlayScreen(userId, container) { navController.popBackStack() }
        }

        composable(Routes.MISSION_INTRO, arguments = listOf(navArgument("userId") { type = NavType.LongType })) { entry ->
            val userId = entry.arguments?.getLong("userId") ?: return@composable
            MissionIntroScreen(
                userId = userId,
                container = container,
                onBack = { navController.popBackStack() },
                onStart = { sessionId -> navController.navigate(Routes.missionPlay(userId, sessionId)) }
            )
        }
        composable(
            route = Routes.MISSION_PLAY,
            arguments = listOf(
                navArgument("userId") { type = NavType.LongType },
                navArgument("sessionId") { type = NavType.LongType }
            )
        ) { entry ->
            val userId = entry.arguments?.getLong("userId") ?: return@composable
            val sessionId = entry.arguments?.getLong("sessionId") ?: return@composable
            MissionPlayScreen(userId, sessionId, container) { _, _ ->
                navController.navigate(Routes.missionResult(userId, sessionId)) {
                    popUpTo(Routes.missionIntro(userId)) { inclusive = true }
                }
            }
        }
        composable(
            route = Routes.MISSION_RESULT,
            arguments = listOf(
                navArgument("userId") { type = NavType.LongType },
                navArgument("sessionId") { type = NavType.LongType }
            )
        ) { entry ->
            val userId = entry.arguments?.getLong("userId") ?: return@composable
            val sessionId = entry.arguments?.getLong("sessionId") ?: return@composable
            MissionResultScreen(
                userId = userId,
                sessionId = sessionId,
                container = container,
                onGoHome = {
                    navController.navigate(Routes.home(userId)) { popUpTo(0) }
                },
                onOpenCertificate = { navController.navigate(Routes.certificate(userId)) }
            )
        }

        composable(Routes.PROFILE_STATS, arguments = listOf(navArgument("userId") { type = NavType.LongType })) { entry ->
            val userId = entry.arguments?.getLong("userId") ?: return@composable
            ProfileStatsScreen(userId, container) { navController.popBackStack() }
        }
        composable(Routes.BADGES, arguments = listOf(navArgument("userId") { type = NavType.LongType })) { entry ->
            val userId = entry.arguments?.getLong("userId") ?: return@composable
            BadgesScreen(userId, container) { navController.popBackStack() }
        }
        composable(Routes.CERTIFICATE, arguments = listOf(navArgument("userId") { type = NavType.LongType })) { entry ->
            val userId = entry.arguments?.getLong("userId") ?: return@composable
            CertificateScreen(userId, container) { navController.popBackStack() }
        }
    }
}
