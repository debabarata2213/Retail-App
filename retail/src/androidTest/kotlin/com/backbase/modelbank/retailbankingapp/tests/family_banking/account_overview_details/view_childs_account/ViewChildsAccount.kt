package com.backbase.modelbank.retailbankingapp.tests.family_banking.account_overview_details.view_childs_account

import com.backbase.android.uitest.screen.account_and_transactions.AccountsData
import com.backbase.android.uitest.screen.account_and_transactions.AccountsDetailScreen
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
    feature = "Account Overview Details",
    subfeature = "View Childs Account"
)
class ViewChildsAccount : BaseTest() {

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
    fun account_overview_details_view_child_account() = run {
        step("Checking if child account details is displayed") {
            DashboardScreen {
                validateAccountsTileForFamilyBankIsDisplayed()
                AccountsData.accountName = getFirstAccountName()
                AccountsData.runningBalance = getBalanceOfTheFirstAccount()
                tapOnFirstAccount()
                validateAccountDetailIsOpened()
            }

            AccountsTransactionsScreen {
                assertTransactionViewIsDisplayed()
                tapDetailsButton()
            }

            AccountsDetailScreen {
                assertIfAccountsDetailScreenIsDisplayed()
                checkIfAccountNumberIsMasked()
                verifyShareButtonIsDisplayed()
                assertAccountNameIsDisplayed(AccountsData.accountName)
                verifyBalanceIsDisplayed(AccountsData.runningBalance)
            }
        }
    }
}