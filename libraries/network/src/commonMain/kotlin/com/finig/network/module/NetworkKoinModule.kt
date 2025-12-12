package com.finig.network.module

import org.koin.dsl.module

val networkKoinModule = module {
    single { NetworkModule(baseUrl = "http://api-plb.finig.asia/v1/api/") }
    single { get<NetworkModule>().httpClient }
}