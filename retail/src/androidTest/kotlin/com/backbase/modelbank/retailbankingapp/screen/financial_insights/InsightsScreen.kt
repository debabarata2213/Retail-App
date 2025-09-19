/**
 * Created by Backbase RnD BV on 23/05/2025.
 */
package com.backbase.modelbank.retailbankingapp.screen.financial_insights

import android.view.View
import android.widget.ImageView
import androidx.test.espresso.NoMatchingViewException
import com.backbase.android.flow.testing.ui.waitForUiThread
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourneyStrings
import com.backbase.android.retail.journey.financialinsights.R
import com.backbase.android.uitest.screen.common.KBackbaseButton
import com.backbase.android.uitest.screen.common.waitForView
import com.kaspersky.kaspresso.screens.KScreen
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.progress.KProgressBar
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.text.KTextView
import io.github.kakaocup.kakao.toolbar.KToolbar
import org.hamcrest.Matcher
import java.util.concurrent.TimeUnit
import com.backbase.android.retail.journey.financialinsights.insights.InsightsScreen as JourneyInsightsScreen


object InsightsScreen : KScreen<InsightsScreen>() {

    override val layoutId: Int = R.layout.financial_insights_journey_insights_screen
    override val viewClass: Class<*> = JourneyInsightsScreen::class.java

    val appBarLayout = KView {
        withId(R.id.financialInsightsJourney_insightsScreen_appBarLayout)
    }
    val toolBar = KToolbar {
        withId(R.id.financialInsightsJourney_insightsScreen_toolbar)
    }
    val collapsingToolbarLayout = KView {
        withId(R.id.financialInsightsJourney_insightsScreen_collapsingToolbar)
    }
    val previousPeriod = KImageView {
        withId(R.id.financialInsightsJourney_insightsScreen_previousPeriod)
    }
    val nextPeriod = KImageView { withId(R.id.financialInsightsJourney_insightsScreen_nextPeriod) }
    val periodSpendingContainer =
        KView { withId(R.id.financialInsightsJourney_insightsScreen_periodSpendingContainer) }
    val periodName = KTextView { withId(R.id.financialInsightsJourney_insightsScreen_periodName) }
    val periodAmount =
        KTextView { withId((R.id.financialInsightsJourney_insightsScreen_periodAmount)) }
    val periodAmountShimmer =
        KImageView { withId(R.id.financialInsightsJourney_insightsScreen_periodAmount_shimmer) }
    val periodSpendingLabel =
        KTextView { withId(R.id.financialInsightsJourney_insightsScreen_periodSpendingLabel) }
    val screenRecyclerView =
        KRecyclerView(
            builder = { withId(R.id.financialInsightsJourney_insightsScreen_recyclerView) },
            itemTypeBuilder = {
                itemType(::BudgetsSectionItem)
                itemType(::SpendingCategoriesItem)
            }
        )
    val errorStateView = KView {
        withId(R.id.financialInsightsJourney_insightsScreen_errorStateView)
    }

    internal class BudgetsSectionItem(parent: Matcher<View>) :
        KRecyclerItem<BudgetsSectionItem>(parent) {

        val budgetIcon: KImageView =
            KImageView(parent) { withId(R.id.financialInsightsJourney_budgetItem_categoryImage) }
        val sectionTitle: KTextView =
            KTextView(parent) { withId(R.id.financialInsightsJourney_sectionHeader_title) }
        val createStateTitle = KTextView(parent) {
            withId(R.id.financialInsightsJourney_budgetSection_createStateTitle)
        }
        val createBudgetAction: KBackbaseButton =
            KBackbaseButton(parent) { withId(R.id.financialInsightsJourney_sectionHeader_actionButton) }
        val budgetSectionRecyclerView: KRecyclerView = KRecyclerView(
            parent,
            builder = { withId(R.id.financialInsightsJourney_budgetSection_recyclerView) },
            itemTypeBuilder = { itemType(::BudgetItem) },
        )
    }

    internal class SpendingCategoriesItem(parent: Matcher<View>) :
        KRecyclerItem<SpendingCategoriesItem>(parent) {
        val label = KTextView(parent) {
            withId(R.id.financialInsightsJourney_spendingCategories_label)
        }
        val emptyStateView = KView(parent) {
            withId(R.id.financialInsightsJourney_spendingCategories_errorStateView)
        }
        val spendingCategoriesRecyclerView = KRecyclerView(
            parent,
            builder = { withId(R.id.financialInsightsJourney_spendingCategories_recyclerView) },
            itemTypeBuilder = { itemType(::SpendingCategoryItem) },
        )
    }

    internal class BudgetItem(parent: Matcher<View>) : KRecyclerItem<BudgetItem>(parent) {
        val icon = KImageView(parent) {
            withId(R.id.financialInsightsJourney_budgetItem_categoryImage)
        }
        val progress = KProgressBar(parent) {
            withId(R.id.financialInsightsJourney_budgetItem_progress)
        }
        val title = KTextView(parent) {
            withId(R.id.financialInsightsJourney_budgetItem_title)
        }
        val subtitle = KTextView(parent) {
            withId(R.id.financialInsightsJourney_budgetItem_subtitle)
        }
        val accessoryText = KTextView(parent) {
            withId(R.id.financialInsightsJourney_budgetItem_accessory_text)
        }
        val container = KView(parent) {
            withId(R.id.financialInsightsJourney_budgetItem_container)
        }
    }

    internal class SpendingCategoryItem(parent: Matcher<View>) :
        KRecyclerItem<SpendingCategoryItem>(parent) {

        val icon = KImageView(parent) {
            withParent {
                withId(R.id.financialInsightsJourney_spendingCategory_icon)
            }
            isAssignableFrom(ImageView::class.java)
        }
        val name = KTextView(parent) {
            withId(R.id.financialInsightsJourney_spendingCategory_name)
        }
        val amount = KTextView(parent) {
            withId(R.id.financialInsightsJourney_spendingCategory_amount)
        }
        val portion = KTextView(parent) {
            withId(R.id.financialInsightsJourney_spendingCategory_portion)
        }
    }

    fun assertPeriodNameIsDisplayed() {
        waitForView(R.id.financialInsightsJourney_insightsScreen_periodName, 5, TimeUnit.SECONDS)
        periodName.isDisplayed()
    }

    fun createBudget() {
        if (checkIfCreateBudgetButtonIsDisplayed()) {
            screenRecyclerView.childAt<BudgetsSectionItem>(0) {
                createStateTitle.click()
            }
        } else {
            tapOnNewBudgetBtn()
        }
    }

    fun tapOnNewBudgetBtn() {
        screenRecyclerView.childAt<BudgetsSectionItem>(0) {
            createBudgetAction.click()
        }
    }

    private fun checkIfCreateBudgetButtonIsDisplayed(): Boolean {
        return try {
            KView { withId(R.id.financialInsightsJourney_budgetSection_createStateTitle) }.isDisplayed()
            true
        } catch (_: AssertionError) {
            false
        }
    }

    fun assertHasBudgetWithAmount(amount: String) {
        this.screenRecyclerView {
            childAt<BudgetsSectionItem>(0) {
                this.isDisplayed()
                this.budgetSectionRecyclerView {
                    val innerBudgetItem: BudgetItem = childWith<BudgetItem> {
                        withDescendant {
                            withId(R.id.financialInsightsJourney_budgetItem_subtitle)
                            containsText(amount)
                        }
                    }
                    innerBudgetItem.isDisplayed()
                }
            }
        }
    }

    fun isBudgetWithAmountDisplayed(amount: String) : Boolean{
        return try {
            assertHasBudgetWithAmount(amount)
            true
        } catch (_:NoMatchingViewException){
            false
        }catch (_: AssertionError) {
            false
        } catch (_ : Exception) {
            false
        }
    }

    fun openBudgetWithAmount(amount: String) {
        this.screenRecyclerView {
            childAt<BudgetsSectionItem>(0) {
                this.isDisplayed()
                this.budgetSectionRecyclerView {
                    val innerBudgetItem: BudgetItem = childWith<BudgetItem> {
                        withDescendant {
                            withId(R.id.financialInsightsJourney_budgetItem_subtitle)
                            containsText(amount)
                            isFirst()
                        }
                    }
                    innerBudgetItem.click()
                }
            }
        }
    }

    fun assertSpendingByCategoryLabelShown() {
        this.screenRecyclerView {
            childWith<SpendingCategoriesItem> {
                isDisplayed()
            } perform {
                label.hasText(FinancialInsightsJourneyStrings.financialInsights_insights_insightsScreen_labels_spendingByCategory_title)
                label.isDisplayed()
            }
        }
    }

    fun tapOnFirstSpendingCategoryItem() {
        this.screenRecyclerView.childWith<SpendingCategoriesItem> {
            isDisplayed()
        } perform {
            spendingCategoriesRecyclerView.childAt<SpendingCategoryItem>(0) {
                click()
            }
        }
    }

    fun assertPeriodTotalSpendingShown() {
        waitForUiThread(3, TimeUnit.SECONDS) // Wait for the UI to update with the period total spending
        periodName.isDisplayed()
        periodAmount.isDisplayed()
    }

    fun tapOnPreviousPeriodAction() {
        previousPeriod.click()
    }

    fun tapOnNextPeriodAction() {
        nextPeriod.click()
    }
}