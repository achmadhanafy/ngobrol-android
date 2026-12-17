package com.hanstudio.ngobrol.feature.auth.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun EmailOtpRoute(
    email: String,
    modifier: Modifier = Modifier,
    viewModel: EmailOtpViewModel = viewModel(),
    onBackClick: () -> Unit = {},
    onUseDifferentEmailClick: () -> Unit = {},
    onVerified: () -> Unit = {},
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    EmailOtpScreen(
        email = email,
        state = state,
        onOtpChanged = viewModel::onOtpChanged,
        onVerifyClick = { viewModel.onVerifyClick(onVerified) },
        onResendClick = viewModel::onResendCode,
        onBackClick = onBackClick,
        onUseDifferentEmailClick = onUseDifferentEmailClick,
        modifier = modifier,
    )
}