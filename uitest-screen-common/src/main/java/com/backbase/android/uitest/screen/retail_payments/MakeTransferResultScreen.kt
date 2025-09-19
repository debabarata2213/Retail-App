package com.backbase.android.uitest.screen.retail_payments

import androidx.annotation.StringRes
import androidx.test.platform.app.InstrumentationRegistry
import com.backbase.android.retail.journey.payments.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object MakeTransferResultScreen : Screen<MakeTransferResultScreen>() {

    private fun contactSavedString(name:String) = formattedResourceString(R.string.retail_payments_complete_step_create_party_success_message, name)
    private fun contactM2MSavedString(name:String) = formattedResourceString(R.string.retail_payments_m2m_complete_step_create_party_success_message, name)
    private fun formattedResourceString(@StringRes stringResourceId: Int, string: String) = InstrumentationRegistry.getInstrumentation().targetContext.getString(stringResourceId, string)
    private val successTxt = KTextView { withText(R.string.retail_payments_complete_step_success_title) }
    private val scheduledSuccessTxt = KTextView { withText(R.string.retail_payments_complete_step_scheduled_success_title) }
    private val p2pTransferResultSuccessTxt = KTextView { withText(R.string.retail_payments_p2p_complete_step_success_title) }
    private val m2mTransferResultSuccessTxt = KTextView { withText(R.string.retail_payments_m2m_complete_step_success_title) }
    private val messageContactSaveTxt = KTextView { withId(R.id.paymentPartyCreationResultMessage) }
    private val doneBtn = KButton { withId(R.id.bottomButton) }

    fun checkIfMakeTransferResultScreenIsDisplayed() {
        successTxt.isDisplayed()
    }

    fun checkIfScheduledTransferCompletedTitleIsDisplayed() {
        scheduledSuccessTxt.isDisplayed()
    }

    fun tapDone() {
        doneBtn.click()
    }

    fun checkIfMakeP2PTransferResultScreenIsDisplayed() {
        p2pTransferResultSuccessTxt.isDisplayed()
    }

    fun checkIfMakeM2MTransferResultScreenIsDisplayed() {
        m2mTransferResultSuccessTxt.isDisplayed()
    }

    fun checkIfMessageNewContactSavedIsDisplayed(name: String) {
        messageContactSaveTxt.hasText(contactSavedString(name))
    }

    fun checkIfM2MMessageNewContactSavedIsDisplayed(name: String) {
        messageContactSaveTxt.hasText(contactM2MSavedString(name))
    }
}