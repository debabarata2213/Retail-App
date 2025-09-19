package com.backbase.android.uitest.screen.accounts_statements

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.backbase.android.uitest.screen.common.clickOnViewWithId
import com.backbase.android.uitest.screen.common.getFirstMatchedElementFrom
import com.backbase.android.uitest.screen.common.viewWithIdIsDisplayed
import com.backbase.android.uitest.screen.common.viewWithIndexHasStringText
import com.backbase.android.uitest.screen.common.waitForView
import java.util.concurrent.TimeUnit
import com.backbase.android.retail.accountstatements.R as accountStatementsR

/**
 * `AccountsAndStatementsJourney` accounts statements screen related robot methods.
 *
 * Note: Check methods `GenericRobotInteractions.kt` to fetch common UI test functions.
 */

fun accountsStatementsScreen(
    func: AccountsStatementsScreenRobot.() -> Unit
) = AccountsStatementsScreenRobot().apply {
    func()
}

class AccountsStatementsScreenRobot {

    private val accountStatementsRecyclerView =
        withId(accountStatementsR.id.accountStatementJourney_listScreen_recyclerView)

    fun tapFirstStatement() {
        waitForView(
            accountStatementsR.id.accountStatementJourney_listScreen_recyclerView,
            viewDisplayTimeout,
            TimeUnit.SECONDS
        )
        onView(getFirstMatchedElementFrom(accountStatementsRecyclerView)).perform(click())
    }

    fun assertAccountsStatementsIsDisplayed() {
        waitForView(
            accountStatementsR.id.accountStatementJourney_listScreen_recyclerView,
            viewDisplayTimeout,
            TimeUnit.SECONDS
        )
        viewWithIdIsDisplayed(accountStatementsR.id.accountStatementJourney_listScreen_recyclerView)
    }

    fun checkPdfImageIsDisplayed() {
        waitForView(accountStatementsR.id.pdfImageView, viewDisplayTimeout, TimeUnit.SECONDS)
        viewWithIdIsDisplayed(accountStatementsR.id.pdfImageView)
    }

    fun tapFilterButton() {
        waitForView(
            accountStatementsR.id.accountStatementJourney_listScreen_filterMenuButton,
            viewDisplayTimeout,
            TimeUnit.SECONDS
        )
        clickOnViewWithId(accountStatementsR.id.accountStatementJourney_listScreen_filterMenuButton)
    }

    fun checkFilteredStatementIsDisplayed(statementType: String, position: Int) {
        waitForView(accountStatementsR.id.textViewCategory, viewDisplayTimeout, TimeUnit.SECONDS)
        Thread.sleep(1000)
        viewWithIndexHasStringText(accountStatementsR.id.textViewCategory, position, statementType)
    }

    private companion object {
        const val viewDisplayTimeout = 30 // in seconds
    }
}