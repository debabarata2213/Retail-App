package com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.components

import android.view.View
import com.backbase.android.wealth.journey.diDashboard.R
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import org.hamcrest.Matcher

object PortfolioListComponent {
    private val portfolioListRecycler = KRecyclerView(
        builder = { withId(R.id.diDashboard_dashboard_portfoliosCard_list) },
        itemTypeBuilder = { itemType(PortfolioListComponent::PortfolioItem) }
    )
    internal class PortfolioItem(parent: Matcher<View>) : KRecyclerItem<PortfolioItem>(parent)

    fun assertIfPortfolioListIsDisplayed() {
        portfolioListRecycler.isDisplayed()
    }

    fun assertIfPortfolioWithNameInformation(portfolioName: String) {
        val portfolioItem = portfolioListRecycler.childWith<PortfolioItem> {
            withDescendant {
                withText(portfolioName)
            }
        }
        portfolioItem.hasDescendant {
            withId(R.id.wealthCommon_instrumentLogo_localImageCard)
        }
        portfolioItem.hasDescendant {
            withTag("baseAmount")
            isDisplayed()
        }
        portfolioItem.hasDescendant {
            withTag("percentage")
            isDisplayed()
        }
        portfolioItem.hasDescendant {
            withTag("sparkline")
            isDisplayed()
        }
    }

    fun tapOnPortfolioByName(portfolioName: String) {
        portfolioListRecycler.childWith<PortfolioItem> {
            withDescendant {
                withText(portfolioName)
            }
        }.click()
    }
}