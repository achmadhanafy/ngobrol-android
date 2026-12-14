package com.hanstudio.ngobrol.feature.register.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun RegisterRoute(
    viewModel: RegisterViewModel = viewModel()
){
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    RegisterScreen(
        state = state,
        onFullnameChanged = viewModel::onFullnameChanged,
        onEmailChanged = viewModel::onEmailChanged,
        onPasswordChanged = viewModel::onPasswordChanged,
        onCheckedChanged = viewModel::onCheckedChange
    )
}