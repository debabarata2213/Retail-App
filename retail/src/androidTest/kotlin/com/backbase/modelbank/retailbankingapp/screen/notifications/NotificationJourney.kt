package com.backbase.modelbank.retailbankingapp.screen.notifications

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.matcher.ViewMatchers.withContentDescription
import com.backbase.android.uitest.screen.common.clickBypassConstraint
import com.backbase.engagementchannels.notifications.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object NotificationJourney : Screen<NotificationJourney>() {

    private const val TAG = "NotificationJourney"

    private val settingsTxt = KView { withContentDescription(R.string.notifications_journey_notification_settings_title) }
    private val notificationsTxt = KView { withContentDescription(R.string.notifications_journey_notification_list_title) }

    private val deleteBtn = KButton { withId(R.id.notification_delete) }

    fun checkNotificationsJourneyIsDisplayed() {
        settingsTxt.isDisplayed()
    }

    fun checkNotificationsListScreenIsDisplayed() {
        settingsTxt.isDisplayed()
    }

    fun tapNotificationSettings() {
        settingsTxt.isDisplayed()
        onView(withContentDescription(R.string.notifications_journey_notification_settings_title)).perform(clickBypassConstraint())
    }

    fun tapOnDeleteButton() {
        deleteBtn.click()
    }
}