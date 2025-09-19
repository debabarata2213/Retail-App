package com.backbase.modelbank.retailbankingapp.tests.authentication.mobile_login.brute_force_protection_on_passcode_failure

import androidx.test.platform.app.InstrumentationRegistry
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.common.ignoreAuthentication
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
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Test

@Tag("Authentication")
@TestMapping(
    journey = "Authentication",
    feature = "Mobile Login",
    subfeature = "Brute Force Protection On Passcode Failure",
)
class BruteForceProtectionOnPasscodeFailure : IdentityBaseTest() {

    private val userManagerHelper = UserManagerHelper(InstrumentationRegistry.getInstrumentation().context)

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
        userManagerHelper.setBruteForceLock(
            isUserLocked = false,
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
    fun brute_force_protection_on_passcode_failure() = run {
        step("Logout") {
            TopBar {
                clickOnAvatar()
            }

            AvatarScreen {
                clickLogoutButton()
            }
        }

        step("Open passcode screen") {
            IdentityWelcomeBackScreen {
                loginWithPasscode()
            }
        }

        step("Enter incorrect passcode and validate messages shown to user") {
            IdentityWelcomeBackPasscodeScreen {
                enterPasscode(userCredentials.passcode.reversed())
                assertAndDismissAttemptsRemainingDialog(2)

                enterPasscode(userCredentials.passcode.reversed())
                assertAndDismissAttemptsRemainingDialog(1)

                enterPasscode(userCredentials.passcode.reversed())
                assertUserLockedDialogDisplayed()
            }
        }
    }
}