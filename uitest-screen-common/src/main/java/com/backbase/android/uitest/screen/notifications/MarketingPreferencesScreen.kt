package com.backbase.android.uitest.screen.notifications

import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView

object MarketingPreferencesScreen : Screen<MarketingPreferencesScreen>() {

    fun screenIsDisplayed() {
        KTextView { containsText("Tell us which communications we can send to you") }.isDisplayed()
    }
}