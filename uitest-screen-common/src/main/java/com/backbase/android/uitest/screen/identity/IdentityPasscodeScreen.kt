package com.backbase.android.uitest.screen.identity

import com.backbase.android.identity.journey.authentication.R
import com.backbase.android.uitest.screen.common.KViewsExtension.checkCondition
import com.backbase.android.uitest.screen.common.clickOnViewWithText
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object IdentityPasscodeScreen : Screen<IdentityPasscodeScreen>() {

    private val passcodeTxt = KTextView { withId(R.id.authenticationJourney_commonPasscodeScreen_passcodeView) }
    private val transactionPasscodeView = KView { withId(R.id.authenticationJourney_loginScreen_passcodeView) }
    private val forgotPasscodeButton =
        KButton { withId(R.id.authenticationJourney_loginScreen_forgotPasscodeButton) }
    private val passcodeKeyboard: KPassCodeKeyboard =
        KPassCodeKeyboard { withId(R.id.authenticationJourney_commonPasscodeScreen_passcodeKeyboard) }

    fun screenIsDisplayed() {
        passcodeTxt {
            isDisplayed()
        }
    }

    fun validateTransactionPasscodeScreenIsDisplayed() {
        transactionPasscodeView.isDisplayed()
    }

    fun enterPasscode(passcode: String) {
        screenIsDisplayed()
        passcodeKeyboard {
            enterPasscode(passcode)
        }
    }

    fun confirmPasscode(passcode: String) {
        passcodeKeyboard {
            enterPasscode(passcode)
        }
    }

    fun tapOnForgotPasscodeButton() {
        forgotPasscodeButton {
            click()
        }
    }

    fun enterPasscodeForTransaction(passcode: String) {
        if (isPasscodeScreenDisplayed()) {
            passcode.forEach {
                clickOnViewWithText(it.toString())
            }
        }
    }

    private fun isPasscodeScreenDisplayed(): Boolean {
        return transactionPasscodeView.checkCondition { isDisplayed() }
    }
}