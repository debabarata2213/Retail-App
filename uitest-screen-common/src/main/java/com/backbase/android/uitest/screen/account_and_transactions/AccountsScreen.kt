package com.backbase.android.uitest.screen.account_and_transactions

import android.view.View
import android.widget.TextView
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.UiController
import androidx.test.espresso.ViewAction
import androidx.test.espresso.matcher.ViewMatchers.isAssignableFrom
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.backbase.android.retail.journey.accounts_and_transactions.R
import com.backbase.android.retail.journey.test.view.withIndex
import com.backbase.android.retail.journey.test.viewActions.ScrollWithoutScrollableParent
import com.backbase.android.uitest.screen.common.clickBypassConstraint
import com.backbase.android.uitest.screen.common.clickOnViewWithId
import com.backbase.android.uitest.screen.common.clickOnViewWithPosition
import com.backbase.android.uitest.screen.common.getText
import com.backbase.android.uitest.screen.common.textIsNotDisplayed
import com.backbase.android.uitest.screen.common.waitForView
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.swiperefresh.KSwipeRefreshLayout
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import org.hamcrest.Matchers.allOf
import java.util.concurrent.TimeUnit

object AccountsScreen : Screen<AccountsScreen>() {
    init {
        assertIfAccountsScreenIsDisplayed()
    }

    private val favoriteShowAllButton =
        KButton { withId(R.id.accountsJourney_accountsScreen_favorite_view_show_all_button) }

    private val accountsRecyclerView = KRecyclerView(
        builder = { withId(R.id.accountsAndTransactionsJourney_accountsScreen_productsListView) },
        itemTypeBuilder = { itemType(AccountsScreen::Item) }
    )

    private val editAccountRecyclerView = KRecyclerView(
        builder = { withId(R.id.accountsAndTransactionsJourney_editAccountsScreen_productsListView) },
        itemTypeBuilder = { itemType(AccountsScreen::Item) }
    )

    private val bottomSheetRecyclerView = KRecyclerView(
        //TODO: fix it- right now there is incorrect locator
//        builder = { withId(R.id.accountsAndTransactionsJourney_accountsScreen_bottomSheet_items) },
        builder = { withId(R.id.accountsTransactionsJourney_action_parentLoanOverview_to_quickActionsBottomSheet) },
        itemTypeBuilder = { itemType(AccountsScreen::Item) }
    )

    private val accountsScreenRefreshLayout = KSwipeRefreshLayout {
        withId(R.id.accountsJourney_accountsScreen_swipeRefreshLayout)
    }

    private val webView = KView { withId(R.id.external_account_parent) }

    private val linkExternalAccountButton = KView {
        withId(R.id.icon_frame)
        withSibling {
            withText(R.string.accountsAndTransactions_accounts_labels_connectExternalAccount)
            withId(R.id.text_bellow)
        }
    }

    internal class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val financialInstitutionName = KTextView(parent) { withId(R.id.accountsAndTransactionsJourney_accountsScreen_financialInstitutionName) }
        val accountNameTxt: KTextView =
            KTextView(parent) { withId(R.id.accountsAndTransactionsJourney_accountsScreen_title) }
        val accountVisibilityView: KView =
            KView(parent) { withId(R.id.accountsAndTransactionsJourney_editAccountsScreen_accountVisibility) }
    }

    fun checkAccountIsDisplayedWithName(accountName: String) {
        accountsRecyclerView {
            isDisplayed()
            childWith<Item> { withDescendant { containsText(accountName) } } perform {
                isDisplayed()
            }
        }
    }

    fun assertThatCurrentAccountsSectionTitleDisplayed() {
        accountsRecyclerView {
            isDisplayed()
            childWith<Item> {
                withId(R.id.accountsTransactionsJourney_listView_sectionHeader)
                withText(R.string.accountsAndTransactions_accounts_labels_section_title_currentAccounts)
            }
            perform {
                isDisplayed()
            }
        }
    }

    fun assertThatSavingAccountsSectionTitleDisplayed() {
        accountsRecyclerView {
            isDisplayed()
            childWith<Item> {
                withId(R.id.accountsTransactionsJourney_listView_sectionHeader)
                withText(R.string.accountsAndTransactions_accounts_labels_section_title_savingsAccounts)
            }
            perform {
                isDisplayed()
            }
        }
    }

    fun assertThatLoanAccountsSectionTitleDisplayed() {
        accountsRecyclerView {
            isDisplayed()
            childWith<Item> {
                withId(R.id.accountsTransactionsJourney_listView_sectionHeader)
                withText(R.string.accountsAndTransactions_accounts_labels_section_title_loans)
            }
            perform {
                isDisplayed()
            }
        }
    }

    fun assertThatInvestmentsAccountsSectionTitleDisplayed() {
        accountsRecyclerView {
            isDisplayed()
            childWith<Item> {
                withId(R.id.accountsTransactionsJourney_listView_sectionHeader)
                withText(R.string.accountsAndTransactions_accounts_labels_section_title_investmentAccounts)
            }
            perform {
                isDisplayed()
            }
        }
    }

    fun tapAccountWithName(accountName: String) {
        accountsRecyclerView {
            isDisplayed()
            childWith<Item> { withDescendant { withText(accountName) } } perform {
                click()
            }
        }
    }

    fun tapOnFirstAccount() {
        accountsRecyclerView {
            isDisplayed()
            childAt<Item>(position = 1) {
                perform {
                    click()
                }
            }
        }
    }

    fun tapOnFirstCurrentAccount() {
        val position = accountsRecyclerView.getPosition {
            withDescendant {
                containsText("Current")
            }
            isFirst()
        }
        accountsRecyclerView {
            isDisplayed()
            childAt<Item>(position) {
                perform {
                    click()
                }
            }
        }
    }

    fun getFirstExternalAccountName(): String {
        var accountTitle = ""

        val position = getPositionOfTheExternalAccount(AccountsData.financialInstitutionName)

        accountsRecyclerView {
            isDisplayed()
            childAt<Item>(position = position) {
                accountNameTxt {
                    isDisplayed()
                    accountTitle = view.interaction.getText()
                }
            }
        }

        return accountTitle
    }

    fun tapOnFirstExternalAccount() {
        val position = getPositionOfTheExternalAccount(AccountsData.financialInstitutionName)

        accountsRecyclerView {
            isDisplayed()
            childAt<Item>(position = position) {
                accountNameTxt {
                    isDisplayed()
                }

                perform {
                    click()
                }
            }
        }
    }

    fun accountsListHasExternalAccount(): Boolean {
        return try {
            val position = getPositionOfTheExternalAccount(AccountsData.financialInstitutionName)

            accountsRecyclerView {
                isDisplayed()
                childAt<Item>(position = position) {
                    accountNameTxt {
                        isDisplayed()
                    }
                }
            }

            true
        } catch (exception: Exception) {
            false
        }
    }

    fun assertAccountsListHasExternalAccount(maxRetries: Int = 5) {
        repeat(maxRetries) { attempt ->
            refreshAccountsList()

            try {
                val position = getPositionOfTheExternalAccount(AccountsData.financialInstitutionName)

                accountsRecyclerView {
                    isDisplayed()
                    childAt<Item>(position = position) {
                        accountNameTxt {
                            isDisplayed()
                        }
                    }
                }

                return
            } catch (e: Throwable) {
                // Not found; try again
                if (attempt == maxRetries - 1) {
                    throw AssertionError("External account with 'Dag Site' not found after $maxRetries refreshes")
                }
            }
        }
    }

    fun assertIfAccountByNameIsNotVisible(accountName: String) {
        accountsRecyclerView {
            textIsNotDisplayed(accountName)
        }
    }

    fun assertThatAccountsListContainsLoanAccount() {
        accountsRecyclerView {
            isDisplayed()

            childWith<Item> {
                containsText("Loan")
                isDisplayed()
            }
        }
    }

    fun tapOnFirstLoanAccount() {
        val position = accountsRecyclerView.getPosition {
            withDescendant { containsText("Loan") }
            isFirst()
        }
        accountsRecyclerView {
            isDisplayed()
            childAt<Item>(position = position) {
                perform {
                    click()
                }
            }
        }
    }

    fun tapOnFirstNoCommitmentLoanAccount() {
        val itemCount = accountsRecyclerView.getSize()

        for (i in 0 until itemCount) {
            var itemText: String? = null

            try {
                accountsRecyclerView {
                    childAt<Item>(i) {
                        isVisible()
                        itemText =  accountNameTxt.view.interaction.getText()
                    }
                }
            } catch (e: Exception) {
                // View not present in this item (e.g. section header), skip it
                continue
            }

            if (itemText?.contains("Loan") == true && !itemText!!.contains("Commitment")) {
                accountsRecyclerView {
                    childAt<Item>(i) {
                        perform { click() }
                    }
                }
                return
            }
        }

        throw AssertionError("No eligible loan account found (without 'Commitment')")
    }
    
    fun assertIfAccountsScreenIsDisplayed() {
        waitForView(R.id.accountsAndTransactionsJourney_accountsScreen_productsListView, 10, TimeUnit.SECONDS)
    }

    fun getFirstAccountName(): String {
        return onView(
            withIndex(
                withId(R.id.accountsAndTransactionsJourney_accountsScreen_title),
                index = 0
            )
        ).getText()
    }

    fun getBalanceOfTheFirstAccount(): String {
        return onView(
            com.backbase.android.retail.journey.test.view.withIndex(
                withId(R.id.accountsAndTransactionsJourney_accountsScreen_rightAccessoryText),
                index = 0
            )
        ).getText()
    }

    fun tapOnSearchIcon() {
        clickOnViewWithId(R.id.accountsAndTransactionsJourney_accountsScreen_searchIcon)
    }

    fun getNumberOfAccounts(numberOfHeadersForAccount: Int): Int? {
        var numberOfAccounts: Int? = null
        accountsRecyclerView {
            numberOfAccounts = getSize()
        }
        return numberOfAccounts?.minus(numberOfHeadersForAccount)
    }

    fun getNumberOfLoans(numberOfDifferentAccounts: Int): Int? {
        var numberOfAccounts: Int? = null
        accountsRecyclerView {
            numberOfAccounts = getSize()
        }
        return numberOfAccounts?.minus(numberOfDifferentAccounts + 3)
    }

    fun tapEditAccountButton() {
        waitForView(R.id.toolbarMenuItem_icon, 10, TimeUnit.SECONDS)
        clickOnViewWithPosition(R.id.toolbarMenuItem_icon, 0)
        bottomSheetRecyclerView {
            isDisplayed()
            firstChild<Item> {
                click()
            }
        }
    }

    fun tapEditAccountsButtonOnNeoNav() {
        accountsRecyclerView.isDisplayed()
        onView(allOf(withIndex(withId(R.id.icon_frame), 0))).perform(ScrollWithoutScrollableParent())
        clickOnViewWithPosition(R.id.icon_frame, 0)
    }

    fun tapManageDDSButtonOnNeoNav() {
        accountsRecyclerView.isDisplayed()
        onView(allOf(withIndex(withId(R.id.icon_frame), 1))).perform(ScrollWithoutScrollableParent())
        clickOnViewWithPosition(R.id.icon_frame, 1)
    }

    fun tapConnectExternalAccountButton() {
        waitForView(R.id.toolbarMenuItem_icon, 10, TimeUnit.SECONDS)
        clickOnViewWithPosition(R.id.toolbarMenuItem_icon, 0)
        bottomSheetRecyclerView {
            isDisplayed()
            childAt<Item>(position = 1) {
                click()
            }
        }
    }

    fun openNotifications() {
        waitForView(R.id.toolbarMenuItem_icon, 10, TimeUnit.SECONDS)
        clickOnViewWithPosition(R.id.toolbarMenuItem_icon, 1)
    }

    fun tapSwitchToHideOrUnhideFirstAccount() {
        editAccountRecyclerView {
            isDisplayed()
            childAt<Item>(position = 1) {
                accountVisibilityView.click()
            }
        }
        Thread.sleep(2000) //Mandatory waiting for API to be called
        pressBack()
    }

    fun tapAccountThatContainsName(partialName: String) {
        val position = accountsRecyclerView.getPosition {
            withDescendant { containsText(partialName) }
            isFirst()
        }
        accountsRecyclerView {
            isDisplayed()
            childAt<Item>(position = position) {
                perform {
                    click()
                }
            }
        }
    }

    fun checkIfBottomViewIsDisplayed() {
        KView { withId(com.backbase.android.retail.journey.accounts_and_transactions.R.id.accountsAndTransactionsJourney_accountsScreen_bottomView) }.isDisplayed()
    }

    fun checkIfWebViewIsDisplayed() {
        webView.isDisplayed()
    }

    private fun isDisplayed() {
        accountsRecyclerView {
            isDisplayed()
        }
    }

    fun tapOnFavoriteShowAllButton() {
        favoriteShowAllButton.isDisplayed()
        onView(withId(R.id.accountsJourney_accountsScreen_favorite_view_show_all_button)).perform(
            clickBypassConstraint()
        )
    }

    fun checkIfFavoriteListShowAllButtonIsDisplayed(): Boolean {
        return try {
            favoriteShowAllButton.isDisplayed()
            true
        } catch (exception: AssertionError) {
            false
        }
    }

    fun scrollTo() {
        accountsRecyclerView.isDisplayed()
        onView(allOf(withIndex(withId(R.id.icon_frame), 0))).perform(ScrollWithoutScrollableParent())
    }

    fun checkAccountsListHasAccountStatus(status: String) {
        accountsRecyclerView {
            isDisplayed()
            hasDescendant {
                withId(R.id.accountsAndTransactionsJourney_accountsScreen_subtitle)
                withText(status)
            }
        }
    }

    fun tapOnFirstAccountByStatus(status: String) {
        val position = accountsRecyclerView.getPosition {
            withDescendant {
                withId(R.id.accountsAndTransactionsJourney_accountsScreen_subtitle)
                withText(status)
            }
            isFirst()
        }
        accountsRecyclerView {
            isDisplayed()
            childAt<Item>(position = position) {
                perform {
                    click()
                }
            }
        }
    }

    fun assertIfExternalAccountWebViewIsDisplayed() {
        webView.isDisplayed()
    }

    fun tapOnLinkToExternalAccountButton() {
        linkExternalAccountButton.click()
    }

    private fun refreshAccountsList() {
        accountsScreenRefreshLayout {
            isCompletelyDisplayed()
            swipeDown()
        }

        assertIfAccountsScreenIsDisplayed()
    }

    private fun getPositionOfTheExternalAccount(accountName: String): Int {
        val position = accountsRecyclerView.getPosition {
            withDescendant {
                withId(R.id.accountsAndTransactionsJourney_accountsScreen_financialInstitutionName)
                containsText(accountName)
            }
            isFirst()
        }

        return position
    }
}