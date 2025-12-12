package com.finig.authentication.di
import com.finig.authentication.signin.ui.SigInViewModel
import org.koin.dsl.module

val loginModules = module {
    factory { SigInViewModel(get()) }
}