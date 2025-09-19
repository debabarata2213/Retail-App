package com.backbase.android.uitest.screen.account_and_transactions

import android.view.View
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isDialog
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.NoMatchingViewException
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.backbase.android.design.badge.Badge
import com.backbase.android.design.button.ButtonGroup
import com.backbase.android.retail.journey.accounts_and_transactions.R
import com.backbase.android.retail.journey.test.view.withIndex
import com.backbase.android.uitest.screen.common.KViewsExtension.checkCondition
import com.backbase.android.uitest.screen.common.clickOnViewWithPosition
import com.backbase.android.uitest.screen.common.getText
import com.backbase.android.uitest.screen.common.waitForView
import io.github.kakaocup.kakao.chipgroup.KChipGroup
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import java.util.concurrent.TimeUnit

object AccountsTransactionsScreen : Screen<AccountsTransactionsScreen>() {
    init {
        assertTransactionViewIsDisplayed()
    }

    private val payLoanButton = KButton {
        withId(R.id.text_bellow)
        withText("Pay Loan")
    }

    private val loanAdvanceButton = KButton {
        withId(R.id.text_bellow)
        withText("Loan Advance")
    }

    private val transferButton = KButton { withTag("qab-0") }
    private val secondButton = KButton { withTag("qab-1") }
    private val detailsButton = KView {
        withId(R.id.icon_frame)
        withSibling {
            withText(R.string.accountsAndTransactions_transactions_labels_details)
            withId(R.id.text_bellow)
        }
    }
    private val unlinkButton = KView {
        withId(R.id.icon_frame)
        withSibling {
            withText(R.string.accountsAndTransactions_transactions_labels_unlink)
            withId(R.id.text_bellow)
        }
    }
    private val unlinkButtonFromDialog = KButton {
        withText("Unlink")
        isDialog()
    }
    private val exportButtonFromToolbar = KView {
        withId(R.id.icon_frame)
        withSibling {
            withText(R.string.accountsAndTransactions_transactions_labels_headerButton_exportTransactions)
            withId(R.id.text_bellow)
        }
    }
    private val statementsButtonFromToolbar = KView {
        withId(R.id.icon_frame)
        withSibling {
            withText(R.string.accountsAndTransactions_transactions_labels_statements)
            withId(R.id.text_bellow)
        }
    }
    private val thirdButton = KButton { withTag("qab-2") }
    private val moreButton = KButton { withTag(ButtonGroup.GROUP_BUTTON_MORE_BUTTON_TAG) }
    private val statementsButton =
        KButton { withText(R.string.accountsAndTransactions_transactions_labels_statements) }
    private val exportButton =
        KButton { withText(R.string.accountsAndTransactions_transactions_labels_headerButton_exportTransactions) }
    private val favoriteIcon = KImageView { withId(R.id.menu_favorite) }
    private val searchIcon = KImageView { withId(R.id.menu_search) }
    private val backIcon =
        KButton { withContentDescription(R.string.abc_action_bar_up_description) }
    private val searchField =
        KEditText { withId(R.id.accountsAndTransactionsJourney_transactionsSearchScreen_searchBar) }
    private val filterChips =
        KChipGroup { withId(R.id.accountsAndTransactionsJourney_transactionsSearchScreen_filterChips) }
    private val completedTransactionTitle = KView { withId(R.id.accountsAndTransactionsJourney_listHeader_text)}
    private val quickActionButtons = KView { withId(R.id.accountsAndTransactionsJourney_transactionsScreen_buttonGroup) }
    private val accountsSummaryView = KView { withId(R.id.transactionsJourney_summaryStackView) }

    private val transactionRecyclerView = KRecyclerView(
        builder = { withId(R.id.accountsAndTransactionsJourney_transactionsScreen_listView) },
        itemTypeBuilder = { itemType(AccountsTransactionsScreen::Item) }
    )

    private val searchListView = KRecyclerView(
        builder = { withId(R.id.accountsAndTransactionsJourney_transactionsSearchScreen_transactionsListView) },
        itemTypeBuilder = { itemType(AccountsTransactionsScreen::Item) }
    )

    internal class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val transactionName: KTextView =
            KTextView(parent) { withId(R.id.backbaseRetail_transactionView_name) }
        val runningBalance: KTextView =
            KTextView(parent) { withId(R.id.backbaseRetail_transactionView_runningBalance) }
    }

    fun tapPayLoanButton() {
        payLoanButton.click()
    }

    fun tapLoanAdvanceButton() {
        loanAdvanceButton.click()
    }

    fun tapFirstTransaction() {
        waitForView(R.id.backbaseRetail_transactionView_name, 5, TimeUnit.SECONDS)
        clickOnViewWithPosition(R.id.backbaseRetail_transactionView_name, 0)
    }

    fun checkCompletedTransactionViewDisplayed() {
        completedTransactionTitle.isDisplayed()
        transactionRecyclerView {
            isDisplayed()
        }
    }

    fun assertTransactionViewContainsTransaction() {
        transactionRecyclerView {
            isDisplayed()

            childWith<Item> {
                withId(R.id.backbaseRetail_transactionView_name)
                isDisplayed()
            }
        }
    }

    fun selectChipFilter(filterType: String) {
        filterChips.selectChip(filterType)
    }

    fun tapDetailsButton() {
        quickActionButtons.isDisplayed()

        if (checkIfDetailButtonDisplayedOnTransactionScreen()) {
            detailsButton.click()
        } else {
            moreButton.click()
            detailsButton.click()
        }
    }

    fun tapOnUnlinkButton() {
        if (checkIfUnlinkButtonDisplayedOnTransactionScreen()) {
            unlinkButton.click()
        } else {
            moreButton.click()
            unlinkButton.click()
        }
    }

    fun tapOnUnlinkButtonFromAlert() {
        unlinkButtonFromDialog {
            isDisplayed()
            click()
        }
    }

    fun tapOnMoreQuickActions() {
        moreButton.click()
    }

    fun tapDetailsButtonOnLoanAccount() {
        if (checkIfDetailButtonDisplayedOnTransactionScreen()) {
            detailsButton.click()
        } else {
            moreButton.click()
            detailsButton.click()
        }
    }

    fun tapExportButton() {
        tapOnMoreQuickActions()
        exportButton.click()
    }

    fun tapExportButtonFromQuickActions() {
        quickActionButtons.isDisplayed()
        exportButtonFromToolbar.click()
    }

    fun tapStatementsButtonFromQuickActions() {
        quickActionButtons.isDisplayed()
        statementsButtonFromToolbar.click()
    }

    fun tapStatementsButton() {
        if (statementsButtonFromToolbar.checkCondition { isDisplayed() }) {
            statementsButtonFromToolbar.click()
        } else {
            tapOnMoreQuickActions()
            statementsButton {
                isDisplayed()
                click()
            }
        }
    }

    fun swipeTransactionsUp() {
        transactionRecyclerView.swipeUp()
    }

    fun assertSearchOlderTransactionsTextIsShown() {
        KView { withText("Search older transactions") }.isDisplayed()
    }

    fun assertThatLoanDetailViewIsDisplayed() {
        accountsSummaryView {
            isDisplayed()
        }
    }

    fun assertThatOwedAmountIsDisplayed() {
        KTextView { withText(com.backbase.android.retail.journey.accounts_and_transactions.R.string.accountsAndTransactions_parentLoan_progress_owedAmount_title) }.isDisplayed()
    }

    fun assertPartitioningDaysRangeIsShown() {
        KTextView { withText("Last 90 days") }.isDisplayed()
    }

    fun tapFirstButton() {
        transferButton.click()
    }

    fun tapSecondButton() {
        secondButton.click()
    }

    fun tapOnSearchIcon() {
        searchIcon.click()
    }

    fun tapOnFavoriteIcon() {
        favoriteIcon.click()
        idle(duration = 3000L)
    }

    fun tapBackButton() {
        backIcon.click()
    }

    fun fillSearchField(transaction: String) {
        searchField.typeText(transaction)
        closeSoftKeyboard()
    }

    fun checkIfSearchItemDisplayedAndClicked() {
        searchListView {
            childAt<Item>(position = 1) {
                isDisplayed()
                click()
            }
        }
    }

    fun assertTransactionViewIsDisplayed() {
        waitForView(R.id.accountsAndTransactionsJourney_transactionsScreen_listView, 10, TimeUnit.SECONDS)
    }

    fun checkTransactionByNameDisplayed(transactionName: String) {
        searchListView {
            firstChild<Item> {
                hasText(transactionName)
            }
        }
    }

    fun checkTransactionByAmountDisplayed(transactionAmount: String) {
        searchListView {
            firstChild<Item> {
                hasText(transactionAmount)
            }
        }
    }

    fun checkIfDetailButtonDisplayedOnTransactionScreen(): Boolean {
        return try {
            detailsButton.isDisplayed()
            true
        } catch (exception: NoMatchingViewException) {
            false
        }
    }

    private fun checkIfUnlinkButtonDisplayedOnTransactionScreen(): Boolean {
        return unlinkButton.checkCondition { isDisplayed() }
    }

    fun getFirstTransactionName(): String {
        return onView(
            withIndex(
                withId(R.id.backbaseRetail_transactionView_name),
                index = 0
            )
        ).getText()
    }

    fun getFirstTransactionCategoryName(): String {
        return onView(
            withIndex(
                withId(R.id.backbaseRetail_transactionView_subtitle),
                index = 0
            )
        ).getText()
    }

    fun getFirstTransactionAmount(): String {
        val amountWithCurrency = onView(
            withIndex(
                withId(R.id.backbaseRetail_transactionView_amount),
                index = 0
            )
        ).getText()

        // remove the currency sign
        val regex = """[+-]?\$([0-9]*[,]?[0-9]*[.]?[0-9]+)""".toRegex()
        val amountWithoutCurrency = regex.find(amountWithCurrency)

        return if (amountWithoutCurrency != null) {
            amountWithoutCurrency.groupValues[1]
        } else {
            ""
        }
    }

    fun getFirstTransactionRunningBalance(): String {
        val amountWithCurrency = onView(
            withIndex(
                withId(R.id.backbaseRetail_transactionView_runningBalance),
                index = 0
            )
        ).getText()

        // Remove both '+', '-' and currency signs if present
        return amountWithCurrency.replace(Regex("^[+-]?\\p{Sc}"), "")
    }

    fun checkAccountStatusBadgeIsDisplayed(status: String) {
        accountsSummaryView {
            isDisplayed()
            hasDescendant {
                isInstanceOf(Badge::class.java)
                withText(status)
            }
        }
    }
}