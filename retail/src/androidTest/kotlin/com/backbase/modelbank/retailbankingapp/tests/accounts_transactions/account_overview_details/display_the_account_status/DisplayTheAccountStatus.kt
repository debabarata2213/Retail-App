package com.backbase.modelbank.retailbankingapp.tests.accounts_transactions.account_overview_details.display_the_account_status

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Accounts Transactions")
@TestMapping(
    journey = "Accounts Transactions",
    feature = "Account Overview Details",
    subfeature = "Display The Account Status"
)
class DisplayTheAccountStatus : BaseTest() {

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
    fun account_overview_details_display_the_account_status() = run {
        step("check the inactive and closed account statuses") {
            AccountsScreen {
                assertIfAccountsScreenIsDisplayed()
                checkAccountsListHasAccountStatus("Inactive")
                tapOnFirstAccountByStatus("Inactive")
            }

            AccountsTransactionsScreen {
                checkAccountStatusBadgeIsDisplayed("Inactive")
                tapBackButton()
            }

            AccountsScreen {
                assertIfAccountsScreenIsDisplayed()
                checkAccountsListHasAccountStatus("Closed")
                tapOnFirstAccountByStatus("Closed")
            }

            AccountsTransactionsScreen {
                checkAccountStatusBadgeIsDisplayed("Closed")
            }
        }
    }
}