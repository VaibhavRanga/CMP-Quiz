package com.vaibhavranga.cmp_quiz.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowRightAlt
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import cmp_quiz.composeapp.generated.resources.Res
import cmp_quiz.composeapp.generated.resources.quiz_logo
import com.vaibhavranga.cmp_quiz.QuizViewModel
import com.vaibhavranga.cmp_quiz.theme.QuizTheme
import com.vaibhavranga.cmp_quiz.theme.bgGradientColors
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun StartScreen(
    viewModel: QuizViewModel = koinViewModel(),
    startQuiz: () -> Unit
) {
    val gradient = Brush.linearGradient(
        colors = bgGradientColors
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = gradient)
            .padding(16.dp)
    ) {
        StartScreenUI(
            onStartQuizClick = {
                viewModel.restartQuiz()
                startQuiz()
            }
        )
    }
}

@Composable
fun StartScreenUI(
    onStartQuizClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            space = 32.dp,
            alignment = Alignment.CenterVertically
        ),
        modifier = modifier
            .fillMaxSize()
    ) {
        Image(
            painter = painterResource(resource = Res.drawable.quiz_logo),
            contentDescription = null,
            modifier = Modifier
                .size(300.dp)
        )
        Text(
            text = "Test your Flutter knowledge!",
            style = MaterialTheme.typography.titleMedium.copy(color = Color.White)
        )
        OutlinedButton(
            onClick = onStartQuizClick,
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(
                    8.dp,
                    alignment = Alignment.CenterHorizontally
                )
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Default.ArrowRightAlt,
                    contentDescription = null,
                    tint = Color.White
                )
                Text(
                    text = "Start Quiz",
                    style = MaterialTheme.typography.titleSmall.copy(color = Color.White)
                )
            }
        }
    }
}

@Preview
@Composable
fun StartScreenPreview() {
    QuizTheme {
        StartScreenUI(onStartQuizClick = {})
    }
}