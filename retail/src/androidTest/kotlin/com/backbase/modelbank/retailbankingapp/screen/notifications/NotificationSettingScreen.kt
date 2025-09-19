package com.backbase.modelbank.retailbankingapp.screen.notifications

import com.backbase.engagementchannels.notifications.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object NotificationSettingScreen : Screen<NotificationSettingScreen>() {

    fun checkNotificationSettingScreenIsDisplayed() {
        KView { withId(R.id.accountList) }.isDisplayed()
    }

    fun tapOnFirstAccount() {
        KButton { withIndex(0, { withId(R.id.accountIconView) }) }.click()
    }
}