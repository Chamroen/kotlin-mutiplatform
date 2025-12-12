package com.finig.authentication.signin.ui
data class SignInUiState(
    val isLoading: Boolean = false,
    val token: String? = null,
    val error: String? = null,
)