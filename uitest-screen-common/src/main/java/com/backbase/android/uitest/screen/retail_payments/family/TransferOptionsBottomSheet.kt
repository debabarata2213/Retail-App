package com.backbase.android.uitest.screen.retail_payments.family

import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import com.backbase.android.retail.journey.payments.R

object TransferOptionsBottomSheet: Screen<TransferOptionsBottomSheet>() {
    private val addMoneyButton = KTextView { withText(R.string.retail_payments_family_transfer_form_add_money_title) }
    private val withdrawMoneyButton = KTextView { withText(R.string.retail_payments_family_transfer_form_withdraw_money_title) }

    fun tapOnAddMoney() {
        addMoneyButton.click()
    }

    fun tapOnWithdrawMoney() {
        withdrawMoneyButton.click()
    }
}