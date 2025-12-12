package com.finig.multiplatform

import android.app.Application
import com.finig.multiplatform.di.viewModelModule
import com.finig.shared.di.initKoin
import org.koin.android.ext.koin.androidContext

class MainApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        setupKoin()
    }

    private fun setupKoin() {
        initKoin(additionalModules = listOf(viewModelModule())) {
            androidContext(applicationContext)
        }
    }
}