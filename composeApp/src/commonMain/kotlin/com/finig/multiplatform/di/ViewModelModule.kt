package com.finig.multiplatform.di

import com.finig.multiplatform.ui.SplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

fun viewModelModule()  = module {
    viewModel {
        SplashVM()
    }
}