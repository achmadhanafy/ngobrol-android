package com.hanstudio.ngobrol.feature.onboarding.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hanstudio.ngobrol.core.designsystem.components.PageIndicator
import com.hanstudio.ngobrol.core.designsystem.components.PrimaryButton
import com.hanstudio.ngobrol.feature.onboarding.components.OnboardingContent
import com.hanstudio.ngobrol.feature.onboarding.components.OnboardingTopbar
import com.hanstudio.ngobrol.feature.onboarding.model.OnboardingIllustration
import com.hanstudio.ngobrol.feature.onboarding.model.OnboardingPage
import com.hanstudio.ngobrol.ui.theme.NgobrolTheme
import kotlinx.coroutines.launch

@Composable
fun OnboardingScreen() {
    val pages = listOf(
        OnboardingPage(
            title = "Chat with people close to you",
            description = "Ngobrol is a chat app that also helps you meet people nearby, so a conversation can turn into a real meetup.",
            illustration = OnboardingIllustration.CHAT
        ),
        OnboardingPage(
            title = "See who is around, roughly",
            description = "Find people within 10 km and see when they were last active. You only see distance bands like \"Under 1 km\", never an exact spot.",
            illustration = OnboardingIllustration.NEARBY
        ),
        OnboardingPage(
            title = "You stay in control",
            description = "Turn location sharing and activity status on or off anytime. You can also delete your last shared location.",
            illustration = OnboardingIllustration.PRIVACY
        )
    )

    val pagerState = rememberPagerState(pageCount = {pages.size})
    val coroutineScope = rememberCoroutineScope()
    val isLastPage = pagerState.currentPage == pages.lastIndex
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.background)
            .safeDrawingPadding()
            .padding(horizontal = 20.dp, vertical = 10.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start,
            modifier = Modifier
                .verticalScroll(scrollState)
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)
        ) {
            OnboardingTopbar(
                onSkip = {}
            )
            Spacer(modifier = Modifier.height(20.dp))
            HorizontalPager (
                verticalAlignment = Alignment.Top,
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
            ) { page ->
                OnboardingContent(
                    modifier = Modifier,
                    page = pages[page]
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
            // Page indicator
            PageIndicator(
                pageCount = pages.size,
                currentPage = pagerState.currentPage,
                modifier = Modifier.padding(
                    bottom = 20.dp
                )
            )


        }
        Spacer(modifier = Modifier.weight(1f))
        PrimaryButton(text = "Next", modifier = Modifier.fillMaxWidth(), onClick = {
            coroutineScope.launch {
                pagerState.animateScrollToPage(
                    pagerState.currentPage + 1
                )
            }
        })
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun OnboardingScreenPreview() {
    NgobrolTheme() {
        OnboardingScreen()
    }
}