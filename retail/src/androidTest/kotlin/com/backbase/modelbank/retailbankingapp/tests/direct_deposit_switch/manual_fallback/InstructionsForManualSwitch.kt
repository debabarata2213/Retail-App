package com.backbase.modelbank.retailbankingapp.tests.direct_deposit_switch.manual_fallback

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.RetailActivity
import com.backbase.modelbank.retailbankingapp.screen.directDepositSwitch.directDepositScreen
import com.backbase.modelbank.retailbankingapp.screen.directDepositSwitch.incentiveScreen
import com.backbase.modelbank.retailbankingapp.screen.directDepositSwitch.setupManualScreen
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
    feature = "Manual Fallback",
    subfeature = "Instructions for manual switch when user prefers it (or) when employer/payroll provider isn't searchable."
)
class InstructionsForManualSwitch: BaseTest() {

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
    fun direct_deposit_switch_manual_fallback_instructions_for_manual_switch_when_user_prefers_it() = run {
        AccountsScreen {
            tapManageDDSButtonOnNeoNav()
        }
        incentiveScreen(composeTestRule) {
            assertIfIncentiveTitleIsDisplayed()
            assertSetUpDirectDepositButtonIsDisplayed()
            tapSetUpDirectDepositButton()
        }
        directDepositScreen(composeTestRule) {
            assertIfDirectDepositTitleIsDisplayed()
            tapPreferToSetupManually()
        }
        setupManualScreen(composeTestRule) {
            assertSetupManualScreenTitleIsDisplayed()
            tapGoToAccountButton()
        }
        AccountsScreen {
            assertIfAccountsScreenIsDisplayed()
        }
    }
}