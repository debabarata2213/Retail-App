package com.backbase.modelbank.retailbankingapp.tests.user_self_enrollment.device_registration.set_a_new_password_after_device_registration

import androidx.test.platform.app.InstrumentationRegistry
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.common.ignoreAuthentication
import com.backbase.android.uitest.screen.identity.IdentityUpdatePasswordScreen
import com.backbase.android.uitest.screen.identity.identityCompleteScreen
import com.backbase.android.uitest.screen.identity.identityPasscodeScreen
import com.backbase.android.uitest.screen.identity.identityUsernameScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.RetailActivity
import com.backbase.modelbank.retailbankingapp.screen.locale_selector.LocaleSelectorScreen
import com.backbase.modelbank.retailbankingapp.screen.self_enrollment.SelfEnrollmentScreen
import com.backbase.modelbank.retailbankingapp.tests.authentication.common.IdentityBaseTest
import com.backbase.modelbank.retailbankingapp.utils.UserManagerHelper
import com.backbase.modelbank.retailbankingapp.utils.UserManagerHelper.RequiredAction.UPDATE_PASSWORD
import org.junit.After
import org.junit.Test

class SetANewPasswordAfterDeviceRegistration : IdentityBaseTest() {

    private val userManagerHelper = UserManagerHelper(InstrumentationRegistry.getInstrumentation().context)

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }

        userManagerHelper.resetAllRequiredActions(
            userCredentials.username,
            employeeAdminUsername,
            userCredentials.password
        )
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
    fun set_a_new_password_after_device_registration() = run {
        step("Set Update Password required action for user") {
            userManagerHelper.setRequiredActions(
                listOf(UPDATE_PASSWORD),
                userCredentials.username,
                employeeAdminUsername,
                userCredentials.password
            )
        }

        step("Register with passcode") {
            identityUsernameScreen {
                waitForDisplay()
                enterUsername(userCredentials.username)
                enterPassword(userCredentials.password)
                submit()
            }

            identityPasscodeScreen {
                enterPasscode(userCredentials.passcode)
                confirmPasscode(userCredentials.passcode)
            }
        }

        step("Set a new password") {
            IdentityUpdatePasswordScreen {
                screenIsVisible()
                enterNewPassword(userCredentials.password)
                tapConfirmButton()
            }

            identityCompleteScreen {
                waitForDisplay()
                tapContinueButton()
            }
        }

        step("Verify main menu is displayed") {
            MainBottomMenuScreen {
                screenIsDisplayed()
            }
        }
    }
}