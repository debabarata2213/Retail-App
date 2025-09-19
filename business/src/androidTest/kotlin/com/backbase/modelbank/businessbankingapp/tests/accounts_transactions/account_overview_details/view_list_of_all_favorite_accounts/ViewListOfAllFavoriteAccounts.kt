package com.backbase.modelbank.businessbankingapp.tests.accounts_transactions.account_overview_details.view_list_of_all_favorite_accounts

import com.backbase.android.uitest.screen.account_and_transactions.AccountsFavoritesScreenRetail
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
    subfeature = "View List Of All Favorite Accounts"
)
class ViewListOfAllFavoriteAccounts : BaseTest() {

    @Before
    fun setup() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
    }

    @Test
    fun account_overview_details_view_list_of_all_favorite_accounts() = run {
        step("Check favorite accounts list displayed") {
            AccountsScreen {
                if (checkIfFavoriteListShowAllButtonIsDisplayed()) {
                    AccountsScreen {
                        tapOnFavoriteShowAllButton()
                    }
                    AccountsFavoritesScreenRetail {
                        validateFavoriteListLoadedCompletely()
                    }
                } else {
                    AccountsScreen {
                        tapOnFirstAccount()
                    }
                    AccountsTransactionsScreen {
                        tapOnFavoriteIcon()
                        pressBack()
                    }
                    AccountsScreen {
                        tapOnFavoriteShowAllButton()
                    }
                    AccountsFavoritesScreenRetail {
                        validateFavoriteListLoadedCompletely()
                        tapOnFirstAccount()
                    }
                    AccountsTransactionsScreen {
                        tapOnFavoriteIcon()
                    }
                }
            }
        }
    }
}