package com.backbase.modelbank.retailbankingapp.tests.authentication.mobile_login.accept_updated_terms_and_conditions_after_login

import androidx.test.platform.app.InstrumentationRegistry
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.common.ignoreAuthentication
import com.backbase.android.uitest.screen.identity.IdentityTermsAndConditionsScreen
import com.backbase.android.uitest.screen.identity.IdentityWelcomeBackPasscodeScreen
import com.backbase.android.uitest.screen.identity.IdentityWelcomeBackScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.uitest.screen.moremenu.AvatarScreen
import com.backbase.modelbank.retailbankingapp.RetailActivity
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.screen.locale_selector.LocaleSelectorScreen
import com.backbase.modelbank.retailbankingapp.screen.self_enrollment.SelfEnrollmentScreen
import com.backbase.modelbank.retailbankingapp.tests.authentication.common.IdentityBaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import com.backbase.modelbank.retailbankingapp.utils.UserManagerHelper
import com.backbase.modelbank.retailbankingapp.utils.UserManagerHelper.RequiredAction.TERMS_AND_CONDITIONS
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Test

@Tag("Authentication")
@TestMapping(
    journey = "Authentication",
    feature = "Mobile Login",
    subfeature = "Accept Updated Terms And Conditions After Login",
)
class AcceptUpdatedTermsAndConditionsAfterLogin : IdentityBaseTest() {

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

                authenticate(
                    userCredentials.username,
                    password = userCredentials.password,
                    passcode = userCredentials.passcode
                )

                MainBottomMenuScreen {
                    screenIsDisplayed()
                }
            }
        }
    }

    @Test
    fun accept_updated_terms_and_conditions_after_login() = run {
        step("Set Terms And Conditions required action for user") {
            userManagerHelper.setRequiredActions(
                listOf(TERMS_AND_CONDITIONS),
                userCredentials.username,
                employeeAdminUsername,
                userCredentials.password
            )
        }

        step("Logout") {
            TopBar {
                clickOnAvatar()
            }

            AvatarScreen {
                clickLogoutButton()
            }
        }

        step("Login with passcode") {
            IdentityWelcomeBackScreen {
                loginWithPasscode()
            }

            IdentityWelcomeBackPasscodeScreen {
                enterPasscode(userCredentials.passcode)
            }
        }


        step("Accept updated terms and conditions") {
            IdentityTermsAndConditionsScreen {
                screenIsVisible()
                tapAcceptTermsAndConditionsCheckbox()
                tapSubmitButton()
            }
        }

        step("Verify main menu is displayed") {
            MainBottomMenuScreen {
                screenIsDisplayed()
            }
        }
    }
}