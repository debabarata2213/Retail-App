package com.backbase.modelbank.retailbankingapp.screen.deposit.depositCheck

import com.backbase.modelbank.retailbankingapp.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KTextInputLayout
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import com.backbase.android.retail.journey.rdc.R as RdcR

object DepositCheckForm : Screen<DepositCheckForm>() {

    private val verifyCheckBtn =
        KButton { withText(R.string.rdc_add_deposit_item_screen_bottom_button_action) }
    private val doneBtn = KButton { withText(R.string.rdc_complete_screen_bottom_button_action) }
    private val captureBackBtn = KButton { withId(RdcR.id.captureBack) }
    private val captureFrontBtn = KButton { withId(RdcR.id.captureFront) }
    private val verifiedCheckTxt = KView { withText(R.string.rdc_verified_screen_title) }
    private val unverifiedCheckTxt = KView { withText(R.string.rdc_unverified_screen_title) }
    private val rejectedCheckTxt = KView { withText(R.string.rdc_rejected_screen_title) }
    private val amountInput = KTextInputLayout { withId(RdcR.id.amountValueLayout) }

    fun tapCaptureFront() {
        captureFrontBtn.click()
    }

    fun tapCaptureBack() {
        captureBackBtn.click()
    }

    fun fillAmount(amount: String) {
        amountInput.perform {
            edit.clearText()
            edit.typeText(amount)
        }
        closeSoftKeyboard()
    }

    fun tapVerify() {
        verifyCheckBtn.click()
    }

    fun tapDone() {
        KTextView { withText(R.string.rdc_complete_screen_bottom_button_action) }.click()
    }

    fun selectVerifiedCheck() {
        verifiedCheckTxt.click()
    }

    fun checkIsFormDisplayed() {
        verifyCheckBtn.isDisplayed()
    }

    fun selectUnverifiedCheck() {
        unverifiedCheckTxt.click()
    }

    fun selectRejectedCheck() {
        rejectedCheckTxt.click()
    }
}
