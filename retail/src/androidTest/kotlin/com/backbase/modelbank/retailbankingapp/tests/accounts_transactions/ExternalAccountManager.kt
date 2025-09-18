package com.backbase.modelbank.retailbankingapp.tests.accounts_transactions

import com.backbase.android.uitest.screen.account_and_transactions.AccountsData
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen.assertIfAccountsScreenIsDisplayed
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.account_and_transactions.LinkExternalAccountsScreen
import io.qameta.allure.kotlin.Allure.step

object ExternalAccountManager {
    init {
        assertIfAccountsScreenIsDisplayed()
    }

    private var hasExternalAccount = false

    fun linkExternalAccountIfNeeded() {
        if(hasExternalAccount) {
            return
        } else if(AccountsScreen.accountsListHasExternalAccount()) {
            hasExternalAccount = true
            return
        }

        linkExternalAccount()
        hasExternalAccount = true
    }

    fun unlinkExternalAccountIfExist() {
        if(AccountsScreen.accountsListHasExternalAccount()) {
            unlinkExternalAccount()
            hasExternalAccount = false
        }
    }

    private fun linkExternalAccount() = run {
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

    private fun unlinkExternalAccount() = run {
        if(hasExternalAccount || AccountsScreen.accountsListHasExternalAccount()) {
            val accountName = AccountsScreen.getFirstExternalAccountName()

            step("select external account from the list") {
                AccountsScreen {
                    tapAccountWithName(accountName)
                }
            }

            step("unlink external account") {
                AccountsTransactionsScreen {
                    tapOnUnlinkButton()
                    tapOnUnlinkButtonFromAlert()
                }
            }

            step("assert if unlinked account not in the accounts list anymore") {
                AccountsScreen {
                    assertIfAccountsScreenIsDisplayed()
                    assertIfAccountByNameIsNotVisible(accountName)
                }
            }
        }
    }
}