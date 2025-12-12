package com.finig.authentication.signin.event

sealed class NavigationReqEvent {
    data class ClickLogin(val username: String, val passcode: String) : NavigationReqEvent()
}