package com.vaibhavranga.cmp_quiz

import android.app.Application
import com.vaibhavranga.cmp_quiz.di.initKoin

class KoinApplication : Application() {
    override fun onCreate() {
        initKoin()
        super.onCreate()
    }
}