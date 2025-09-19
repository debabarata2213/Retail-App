package com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.dashboard

import com.backbase.android.wealth.journey.diDashboard.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object NewsFullScreen: Screen<NewsFullScreen>() {
    private val newsImage = KView { withId(R.id.diDashboard_news_detail_image) }
    private val newsTitle = KTextView { withId(R.id.diDashboard_news_detail_title) }
    private val newsBody = KView { withId(R.id.diDashboard_news_detail_body) }
    private val newsCloseButton = KButton {
        withContentDescription(R.string.wealthDiDashboard_backButton_accessibilityContentDescription)
    }

    fun assertIfNewsCardInformationIsDisplayed() {
        newsImage.isDisplayed()
        newsTitle.hasAnyText()
        newsBody.isDisplayed()
    }

    fun tapOnCloseButton() {
        newsCloseButton.click()
    }
}