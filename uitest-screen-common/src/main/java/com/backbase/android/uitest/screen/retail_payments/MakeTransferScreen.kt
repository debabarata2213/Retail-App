package com.backbase.android.uitest.screen.retail_payments

import android.view.View
import androidx.test.espresso.Espresso
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions
import androidx.test.espresso.matcher.ViewMatchers
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withParent
import com.backbase.android.retail.journey.test.scrollToIfShown
import com.backbase.android.retail.journey.test.viewActions.TextViewActions
import com.backbase.android.retail.journey.payments.R
import com.backbase.android.uitest.screen.common.clickOnViewWithId
import com.backbase.android.uitest.screen.common.clickOnViewWithText
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.ScheduledTransfersData
import com.google.android.material.textfield.TextInputEditText
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import org.hamcrest.Matcher
import org.hamcrest.Matchers.allOf
import org.hamcrest.Matchers.containsString

object MakeTransferScreen : Screen<MakeTransferScreen>() {

    private val fromBtn = KButton { withId(R.id.fromAccountSelector) }
    private val toBtn = KButton { withId(R.id.toAccountTitle) }
    private val descriptionInput = KEditText { withId(R.id.remittanceInfoInputEditText) }
    private val loanAmountInput = KEditText {
        withId(R.id.amountInputContainer)
        isDisplayed()
    }
    private val reviewBtn = KButton { withId(R.id.bottomButton) }
    private val continueBtn = KButton { withId(R.id.bottomButton) }
    private val selectedToAccountNameTxt = onView(withId((R.id.toAccountName)))
    private val recurringOptionBtn = KButton { withText(ScheduledTransfersData.recurring) }
    private val selectLaterOptionBtn = KButton { withText(ScheduledTransfersData.later) }
    private val externalAccountBtn = KButton { withText(R.string.retail_payments_party_step_tab_external_accounts) }

    private val internalAccountsRecyclerView = KRecyclerView({
        withMatcher(allOf(
            ViewMatchers.withId(R.id.recyclerView),
            ViewMatchers.isDescendantOfA(ViewMatchers.withId(R.id.internalPartyListView))
        ))
    }, itemTypeBuilder = {
        itemType(MakeTransferScreen::Item)
    })

    private val connectedAccountsRecyclerView : KRecyclerView = KRecyclerView({
        withMatcher(allOf(
            ViewMatchers.withId(R.id.recyclerView),
            ViewMatchers.isDescendantOfA(ViewMatchers.withId(R.id.connectedPartyListView))
        ))
    }, itemTypeBuilder = {
        itemType(MakeTransferScreen::Item)
    })

    private val scheduleLaterDatePlaceholderMatcher: Matcher<View> = allOf(
        withId(R.id.value),
        ViewMatchers.isDescendantOfA(withId(R.id.later))
    )

    private val scheduleRecurringFrequencyPlaceholderMatcher: Matcher<View> = allOf(
        withId(R.id.value),
        ViewMatchers.isDescendantOfA(withId(R.id.frequency))
    )

    private val scheduleRecurringEndingPlaceholderMatcher: Matcher<View> = allOf(
        withId(R.id.value),
        ViewMatchers.isDescendantOfA(withId(R.id.ending))
    )

    val accountRecyclerView : KRecyclerView = KRecyclerView({
        withId(R.id.recyclerView)
    }, itemTypeBuilder = {
        itemType(MakeTransferScreen::Item)
    })

    internal class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val accountListItem: KView = KView(parent) { withId(R.id.accountListItem) }
    }

    fun selectAccount(index: Int) {
        accountRecyclerView {
            childAt<Item>(position = index) {
                click()
            }
        }
    }

    fun selectExternalAccount(index: Int) {
        connectedAccountsRecyclerView {
            isDisplayed()
            childAt<Item>(position = index) {
                isDisplayed()
                click()
            }
        }
    }

    fun selectInternalAccount(index: Int) {
        internalAccountsRecyclerView {
            isDisplayed()
            childAt<Item>(position = index) {
                isDisplayed()
                click()
            }
        }
    }

    fun tapFrom() {
        fromBtn.click()
    }

    fun tapTo() {
        toBtn.click()
    }

    fun tapAccountWithName(accountNamePattern: String) {
        KButton { withText(containsString(accountNamePattern)) }.click()
    }

    fun tapConnectedAccounts() {
        externalAccountBtn.click()
    }

    fun getToAccountName(): String {
        val viewAction = TextViewActions.getDisplayTextViewAction()
        selectedToAccountNameTxt.perform(viewAction)
        return viewAction.getDisplayText().toString()
    }

    fun fillDescription(description: String) {
        descriptionInput.typeText(description)
        closeSoftKeyboard()
    }

    fun fillAmount(amount: String) {
        onView(
            allOf(
                ViewMatchers.isAssignableFrom(TextInputEditText::class.java),
                ViewMatchers.isDescendantOfA(withId(com.backbase.android.retail.journey.payments.R.id.amountInputContainer))
            )
        ).perform(scrollToIfShown(), ViewActions.typeText(amount))
        closeSoftKeyboard()
    }

    fun editAmount(amount: String) {
        onView(allOf(
            ViewMatchers.isAssignableFrom(TextInputEditText::class.java),
            ViewMatchers.isDescendantOfA(withId(com.backbase.android.retail.journey.payments.R.id.amountInputContainer))
        )).perform(scrollToIfShown(), ViewActions.clearText(), ViewActions.typeText(amount))
        Espresso.closeSoftKeyboard()
    }

    fun tapOnReview() {
        reviewBtn.click()
    }

    fun clickContinue() {
        continueBtn.click()
    }

    fun tapRecurringOption() {
        recurringOptionBtn.click()
    }

    fun selectRecurringOptions(frequency: String) {
        selectFrequency(frequency)
    }

    fun selectDate() {
        onView(scheduleLaterDatePlaceholderMatcher).perform(scrollToIfShown(), ViewActions.click())
        clickOnViewWithText("OK")
    }

    fun selectLaterScheduleOption() {
        selectLaterOptionBtn.click()
    }

    fun tapOnLoanAmountField() {
        loanAmountInput.click()
    }

    fun assertThatMaximumAmountErrorMessageDisplayed() {
        loanAmountInput {
            hasDescendant {
                containsText("This amount cannot be higher than")
            }
        }
    }

    fun checkIfMakeTransferScreenDisplayed() {
        continueBtn.isDisplayed()
    }

    private fun selectFrequency(frequency: String) {
        onView(scheduleRecurringFrequencyPlaceholderMatcher).perform(scrollToIfShown(),
            ViewActions.click()
        )
        clickOnViewWithText(frequency)
    }

    private fun selectEnding(ending: String) {
        onView(scheduleRecurringEndingPlaceholderMatcher).perform(ViewActions.click())
        clickOnViewWithText(ending)
        clickOnViewWithId(R.id.bottomButton)
    }
}