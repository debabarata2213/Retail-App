package com.backbase.modelbank.retailbankingapp.screen.financial_insights

import com.backbase.android.flow.testing.ui.waitForUiThread
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourneyStrings
import com.backbase.android.retail.journey.financialinsights.R
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.kaspersky.kaspresso.screens.KScreen
import io.github.kakaocup.kakao.text.KButton

/**
 * Created by Backbase RnD BV on 28/05/2025.
 */
object CategoryDetailsScreenBottomSheet : KScreen<CategoryDetailsScreenBottomSheet>() {

    override val layoutId: Int =
        R.layout.financial_insights_journey_category_details_manage_budget_bottom_sheet
    override val viewClass: Class<*> = BottomSheetDialog::class.java

    private val removeBtn = KButton {
        withId(R.id.financialInsightsJourney_categoryDetailsScreenBottomSheet_removeBudgetTextView)
    }
    private val editBudgetBtn = KButton {
        withId(R.id.financialInsightsJourney_categoryDetailsScreenBottomSheet_editBudgetTextView)
    }

    fun tapOnRemoveBudgetButton() {
        removeBtn.perform { click() }
    }

    fun assertHasEditBudgetButton() {
        editBudgetBtn.isDisplayed()
    }

    fun tapOnEditBudgetButton() {
        editBudgetBtn.perform { click() }
    }

    fun tapOnConfirmRemove() {
        waitForUiThread()
        KButton {
            withText(
                FinancialInsightsJourneyStrings.financialInsights_budget_categoryDetailsScreen_removeBudget_popup_positiveButton_title
            )
        }.perform { click() }
    }
}