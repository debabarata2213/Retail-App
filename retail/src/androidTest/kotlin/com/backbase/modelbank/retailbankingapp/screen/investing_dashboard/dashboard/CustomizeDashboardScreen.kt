package com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.dashboard

import android.view.View
import com.backbase.android.wealth.journey.diDashboard.R
import io.github.kakaocup.kakao.check.KCheckBox
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object CustomizeDashboardScreen: Screen<CustomizeDashboardScreen>() {
    private val customizeDashboardContentView = KView { withId(R.id.diDashboard_customiseDashboard_content) }
    private val descriptionHeader = KView { withId(R.id.diDashboard_customiseDashboard_description) }
    private val selectAllButton = KButton { withId(R.id.diDashboard_customiseDashboard_portfolioSelection_button) }
    private val portfolioListRecycler = KRecyclerView(
        builder = { withId(R.id.diDashboard_customiseDashboard_portfolioSelection_portfolioList) },
        itemTypeBuilder = { itemType(CustomizeDashboardScreen::PortfolioItem) }
    )
    internal class PortfolioItem(parent: Matcher<View>) : KRecyclerItem<PortfolioItem>(parent) {
        val checkbox = KCheckBox(parent) { withId(R.id.diDashboard_customiseDashboard_portfolioSelection_portfolioItems_checkbox) }
        val title = KTextView(parent) { withId(R.id.diDashboard_customiseDashboard_portfolioSelection_portfolioItems_title) }
        val balance = KTextView(parent) { withId(R.id.diDashboard_customiseDashboard_portfolioSelection_portfolioItems_balance) }
    }
    private val applyChangesButton = KView { withId(R.id.diDashboard_customiseDashboard_applyChangesButton) }

    fun assertIfCustomizeDashboardIsDisplayed() {
        customizeDashboardContentView.isDisplayed()
    }

    fun assertIfDescriptionHeaderIsDisplayed() {
        descriptionHeader.isDisplayed()
    }

    fun assertIfSelectAllButtonIsDisplayed() {
        selectAllButton.isDisplayed()
    }

    fun assertIfFPortfolioInformationIsDisplayed() {
        portfolioListRecycler.children<PortfolioItem> {
            checkbox.isDisplayed()
            title.hasAnyText()
            balance.isDisplayed()
        }
    }

    fun getPortfolioIndexByName(portfolioName: String) : Int {
        return portfolioListRecycler.getPosition {
            withDescendant {
                withText(portfolioName)
            }
        }
    }

    fun checkPortfolioByIndex(position: Int) {
        portfolioListRecycler.childAt<PortfolioItem>(position) {
            checkbox.setChecked(true)
        }
    }

    fun assertIfPortfolioByIndexIsSelected(position: Int) {
        portfolioListRecycler.childAt<PortfolioItem>(position) {
            checkbox.isChecked()
        }
    }

    fun uncheckAllPortfolios() {
        portfolioListRecycler.children<PortfolioItem> {
            checkbox.setChecked(false)
        }
    }

    fun tapOnApplyChangesButton() {
        applyChangesButton.click()
    }
}