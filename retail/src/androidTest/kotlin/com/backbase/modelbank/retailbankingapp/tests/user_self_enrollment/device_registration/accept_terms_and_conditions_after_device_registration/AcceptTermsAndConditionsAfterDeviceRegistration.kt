package com.backbase.modelbank.retailbankingapp.tests.user_self_enrollment.device_registration.accept_terms_and_conditions_after_device_registration

import androidx.test.platform.app.InstrumentationRegistry
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.common.ignoreAuthentication
import com.backbase.android.uitest.screen.identity.IdentityTermsAndConditionsScreen
import com.backbase.android.uitest.screen.identity.identityCompleteScreen
import com.backbase.android.uitest.screen.identity.identityPasscodeScreen
import com.backbase.android.uitest.screen.identity.identityUsernameScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.RetailActivity
import com.backbase.modelbank.retailbankingapp.screen.locale_selector.LocaleSelectorScreen
import com.backbase.modelbank.retailbankingapp.screen.self_enrollment.SelfEnrollmentScreen
import com.backbase.modelbank.retailbankingapp.tests.authentication.common.IdentityBaseTest
import com.backbase.modelbank.retailbankingapp.utils.UserManagerHelper
import com.backbase.modelbank.retailbankingapp.utils.UserManagerHelper.RequiredAction.TERMS_AND_CONDITIONS
import org.junit.After
import org.junit.Test

class AcceptTermsAndConditionsAfterDeviceRegistration : IdentityBaseTest() {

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
    fun accept_terms_and_conditions_after_device_registration() = run {
        step("Set Terms And Conditions required action for user") {
            userManagerHelper.setRequiredActions(
                listOf(TERMS_AND_CONDITIONS),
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

        step("Accept terms and conditions") {
            IdentityTermsAndConditionsScreen {
                screenIsVisible()
                tapAcceptTermsAndConditionsCheckbox()
                tapSubmitButton()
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