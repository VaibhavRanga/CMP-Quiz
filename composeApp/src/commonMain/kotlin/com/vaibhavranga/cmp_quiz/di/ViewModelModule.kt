package com.vaibhavranga.cmp_quiz.di

import com.vaibhavranga.cmp_quiz.QuizViewModel
import org.koin.dsl.module

val viewModelModule = module {
    single {
        QuizViewModel()
    }
}