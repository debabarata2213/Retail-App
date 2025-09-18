package com.backbase.android.uitest.screen.account_and_transactions

import androidx.test.espresso.Espresso
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.matcher.ViewMatchers.*
import com.backbase.android.retail.journey.accounts_and_transactions.R
import com.backbase.android.retail.journey.test.hideKeyboard
import com.backbase.android.retail.journey.test.scrollToIfShown
import com.backbase.android.uitest.screen.common.clickOnViewWithText
import com.backbase.android.uitest.screen.common.viewHasText
import com.google.android.material.textfield.TextInputEditText
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import org.hamcrest.CoreMatchers.allOf
import org.hamcrest.Matchers
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.time.temporal.ChronoUnit

object AccountsTransactionSearchScreen : Screen<AccountsTransactionSearchScreen>() {

    private val searchBar = onView(
        allOf(
            supportsInputMethods(),
            isDescendantOfA(withId(R.id.accountsAndTransactionsJourney_transactionsSearchScreen_searchBar)),
        )
    )
    private val exportButton =
        KButton { withId(R.id.accountsAndTransactionsJourney_transactionsSearchScreen_exportButton) }
    private val filterAmountApplyButton =
        KButton { withId(R.id.accountsAndTransactionsJourney_transactionAmountFilterScreen_bottomButton) }
    private val filterBookingDateApplyButton =
        KButton { withId(R.id.accountsAndTransactionsJourney_transactionBookingDateFilterScreen_bottomButton) }
    private val transactionSearchStateView =
        KView { withId(R.id.accountsAndTransactionsJourney_transactionsSearchScreen_stateView) }
    private val transactionsList =
        KView { withId(R.id.accountsAndTransactionsJourney_transactionsSearchScreen_transactionsListView) }

    fun exportTransactions() {
        exportButton.click()
    }

    fun search(query: String) {
        searchBar.perform(typeText(query))
    }

    fun fillMinAmountField(minAmount: String) {
        fillAmountField(
            amount = minAmount,
            resourceId = R.id.accountsAndTransactionsJourney_transactionAmountFilterScreen_minAmountInput
        )
    }

    fun fillMaxAmountField(maxAmount: String) {
        fillAmountField(
            amount = maxAmount,
            resourceId = R.id.accountsAndTransactionsJourney_transactionAmountFilterScreen_maxAmountInput
        )
        hideKeyboard()
    }

    fun tapOnFilterAmountApplyButton() {
        filterAmountApplyButton.click()
    }

    private fun fillAmountField(amount: String, resourceId: Int) {
        Espresso.onView(
            Matchers.allOf(
                isAssignableFrom(TextInputEditText::class.java),
                isDescendantOfA(withId(resourceId))
            )
        ).perform(scrollToIfShown(), ViewActions.typeText(amount))
    }

    fun noSearchResultFoundViewDisplayed() {
        transactionSearchStateView.isDisplayed()
        viewHasText(
            R.id.accountsAndTransactionsJourney_transactionsSearchScreen_stateView,
            R.string.accountsAndTransactions_transactions_errors_noResults_title
        )
    }

    fun tapFilterAmount() {
        clickOnViewWithText(R.string.accountsAndTransactions_transactions_filters_amount_unselected)
    }

    fun tapFilterBookingDate() {
        KView { withText("Last 90 days") }.click()
    }

    fun assertBookingDates() {
        val formatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM)
        val today = LocalDate.now()
        val formattedToday = formatter.format(today)
        val lastPartitionDay = today.minus(90L, ChronoUnit.DAYS)
        val formattedLastPartitionDay = formatter.format(lastPartitionDay)
        KView { withText(formattedToday) }.isDisplayed()
        KView { withText(formattedLastPartitionDay) }.isDisplayed()
    }

    fun tapOnFilterBookingDateApplyButton() {
        filterBookingDateApplyButton.click()
    }

    fun searchResultVisible() {
        transactionsList.isDisplayed()
    }
}