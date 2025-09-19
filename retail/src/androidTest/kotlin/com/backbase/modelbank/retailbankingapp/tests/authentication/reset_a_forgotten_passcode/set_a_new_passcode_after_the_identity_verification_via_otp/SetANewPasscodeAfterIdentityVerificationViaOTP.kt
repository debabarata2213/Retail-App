package com.backbase.modelbank.retailbankingapp.tests.authentication.reset_a_forgotten_passcode.set_a_new_passcode_after_the_identity_verification_via_otp

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.identity.IdentityOTPChoiceScreen
import com.backbase.android.uitest.screen.identity.IdentityOTPInputScreen
import com.backbase.android.uitest.screen.identity.IdentityWelcomeBackPasscodeScreen
import com.backbase.android.uitest.screen.identity.IdentityWelcomeBackScreen
import com.backbase.android.uitest.screen.identity.identityCompleteScreen
import com.backbase.android.uitest.screen.identity.identityPasscodeScreen
import com.backbase.android.uitest.screen.identity.identityUsernameScreen
import com.backbase.android.uitest.screen.moremenu.AvatarScreen
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.authentication.common.IdentityBaseTest
import org.junit.After
import org.junit.Test

class SetANewPasscodeAfterIdentityVerificationViaOTP : IdentityBaseTest() {

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun set_a_new_passcode_after_identity_verification_via_otp() = run {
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
        }

        step("Set a new passcode") {
            identityPasscodeScreen {
                enterPasscode(userCredentials.passcode)
                confirmPasscode(userCredentials.passcode)
            }

            identityCompleteScreen {
                waitForDisplay()
                tapContinueButton()
            }

            IdentityWelcomeBackScreen {
                screenIsDisplayed()
            }
        }
    }
}