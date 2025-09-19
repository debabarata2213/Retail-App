package com.backbase.modelbank.retailbankingapp.screen.financial_insights

import com.backbase.android.retail.journey.financialinsights.R
import com.backbase.android.uitest.screen.common.KBackbaseButton
import com.kaspersky.kaspresso.screens.KScreen
import io.github.kakaocup.kakao.common.views.KBaseView
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.toolbar.KToolbar
import com.backbase.android.retail.journey.financialinsights.success.CreateBudgetSuccessScreen as JourneyCreateBudgetSuccessScreen

/**
 * Created by Backbase RnD BV on 26/05/2025.
 */
object CreateBudgetSuccessScreen : KScreen<CreateBudgetSuccessScreen>() {

    override val layoutId: Int = R.layout.financial_insights_journey_success_screen
    override val viewClass: Class<*> = JourneyCreateBudgetSuccessScreen::class.java

    override var rootView: KBaseView<*>? =
        KView { withId(R.id.financialInsightsJourney_successScreen_root) }

    val appBarLayout = KView {
        withId(R.id.financialInsightsJourney_successScreen_appBarLayout)
    }
    val toolbar = KToolbar {
        withId(R.id.financialInsightsJourney_successScreen_toolbar)
    }
    val stateView = KView {
        withId(R.id.financialInsightsJourney_successScreen_stateView)
    }
    val backbaseButton = KBackbaseButton {
        withId(R.id.financialInsightsJourney_successScreen_button)
    }

    fun tapOnDoneButton() {
        backbaseButton.click()
    }
}