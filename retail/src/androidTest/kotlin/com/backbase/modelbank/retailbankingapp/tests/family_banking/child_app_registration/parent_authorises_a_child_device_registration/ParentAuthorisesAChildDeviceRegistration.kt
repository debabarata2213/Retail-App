package com.backbase.modelbank.retailbankingapp.tests.family_banking.child_app_registration.parent_authorises_a_child_device_registration

import androidx.test.uiautomator.By
import androidx.test.uiautomator.Until
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.common.ignoreAuthentication
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.households.ParticipantListScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.RetailActivity
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.screen.locale_selector.LocaleSelectorScreen
import com.backbase.modelbank.retailbankingapp.screen.self_enrollment.SelfEnrollmentScreen
import com.backbase.modelbank.retailbankingapp.tests.authentication.common.IdentityBaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Test

@Tag("Family Banking")
@TestMapping(
    journey = "Family Banking",
    feature = "Child App Registration",
    subfeature = "Parent Authorises A Child Device Registration",
)
class ParentAuthorisesAChildDeviceRegistration : IdentityBaseTest() {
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

                authenticate(
                    username = userCredentials.usernameFamily,
                    password = userCredentials.password,
                    passcode = userCredentials.passcode,
                )
            }
        }
    }

    @Test
    fun givenParent_clicksOnGetChildAppButton_shouldDisplayQrCodeCaptureScreen() =
        run {
            step("Parent flow to scan QR code for child app registration") {
                MainBottomMenuScreen {
                    openTab(R.id.retailAccountsTab)
                }
                TopBar {
                    openFamily()
                }
                ParticipantListScreen {
                    tapOnFirstAccount()
                }
                DashboardScreen {
                    validateQuickActionIsAvailable("Get child's app")
                    tapOnQuickActionGetChildApp()
                    device.uiDevice.wait(Until.hasObject(By.text("Scan code")), 20000)
                }
            }
        }
}