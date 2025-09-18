package com.backbase.android.uitest.screen.omnipayments

import androidx.annotation.StringRes
import com.backbase.android.business.journey.omnipayments.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import com.backbase.android.uitest.screen.R as appR

object PaymentReviewScreen: Screen<PaymentReviewScreen>() {

    private val continueButton = KButton { withId(R.id.continueButton) }
    private val alert = KView { withId(R.id.inlineAlertView) }
    private val alertTitle = KTextView {
        withId(R.id.titleView)
        isDescendantOfA { withId(R.id.inlineAlertView) }
    }
    private val alertMessage = KTextView {
        withId(R.id.subtitleView)
        isDescendantOfA { withId(R.id.inlineAlertView) }
    }
    private val bankCalendarError = KTextView { withId(R.id.bankingCalendarError) }
    private val fromAccountName = KTextView {
        withId(R.id.fromPrimaryText)
        isDescendantOfA {
            withId(R.id.fromAccountCard)
        }
    }
    private val toAccountName = KTextView {
        withId(R.id.toPrimaryText)
        isDescendantOfA {
            withId(R.id.toAccountCard)
        }
    }
    private val frequencyValue = KTextView {
        withId(R.id.sectionValue)
        withSibling {
            withId(R.id.sectionLabel)
            withText(R.string.business_omnipayments_scheduler_frequency)
        }
        isDescendantOfA { withId(R.id.sectionContainer) }
    }
    private val potentialDuplicateButton = KButton {
        withText(appR.string.business_omnipayments_warning_btn_duplicate_payment)
    }
    private val potentialDuplicateWarningMessage = KTextView {
        withText(appR.string.business_omnipayments_warning_message_duplicate_payment)
    }
    private val potentialDuplicateTitle = KTextView {
        withText(appR.string.business_omnipayments_warning_title_duplicate_payment)
    }

    fun hasFromAccountName(expectedName: String) {
        fromAccountName.hasText(expectedName)
    }

    fun hasToAccountName(expectedName: String) {
        toAccountName.hasText(expectedName)
    }

    fun hasFrequency(@StringRes stringId: Int) {
        frequencyValue.hasText(stringId)
    }

    fun hasBankCalendarAlert() {
        alert.isDisplayed()
    }

    fun hasBankCalendarError() {
        bankCalendarError.isDisplayed()
    }

    fun hasBankCalendarErrorTitle(expectedTitle: String) {
        alertTitle.hasText(expectedTitle)
    }

    fun hasBankCalendarErrorMessage(expectedMessage: String) {
        alertMessage.hasText(expectedMessage)
    }

    fun hasPotentialDuplicateWarning() {
        potentialDuplicateButton.isDisplayed()
        potentialDuplicateWarningMessage.isDisplayed()
        potentialDuplicateTitle.isDisplayed()
    }

    fun clickContinue() {
        continueButton.click()
    }

    fun clickViewDuplicateButton() {
        potentialDuplicateButton.click()
    }
}
