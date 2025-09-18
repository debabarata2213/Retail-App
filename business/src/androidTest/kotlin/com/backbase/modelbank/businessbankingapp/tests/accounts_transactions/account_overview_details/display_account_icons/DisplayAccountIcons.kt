package com.backbase.modelbank.businessbankingapp.tests.accounts_transactions.account_overview_details.display_account_icons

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
    subfeature = "Display Account Icons"
)
class DisplayAccountIcons : BaseTest() {

    @Before
    fun setup() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    fun account_overview_details_display_account_icons() = run {
        step("tap first account to check if the account icon displayed") {
            AccountsScreen {
                tapOnFirstAccount()
            }
            AccountsTransactionsScreen {
                tapDetailsButton()
            }
            AccountsDetailScreen {
                assertIfAccountsDetailScreenIsDisplayed()
                assertAccountIconIsDisplayed()
            }
        }
    }
}