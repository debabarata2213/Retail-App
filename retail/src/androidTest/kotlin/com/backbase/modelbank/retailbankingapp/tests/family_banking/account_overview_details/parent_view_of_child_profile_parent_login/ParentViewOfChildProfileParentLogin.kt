package com.backbase.modelbank.retailbankingapp.tests.family_banking.account_overview_details.parent_view_of_child_profile_parent_login

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.common.ignoreAuthentication
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.households.ParticipantListScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.uitest.screen.userprofile.userProfileScreen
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
    feature = "Account Overview & Details",
    subfeature = "Parent View Of Child Profile(Parent Login)",
)
class ParentViewOfChildProfileParentLogin : IdentityBaseTest() {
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

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun account_overview_details_parent_view_of_child_profile() =
        run {
            step("Navigate to family section") {
                MainBottomMenuScreen {
                    openTab(R.id.retailAccountsTab)
                }
                TopBar {
                    openFamily()
                }
            }

            step("Select child account from participant list") {
                ParticipantListScreen {
                    tapOnFirstAccount()
                }
            }

            step("Navigate to child's user profile") {
                DashboardScreen {
                    tapOnUserProfileMenuItem()
                }
            }

            step("Verify child's profile information") {
                userProfileScreen {
                    screenIsDisplayed()
                    isEmailVisible(
                        email = JUNIOR_EMAIL,
                        type = JUNIOR_EMAIL_TYPE,
                        isPrimary = true,
                    )
                    isPhoneNumberVisible(
                        phoneNumber = JUNIOR_PHONE_NUMBER,
                        type = JUNIOR_PHONE_NUMBER_TYPE,
                        isPrimary = true,
                    )
                    checkAddressCardIsDisplayed()
                    isAddressVisible(
                        address = JUNIOR_ADDRESS,
                        type = JUNIOR_ADDRESS_TYPE,
                        isPrimary = true,
                    )
                }
            }
        }

    companion object {
        private const val JUNIOR_EMAIL: String = "idmob-junior@wfuaymrt.mailosaur.net"
        private const val JUNIOR_EMAIL_TYPE: String = "Personal"
        private const val JUNIOR_PHONE_NUMBER_TYPE: String = "Mobile"
        private const val JUNIOR_PHONE_NUMBER: String = "441234567890"
        private const val JUNIOR_ADDRESS: String = "B1"
        private const val JUNIOR_ADDRESS_TYPE: String = "Home"
    }
}
