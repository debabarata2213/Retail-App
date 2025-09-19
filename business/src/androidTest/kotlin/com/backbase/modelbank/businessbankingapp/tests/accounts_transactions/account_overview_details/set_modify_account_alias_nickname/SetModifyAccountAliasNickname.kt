package com.backbase.modelbank.businessbankingapp.tests.accounts_transactions.account_overview_details.set_modify_account_alias_nickname

import com.backbase.android.uitest.screen.account_and_transactions.AccountsDetailScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Account Transactions")
@TestMapping(
    journey = "Account Transactions",
    feature = "Account Overview Details",
    subfeature = "Set Modify Account Alias Nickname"
)
class SetModifyAccountAliasNickname : BaseTest() {

    private lateinit var initialAccountName: String

    @Before
    fun setup() {
        authorize()
        BottomHub {
            openAccountsHub()
        }
        initialAccountName = AccountsScreen.getFirstAccountName()
    }

    @Test
    fun account_overview_details_set_modify_account_alias_nickname() = run {
        step("open first account from account list") {
            AccountsScreen {
                tapOnFirstAccount()
            }
            AccountsTransactionsScreen {
                tapDetailsButton()
            }
        }

        step("edit account name assert if New Account Name exist") {
            val newAccountName = "New account name"

            AccountsDetailScreen {
                assertIfAccountsDetailScreenIsDisplayed()
                editTheAccountName(newAccountName)
                assertAccountNameIsDisplayed(newAccountName)
            }
        }
    }

    @After
    fun tearDown() = run {
        step("revert account name to original state") {
            AccountsDetailScreen {
                editTheAccountName(initialAccountName)
            }
        }
    }
}