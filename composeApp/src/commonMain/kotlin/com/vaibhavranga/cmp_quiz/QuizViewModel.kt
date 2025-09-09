package com.vaibhavranga.cmp_quiz

import androidx.lifecycle.ViewModel
import com.vaibhavranga.cmp_quiz.data.questionsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class QuizViewModel : ViewModel() {
    val questions = questionsRepository

    private val _currentQuestion = MutableStateFlow(questions.first().questionWithShuffledOptions())
    val currentQuestion = _currentQuestion.asStateFlow()

    private val selectedAnswers = mutableListOf<String>()

    var score = 0

    private val _displayResultScreen = MutableStateFlow(false)
    val displayResultScreen = _displayResultScreen.asStateFlow()

    val answersSummary = mutableListOf<Map<String, Any>>()

    fun saveAnswerAndDisplayNextQuestion(answer: String) {
        selectedAnswers.add(answer)
        if (selectedAnswers.size == questions.size) {
            evaluateAnswers()
            switchToResultScreen()
            return
        }
        _currentQuestion.value = questions[selectedAnswers.size].questionWithShuffledOptions()
    }

    fun evaluateAnswers() {
        for (index in questions.indices) {
            if (questions[index].options.first() == selectedAnswers[index]) {
                score++
            }
            answersSummary.add(
                mapOf(
                    "question_index" to index,
                    "question" to questions[index].question,
                    "correct_answer" to questions[index].options.first(),
                    "selected_answer" to selectedAnswers[index]
                )
            )
        }
    }

    fun switchToResultScreen() {
        _displayResultScreen.value = true
    }

    fun restartQuiz() {
        _currentQuestion.value = questions.first().questionWithShuffledOptions()
        selectedAnswers.clear()
        answersSummary.clear()
        _displayResultScreen.value = false
        score = 0
    }
}
