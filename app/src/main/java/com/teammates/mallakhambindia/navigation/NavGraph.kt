package com.teammates.mallakhambindia.navigation

import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.teammates.mallakhambindia.ui.components.AppDrawerContent
import com.teammates.mallakhambindia.ui.screens.homescreen.HomeScreen
import com.teammates.mallakhambindia.ui.screens.login.LoginScreen
import com.teammates.mallakhambindia.ui.screens.splashscreen.SplashScreen
import com.teammates.mallakhambindia.ui.screens.teams.TeamDetailsScreen
import com.teammates.mallakhambindia.ui.screens.teams.TeamListScreen
import kotlinx.coroutines.launch

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val isDrawerAllowed = currentRoute == Destinations.HomeScreen.route

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = isDrawerAllowed,
        drawerContent = {
            if (isDrawerAllowed) {
                AppDrawerContent(
                    navController = navController,
                    onCloseDrawer = { scope.launch { drawerState.close() } }
                )
            }
        }
    ) {
        NavHost(
            navController = navController,
            startDestination = Destinations.SplashScreen.route
        ) {
            composable(Destinations.SplashScreen.route) {
                SplashScreen(navController)
            }
            composable(Destinations.LoginScreen.route) {
                LoginScreen(navController)
            }
            composable(Destinations.HomeScreen.route) {
                HomeScreen(
                    navController = navController,
                    onOpenDrawer = { scope.launch { drawerState.open() } }
                )
            }
            composable(Destinations.TeamListScreen.route) {
                TeamListScreen(
                    onBack = { navController.popBackStack() },
                    onTeamSelected = { team ->
                        navController.navigate(
                            "teamdetails?teamId=${android.net.Uri.encode(team.id)}" +
                                "&teamName=${android.net.Uri.encode(team.teamName)}" +
                                "&gender=${android.net.Uri.encode(team.gender)}" +
                                "&ageGroup=${android.net.Uri.encode(team.ageGroup)}"
                        )
                    }
                )
            }
            composable(
                route = Destinations.TeamDetailsScreen.route,
                arguments = listOf(
                    navArgument("teamId") { type = NavType.StringType; defaultValue = "" },
                    navArgument("teamName") { type = NavType.StringType; defaultValue = "" },
                    navArgument("gender") { type = NavType.StringType; defaultValue = "" },
                    navArgument("ageGroup") { type = NavType.StringType; defaultValue = "" }
                )
            ) { entry ->
                TeamDetailsScreen(
                    teamId = entry.arguments?.getString("teamId").orEmpty(),
                    teamName = entry.arguments?.getString("teamName").orEmpty(),
                    gender = entry.arguments?.getString("gender").orEmpty(),
                    ageGroup = entry.arguments?.getString("ageGroup").orEmpty(),
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
