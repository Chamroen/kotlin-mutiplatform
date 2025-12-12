package com.finig.home.state

data class HomeUiState(
    val isLoading: Boolean = false,
    val token: String? = null,
    val error: String? = null,
)