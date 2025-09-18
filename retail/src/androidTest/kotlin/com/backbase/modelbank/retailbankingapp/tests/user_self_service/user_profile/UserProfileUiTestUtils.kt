package com.backbase.modelbank.retailbankingapp.tests.user_self_service.user_profile

import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.android.uitest.screen.common.IdlingResourceRule
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.identity.IdentityPasscodeScreen
import com.backbase.android.uitest.screen.moremenu.AvatarScreen
import com.backbase.android.uitest.screen.settings.SettingsScreen
import com.backbase.android.uitest.screen.userprofile.personalinformation.UserProfileAddressModel
import com.backbase.android.uitest.screen.userprofile.personalinformation.UserProfileAddressScreen
import com.backbase.android.uitest.screen.userprofile.personalinformation.UserProfileScreen


object UserProfileUiTestUtils {
    private val originalAddress = UserProfileAddressModel(
        "Fake Street 1234",
        "Fake Street 123",
        "",
        "Boston",
        "WY",
        "022"
    )

    fun setup(
        appInitializationRule: IdlingResourceRule
    ) {
        application(appInitializationRule) {
            TopBar {
                clickOnAvatar()
            }
            AvatarScreen {
                openProfileAndSecurity()
            }
        }
    }

    fun setupForChildInParentSpace(
        appInitializationRule: IdlingResourceRule
    ) {
        application(appInitializationRule) {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
            }
        }
    }

    fun launchUserProfile() {
        SettingsScreen {
            openUserProfile()
        }
        UserProfileScreen {
            checkIfUserProfileIsDisplayed()
        }
    }

    fun setOriginalAddress(passcode: String) {
        // With only a single address, it's not possible to add and delete
        UserProfileScreen {
            editLastPostalAddress()
        }

        UserProfileAddressScreen {
            submit(
                originalAddress,
                "Home",
                true
            )
        }

        IdentityPasscodeScreen {
            enterPasscodeForTransaction(passcode)
        }

        UserProfileScreen {
            isAddressVisible(originalAddress, "Home", true)
        }
    }
}
