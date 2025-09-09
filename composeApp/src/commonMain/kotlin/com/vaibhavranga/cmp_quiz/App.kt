package com.vaibhavranga.cmp_quiz

import androidx.compose.runtime.Composable
import com.vaibhavranga.cmp_quiz.navigation.AppNavigation
import com.vaibhavranga.cmp_quiz.theme.QuizTheme

@Composable
fun App() {
    QuizTheme {
        AppNavigation()
    }
}