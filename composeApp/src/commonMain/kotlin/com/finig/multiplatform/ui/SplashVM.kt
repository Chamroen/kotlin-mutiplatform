package com.finig.multiplatform.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class SplashVM() : ViewModel() {
    private var _splashUiState = MutableStateFlow(SplashViewState())
    val splashUiState = _splashUiState.asStateFlow()
}
