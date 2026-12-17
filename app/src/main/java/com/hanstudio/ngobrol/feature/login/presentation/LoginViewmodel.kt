package com.hanstudio.ngobrol.feature.login.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LoginViewmodel: ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    private val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEmailChanged(e: String){
        _uiState.update {
            it.copy(email=e)
        }
    }

    fun onPasswordChanged(e: String){
        _uiState.update {
            it.copy(password = e)
        }
    }
}