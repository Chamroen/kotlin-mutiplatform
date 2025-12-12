package com.finig.authentication.signin.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.finig.authentication.signin.event.NavigationPostEvent
import com.finig.authentication.signin.event.NavigationReqEvent
import com.finig.data.AuthenticationRepository
import com.finig.designsystem.encryptAesCbc
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SigInViewModel(
    private val authenticationRepository: AuthenticationRepository
) : ViewModel() {
    private var _sigInUiState = MutableStateFlow(SignInUiState())
    val loginUiState = _sigInUiState.asStateFlow()

    fun action(event: NavigationReqEvent) {
        when (event) {
            is NavigationReqEvent.ClickLogin -> {
                login(event.username, event.passcode)
            }
        }
    }

    private val _navigationChannel = Channel<NavigationPostEvent>(Channel.BUFFERED)
    val navigationEvents = _navigationChannel.receiveAsFlow()

    private fun login(username: String, passcode: String) {
        viewModelScope.launch {
            _sigInUiState.update {
                it.copy(isLoading = true)
            }
            val keyBytes = "plbKeyLosEncrypt".encodeToByteArray()
            val ivBytes = "plbVecLosEncrypt".encodeToByteArray()

            val loginRes = authenticationRepository.reqLogin(username, encryptAesCbc(passcode, keyBytes, ivBytes))
            if (loginRes.isSuccess) {
                if (loginRes.getOrNull()?.response?.status == 200) {
                    _sigInUiState.update {
                        it.copy(isLoading = false, token = loginRes.getOrNull()?.results?.token, error = loginRes.getOrNull()?.results?.token)
                    }
                    _navigationChannel.trySend(NavigationPostEvent.GoToHome)
                } else {
                    _sigInUiState.update {
                        it.copy(isLoading = false, error = loginRes.getOrNull()?.response?.error)
                    }
                }
            } else {
                _sigInUiState.update {
                    it.copy(isLoading = false, error = loginRes.exceptionOrNull()?.message)
                }
            }
        }
    }
}
