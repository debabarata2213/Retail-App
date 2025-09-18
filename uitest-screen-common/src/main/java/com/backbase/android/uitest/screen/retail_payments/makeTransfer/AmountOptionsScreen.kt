package com.backbase.android.uitest.screen.retail_payments.makeTransfer

import com.backbase.android.retail.journey.payments.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView

object AmountOptionsScreen : Screen<AmountOptionsScreen>() {

    private val otherAmountTxt = KTextView { withText(R.string.retail_payments_other_amount_form_screen_title)}

    fun tapOtherAmount() {
        otherAmountTxt.click()
    }
}