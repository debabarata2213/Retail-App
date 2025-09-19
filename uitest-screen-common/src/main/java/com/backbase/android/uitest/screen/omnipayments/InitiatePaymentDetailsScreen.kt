package com.backbase.android.uitest.screen.omnipayments

import android.view.View
import androidx.annotation.StringRes
import com.backbase.android.business.journey.omnipayments.R
import com.backbase.android.uitest.screen.common.MaterialDatePicker.chooseDateAndConfirm
import com.backbase.android.uitest.screen.common.clickOnViewWithText
import com.backbase.android.uitest.screen.common.getText
import com.google.android.material.textfield.TextInputEditText
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.tabs.KTabLayout
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import java.time.LocalDate
import com.backbase.android.uitest.screen.R as appR

object InitiatePaymentDetailsScreen: Screen<InitiatePaymentDetailsScreen>() {

    private val continueButton = KButton { withId(R.id.continueButton) }
    private val urgentPaymentToggle = KView {
        withId(R.id.toggleTitlePrimary)
        withText(appR.string.business_omnipayments_international_priority_title_high)
    }
    private val whoPayFeesField = KView {
        withId(R.id.selectionView)
        isDescendantOfA { withId(R.id.recyclerView) }
    }
    private val fromAccountName = KTextView {
        withId(R.id.fromPrimaryText)
        isDescendantOfA { withId(R.id.fromAccountCard) }
        isDescendantOfA { withId(R.id.stepListView) }
    }
    private val fromAccountBalance = KTextView {
        withId(R.id.balanceValue)
        isDescendantOfA { withId(R.id.fromAccountCard) }
        isDescendantOfA { withId(R.id.stepListView) }
    }
    private val toAccountName = KTextView {
        withId(R.id.toPrimaryText)
        isDescendantOfA { withId(R.id.toAccountCard) }
        isDescendantOfA { withId(R.id.stepListView) }
    }
    private val scheduleTab = KTabLayout { withId(R.id.scheduleInputTabs) }
    private val scheduleLabel = KTextView { withId(R.id.scheduleLabel) }
    private val scheduleDate = KTextView { withId(R.id.scheduleDate) }
    private val amountField = KEditText {
        isAssignableFrom(TextInputEditText::class.java)
        isDescendantOfA { withId(R.id.amountLayoutView) }
    }
    private val currencyLayout = KView {
        withId(R.id.currencyView)
        withParent { withId(R.id.currencyItemView) }
        isDescendantOfA { withId(R.id.amountLayoutView) }
    }

    fun getFromAccountName(): String {
        return fromAccountName.view.interaction.getText()
    }

    fun getToAccountName(): String {
        return toAccountName.view.interaction.getText()
    }

    fun getFromAccountBalance(): String {
        return fromAccountBalance.view.interaction.getText()
    }

    private val labelInsufficientError = KTextView {
        withId(R.id.amountErrorView)
        withText("Insufficient funds available")
    }

    fun hasInsufficientFundsError() {
        return labelInsufficientError.isDisplayed()
    }

    fun chooseSchedule(@StringRes schedule: Int) {
        scheduleTab.selectTabByText(schedule)
    }

    fun setScheduleDate(value: LocalDate) {
        scheduleLabel.isDisplayed()
        scheduleDate.click()
        chooseDateAndConfirm(value)
    }

    fun clickContinueButton() {
        continueButton.click()
    }

    fun fillAmount(amount: String) {
        amountField.isDisplayed()
        amountField.replaceText(amount)
    }

    fun updateCurrency(currencyCode: String) {
        currencyLayout.click()
        val currencyItem = KView {
            withId(R.id.title)
            withText(currencyCode)
        }
        currencyItem.isDisplayed()
        currencyItem.click()
    }

    fun clickUrgentPayment() {
        KView { withId(R.id.purposeOfPaymentCard) }.scrollTo()
        urgentPaymentToggle.click()
    }

    fun setWhoPayFees(@StringRes id: Int) {
        whoPayFeesField.click()
        feesRecycler.childWith<RadioButtonTitle> {
            withDescendant { withText(id) }
        }.click()
    }

    fun tapContinue() {
        clickOnViewWithText(appR.string.business_omnipayments_continue_label)
    }

    private val feesRecycler: KRecyclerView = KRecyclerView({
        isDescendantOfA {  withId(R.id.choiceList) }
        withId(R.id.recyclerView)
    }, itemTypeBuilder = {
        itemType(::RadioButtonTitle)
    })

    private class RadioButtonTitle (matcher: Matcher<View>) : KRecyclerItem<RadioButtonTitle>(matcher) {
        val title = KTextView(matcher) { withId(R.id.title) }
    }
}