package com.backbase.modelbank.retailbankingapp.screen.financial_insights

import android.widget.ImageView
import com.backbase.android.retail.journey.financialinsights.R
import com.backbase.android.uitest.screen.common.KBackbaseButton
import com.kaspersky.kaspresso.screens.KScreen
import io.github.kakaocup.kakao.common.views.KBaseView
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KTextInputLayout
import io.github.kakaocup.kakao.text.KTextView
import io.github.kakaocup.kakao.toolbar.KToolbar
import com.backbase.android.retail.journey.financialinsights.budget.editamount.EditBudgetAmountScreen as JourneyEditBudgetAmountScreen

/**
 * Created by Backbase RnD BV on 26/05/2025.
 */
object EditBudgetAmountScreen : KScreen<EditBudgetAmountScreen>() {

    override val layoutId: Int = R.layout.financial_insights_journey_budget_edit_amount
    override val viewClass: Class<*> = JourneyEditBudgetAmountScreen::class.java

    override var rootView: KBaseView<*>? =
        KView { withId(R.id.financialInsightsJourney_editBudgetAmountScreen_root) }

    val toolbar = KToolbar {
        withId(R.id.financialInsightsJourney_editBudgetAmountScreen_toolbar)
    }
    val categoryIcon = KView {
        withParent {
            withId(R.id.financialInsightsJourney_editBudgetAmountScreen_categoryIcon)
        }
        isAssignableFrom(ImageView::class.java)
    }
    val categoryTitle = KTextView {
        withId(R.id.financialInsightsJourney_editBudgetAmountScreen_categoryName)
    }
    val inputAmountTitle = KTextView {
        withId(R.id.financialInsightsJourney_editBudgetAmountScreen_inputAmountTitle)
    }
    val inputAmount = KTextInputLayout {
        withId(R.id.financialInsightsJourney_editBudgetAmountScreen_inputAmountView)
    }
    val button = KBackbaseButton {
        withId(R.id.financialInsightsJourney_editBudgetAmountScreen_button)
    }

    fun assertInputHasAmount(amount: String) {
        inputAmount.edit.containsText(amount)
    }

    fun assertInputHasFocus() {
        inputAmount.edit.isFocused()
    }

    fun clearBudgetAmount() {
        inputAmount.edit.clearText()
    }

    fun enterBudgetAmount(amount: String) {
        inputAmount.edit.typeText(amount)
        closeSoftKeyboard()
    }

    fun tapOnUpdateBudgetBtn() {
        button.click()
    }

    fun assertUpdateBudgetBtnIsLoading() {
        button.isLoading()
    }
}