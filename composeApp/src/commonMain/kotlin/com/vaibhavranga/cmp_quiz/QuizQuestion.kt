package com.vaibhavranga.cmp_quiz

data class QuizQuestion(
    val question: String,
    val options: List<String>
) {
    fun questionWithShuffledOptions() = QuizQuestion(question, options.shuffled())
}
