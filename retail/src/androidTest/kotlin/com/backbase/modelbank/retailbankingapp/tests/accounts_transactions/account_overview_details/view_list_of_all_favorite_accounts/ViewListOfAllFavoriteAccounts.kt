package com.backbase.modelbank.retailbankingapp.tests.accounts_transactions.account_overview_details.view_list_of_all_favorite_accounts

import com.backbase.android.uitest.screen.account_and_transactions.AccountsFavoritesScreenRetail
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
    subfeature = "View List Of All Favorite Accounts"
)
class ViewListOfAllFavoriteAccounts : BaseTest() {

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