package com.hanstudio.ngobrol.feature.register.presentation

data class RegisterUiState (
    val fullName: String = "",
    val email: String = "",
    val password: String = "",
    val isChecked: Boolean = false
)