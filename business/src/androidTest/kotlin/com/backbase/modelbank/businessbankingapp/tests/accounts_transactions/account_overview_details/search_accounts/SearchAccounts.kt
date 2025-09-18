package com.backbase.modelbank.businessbankingapp.tests.accounts_transactions.account_overview_details.search_accounts

import com.backbase.android.uitest.screen.account_and_transactions.AccountsData
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsSearchScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Ignore
import org.junit.Test

@Tag("Account Transactions")
@TestMapping(
    journey = "Account Transactions",
    feature = "Account Overview Details",
    subfeature = "Search Accounts"
)
class SearchAccounts : BaseTest() {

    @Before
    fun setup() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    @Ignore("Disabled for now because of 2 visible view with the same id on the screen")
    fun account_overview_details_search_accounts() = run {
        step("Search for an account in the accounts list screen") {
            AccountsScreen {
                assertIfAccountsScreenIsDisplayed()
                AccountsData.accountName = getFirstAccountName()
                tapOnSearchIcon()
            }

            AccountsSearchScreen {
                searchAccount(AccountsData.accountName)
                accountByNameIsDisplayed(AccountsData.accountName)
                tapOnFirstAccount()
            }
        }
    }
}