package com.vaibhavranga.cmp_quiz.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vaibhavranga.cmp_quiz.QuizViewModel
import com.vaibhavranga.cmp_quiz.screens.QuizScreen
import com.vaibhavranga.cmp_quiz.screens.ResultScreen
import com.vaibhavranga.cmp_quiz.screens.StartScreen
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.StartScreen
    ) {
        composable<Routes.StartScreen> {
            StartScreen(
                startQuiz = {
                    navController.navigate(Routes.QuizScreen)
                }
            )
        }
        composable<Routes.QuizScreen> {
            QuizScreen(
                showResultScreen = {
                    navController.navigate(Routes.ResultScreen) {
                        popUpTo(Routes.StartScreen)
                    }
                }
            )
        }
        composable<Routes.ResultScreen> {
            ResultScreen(
                navigateBackToStartScreen = {
                    navController.navigate(Routes.StartScreen) {
                        popUpTo(Routes.StartScreen)
                    }
                }
            )
        }
    }
}
