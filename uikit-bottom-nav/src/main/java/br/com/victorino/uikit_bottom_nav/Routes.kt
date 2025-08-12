package br.com.victorino.uikit_bottom_nav

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed class Routes(val key: String): NavKey {
    @Serializable
    object Onboarding : Routes("onboarding")
    @Serializable
    object Home : Routes("home")
    @Serializable
    object Profile : Routes("profile")

    @Serializable
    object Search : Routes("search")

    @Serializable
    data class Details(val name: String): Routes("catDetails/$name")
}

@Serializable
sealed class OnboardingStep : NavKey {
    @Serializable object Welcome : OnboardingStep()
    @Serializable object Done : OnboardingStep()
}