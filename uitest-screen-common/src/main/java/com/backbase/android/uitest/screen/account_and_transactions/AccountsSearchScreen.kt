package com.backbase.android.uitest.screen.account_and_transactions

import com.backbase.android.retail.journey.accounts_and_transactions.R
import com.backbase.android.uitest.screen.common.clickOnViewWithIdInIndex
import com.backbase.android.uitest.screen.common.enterValueToTextFieldWithId
import com.backbase.android.uitest.screen.common.viewWithIndexHasStringText
import com.backbase.android.uitest.screen.common.waitForView
import io.github.kakaocup.kakao.screen.Screen
import java.util.concurrent.TimeUnit

object AccountsSearchScreen : Screen<AccountsSearchScreen>() {
    fun searchAccount(accountName: String) {
        enterValueToTextFieldWithId(
            R.id.accountsAndTransactionsJourney_accountsSearchScreen_searchBar,
            accountName
        )
    }

    fun accountByNameIsDisplayed(accountName: String) {
        waitForView(
            R.id.accountsAndTransactionsJourney_accountsSearchScreen_accountsListView,
            2,
            TimeUnit.SECONDS
        )
        viewWithIndexHasStringText(
            R.id.accountsAndTransactionsJourney_accountsScreen_title,
            0,
            accountName
        )
    }

    fun tapOnFirstAccount() {
        clickOnViewWithIdInIndex(
            R.id.accountsAndTransactionsJourney_accountsSearchScreen_accountsListView,
            0
        )
    }
}