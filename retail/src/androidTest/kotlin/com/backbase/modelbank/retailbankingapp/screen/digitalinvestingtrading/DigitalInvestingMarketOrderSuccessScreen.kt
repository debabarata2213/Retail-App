package com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading

import com.backbase.android.wealth.journey.digitalinvesting.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object DigitalInvestingMarketOrderSuccessScreen: Screen<DigitalInvestingMarketOrderSuccessScreen>() {
    private val doneButton = KButton { withText(R.string.wealthDigitalInvesting_orderStatus_statusScreen_doneButtonText) }
    private val checkOrderStatusButton = KButton {
        withText(R.string.wealthDigitalInvesting_orderStatus_statusScreen_checkStatusButtonText)
    }
    private val stateView = KView { withId(R.id.wealthCommon_stateView) }

    fun clickOnDoneButton() {
        doneButton.click()
    }

    fun assertIfSuccessScreenIsDisplayed() {
        stateView {
            hasDescendant {
                withText(R.string.wealthDigitalInvesting_orderStatus_statusScreen_successfulConfirmationText)
            }
            isDisplayed()
        }
    }

    fun clickOnCheckOrderStatusButton() {
        checkOrderStatusButton.click()
    }
}