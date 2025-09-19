package com.backbase.modelbank.retailbankingapp.screen.financial_insights

import android.widget.ImageView
import android.widget.TextView
import com.backbase.android.retail.journey.financialinsights.R
import com.backbase.android.uitest.screen.common.KBackbaseButton
import com.backbase.android.uitest.screen.common.waitForView
import com.kaspersky.kaspresso.screens.KScreen
import io.github.kakaocup.kakao.common.views.KBaseView
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KTextInputLayout
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.text.KTextView
import io.github.kakaocup.kakao.toolbar.KToolbar
import java.util.concurrent.TimeUnit
import com.backbase.android.retail.journey.financialinsights.budget.setamount.SetBudgetAmountScreen as JourneySetBudgetAmountScreen

/**
 * Created by Backbase RnD BV on 26/05/2025.
 */
object SetBudgetAmountScreen : KScreen<SetBudgetAmountScreen>() {

    override val layoutId: Int = R.layout.financial_insights_journey_budget_set_amount
    override val viewClass: Class<*> = JourneySetBudgetAmountScreen::class.java

    override var rootView: KBaseView<*>? = KView {
        withId(R.id.financialInsightsJourney_setBudgetAmountScreen_root)
    }

    val toolbar = KToolbar {
        withId(R.id.financialInsightsJourney_setBudgetAmountScreen_toolbar)
    }
    val categoryIcon = KImageView {
        withParent {
            withId(R.id.financialInsightsJourney_setBudgetAmountScreen_categoryIcon)
        }
        isAssignableFrom(ImageView::class.java)
    }
    val categoryTitle = KTextView {
        withId(R.id.financialInsightsJourney_setBudgetAmountScreen_categoryName)
    }
    val inputAmountTitle = KTextView {
        withId(R.id.financialInsightsJourney_setBudgetAmountScreen_inputAmountTitle)
    }
    val inputAmount = KTextInputLayout {
        withId(R.id.financialInsightsJourney_setBudgetAmountScreen_inputAmountView)
    }
    val button = KBackbaseButton {
        withId(R.id.financialInsightsJourney_setBudgetAmountScreen_button)
    }

    private fun waitForInputView() {
        waitForView(
            R.id.financialInsightsJourney_setBudgetAmountScreen_inputAmountView,
            timeout = CommonFinancialInsightsSettings.TIMEOUT_SHORT_S,
            unit = TimeUnit.SECONDS,
        )
    }

    fun assertEditableBudgetAmountHasFocus() {
        waitForInputView()
        inputAmount.edit.isFocused()
    }

    fun assertEditableBudgetAmount(expectedAmount: String) {
        waitForInputView()
        inputAmount.edit.view.check { view, e ->
            if (view is TextView) {
                view.hint == expectedAmount
            }
        }
    }

    fun enterBudgetAmount(amount: String) {
        inputAmount.edit.typeText(amount)
        closeSoftKeyboard()
    }

    fun createBudgetWithAmount() {
        button.click()
    }
}