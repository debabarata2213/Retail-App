package com.backbase.modelbank.retailbankingapp.screen.deposit.depositCheck

import com.backbase.modelbank.retailbankingapp.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object DepositCheckReviewScreen : Screen<DepositCheckReviewScreen>() {

    private val confirmAndDepositBtn = KButton { withText(R.string.rdc_review_screen_bottom_button_action) }

    fun tapConfirmAndDeposit() {
        confirmAndDepositBtn.click()
    }
}