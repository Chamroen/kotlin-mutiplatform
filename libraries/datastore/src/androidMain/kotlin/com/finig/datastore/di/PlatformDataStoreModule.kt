package com.finig.datastore.di

import com.finig.datastore.AndroidDataStore
import org.koin.dsl.module

/**
 * Koin module to provide the DataStore implementation.
 */
internal actual val platformDataStoreModule = module {
    single { AndroidDataStore(context = get()).getDataStore() }
}
