package com.vaibhavranga.cmp_quiz.navigation

import kotlinx.serialization.Serializable

sealed class Routes {
    @Serializable
    data object StartScreen : Routes()

    @Serializable
    data object QuizScreen : Routes()

    @Serializable
    data object ResultScreen : Routes()
}