package com.finig.model.authentication.req

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(
    var username: String, var password: String, var uniqueDevice: String,
)