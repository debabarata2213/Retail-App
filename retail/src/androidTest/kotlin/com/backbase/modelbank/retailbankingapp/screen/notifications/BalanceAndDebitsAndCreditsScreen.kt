package com.backbase.modelbank.retailbankingapp.screen.notifications

import androidx.test.espresso.NoMatchingViewException
import com.backbase.engagementchannels.notifications.R
import io.github.kakaocup.kakao.check.KCheckBox
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.switch.KSwitch
import io.github.kakaocup.kakao.switch.SwitchableActions
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.CoreMatchers.endsWith

object BalanceAndDebitsAndCreditsScreen : Screen<BalanceAndDebitsAndCreditsScreen>() {

    private val balanceScreenId = KView { withContentDescription(R.string.notifications_journey_account_notification_settings_account_low_balance_title) }
    private val debitsAndCreditsScreenId = KView { withContentDescription(R.string.notifications_journey_account_notification_settings_debits_and_credits_title) }
    private val allowNotificationsCheckBox = KSwitch { withId(R.id.allowSwitch) }
    private val balanceView = KView { withId(R.id.balanceView) }
    private val amountValueTxt = KTextView { withId(R.id.amountTextView) }
    private val pushChannel = KView { withId(R.id.pushChannel) }
    private val pushSwitcher = KCheckBox { withId(R.id.channelSwitch) }
    private val amountTxtField = KEditText { withClassName(endsWith("EditText")) }
    private val turnOffTxt = KTextView  { withText(R.string.notifications_journey_approval_notification_settings_dialog_turn_off_notifications_button_turn_off) }

    fun balanceScreenIsDisplayed() {
        balanceScreenId.isDisplayed()
    }

    fun debitsAndCreditsScreeIsDisplayed() {
        debitsAndCreditsScreenId.isDisplayed()
    }

    fun hasAllowNotificationSwitchIsNotChecked() {
        allowNotificationsCheckBox.isNotChecked()
    }

    fun hasAllowNotificationSwitchIsChecked() {
        allowNotificationsCheckBox.isChecked()
    }

    fun changeAllowNotificationToggle(checked: Boolean) {
        if(checkIfNotificationToggleDisplayed()) {
            if(checked)
                allowNotificationsCheckBox.swipeSwitchThumb(SwitchableActions.Direction.RIGHT)
            else
                allowNotificationsCheckBox.swipeSwitchThumb(SwitchableActions.Direction.LEFT)
        }
    }

    fun balanceFieldIsDisplayed() {
        balanceView.isDisplayed()
    }

    fun pushChannelIsDisplayed() {
        pushChannel.isDisplayed()
    }

    fun changeBalanceAmountTo(amount: Int) {
        balanceView.click()
        amountTxtField.replaceText(amount.toString())
    }

    fun amountIsNotChanged(amount: String) {
        amountValueTxt.hasText(amount)
    }

    fun confirmTurnOffNotifications(){
        turnOffTxt.click()
    }

    private fun checkIfNotificationToggleDisplayed(): Boolean {
        return try {
            allowNotificationsCheckBox.isDisplayed()
            true
        } catch (exception: NoMatchingViewException) {
            false
        }
    }
}