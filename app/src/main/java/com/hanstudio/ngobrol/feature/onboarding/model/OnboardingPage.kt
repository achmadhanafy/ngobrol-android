package com.hanstudio.ngobrol.feature.onboarding.model

enum class OnboardingIllustration {
    CHAT,
    NEARBY,
    PRIVACY
}

data class OnboardingPage (
    val title: String,
    val description: String,
    val illustration: OnboardingIllustration
)