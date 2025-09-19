package com.backbase.modelbank.retailbankingapp.tests.accounts_transactions.link_delink_external_accounts.link_an_external_account_to_aggregate_balance_and_transactions

import com.backbase.android.uitest.screen.account_and_transactions.AccountsData
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.LinkExternalAccountsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.tests.accounts_transactions.ExternalAccountManager
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Ignore
import org.junit.Test

@Tag("Accounts Transactions")
@TestMapping(
    journey = "Accounts Transactions",
    feature = "Link Delink External Accounts",
    subfeature = "Link An External Account To Aggregate Balance And Transactions"
)
class LinkAnExternalAccountToAggregateBalanceAndTransactions : BaseTest() {

    @Before
    fun setUp() {
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
                ExternalAccountManager.unlinkExternalAccountIfExist()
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
    @Ignore("Skipped because of the rate limitation from Yodlee, there is a Maint already created for this")
    fun link_delink_external_accounts_link_an_external_account_to_aggregate_balance_and_transactions() = run {
        step("tap on link external account and assert if web view is loaded") {
            AccountsScreen {
                tapOnLinkToExternalAccountButton()
                assertIfExternalAccountWebViewIsDisplayed()
            }

            LinkExternalAccountsScreen {
                assertFinancialInstitutionWebViewLoaded()
            }
        }

        step("type financial institution name and select") {
            LinkExternalAccountsScreen {
                clickOnFinancialInstitutionSearchField()
                enterFinancialInstitutionName(AccountsData.financialInstitutionName)
                tapOnFinancialInstitution(AccountsData.financialInstitutionName)
            }
        }

        step("enter username/password and login") {
            LinkExternalAccountsScreen {
                enterUserName(AccountsData.financialInstitutionUsername)
                enterPassword(AccountsData.financialInstitutionPassword)
                tapOnLoginButton()
            }
        }

        step("select account to link and confirm") {
            LinkExternalAccountsScreen {
                selectAccountByName(AccountsData.checkingAccount)
                deselectAccountByNameIfSelected(AccountsData.creditAccount)
                deselectAccountByNameIfSelected(AccountsData.savingsAccount)
                tapOnContinueButton()
                tapOnConfirmAndContinueButton()
            }
        }

        step("assert if external account is linked and visible in the accounts list") {
            AccountsScreen {
                assertAccountsListHasExternalAccount()
            }
        }
    }
}