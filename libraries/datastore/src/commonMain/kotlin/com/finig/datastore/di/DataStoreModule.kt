package com.finig.datastore.di

import com.finig.datastore.datasource.PreferencesDataSourceImpl
import com.finig.datastore.repository.PreferencesDataSource
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

/**
 * DataStore dependency injection module.
 */
val dataStoreModule = module {
    singleOf(::PreferencesDataSourceImpl) bind PreferencesDataSource::class
    includes(platformDataStoreModule)
}

/**
 * Provides the platform-specific dependencies.
 */
internal expect val platformDataStoreModule: Module
