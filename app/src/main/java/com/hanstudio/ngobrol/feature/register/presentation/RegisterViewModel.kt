package com.hanstudio.ngobrol.feature.register.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class RegisterViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(
        RegisterUiState()
    )

    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

    fun onFullnameChanged(fullName: String){
        _uiState.update {
            it.copy(fullName = fullName)
        }
    }

    fun onEmailChanged(email: String){
        _uiState.update {
            it.copy(email = email)
        }
    }

    fun onPasswordChanged(password: String){
        _uiState.update {
            it.copy(password = password)
        }
    }

    fun onCheckedChange(e: Boolean){
        _uiState.update {
            it.copy(isChecked = e)
        }
    }
}