package com.backbase.modelbank.retailbankingapp.screen.deposit.depositCheck

import com.backbase.modelbank.retailbankingapp.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object DepositCheckUnverifiedCheckScreen: Screen<DepositCheckUnverifiedCheckScreen>() {

    private val confirmBtn = KButton { withText(R.string.rdc_unverified_screen_confirm_bottom_button_action) }
    private val editCheckDetailsBtn = KButton { withText(R.string.rdc_unverified_screen_edit_bottom_button_action) }
    private val unverifiedCheckMessageTxt = KView { withText(R.string.rdc_unverified_screen_title) }
    private val continueBtn = KButton { withText(R.string.rdc_edit_deposit_item_screen_bottom_button_action) }
    private val editScreenTitle = KView { withText(R.string.rdc_edit_deposit_item_screen_title) }


    fun assertUnverifiedCheckMessageShown() {
        unverifiedCheckMessageTxt.isDisplayed()
    }

    fun assertEditScreenTitle() {
        editScreenTitle.isDisplayed()
    }

    fun tapEditCheckDetails() {
        editCheckDetailsBtn.click()
    }

    fun tapContinue() {
        continueBtn.click()
    }

    fun tapConfirm() {
        confirmBtn.click()
    }

}