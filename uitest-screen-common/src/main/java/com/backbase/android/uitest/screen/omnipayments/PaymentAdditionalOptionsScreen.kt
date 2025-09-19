package com.backbase.android.uitest.screen.omnipayments

import com.backbase.android.business.journey.omnipayments.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object PaymentAdditionalOptionsScreen: Screen<PaymentAdditionalOptionsScreen>() {

    private val continueButton = KButton { withId(R.id.continueButton) }

    private val purposeOfPaymentField = KTextView { withId(R.id.purposeOfPaymentInput) }
    private val messageToBankField = KTextView { withId(R.id.messageToBankTextInput) }

    fun hasPurposeOfPaymentField() {
        purposeOfPaymentField.isDisplayed()
    }

    fun hasMessageToBankField() {
        messageToBankField.isDisplayed()
    }

    fun clickContinueButton() {
        continueButton.click()
    }
}