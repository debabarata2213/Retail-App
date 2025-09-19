package com.backbase.modelbank.retailbankingapp.tests.family_banking.child_app_registration.child_can_register_a_new_device_using_a_qrcode

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.common.ignoreAuthentication
import com.backbase.android.uitest.screen.identity.IdentityQrCodeDisplayScreen
import com.backbase.android.uitest.screen.identity.identityUsernameScreen
import com.backbase.modelbank.retailbankingapp.RetailActivity
import com.backbase.modelbank.retailbankingapp.screen.locale_selector.LocaleSelectorScreen
import com.backbase.modelbank.retailbankingapp.screen.self_enrollment.SelfEnrollmentScreen
import com.backbase.modelbank.retailbankingapp.tests.authentication.common.IdentityBaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Test

@Tag("Family Banking")
@TestMapping(
    journey = "Family Banking",
    feature = "Child App Registration",
    subfeature = "Child Can Register A New Device Using a QR Code",
)
class ChildCanRegisterANewDeviceUsingAQRCode : IdentityBaseTest() {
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
    fun givenChildAppRegistrationFlow_whenStarted_shouldDisplayQrcode() =
        run {
            step("launch child flow qr code") {
                identityUsernameScreen {
                    tapOnQrCodeRegistrationButton()
                }

                IdentityQrCodeDisplayScreen {
                    waitForDisplay()
                    isQrCodeVisible()
                    areTitleAndSubtitleTextVisible()
                    tapCancelIcon()
                }
            }
        }
}