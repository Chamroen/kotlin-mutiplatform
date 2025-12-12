package com.finig.model.authentication

import kotlinx.serialization.Serializable

@Serializable
data class Response(
    var error: String? = null,
    var message: String? = null,
    var status: Int? = 0,
)