/**
 * Created by Backbase RnD BV on 01/07/2025.
 */
package com.backbase.modelbank.businessbankingapp.tests.common

import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.modelbank.businessbankingapp.tests.common.TransactionsScroll.OLDER_TRANSACTIONS_INTERVAL_MS
import com.backbase.modelbank.businessbankingapp.tests.common.TransactionsScroll.OLDER_TRANSACTIONS_TIMEOUT_MS
import com.backbase.modelbank.businessbankingapp.tests.common.TransactionsScroll.TEST_LOG_TAG
import com.backbase.modelbank.businessbankingapp.tests.common.TransactionsScroll.TRANSACTIONS_SWIPE_DELAY_MS
import com.kaspersky.kaspresso.testcases.core.testcontext.BaseTestContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

// This extension function cannot become an actual method of AccountsTransactionsScreen
// AccountsTransactionsScreen is in another module that does not depend on kaspresso
// This means that it cannot gain access to the test context.
// The test context is essential for the end of list view display assertion.
// Without the test context
fun AccountsTransactionsScreen.scrollToTheEndOfTransactionsList(
    testContext: BaseTestContext,
) {
    var isEndOfListViewShown = false
    var numPagesLeft = 100

    while (!isEndOfListViewShown && numPagesLeft > 0) {
        swipeTransactionsUp()
        try {
            testContext.flakySafely(
                timeoutMs = OLDER_TRANSACTIONS_TIMEOUT_MS,
                intervalMs = OLDER_TRANSACTIONS_INTERVAL_MS,
            ) {
                assertSearchOlderTransactionsTextIsShown()
            }
            isEndOfListViewShown = true
        } catch (_: Throwable) {
            testContext.testLogger.d(
                TEST_LOG_TAG,
                "$numPagesLeft pages left. End still not in sight"
            )
            runBlocking {
                delay(TRANSACTIONS_SWIPE_DELAY_MS)
            }
        }
        numPagesLeft--
    }
}

object TransactionsScroll {
    const val TEST_LOG_TAG = "TransactionsList"
    const val TRANSACTIONS_SWIPE_DELAY_MS = 500L
    const val OLDER_TRANSACTIONS_TIMEOUT_MS = 500L
    const val OLDER_TRANSACTIONS_INTERVAL_MS = 500L
}