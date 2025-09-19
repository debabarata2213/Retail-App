package com.backbase.modelbank.retailbankingapp.tests.user_self_enrollment.mobile_self_enrollment

import android.content.Intent
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.Intents.intended
import androidx.test.espresso.intent.matcher.IntentMatchers.hasAction
import androidx.test.espresso.intent.matcher.IntentMatchers.hasData
import com.backbase.android.uitest.screen.common.UITestType
import com.backbase.modelbank.retailbankingapp.screen.locale_selector.LocaleSelectorScreen
import com.backbase.modelbank.retailbankingapp.screen.self_enrollment.SelfEnrollmentScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.tests.common.pressSystemNavigationBackButton
import org.hamcrest.core.AllOf.allOf
import org.junit.Test

class IdentitySelfEnrollmentTest : BaseTest() {
    override val testType: UITestType = UITestType.SelfEnrollment

    private fun checkBrowserWithEnrollmentURLWasOpen() {
        intended(
            allOf(
                hasAction(Intent.ACTION_VIEW),
                hasData(ENROLLMENT_URL)
            )
        )
    }

    @Test
    fun givenAppIsLaunched_whenSelfEnrollmentRegisterButtonTapped_thenBrowserIsShown() = run {
        Intents.init()

        LocaleSelectorScreen {
            tapOnContinue()
        }

        SelfEnrollmentScreen {
            tapOnRegisterButton()
        }

        checkBrowserWithEnrollmentURLWasOpen()

        pressSystemNavigationBackButton()

        Intents.release()
    }

    companion object {
        const val ENROLLMENT_URL = "https://backbase.com"
    }
}
