/**
 * Created by Backbase RnD BV on 26/05/2025.
 */
package com.backbase.modelbank.retailbankingapp.screen.financial_insights

import android.view.View
import android.widget.ImageView
import androidx.coordinatorlayout.widget.CoordinatorLayout
import com.backbase.android.retail.journey.financialinsights.R
import com.backbase.android.retail.journey.test.waitForUiThread
import com.kaspersky.kaspresso.screens.KScreen
import io.github.kakaocup.kakao.common.views.KBaseView
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.text.KTextView
import io.github.kakaocup.kakao.toolbar.KToolbar
import org.hamcrest.Matcher
import java.util.concurrent.TimeUnit
import com.backbase.android.retail.journey.financialinsights.budget.selectcategory.SelectBudgetCategoryScreen as JourneySelectBudgetCategoryScreen


object SelectBudgetCategoryScreen : KScreen<SelectBudgetCategoryScreen>() {

    override val layoutId: Int = R.layout.financial_insights_journey_budget_select_category_screen
    override val viewClass: Class<*> = JourneySelectBudgetCategoryScreen::class.java

    override var rootView: KBaseView<*>? = KView {
        isInstanceOf(CoordinatorLayout::class.java)
    }
    val toolbar = KToolbar {
        withId(R.id.financialInsightsJourney_selectBudgetCategoryScreen_toolbar)
    }
    val recyclerView = KRecyclerView(
        builder = { withId(R.id.financialInsightsJourney_selectBudgetCategoryScreen_recyclerView) },
        itemTypeBuilder = { itemType(::BudgetCategory) },
    )
    val errorStateView = KView {
        withId(R.id.financialInsightsJourney_selectBudgetCategoryScreen_errorStateView)
    }

    internal class BudgetCategory(parent: Matcher<View>) : KRecyclerItem<BudgetCategory>(parent) {
        val icon = KImageView(parent) {
            withParent {
                withId(R.id.financialInsightsJourney_selectBudgetCategory_categoryIcon)
            }
            isAssignableFrom(ImageView::class.java)
        }
        val title = KTextView(parent) {
            withId(R.id.financialInsightsJourney_selectBudgetCategory_categoryName)
        }
    }

    fun assertHasBudgetCategories() {
        recyclerView.isDisplayed()
    }

    fun selectCategory(selectedPosition: Int = 5) {
        waitForUiThread(3, TimeUnit.SECONDS) // Wait for the RecyclerView to be populated
        recyclerView {
            childAt<BudgetCategory>(position = selectedPosition) {
                click()
            }
        }
    }
}