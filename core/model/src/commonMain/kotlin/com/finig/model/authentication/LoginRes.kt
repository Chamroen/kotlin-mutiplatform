package com.finig.model.authentication

import kotlinx.serialization.Serializable

@Serializable
data class LoginRes(
    var response: Response? = null,
    var results: LoginDataRes? = null
)

@Serializable
data class LoginDataRes(
    val token: String? = null,
    val refreshToken: String? = null,
    val expireIn: Long? = null,
)