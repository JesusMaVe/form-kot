package com.example.form.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.form.data.model.Professor
import com.example.form.ui.list.ProfessorListScreen
import com.example.form.ui.profile.ProfessorProfileScreen
import com.example.form.ui.register.ProfessorRegisterScreen
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

object Routes {
    const val LIST = "list"
    const val REGISTER = "register"
    const val PROFILE = "profile/{professorId}"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LIST
    ) {
        composable(Routes.LIST) {
            ProfessorListScreen(
                onProfessorSelected = { professor ->
                    navController.navigate("profile/${professor.id}")
                },
                onAddProfessor = {
                    navController.navigate(Routes.REGISTER)
                }
            )
        }
        composable(
            route = Routes.PROFILE,
            arguments = listOf(navArgument("professorId") { type = NavType.StringType })
        ) { backStackEntry ->
            val professorId = backStackEntry.arguments?.getString("professorId")
            ProfessorProfileScreen(
                professorId = professorId,
                onEdit = { professor ->
                    val json = Json.encodeToString(professor)
                    navController.currentBackStackEntry?.savedStateHandle?.set("professor", json)
                    navController.navigate(Routes.REGISTER) {
                        popUpTo(Routes.LIST) { inclusive = false }
                    }
                },
                onBack = {
                    navController.navigateUp()
                }
            )
        }
        composable(Routes.REGISTER) { backStackEntry ->
            val professorJson = backStackEntry.savedStateHandle.get<String>("professor")
            val prefillProfessor = professorJson?.let {
                Json.decodeFromString<Professor>(it)
            }
            ProfessorRegisterScreen(
                prefillProfessor = prefillProfessor,
                onNavigateBack = {
                    navController.navigateUp()
                }
            )
        }
    }
}
