package com.hanstudio.ngobrol.feature.register.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hanstudio.ngobrol.core.designsystem.components.AppCheckbox
import com.hanstudio.ngobrol.core.designsystem.components.AppTextField
import com.hanstudio.ngobrol.core.designsystem.components.PrimaryButton
import com.hanstudio.ngobrol.feature.onboarding.components.OnboardingTopbar
import com.hanstudio.ngobrol.ui.theme.NgobrolTheme

@Composable
fun RegisterScreen(
    state: RegisterUiState,
    onFullnameChanged: (String) -> Unit,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onCheckedChanged: (Boolean) -> Unit
){
    val scrollState = rememberScrollState()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .safeDrawingPadding()
            .padding(horizontal = 20.dp, vertical = 10.dp)

    ) {
        Column(
            modifier = Modifier
                .verticalScroll(scrollState)
                .fillMaxHeight()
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
            Spacer(modifier = Modifier.height(10.dp))
            Row() {
                AppCheckbox (checked = state.isChecked, onCheckedChange = onCheckedChanged)
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "I am 18 or older and agree to the Terms and Privacy Policy.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        PrimaryButton(
            modifier = Modifier
                .fillMaxWidth(),
            text = "Create Account",
            onClick = {}
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = "Already have an account?")
            TextButton(onClick = {}) {
                Text(text = "Login", fontWeight = FontWeight.SemiBold)
            }
        }
    }

}

@Preview(showBackground = true)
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
            onPasswordChanged = {},
            onCheckedChanged = {}
        )

    }
}