package com.vaibhavranga.cmp_quiz.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.vaibhavranga.cmp_quiz.QuizQuestion
import com.vaibhavranga.cmp_quiz.QuizViewModel
import com.vaibhavranga.cmp_quiz.navigation.Routes
import com.vaibhavranga.cmp_quiz.theme.QuizTheme
import com.vaibhavranga.cmp_quiz.theme.bgGradientColors
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun QuizScreen(
    viewModel: QuizViewModel = koinViewModel(),
    showResultScreen: () -> Unit
) {
    val currentQuestion by viewModel.currentQuestion.collectAsStateWithLifecycle()
    val displayResultScreen by viewModel.displayResultScreen.collectAsStateWithLifecycle()
    val gradient = Brush.linearGradient(
        colors = bgGradientColors
    )

    LaunchedEffect(displayResultScreen) {
        if (displayResultScreen) {
            showResultScreen()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = gradient)
            .padding(16.dp)
    ) {
        QuizScreenUI(
            quizQuestion = currentQuestion,
            saveAnswerAndDisplayNextQuestion = { answer ->
                viewModel.saveAnswerAndDisplayNextQuestion(answer = answer)
            }
        )
    }
}

@Composable
private fun QuizScreenUI(
    quizQuestion: QuizQuestion,
    saveAnswerAndDisplayNextQuestion: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            space = 8.dp,
            alignment = Alignment.CenterVertically
        ),
        modifier = modifier
            .fillMaxSize()
    ) {
        Text(
            text = quizQuestion.question,
            style = MaterialTheme.typography.titleMedium.copy(color = Color.White),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        quizQuestion.options.forEach { option ->
            Button(
                onClick = {
                    saveAnswerAndDisplayNextQuestion(option)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(33, 1, 95, 255)
                ),
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(
                    text = option,
                    style = MaterialTheme.typography.bodyMedium.copy(color = Color.White),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Preview
@Composable
private fun QuizScreenUIPreview() {
    val quizQuestion = QuizQuestion(
        question = "What is the capital of France?",
        options = listOf("Paris", "London", "Berlin", "Madrid")
    )
    QuizTheme {
        QuizScreenUI(
            quizQuestion,
            saveAnswerAndDisplayNextQuestion = {}
        )
    }
}
