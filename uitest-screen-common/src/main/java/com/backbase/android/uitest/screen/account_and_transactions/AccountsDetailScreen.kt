package com.backbase.android.uitest.screen.account_and_transactions

import android.content.Context
import androidx.compose.ui.test.hasText
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.NoMatchingViewException
import androidx.test.espresso.action.ViewActions
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withContentDescription
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.UiSelector
import com.backbase.android.design.icon.IconView
import com.backbase.android.retail.journey.accounts_and_transactions.R
import com.backbase.android.retail.journey.test.view.checkMatches
import com.backbase.android.retail.journey.test.view.withIndex
import com.backbase.android.retail.journey.test.viewActions.TextViewActions
import com.backbase.android.uitest.screen.common.getTextFromClipboard
import com.backbase.android.uitest.screen.common.isDisplayed
import com.backbase.android.uitest.screen.common.viewContainsTextIsDisplayed
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.CoreMatchers.allOf
import org.hamcrest.CoreMatchers.containsString

object AccountsDetailScreen : Screen<AccountsDetailScreen>() {

    private val accountsDetailSummaryView = KView { withId(R.id.transactionsJourney_summaryStackView) }
    private val unhideBtn = KImageView { withContentDescription(R.string.accountsAndTransactions_account_details_labels_unMaskIconAccessibilityDescription) }
    private val shareBtn = KButton { withText(R.string.accountsAndTransactions_account_details_labels_share) }
    private val editBtn = KImageView { withContentDescription(R.string.accountsAndTransactions_account_details_labels_editAliasIconAccessibilityDescription) }
    private val labelBtn = KEditText { withId(R.id.accountsAndTransactionJourney_accountDetailsFieldEditorScreen_textNameInout) }
    private val saveBtn = KButton { withId(R.id.transactionsJourney_transactionsDetailScreen_editAlias_button) }
    private val gotItBtn = KButton { withId(R.id.transactionsJourney_completeScreen_bottomButton) }
    private val transferButton = KButton { withTag("qab-0") }
    private val backIcon = KButton { withContentDescription(R.string.abc_action_bar_up_description) }

    fun tapOnTransferButton() {
        transferButton.click()
    }

    fun tapBackButton() {
        backIcon.click()
    }

    fun assertIfAccountsDetailScreenIsDisplayed() {
        accountsDetailSummaryView.isDisplayed()
    }

    fun checkIfEditButtonIsDisplayed() : Boolean {
        return try {
            editBtn.isDisplayed()
            true
        } catch (exception: NoMatchingViewException) {
            false
        }
    }

    fun tapOnEditButton() {
        editBtn {
            scrollTo()
            click()
        }
    }

    fun typeTextOnAccountNameField(accountName: String) {
        labelBtn.click()
        labelBtn.replaceText(accountName)
    }

    fun tapOnSaveButton() {
        saveBtn.click()
    }

    fun checkIfEditingNameSuccessScreenIsDisplayed() {
        gotItBtn {
            isDisplayed()
            click()
        }
    }

    fun checkIfEditedNameIsDisplayed(editedName: String) {
        onView(
            allOf(
                isDescendantOfA(withId(com.backbase.android.retail.journey.accounts_and_transactions.R.id.transactionsJourney_summaryStackView)),
                withText(containsString(editedName))
            )
        ).checkMatches(isDisplayed())
    }

    fun editTheAccountName(accountName: String) {
        tapOnEditButton()
        typeTextOnAccountNameField(accountName)
        closeSoftKeyboard()
        tapOnSaveButton()
        checkIfEditingNameSuccessScreenIsDisplayed()
    }

    fun checkIfAccountNameEditScreenIsDisplayed() {
        labelBtn.isDisplayed()
    }

    fun tapOnCopyToClipboard() {
        onView(withIndex(withContentDescription("Copied to Clipboard"), 1)).perform(ViewActions.click())
    }

    fun verifyCopyButtonIsDisplayed(): Boolean {
        return onView(withIndex(withContentDescription("Copied to Clipboard"), 1)).isDisplayed()
    }

    fun getAccountNumberFromClipboard(context: Context): String? {
        return getTextFromClipboard(context)
    }

    fun tapOnShowAccountNumberButton() {
        onView(withContentDescription("Button to show account number")).perform(ViewActions.click())
    }

    fun verifyAccountNumberIsDisplayed(accountNumber: String) {
        viewContainsTextIsDisplayed(accountNumber)
    }

    fun verifyBalanceIsDisplayed(balance: String) {
        viewContainsTextIsDisplayed(balance)
    }

    fun assertAccountNameIsDisplayed(accountName: String) {
        accountsDetailSummaryView {
            hasText(accountName)
        }
    }

    fun verifyShareButtonIsDisplayed() {
        shareBtn.isDisplayed()
    }

    fun getToAccountName(): String {
        val viewAction = TextViewActions.getDisplayTextViewAction()
        onView(withId(R.id.accountsAndTransactionJourney_accountDetailsFieldEditorScreen_textNameInout)).perform(viewAction)
        return viewAction.getDisplayText().toString()
    }

    fun checkIfAccountNumberIsMasked() {
        onView(
            allOf(
                isDescendantOfA(withId(R.id.accountsAndTransactionsJourney_accountDetailsScreen_sectionsContainer)),
                withText(containsString("*"))
            )
        ).checkMatches(isDisplayed())
    }

    fun tapOnShareButton() {
        shareBtn.click()
    }

    fun checkIfShareSheetDisplayed() {
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        val result = UiDevice.getInstance(instrumentation).findObject(
            UiSelector().textContains("Bluetooth")
        )
        result.exists()
    }

    fun tapOnHideAndCheckIfAccountNumberIsUnHide() {
        if(checkIfHideButtonIsDisplayed()){
            unhideBtn.click()
            KTextView { withText(containsString("ref-az"))}.isDisplayed()
        }
    }

    fun verifyShareIfCopyButtonIsDisplayed(context: Context){
        if(verifyCopyButtonIsDisplayed()) {
            tapOnCopyToClipboard()
            AccountsData.accountNumberFromClipboard = getAccountNumberFromClipboard(context)!!
            tapOnShowAccountNumberButton()
            verifyAccountNumberIsDisplayed(AccountsData.accountNumberFromClipboard)
        }
    }

    private fun checkIfHideButtonIsDisplayed() : Boolean {
        return try {
            unhideBtn.isDisplayed()
            true
        } catch (exception: NoMatchingViewException) {
            false
        }
    }

    fun assertAccountIconIsDisplayed() {
        accountsDetailSummaryView {
            isDisplayed()
            hasDescendant {
                isInstanceOf(IconView::class.java)
            }
        }
    }
}