package com.finig.datastore.di

import com.finig.datastore.IosDataStore
import org.koin.dsl.module

internal actual val platformDataStoreModule = module {
    single { IosDataStore().getDataStore() }
}
