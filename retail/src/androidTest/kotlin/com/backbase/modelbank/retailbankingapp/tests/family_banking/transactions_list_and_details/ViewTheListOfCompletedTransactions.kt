package com.backbase.modelbank.retailbankingapp.tests.family_banking.transactions_list_and_details

import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.households.ParticipantListScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Family Banking")
@TestMapping(
    journey = "Family Banking",
    feature = "Transactions List And Details",
    subfeature = "View The List Of Completed Transactions"
)
class ViewTheListOfCompletedTransactions : BaseTest() {

    @Before
    override fun launchApp() {
        userName = userData.usernameFamily
        super.launchApp()

        application(appInitializationRule) {
            MainBottomMenuScreen {
                openTab(R.id.retailAccountsTab)
            }
            TopBar {
                openFamily()
            }
            ParticipantListScreen {
                tapOnFirstAccount()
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
    fun transactions_list_and_details_view_the_list_of_completed_transactions() = run {
        step("Checking the list of completed transactions of child account") {
            DashboardScreen {
                validateAccountsTileForFamilyBankIsDisplayed()
                tapOnFirstAccount()
                validateAccountDetailIsOpened()
            }

            AccountsTransactionsScreen {
                checkCompletedTransactionViewDisplayed()
            }
        }
    }
}