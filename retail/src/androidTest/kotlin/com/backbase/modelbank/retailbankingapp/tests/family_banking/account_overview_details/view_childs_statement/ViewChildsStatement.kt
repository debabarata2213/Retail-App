package com.backbase.modelbank.retailbankingapp.tests.family_banking.account_overview_details.view_childs_statement

import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.accounts_statements.AccountsStatementScreen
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
    subfeature = "View Childs Statement"
)
class ViewChildsStatement : BaseTest() {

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
    fun account_overview_details_view_childs_statements() = run {
        step("Checking if child statements is displayed") {
            DashboardScreen {
                validateAccountsTileForFamilyBankIsDisplayed()
                tapOnFirstAccount()
                validateAccountDetailIsOpened()
            }

            AccountsTransactionsScreen {
                tapStatementsButton()
            }

            AccountsStatementScreen {
                assertAccountsStatementsIsDisplayed()
                tapFirstStatement()
                checkPdfImageIsDisplayed()
            }
        }
    }
}