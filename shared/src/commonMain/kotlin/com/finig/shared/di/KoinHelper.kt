package com.finig.shared.di

import com.finig.authentication.di.loginModules
import com.finig.data.di.dataModules
import com.finig.datastore.di.dataStoreModule
import com.finig.home.di.homeModules
import com.finig.network.module.networkKoinModule
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration

/**
 * Initializes the Koin modules.
 *
 * @param initKoin the app module to be included
 */
fun initKoin(
    additionalModules: List<Module> = emptyList(),
    appDeclaration: KoinAppDeclaration = {}
) = startKoin {
    appDeclaration()
    modules(appModules + additionalModules)
}

internal val appModules = listOf(
    dataModules,
    networkKoinModule,
    dataStoreModule,
    loginModules,
    homeModules
)