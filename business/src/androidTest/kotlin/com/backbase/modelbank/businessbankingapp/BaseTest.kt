/*
 * Created by Backbase R&D B.V. on 09/08/2024.
 */
package com.backbase.modelbank.businessbankingapp

import android.Manifest
import android.os.Build
import androidx.test.espresso.intent.Intents
import androidx.test.platform.app.InstrumentationRegistry.getInstrumentation
import androidx.test.rule.GrantPermissionRule
import com.backbase.android.uitest.screen.TestData.User
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.overlays.OverlaysScreen
import com.backbase.modelbank.businessbankingapp.utils.getUserContent
import com.kaspersky.components.alluresupport.withForcedAllureSupport
import com.kaspersky.kaspresso.kaspresso.Kaspresso
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.android.uitest.screen.moremenu.moreMenuScreen
import com.backbase.modelbank.businessbankingapp.tests.common.UserDetails
import org.junit.After
import org.junit.Rule


open class BaseTest : TestCase(
    kaspressoBuilder = Kaspresso.Builder.withForcedAllureSupport()
) {

    @get:Rule
    val appInitializationRule = BusinessApplication.InitializationRule()

    @get:Rule
    val runtimePermissionRule: GrantPermissionRule =
        if (Build.VERSION.SDK_INT >= 33) {
            GrantPermissionRule.grant(
                Manifest.permission.WRITE_EXTERNAL_STORAGE,
                Manifest.permission.READ_EXTERNAL_STORAGE,
                Manifest.permission.POST_NOTIFICATIONS,
                Manifest.permission.ACCESS_FINE_LOCATION
            )

        } else {
            GrantPermissionRule.grant(
                Manifest.permission.WRITE_EXTERNAL_STORAGE,
                Manifest.permission.READ_EXTERNAL_STORAGE,
                Manifest.permission.ACCESS_FINE_LOCATION
            )
        }

    private val context = getInstrumentation().targetContext

    fun authorize(user: User = User.DUAL_APPROVAL_USER_2_UN) {
        Intents.init()
        application(appInitializationRule) {
            launch<BusinessActivity>()

            val userData = getUserContent(context, "credentials.json")
                .filter { it.user == user.toString() }

            authenticate(
                userData[0].details.username,
                userData[0].details.password,
                userData[0].details.passcode
            )
            chooseServiceAgreement(userData[0].details.serviceAgreement)
            OverlaysScreen {
                tapDismissBtnIfDisplayed()
            }
        }
    }

    fun logoutUser() {
        HeaderTab {
            tapOnAvatar()
        }
        moreMenuScreen {
            swipeToBottom()
            tapLogoutButton(R.string.bb_more_menu_item_title_logout)
            confirmLogout(R.string.bb_more_menu_dialog_button_logout)
        }
    }

    @After
    fun baseTestTearDown() {
        Intents.release()
        application(appInitializationRule) {
            resetAuthenticateBusiness()
        }
    }

    fun getUserDetails(user: User): UserDetails {
        val context = getInstrumentation().targetContext
        return getUserContent(context, "credentials.json")
            .filter { it.user == user.toString() }[0].details
    }
}