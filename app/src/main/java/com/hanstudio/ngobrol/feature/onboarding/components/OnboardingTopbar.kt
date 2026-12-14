package com.hanstudio.ngobrol.feature.onboarding.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hanstudio.ngobrol.core.designsystem.components.AppLogo
import com.hanstudio.ngobrol.ui.theme.NgobrolTheme

@Composable
fun OnboardingTopbar (
    onSkip: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AppLogo()
        Spacer(modifier = Modifier.weight(1f))
        if (onSkip != null) TextButton(
            onClick = onSkip
        ) {
            Text(
                text = "Skip",
                color = Color(0xFF555555),
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Preview(
    showBackground = true,
    name = "OnboardingTopBar"
)
@Composable
private fun OnboardingTopbarPreview () {
    NgobrolTheme() {
        OnboardingTopbar(onSkip = {})
    }
}