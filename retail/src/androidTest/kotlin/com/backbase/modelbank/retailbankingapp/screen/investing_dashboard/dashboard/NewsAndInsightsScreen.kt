package com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.dashboard

import android.view.View
import com.backbase.android.wealth.journey.diDashboard.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import org.hamcrest.Matcher

object NewsAndInsightsScreen: Screen<NewsAndInsightsScreen>() {
    private val newsListRecyclerView = KRecyclerView(
        builder = { withId(R.id.diDashboard_news_insights_recycler) },
        itemTypeBuilder = { itemType(NewsAndInsightsScreen::NewsCard) }
    )
    internal class NewsCard(parent: Matcher<View>) : KRecyclerItem<NewsCard>(parent) {
        val newsImage = KView(parent) { withId(R.id.wealth_di_dashboard_news_insights_item_icon) }
        val newsTitle = KEditText(parent) { withId(R.id.wealth_di_dashboard_news_insights_item_title) }
        val newsDescription = KEditText(parent) { withId(R.id.wealth_di_dashboard_news_insights_item_excerpt) }
        val newsArrowButton = KButton(parent) { withId(R.id.wealth_di_dashboard_news_insights_item_arrow) }
    }
    private val backIcon = KButton {
        withContentDescription(R.string.wealthDiDashboard_customiseDashboard_backButtonAccessibility)
    }

    fun assertIfNewsCardInformationIsDisplayed() {
        newsListRecyclerView.firstChild<NewsCard> {
            newsImage.isDisplayed()
            newsTitle.hasAnyText()
            newsDescription.hasAnyText()
            newsArrowButton.isDisplayed()
        }
    }

    fun tapOnFirstNewsArrowButton() {
        newsListRecyclerView.firstChild<NewsCard> {
            newsArrowButton.click()
        }
    }

    fun assertIfNewsAndInsightScreenIsDisplayed() {
        newsListRecyclerView.isDisplayed()
    }

    fun tapOnBackButton() {
        backIcon.click()
    }
}