package com.backbase.android.uitest.screen.omnipayments

import com.backbase.android.business.journey.omnipayments.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object SubmitAndApprovePaymentDialog : Screen<SubmitAndApprovePaymentDialog>() {

    private val submitButton = KButton { withId(R.id.submit) }
    private val submitAndApproveButton = KButton { withId(R.id.submitAndApprove) }

    fun clickSubmit() {
        submitButton.click()
    }

    fun clickSubmitAndApprove() {
        submitAndApproveButton.click()
    }
}