package com.backbase.modelbank.retailbankingapp.tests.authentication.reset_a_forgotten_password.otp_verification_via_email

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.common.ignoreAuthentication
import com.backbase.android.uitest.screen.identity.IdentityForgotCredentialsScreen
import com.backbase.android.uitest.screen.identity.IdentityForgotPasswordScreen
import com.backbase.android.uitest.screen.identity.IdentityOTPChoiceScreen
import com.backbase.android.uitest.screen.identity.IdentityOTPInputScreen
import com.backbase.android.uitest.screen.identity.IdentityUpdatePasswordScreen
import com.backbase.android.uitest.screen.identity.identityUsernameScreen
import com.backbase.modelbank.retailbankingapp.RetailActivity
import com.backbase.modelbank.retailbankingapp.screen.locale_selector.LocaleSelectorScreen
import com.backbase.modelbank.retailbankingapp.screen.self_enrollment.SelfEnrollmentScreen
import com.backbase.modelbank.retailbankingapp.tests.authentication.common.IdentityBaseTest
import org.junit.After
import org.junit.Test

class ForgottenPasswordOTPVerificationViaEmail : IdentityBaseTest() {

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    override fun launchApp() {
        application(appInitializationRule) {
            launch<RetailActivity>()
            if (!testType.ignoreAuthentication()) {
                LocaleSelectorScreen {
                    tapOnContinue()
                }

                SelfEnrollmentScreen {
                    login()
                }
            }
        }
    }

    @Test
    fun forgotten_password_otp_verification_via_email() = run {
        step("Enter Forgot Password flow") {
            identityUsernameScreen {
                waitForDisplay()
                tapOnForgotCredentialsButton()
            }

            IdentityForgotCredentialsScreen {
                checkScreenIsVisible()
                tapOnForgotPasswordOption()
            }

            IdentityForgotPasswordScreen {
                checkScreenIsVisible()
                enterUsername(userCredentials.username)
                tapSubmitButton()
            }
        }

        step("Select OTP verification channel") {
            IdentityOTPChoiceScreen {
                checkScreenIsVisible()
                selectEmailChannel()
                tapContinueButton()
            }
        }

        step("Enter OTP code") {
            val otpCode = mailosaurHelper.getCodeFromEmail(IDENTITY_MAILOSAUR_EMAIL)

            IdentityOTPInputScreen {
                checkScreenIsVisible()
                enterOTP(otpCode)
                tapSubmitButton()
            }

            IdentityUpdatePasswordScreen {
                screenIsVisible()
            }
        }
    }
}