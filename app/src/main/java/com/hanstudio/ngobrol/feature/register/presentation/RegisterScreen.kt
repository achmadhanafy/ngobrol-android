package com.hanstudio.ngobrol.feature.register.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hanstudio.ngobrol.core.designsystem.components.AppTextField
import com.hanstudio.ngobrol.feature.onboarding.components.OnboardingTopbar
import com.hanstudio.ngobrol.ui.theme.NgobrolTheme

@Composable
fun RegisterScreen(
    state: RegisterUiState,
    onFullnameChanged: (String) -> Unit,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit
){
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .safeDrawingPadding()
            .padding(horizontal = 20.dp, vertical = 10.dp)
            .verticalScroll(scrollState)
    ) {
        OnboardingTopbar()
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Create your account",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.SemiBold
        )
        Text(
            text = "Use your email. We will send a code to confirm it.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.outline
        )
        Spacer(modifier = Modifier.height(20.dp))
        AppTextField(
            value = state.fullName,
            label = "Full name",
            onValueChange = onFullnameChanged
        )
        Spacer(modifier = Modifier.height(10.dp))
        AppTextField(value = state.email,
            label = "Email",
            onValueChange = onEmailChanged
        )
        Spacer(modifier = Modifier.height(10.dp))
        AppTextField(value = state.password,
            label = "Password",
            onValueChange = onPasswordChanged,
            isPassword = true,
            hint = "At least 8 characters, with a letter and a number."
        )
    }


}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun RegisterScreenPreview() {
    NgobrolTheme() {
        RegisterScreen(
            state = RegisterUiState(
                fullName = "Achmad Hanafy",
                email = "test@gmail.com",
                password = "134134"
            ),
            onEmailChanged = {},
            onFullnameChanged = {},
            onPasswordChanged = {}
        )
    }
}