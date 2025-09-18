package com.backbase.android.uitest.screen.accounts_statements

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.matcher.ViewMatchers.hasDescendant
import androidx.test.espresso.matcher.ViewMatchers.hasSibling
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.backbase.android.uitest.screen.common.clickOnViewWithId
import com.backbase.android.uitest.screen.common.swipeUp
import com.backbase.android.uitest.screen.common.tapOnlyEnabledElement
import com.backbase.android.uitest.screen.common.waitForView
import org.hamcrest.Matchers.allOf
import java.util.concurrent.TimeUnit
import com.backbase.android.retail.accountstatements.R as accountStatementsR

/**
 * `AccountsAndStatementsJourney` accounts statements filter screen related robot methods.
 *
 * Note: Check methods `GenericRobotInteractions.kt` to fetch common UI test functions.
 */

fun accountsStatementsFilterScreen(
    func: AccountsStatementsFilterScreenRobot.() -> Unit
) = AccountsStatementsFilterScreenRobot().apply {
    func()
}

class AccountsStatementsFilterScreenRobot {

    fun filterByStatementType(statementType: String) {
        waitForView(
            accountStatementsR.id.accountStatementJourney_filterScreen_statements_name,
            screenTimeoutView,
            TimeUnit.SECONDS
        )
        swipeUp(accountStatementsR.id.accountStatementJourney_filterScreen_nestedScrollView)
        onView(
            allOf(
                withId(accountStatementsR.id.accountStatementJourney_filterScreen_statements_switch),
                hasSibling(
                    hasDescendant(
                        allOf(
                            withText(statementType),
                            withId(accountStatementsR.id.accountStatementJourney_filterScreen_statements_name)
                        )
                    )
                )
            )
        ).perform(tapOnlyEnabledElement())
        tapApplyFilters()
    }

    private fun tapApplyFilters() {
        clickOnViewWithId(accountStatementsR.id.accountStatementJourney_filterScreen_applyFiltersButton)
    }

    companion object {
        const val screenTimeoutView = 10 // in seconds
    }
}