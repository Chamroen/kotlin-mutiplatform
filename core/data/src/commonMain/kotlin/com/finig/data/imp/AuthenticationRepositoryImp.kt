package com.finig.data.imp

import com.finig.data.AuthenticationRepository
import com.finig.model.authentication.LoginRes
import com.finig.model.authentication.req.LoginRequest
import com.finig.network.module.NetworkModule

class AuthenticationRepositoryImp(
    private val networkModule: NetworkModule
) : AuthenticationRepository {

    override suspend fun reqLogin(username: String, passcode: String): Result<LoginRes> {
        return try {
            val httpResponse: LoginRes = networkModule.post("mobile/auth/login", body = LoginRequest(username, passcode, "173770436539250014"))
            return Result.success(httpResponse)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}