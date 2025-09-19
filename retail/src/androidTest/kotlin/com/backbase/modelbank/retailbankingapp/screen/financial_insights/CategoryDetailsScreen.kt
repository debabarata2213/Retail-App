package com.backbase.modelbank.retailbankingapp.screen.financial_insights

import android.view.View
import android.widget.ImageView
import com.backbase.android.retail.journey.financialinsights.R
import com.backbase.android.uitest.screen.common.waitForView
import com.kaspersky.kaspresso.screens.KScreen
import io.github.kakaocup.kakao.common.views.KBaseView
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.progress.KProgressBar
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.scroll.KScrollView
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import io.github.kakaocup.kakao.toolbar.KToolbar
import org.hamcrest.Matcher
import java.util.concurrent.TimeUnit
import com.backbase.android.retail.journey.financialinsights.category.details.CategoryDetailsScreen as JourneyCategoryDetailsScreen

/**
 * Created by Backbase RnD BV on 24/05/2025.
 */
object CategoryDetailsScreen : KScreen<CategoryDetailsScreen>() {
    override val layoutId: Int = R.layout.financial_insights_journey_category_details_screen
    override val viewClass: Class<*> = JourneyCategoryDetailsScreen::class.java

    override var rootView: KBaseView<*>? =
        KView { withId(R.id.financialInsightsJourney_categoryDetailsScreen_rootView) }
    val snackBarAnchor =
        KView {
            withId(R.id.financialInsightsJourney_categoryDetailsScreen_snackBarAnchor)
        }
    val appBarLayout =
        KView { withId(R.id.financialInsightsJourney_categoryDetailsScreen_appBarLayout) }
    val toolbar = KToolbar { withId(R.id.financialInsightsJourney_categoryDetailsScreen_toolbar) }
    val iconView = KImageView {
        withParent {
            withId(R.id.financialInsightsJourney_categoryDetailsScreen_iconView)
        }
        isAssignableFrom(ImageView::class.java)
    }
    val periodViewContainer =
        KView { withId(R.id.financialInsightsJourney_categoryDetailsScreen_periodSpendingContainer) }
    val periodView =
        KTextView { withId(R.id.financialInsightsJourney_categoryDetailsScreen_periodView) }
    val amountView =
        KTextView { withId(R.id.financialInsightsJourney_categoryDetailsScreen_amountView) }
    val budgetHeader = KView { withId(R.id.financialInsightsJourney_sectionHeader) }
    val budgetSectionTitle = KTextView { withId(R.id.financialInsightsJourney_sectionHeader_title) }
    val budgetManageAction =
        KButton { withId(R.id.financialInsightsJourney_sectionHeader_actionButton) }
    val budgetSectionCard =
        KView { withId(R.id.financialInsightsJourney_categoryDetailsScreen_budgetSection_card) }
    val budgetProgress =
        KProgressBar { withId(R.id.financialInsightsJourney_categoryDetailsScreen_budget_progress) }
    val budgetItemTitle =
        KTextView { withId(R.id.financialInsightsJourney_categoryDetailsScreen_budget_title) }
    val budgetItemSubtitle =
        KTextView { withId(R.id.financialInsightsJourney_budgetItem_subtitle) }
    val budgetItemFirstAccessoryText =
        KTextView { withId(R.id.financialInsightsJourney_categoryDetailsScreen_budget_first_accessory_text) }
    val budgetItemSecondAccessoryText = KTextView {
        withId(R.id.financialInsightsJourney_categoryDetailsScreen_budget_second_accessory_text)
    }
    val budgetCreateStateIcon = KTextView {
        withId(R.id.financialInsightsJourney_categoryDetailsScreen_budgetSection_createStateIcon)
    }
    val budgetCreateStateTitle = KTextView {
        withId(R.id.financialInsightsJourney_categoryDetailsScreen_budgetSection_createStateTitle)
    }
    val progressBar = KProgressBar {
        withId(R.id.financialInsightsJourney_categoryDetailsScreen_progressBar)
    }
    val contentDetailsView = KView {
        withId(R.id.financialInsightsJourney_categoryDetailsScreen_contentView)
    }
    val stateView = KView {
        withId(R.id.financialInsightsJourney_categoryDetailsScreen_errorStateView)
    }
    val transactionsContainer = KView {
        withId(R.id.financialInsightsJourney_categoryDetailsScreen_transactions_contentView)
    }
    val transactionsTitle = KTextView {
        withId(R.id.financialInsightsJourney_categoryDetailsScreen_transactions_title)
    }
    val transactionsStateView = KView {
        withId(R.id.financialInsightsJourney_categoryDetailsScreen_transactions_stateView)
    }
    val shimmerTransactionsView = KView {
        withId(R.id.financialInsightsJourney_categoryDetailsScreen_transactions_shimmerView)
    }
    val transactionsList = KRecyclerView(
        builder = { withId(R.id.financialInsightsJourney_categoryDetailsScreen_transactionsList) },
        itemTypeBuilder = { itemType(::TransactionItem) },
    )
    val footerLoadingView = KView {
        withId(R.id.financialInsightsJourney_transactions_screen_footer_end)
    }
    val scrollView = KScrollView {
        withId(R.id.financialInsightsJourney_categoryDetailsScreen_scrollView)
    }

    val backButton = KView {
        withContentDescription(R.string.financialInsights_budget_categoryDetailsScreen_navigation_back_contentDescription)
    }

    internal class TransactionItem(parent: Matcher<View>) :
        KRecyclerItem<TransactionItem>(parent) {
        val icon: KImageView =
            KImageView(parent) {
                withParent {
                    withId(R.id.backbaseRetail_transactionView_icon)
                }
            }

        val name: KTextView =
            KTextView(parent) { withId(R.id.backbaseRetail_transactionView_name) }
    }

    fun tapOnManageButton() {
        waitForView(
            R.id.financialInsightsJourney_sectionHeader_actionButton,
            timeout = CommonFinancialInsightsSettings.TIMEOUT_SHORT_S,
            unit = TimeUnit.SECONDS,
        )
        budgetManageAction.click()
    }

    fun hasCategoryDetailsBudgetWithAmount(amount: String) {
        budgetItemSubtitle.containsText(amount)
        budgetItemSubtitle.isDisplayed()
    }

    fun checkBudgetAmountNoLongerSeen(amount: String) {
        KView { withText(amount) }.doesNotExist()
    }

    fun assertPeriodViewShown() {
        periodView.isDisplayed()
    }

    fun tapOnBackButton(){
        backButton.click()
    }
}