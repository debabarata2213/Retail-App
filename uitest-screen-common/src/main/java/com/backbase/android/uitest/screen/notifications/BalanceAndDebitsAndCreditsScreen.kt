package com.backbase.android.uitest.screen.notifications

import androidx.test.espresso.NoMatchingViewException
import com.backbase.engagementchannels.notifications.R
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.switch.KSwitch
import io.github.kakaocup.kakao.switch.SwitchableActions
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.CoreMatchers.endsWith

object BalanceAndDebitsAndCreditsScreen : Screen<BalanceAndDebitsAndCreditsScreen>() {

    private val balanceScreenId = KView { withId(R.id.lowBalanceAppBar) }
    private val debitsAndCreditsScreenId = KView { withContentDescription("Debits and credits") }
    private val allowNotificationsCheckBox = KSwitch { withId(R.id.allowSwitch) }
    private val balanceView = KView { withId(R.id.balanceView) }
    private val amountValueTxt = KTextView { withId(R.id.amountTextView) }
    private val pushChannel = KView { withId(R.id.pushChannel) }
    private val amountTxtField = KEditText { withClassName(endsWith("EditText")) }
    private val turnOffTxt = KTextView { withText("Turn Off") }
    private val saveAmountButton = KButton { withId(R.id.saveAmountButton)}

    fun checkIfBalanceScreenIsDisplayed() {
        balanceScreenId.isDisplayed()
    }

    fun checkIfDebitsAndCreditsScreeIsDisplayed() {
        debitsAndCreditsScreenId.isDisplayed()
    }

    fun checkIfAllowNotificationSwitchIsNotChecked() {
        allowNotificationsCheckBox.isNotChecked()
    }

    fun checkIfAllowNotificationSwitchIsChecked() {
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

    fun checkIfBalanceFieldIsDisplayed() {
        balanceView.isDisplayed()
    }

    fun checkIfPushChannelIsDisplayed() {
        pushChannel.isDisplayed()
    }

    fun changeBalanceAmountTo(amount: Int) {
        balanceView.click()
        amountTxtField.replaceText(amount.toString())
    }

    fun amountIsNotChanged(amount: String) {
        amountValueTxt.hasText(amount)
    }

    fun confirmTurnOffNotifications() {
        turnOffTxt.click()
    }

    fun tapSaveAmountButton() {
        saveAmountButton {
            isDisplayed()
            click()
        }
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