package com.hanstudio.ngobrol.feature.auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class EmailOtpViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(EmailOtpUiState())
    val uiState: StateFlow<EmailOtpUiState> = _uiState.asStateFlow()
    private var timerJob: Job? = null

    private fun countdownFlow(seconds: Int): Flow<Int> = flow {
        for (remaining in seconds downTo 0) {
            emit(remaining)
            if (remaining > 0) {
                delay(1_000L)
            }
        }
    }

    init {
        onCountdownStart()
    }

    fun onOtpError(e: String){
        _uiState.update {
            it.copy(otpError = e)
        }
    }

    fun onOtpChanged(e: String){
        _uiState.update {
            it.copy(otp = e, otpError = "")
        }
    }

    fun onVerifyClick(onVerified: () -> Unit = {}) {
        val currentOtp = _uiState.value.otp
        if (currentOtp.length < 6) {
            onOtpError("Please enter the 6-digit code.")
            return
        }
        _uiState.update { it.copy(otpError = "") }
        onVerified()
    }

    fun onResendCode() {
        _uiState.update { it.copy(otpError = "") }
        onCountdownStart()
    }

    fun onCountdownStart(){
        timerJob?.cancel() // Restart cleanly if already running
        timerJob = viewModelScope.launch {
            countdownFlow(300).collect { value ->
                _uiState.update {
                    it.copy(countdown = value)
                }
            }
        }
    }
}