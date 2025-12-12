package com.finig.data

import com.finig.model.authentication.LoginRes

interface AuthenticationRepository {
    suspend fun reqLogin(username: String, passcode: String): Result<LoginRes>
}