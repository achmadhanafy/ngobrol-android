package com.hanstudio.ngobrol.feature.onboarding.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hanstudio.ngobrol.R
import com.hanstudio.ngobrol.core.designsystem.components.AppLogo
import com.hanstudio.ngobrol.feature.onboarding.model.OnboardingIllustration
import com.hanstudio.ngobrol.feature.onboarding.model.OnboardingPage

@Composable
fun OnboardingIllustrationImg(
    id: Int,
    modifier: Modifier
) {
    Image(
        painter = painterResource(id = id),
        contentDescription = "Hero banner",
        modifier = modifier
            .fillMaxWidth()
    )
}

@Composable
fun OnboardingContent(
    page: OnboardingPage,
    modifier: Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
    ) {
        when (page.illustration){
            OnboardingIllustration.CHAT -> {
                OnboardingIllustrationImg(id = R.drawable.img_chat_selection, modifier)
            }
            OnboardingIllustration.NEARBY -> {
                OnboardingIllustrationImg(id = R.drawable.img_nearby_selection, modifier)
            }
            OnboardingIllustration.PRIVACY -> {
                OnboardingIllustrationImg(id = R.drawable.img_control_selection, modifier)
            }
        }
        Spacer(modifier = modifier.height(20.dp))

        Text(
            text = page.title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            lineHeight = 34.sp,
            color = MaterialTheme.colorScheme.scrim
        )
        Spacer(modifier = modifier.height(10.dp))
        Text(
            text = page.description,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.outline
        )



    }
}

@Preview(showBackground = true)
@Composable
private fun OnboardingContentPreview() {
    val pages = OnboardingPage(
        title = "Chat with people close to you",
        description = "Ngobrol is a chat app that also helps you meet people nearby, so a conversation can turn into a real meetup.",
        illustration = OnboardingIllustration.CHAT
    )
    MaterialTheme {
        OnboardingContent(page = pages, modifier = Modifier)
    }
}