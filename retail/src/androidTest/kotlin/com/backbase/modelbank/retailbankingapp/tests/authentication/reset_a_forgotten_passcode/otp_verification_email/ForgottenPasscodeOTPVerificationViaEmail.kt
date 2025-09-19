package com.backbase.modelbank.retailbankingapp.tests.authentication.reset_a_forgotten_passcode.otp_verification_email

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.identity.IdentityOTPChoiceScreen
import com.backbase.android.uitest.screen.identity.IdentityOTPInputScreen
import com.backbase.android.uitest.screen.identity.IdentityWelcomeBackPasscodeScreen
import com.backbase.android.uitest.screen.identity.IdentityWelcomeBackScreen
import com.backbase.android.uitest.screen.identity.identityPasscodeScreen
import com.backbase.android.uitest.screen.identity.identityUsernameScreen
import com.backbase.android.uitest.screen.moremenu.AvatarScreen
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.authentication.common.IdentityBaseTest
import org.junit.After
import org.junit.Test

class ForgottenPasscodeOTPVerificationViaEmail : IdentityBaseTest() {

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun forgotten_passcode_otp_verification_via_email() = run {
        step("Logout") {
            TopBar {
                clickOnAvatar()
            }

            AvatarScreen {
                clickLogoutButton()
            }
        }

        step("Enter Forgot Passcode flow") {
            IdentityWelcomeBackScreen {
                loginWithPasscode()
            }

            IdentityWelcomeBackPasscodeScreen {
                tapForgotPasscodeButton()
            }

            identityUsernameScreen {
                waitForDisplay()
                enterUsername(userCredentials.username)
                enterPassword(userCredentials.password)
                submit()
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

            identityPasscodeScreen {
                checkScreenIsVisible()
            }
        }
    }
}