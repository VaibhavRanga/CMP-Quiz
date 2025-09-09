package com.vaibhavranga.cmp_quiz.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vaibhavranga.cmp_quiz.QuizViewModel
import com.vaibhavranga.cmp_quiz.theme.QuizTheme
import com.vaibhavranga.cmp_quiz.theme.bgGradientColors
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ResultScreen(
    navigateBackToStartScreen: () -> Unit,
    viewModel: QuizViewModel = koinViewModel()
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
        ResultScreenUI(
            answersSummary = viewModel.answersSummary,
            score = viewModel.score,
            totalQuestions = viewModel.answersSummary.size,
            onRestartQuizClick = {
                viewModel.restartQuiz()
                navigateBackToStartScreen()
            }
        )
    }
}

@Composable
private fun ResultScreenUI(
    answersSummary: List<Map<String, Any>>,
    score: Int,
    totalQuestions: Int,
    onRestartQuizClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            space = 16.dp,
            alignment = Alignment.CenterVertically
        ),
        modifier = modifier
            .fillMaxSize()
    ) {
        Text(
            text = "You answered $score out of $totalQuestions questions correctly!",
            style = MaterialTheme.typography.bodyLarge.copy(color = Color.White, fontSize = 20.sp),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        Column(
            modifier = Modifier
                .height(400.dp)
                .fillMaxWidth()
                .verticalScroll(scrollState)
        ) {
            answersSummary.forEach { answerSummary ->
                AnswerSummaryItem(
                    answerSummary = answerSummary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                )
            }
        }
        TextButton(
            onClick = onRestartQuizClick
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Restart Quiz",
                    tint = Color.White
                )
                Text(
                    text = "Restart Quiz",
                    style = MaterialTheme.typography.bodyMedium.copy(color = Color.White)
                )
            }
        }
    }
}

@Composable
private fun AnswerSummaryItem(
    answerSummary: Map<String, Any>,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(space = 16.dp, alignment = Alignment.Start),
        verticalAlignment = Alignment.Top,
        modifier = modifier
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(25.dp)
                .border(width = 1.dp, color = Color.Black, shape = CircleShape)
                .clip(shape = CircleShape)
                .background(
                    color = if (answerSummary["correct_answer"] == answerSummary["selected_answer"])
                        Color.Green
                    else
                        Color.Red
                )
        ) {
            Text(
                text = "${answerSummary["question_index"] as Int + 1}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
        Column(
            verticalArrangement = Arrangement.spacedBy(space = 4.dp, alignment = Alignment.Top),
            horizontalAlignment = Alignment.Start,
            modifier = Modifier
                .weight(1f)
        ) {
            Text(
                text = "${answerSummary["question"]}",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold
                )
            )
            Text(
                text = "${answerSummary["correct_answer"]}",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = Color.Green,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
            )
            Text(
                text = "${answerSummary["selected_answer"]}",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = Color.Cyan,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
            )
        }
    }
}

@Preview
@Composable
private fun AnswerSummaryItemPreview() {
    val answerSummary = mapOf(
        "question_index" to 0,
        "question" to "What is the capital of France?",
        "correct_answer" to "Paris",
        "selected_answer" to "Paris"
    )
    QuizTheme {
        AnswerSummaryItem(
            answerSummary = answerSummary,
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.Gray)
                .padding(16.dp)
        )
    }
}