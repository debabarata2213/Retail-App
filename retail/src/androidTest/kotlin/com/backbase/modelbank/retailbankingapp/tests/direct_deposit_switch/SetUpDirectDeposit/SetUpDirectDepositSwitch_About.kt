package com.backbase.modelbank.retailbankingapp.tests.direct_deposit_switch.SetUpDirectDeposit

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.RetailActivity
import com.backbase.modelbank.retailbankingapp.screen.directDepositSwitch.aboutScreen
import com.backbase.modelbank.retailbankingapp.screen.directDepositSwitch.directDepositScreen
import com.backbase.modelbank.retailbankingapp.screen.directDepositSwitch.incentiveScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@Tag("Direct Deposit Switch")
@TestMapping(
    journey = "Direct Deposit Switch",
    feature = "Set up Direct Deposit",
    subfeature = "Setup Direct Deposit - About"
)
class SetUpDirectDepositSwitch_About : BaseTest() {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<RetailActivity>()

    @Before
    fun setUp() {
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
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
    fun validate_setup_direct_deposit_about_screen() = run {
        run {
            AccountsScreen {
                tapManageDDSButtonOnNeoNav()
            }
            incentiveScreen(composeTestRule) {
                assertIfIncentiveTitleIsDisplayed()
                tapSetUpDirectDepositButton()
            }
            directDepositScreen(composeTestRule) {
                assertIfDirectDepositTitleIsDisplayed()
                tapAboutButton()
            }
            aboutScreen(composeTestRule) {
                assertAboutScreenTitleIsDisplayed()
                tapDismiss()
            }
        }
    }
}