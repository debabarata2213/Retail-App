package com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.components

import android.view.View
import com.backbase.android.wealth.journey.diDashboard.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.text.KButton
import org.hamcrest.Matcher

object LatestNewsComponent {
    private val latestNewsCarrouselContainer = KRecyclerView(
        builder = { withId(R.id.diDashboard_dashboard_latestNewsCarousel_container) },
        itemTypeBuilder = { itemType(LatestNewsComponent::NewsCard) }
    )
    internal class NewsCard(parent: Matcher<View>) : KRecyclerItem<NewsCard>(parent) {
        val newsImage = KView(parent) { withId(R.id.diDashboard_dashboard_latestNewCard_image) }
        val newsTitle = KEditText(parent) { withId(R.id.diDashboard_dashboard_latestNewCard_title) }
        val newsDescription = KEditText(parent) { withId(R.id.diDashboard_dashboard_latestNewCard_excerpt) }
        val newsReadMoreButton = KButton(parent) { withId(R.id.diDashboard_dashboard_latestNewCard_readMore_button) }
    }
    private val latestNewsCarrouselViewAllButton = KView {
        withId(R.id.diDashboard_dashboard_latestNewsCarousel_showAll_action)
    }

    fun assertIfLatestNewsCarrouselIsDisplayed() {
        latestNewsCarrouselContainer.isDisplayed()
    }

    fun assertIfLatestNewsCarrouselViewAllButtonIsDisplayed() {
        latestNewsCarrouselViewAllButton.isDisplayed()
    }

    fun assertIfNewsCardInformationIsDisplayed() {
        latestNewsCarrouselContainer.firstChild<NewsCard> {
            newsImage.isDisplayed()
            newsTitle.hasAnyText()
            newsDescription.hasAnyText()
            newsReadMoreButton.isDisplayed()
        }
    }

    fun tapOnLatestNewsViewAllButton() {
        latestNewsCarrouselViewAllButton.click()
    }

    fun tapOnReadMoreOfFirstNewsCard() {
        latestNewsCarrouselContainer.firstChild<NewsCard> {
            newsReadMoreButton {
                isClickable()
                click()
            }
        }
    }
}