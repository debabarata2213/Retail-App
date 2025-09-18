package com.backbase.modelbank.retailbankingapp.screen.notifications

import com.backbase.engagementchannels.notifications.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView

object NotificationDetailScreen : Screen<NotificationDetailScreen>() {

    private val accountBalanceLowIdTxt = KTextView { withText(R.string.notifications_journey_account_notification_settings_account_low_balance_title) }
    private val newTransactionOccurredIdTxt = KTextView { withText(R.string.notifications_journey_account_notification_settings_debits_and_credits_title) }

    fun checkNotificationDetailIsDisplayed() {
        KView { withText(R.string.notifications_journey_account_notification_settings_account_low_balance_title) }.isDisplayed()
    }

   fun tapOnLowBalance(){
       accountBalanceLowIdTxt.click()
    }

    fun tapOnDebitsAndCredits(){
        newTransactionOccurredIdTxt.click()
    }

    fun balanceWithDebitsAndCreditsOptionsAreDisplayed(){
        accountBalanceLowIdTxt.isDisplayed()
        newTransactionOccurredIdTxt.isDisplayed()
    }
}