package com.finig.home.di

import com.finig.home.data.HomeRepositoryImpl
import com.finig.home.domain.HomeRepository
import com.finig.home.viewmodel.HomeVM
import org.koin.dsl.module

val homeModules = module {
    single<HomeRepository> { HomeRepositoryImpl() }
    factory { HomeVM(get()) }
}