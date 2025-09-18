package com.backbase.android.uitest.screen.omnipayments

import android.view.View
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.backbase.android.business.journey.omnipayments.R
import com.backbase.android.business.test.TextMatcher
import com.backbase.android.retail.journey.test.hideKeyboard
import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.clickOnViewWithText
import com.backbase.android.uitest.screen.common.waitForView
import com.backbase.android.uitest.screen.omnipayments.model.PaymentTypeEnum
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.CoreMatchers.allOf
import org.hamcrest.Matcher
import java.util.concurrent.TimeUnit.SECONDS
import com.backbase.android.business.journey.omnipayments.R as opjR

object PaymentScreen : Screen<PaymentScreen>() {

    private val searchButton = KButton { withId(opjR.id.action_menu_search) }
    private val searchTextField = KEditText { withId(opjR.id.search_src_text) }
    private val discardPaymentButton = KButton { withId(opjR.id.action_menu_discard) }
    private val discardDialogPositiveButton = KButton {
        withId(android.R.id.button1)
        withText(opjR.string.business_omnipayments_discard_dialog_positive)
    }
    private val paymentTypeSheet = KView { withId(opjR.id.design_bottom_sheet) }
    private val newBeneficiaryButton = KButton { withId(R.id.listButton)}
    private val recyclerViewMatcher = R.id.recyclerView
    private val accountName = R.id.primaryText
    private val accountBalance = R.id.balanceValue
    private val searchField = androidx.appcompat.R.id.search_src_text
    private val searchBar = withId(com.backbase.android.business.journey.managepayments.R.id.searchBar)

    fun choosePaymentType(type: PaymentTypeEnum) {
        paymentTypeSheet.isDisplayed()
        clickOnViewWithText(type.type)
    }

    fun selectFromAccount(index: Int) {
        fromAccountRecyclerView.childAt<AccountItem>(index) {
            click()
        }
    }

    fun discardTransfer() {
        discardPaymentButton {
            isDisplayed()
            click()
        }
        discardDialogPositiveButton {
            isDisplayed()
            click()
        }
    }

    fun validateContact(accountName: String, accountNumber: String?) {
        searchAccount(accountName)
        transferToRecyclerView.children<AccountItem> {
            accountName {
                containsText(accountName)
                isDisplayed()
            }
            if (!accountNumber.isNullOrEmpty()) accountNumber {
                containsText(accountNumber)
                isDisplayed()
            }

        }
        pressBack()
        pressBack()
    }

    fun clickAccountWithIndex(index: Int) {
        fromAccountsRecycler.scrollTo(index)
        fromAccountsRecycler.childAt<Account>(index) {
            account.click()
        }
    }

    fun clickOwnAccountWithIndex(index: Int) {
        ownAccountsRecycler.scrollTo(index)
        ownAccountsRecycler.childAt<Account>(index) {
            account.click()
        }
    }

    fun clickContactAccountWithIndex(index: Int) {
        contactAccountsRecycler.scrollTo(index)
        contactAccountsRecycler.childAt<Account>(index) {
            account.click()
        }
    }

    fun clickContactAccountWithName(name: String) {
        contactAccountsRecycler.childWith<Account> {
            withDescendant {
                containsText(name)
            }
        }.click()
    }

    fun clickContactForDomesticWireWithIndex(index: Int) {
        contactForDomesticWireRecycler.scrollTo(index)
        contactForDomesticWireRecycler.childAt<Account>(index) {
            account.click()
        }
    }

    fun clickContactForDomesticWireWithName(name: String) {
        contactForDomesticWireRecycler.childWith<Account> {
            withDescendant {
                containsText(name)
            }
        }.click()
    }

    fun clickNewBeneficiaryButton() {
        newBeneficiaryButton.click()
    }

    fun clickOwnAccountsTab() {
        waitForView(R.id.recyclerView, screenDisplayTimeout, SECONDS)
        clickOnViewWithText("Own Accounts")
    }

    fun getSufficientAccountIndexWithSpecificCurrency(randomAmount: String, currencyLabel: String): Int {
        var accountIndex = 0
        while (true) {

            if (getAccountName(accountIndex).contains(TestData.ACCOUNT_NAME_TO_SELECT, ignoreCase = true).not()
            ) {
                accountIndex++
                continue
            }
            val accountBalance = getAccountBalance(accountIndex)
            if (validateCurrency(accountBalance, currencyLabel) &&
                validateSufficientAvailableBalance(accountBalance, randomAmount)
            ) {
                return accountIndex
            }
            accountIndex++
        }
    }

    fun searchWithKeyword(keyword: String) {
        openSearch()
        waitForView(searchField, screenDisplayTimeout, SECONDS)
        onView(withId(searchField)).perform(replaceText(keyword))
    }

    private fun validateSufficientAvailableBalance(available: String, generated: String): Boolean {
        val firstNumber =
            available.filter { it.isDigit() || it == '-' || it == '.' }.toDoubleOrNull()
                ?: return false
        val secondNumber =
            generated.filter { it.isDigit() || it == '-' || it == '.' }.toDoubleOrNull()
                ?: return false

        return firstNumber > secondNumber
    }

    private fun validateCurrency(available: String, expectedCurrency: String): Boolean {
        val regex = Regex("^[A-Z]{3}") // Matches the first 3 uppercase letters
        val matchResult = regex.find(available)

        // Check if a match was found and if it matches the expected currency
        return matchResult?.value == expectedCurrency
    }

    private fun getAccountName(index: Int): String {
        waitForView(R.id.stepListView, screenDisplayTimeout, SECONDS)
        return TextMatcher.getText(recyclerViewMatcher, accountName, index)
    }

    private fun getAccountBalance(index: Int): String {
        waitForView(R.id.recyclerView, screenDisplayTimeout, SECONDS)
        return TextMatcher.getText(recyclerViewMatcher, accountBalance, index)
    }

    private fun openSearch() {
        onView(allOf(searchBar, isDisplayed())).perform(click())
    }

    private val ownAccountsRecycler: KRecyclerView = KRecyclerView({
        withId(R.id.recyclerView)
        isDescendantOfA {
            withId(R.id.accountListView)
            isDescendantOfA {
                withId(R.id.beneficiaryViewPager)
            }
        }
    }, itemTypeBuilder = {
        itemType(::Account)
    })

    private val contactForDomesticWireRecycler: KRecyclerView = KRecyclerView({
        withId(R.id.recyclerView)
        isDescendantOfA {
            withId(R.id.stepListView)
        }
    }, itemTypeBuilder = {
        itemType(::Account)
    })

    private val contactAccountsRecycler: KRecyclerView = KRecyclerView({
        withId(R.id.recyclerView)
        isDescendantOfA {
            withId(R.id.contactListView)
            isDescendantOfA {
                withId(R.id.beneficiaryViewPager)
            }
        }
    }, itemTypeBuilder = {
        itemType(::Account)
    })

    private val fromAccountsRecycler: KRecyclerView = KRecyclerView({
        withId(R.id.recyclerView)
        isDescendantOfA {
            withId(R.id.stepListView)
        }
    }, itemTypeBuilder = {
        itemType(::Account)
    })

    private class Account (matcher: Matcher<View>) : KRecyclerItem<Account>(matcher) {
        val account = KView(matcher) { withId(R.id.primaryText) }
    }

    fun searchAccount(accountName: String) {
        searchButton {
            isDisplayed()
            click()
        }
        searchTextField.replaceText(accountName)
        hideKeyboard()
    }

    private val fromAccountRecyclerView: KRecyclerView = KRecyclerView({
        isDescendantOfA {
            withId(opjR.id.stepListView)
        }
        withId(opjR.id.recyclerView)
    }, itemTypeBuilder = {
        itemType(PaymentScreen::AccountItem)
    })

    private val transferToRecyclerView: KRecyclerView = KRecyclerView({
        isDescendantOfA {
            withId(opjR.id.contactListView)
        }
        withId(opjR.id.recyclerView)
    }, itemTypeBuilder = {
        itemType(PaymentScreen::AccountItem)
    })

    private class AccountItem(matcher: Matcher<View>) : KRecyclerItem<AccountItem>(matcher) {
        val accountName = KTextView(matcher) { withId(opjR.id.primaryText) }
        val accountNumber = KTextView(matcher) { withId(opjR.id.secondaryText) }
    }

    const val screenDisplayTimeout = 10
    const val MIN_PAYMENT_AMOUNT_FOR_TS = 1000f
}
