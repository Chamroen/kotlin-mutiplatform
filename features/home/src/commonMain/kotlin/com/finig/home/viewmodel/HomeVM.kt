package com.finig.home.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.finig.home.domain.HomeRepository
import com.finig.home.state.HomeUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeVM(
    private val loginRepository: HomeRepository
) : ViewModel() {
    private var _loginUiState = MutableStateFlow(HomeUiState())
    val loginUiState = _loginUiState.asStateFlow()

    fun login(username: String, passcode: String) {
        viewModelScope.launch {
           _loginUiState.value = _loginUiState.value.copy(isLoading = true)

            val keyBytes = "plbKeyLosEncrypt".encodeToByteArray()
            val ivBytes = "plbVecLosEncrypt".encodeToByteArray()

            //val loginRes = loginRepository.reqLogin(username, encryptAesCbc(passcode, keyBytes, ivBytes))
//            if (loginRes.isSuccess) {
//                _loginUiState.update {
//                    it.copy(isLoading = false, token = loginRes.getOrNull())
//                }
//            } else {
//                _loginUiState.update {
//                    it.copy(isLoading = false, error = loginRes.exceptionOrNull()?.message)
//                }
//            }
        }
    }
}