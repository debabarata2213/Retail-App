package com.backbase.modelbank.retailbankingapp.screen.deposit.depositCheck

import com.backbase.modelbank.retailbankingapp.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import com.backbase.android.retail.journey.rdc.R as paymentR

object DepositCheckResultScreen : Screen<DepositCheckResultScreen>() {

    private val doneBtn = KButton { withId(paymentR.id.includeButton) }
    private val rejectedScreenTitle = KView { withText(R.string.rdc_rejected_screen_title) }
    private val gotItBtn = KView { withText(R.string.rdc_rejected_screen_bottom_button_action) }
    private val limitErrorMessageTxt = KView { withText(R.string.rdc_complete_screen_failure_title) }
    private val successMessageTxt = KView { withText(R.string.rdc_complete_screen_success_title) }

    fun tapDone() {
        doneBtn.click()
    }

    fun assertRejectedScreenTitle() {
        rejectedScreenTitle.isDisplayed()
    }

    fun tapGotIt() {
        gotItBtn.click()
    }

    fun assertIsLimitErrorMessageDisplayed() {
        limitErrorMessageTxt.isDisplayed()
    }

    fun assertSuccessMessageTxt() {
        successMessageTxt.isDisplayed()
    }
}