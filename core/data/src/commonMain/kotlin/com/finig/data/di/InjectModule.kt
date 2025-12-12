package com.finig.data.di

import com.finig.data.AuthenticationRepository
import com.finig.data.imp.AuthenticationRepositoryImp
import org.koin.dsl.module

val dataModules = module {
    single<AuthenticationRepository> { AuthenticationRepositoryImp(get()) }
}