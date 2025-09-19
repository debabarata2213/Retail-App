package com.backbase.modelbank.retailbankingapp.tests.tailored_value_proposition

import android.os.Build
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.rule.GrantPermissionRule
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.RetailActivity
import com.backbase.modelbank.retailbankingapp.RetailApplication
import com.backbase.modelbank.retailbankingapp.screen.locale_selector.LocaleSelectorScreen
import com.backbase.modelbank.retailbankingapp.screen.self_enrollment.SelfEnrollmentScreen
import com.backbase.modelbank.retailbankingapp.tests.common.ScreenRecordingRuleChain
import com.backbase.modelbank.retailbankingapp.tests.common.ScreenShotRuleChain
import com.backbase.modelbank.retailbankingapp.tests.common.getUserContent
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.rules.RuleChain

class TvpFlowTest: TestCase() {

    private val context = InstrumentationRegistry.getInstrumentation().context
    val userData = getUserContent(context, "identityAuthenticationCredentials.json")

    @get:Rule
    val screenRecordingRule: RuleChain = ScreenRecordingRuleChain()

    @get:Rule
    val mRuntimePermissionRule: GrantPermissionRule =
        if (Build.VERSION.SDK_INT >= 33) {
            GrantPermissionRule.grant(
                android.Manifest.permission.WRITE_EXTERNAL_STORAGE,
                android.Manifest.permission.POST_NOTIFICATIONS,
                android.Manifest.permission.ACCESS_FINE_LOCATION
            )

        } else {
            GrantPermissionRule.grant(
                android.Manifest.permission.WRITE_EXTERNAL_STORAGE,
                android.Manifest.permission.ACCESS_FINE_LOCATION
            )
        }

    @get:Rule
    val screenShotRule: RuleChain = ScreenShotRuleChain()

    @get:Rule
    val appInitializationRule = RetailApplication.InitializationRule()

    @Before
    fun setUp() {
        application(appInitializationRule) {
            launch<RetailActivity>()
            LocaleSelectorScreen {
                tapOnContinue()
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
    fun test_givenUserHasFamilyPlan_whenUserLoggedIn_thenDashboardTilesAndNavigationShouldDisplayedBasedOnFamilyPlan() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.usernameFamily,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Checking tiles for user which has family plan") {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
            }
        }
        step("Checking accounts") {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
            }
        }

        step("Checking navigation items") {
            MainBottomMenuScreen {
                checkIfBottomItemWithNameDisplayed("Home")
                checkIfBottomItemWithNameDisplayed("Move Money")
                checkIfBottomItemWithNameDisplayed("Accounts")
                checkIfBottomItemWithNameDisplayed("Cards")

            }
        }
    }

    @Test
    fun test_givenUserHasYoungProfessionalPlan_whenUserLoggedIn_thenDashboardTilesAndNavigationShouldDisplayedBasedOnYoungProfessionalPlan() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.usernameYoung,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Checking tiles for user which has young professional plan") {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
            }
        }
        step("Checking accounts") {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
            }
        }
        step("Checking navigation items") {
            MainBottomMenuScreen {
                checkIfBottomItemWithNameDisplayed("Home")
                checkIfBottomItemWithNameDisplayed("Cards")
                checkIfBottomItemWithNameDisplayed("Move Money")
                checkIfBottomItemWithNameDisplayed("Accounts")
            }
        }
    }

    @Test
    fun test_givenUserHasAffluentPlan_whenUserLoggedIn_thenDashboardTilesAndNavigationShouldDisplayedBasedOnAffluentPlan() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.usernameAffluent,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Checking tiles for user which has affluent plan") {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
            }
        }
        step("Checking accounts") {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
            }
        }
        step("Checking navigation items") {
            MainBottomMenuScreen {
                checkIfBottomItemWithNameDisplayed("Home")
                checkIfBottomItemWithNameDisplayed("Investing")
                checkIfBottomItemWithNameDisplayed("Move Money")
                checkIfBottomItemWithNameDisplayed("Accounts")
            }
        }
    }

    @Test
    fun test_givenUserHasSuperPlan_whenUserLoggedIn_thenDashboardTilesAndNavigationShouldDisplayedBasedOnSuperPlan() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.usernameSuper,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Checking tiles for user which has super plan") {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
            }
        }
        step("Checking accounts") {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
            }
        }
        step("Checking navigation items") {
            MainBottomMenuScreen {
                checkIfBottomItemWithNameDisplayed("Home")
                checkIfBottomItemWithNameDisplayed("Move Money")
                checkIfBottomItemWithNameDisplayed("Accounts")
                checkIfBottomItemWithNameDisplayed("Family")
                checkIfBottomItemWithNameDisplayed("Investing")
            }
        }
    }
}