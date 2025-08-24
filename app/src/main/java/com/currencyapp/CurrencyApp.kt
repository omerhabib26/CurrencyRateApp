package com.currencyapp

import android.app.Application
import com.currencyapp.di.DependencyInjector

class CurrencyApp : Application() {

    lateinit var injector: DependencyInjector

    override fun onCreate() {
        super.onCreate()

        // Initialized all injections
        injector = DependencyInjector()
    }
}