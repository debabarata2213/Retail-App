package com.backbase.modelbank.businessbankingapp.tests.accounts_transactions.account_overview_details.view_the_detailed_information_for_a_selected_account

import com.backbase.android.uitest.screen.account_and_transactions.AccountsDetailScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Account Transactions")
@TestMapping(
    journey = "Account Transactions",
    feature = "Account Overview Details",
    subfeature = "View The Detailed Information For A SelectedAccount"
)
class ViewTheDetailedInformationForASelectedAccount : BaseTest() {

    @Before
    fun setup() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    fun account_overview_details_view_the_detailed_information_for_a_selected_account() = run {
        step("Tapping on details button to display account details screen") {
            AccountsScreen {
                tapOnFirstAccount()
            }
            AccountsTransactionsScreen {
                tapDetailsButton()
            }
            AccountsDetailScreen {
                assertIfAccountsDetailScreenIsDisplayed()
            }
        }
    }
}