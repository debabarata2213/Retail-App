package com.backbase.modelbank.retailbankingapp.tests.accounts_transactions.favorite_unfavorite_an_account

import com.backbase.android.uitest.screen.account_and_transactions.AccountsData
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
    subfeature = "Favorite Unfavorite An Account"
)
class FavoriteUnfavoriteAnAccount : BaseTest() {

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
    fun account_overview_details_favorite_unfavorite_an_account() = run {
        step("Favorite / Unfavorite an account") {
            AccountsScreen {
                if (checkIfFavoriteListShowAllButtonIsDisplayed()) {
                    AccountsScreen {
                        tapOnFavoriteShowAllButton()
                    }
                    AccountsFavoritesScreenRetail {
                        validateFavoriteListLoadedCompletely()
                        AccountsData.accountName = getFirstAccountName()
                        tapOnFirstAccount()
                    }
                    AccountsTransactionsScreen {
                        tapOnFavoriteIcon()
                        tapBackButton()
                    }
                    AccountsFavoritesScreenRetail {
                        validateFavoriteListLoadedCompletely()
                        validateAccountWithNameIsNotMarkedAsFavorite(AccountsData.accountName)
                        pressBack()
                    }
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
                        validateAccountWithNameIsMarkedAsFavorite(AccountsData.accountName)
                    }
                } else {
                    AccountsScreen {
                        AccountsData.accountName = getFirstAccountName()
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
                        validateAccountWithNameIsMarkedAsFavorite(AccountsData.accountName)
                        tapOnFirstAccount()
                    }
                    AccountsTransactionsScreen {
                        tapOnFavoriteIcon()
                        tapBackButton()
                    }
                    AccountsFavoritesScreenRetail {
                        validateFavoriteListLoadedCompletely()
                        validateAccountWithNameIsNotMarkedAsFavorite(AccountsData.accountName)
                    }
                }
            }
        }
    }
}