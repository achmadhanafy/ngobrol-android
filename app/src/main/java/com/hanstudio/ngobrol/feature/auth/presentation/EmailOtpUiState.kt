package com.hanstudio.ngobrol.feature.auth.presentation

data class EmailOtpUiState (
    val otp:String = "",
    val countdown:Int = 0,
    val otpError: String = ""
    )