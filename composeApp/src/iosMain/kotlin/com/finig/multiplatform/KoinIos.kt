package com.finig.multiplatform

import com.finig.multiplatform.di.viewModelModule
import com.finig.shared.di.initKoin

fun initKoinIOS() = initKoin(additionalModules = listOf(viewModelModule()))