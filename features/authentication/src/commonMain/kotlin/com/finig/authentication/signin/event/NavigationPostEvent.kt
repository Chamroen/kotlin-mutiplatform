package com.finig.authentication.signin.event

sealed class NavigationPostEvent {
    object ClickLogin : NavigationPostEvent()
    object GoToHome : NavigationPostEvent()
    data class GoToDetail(val itemId: String) : NavigationPostEvent()
}