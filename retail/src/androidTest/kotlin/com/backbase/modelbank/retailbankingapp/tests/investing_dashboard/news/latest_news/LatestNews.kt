package com.backbase.modelbank.retailbankingapp.tests.investing_dashboard.news.latest_news

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.dashboard.InvestingDashboardScreen
import com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.dashboard.NewsAndInsightsScreen
import com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.dashboard.NewsFullScreen
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Investing Dashboard")
@TestMapping(
    journey = "Investing Dashboard",
    feature = "News",
    subfeature = "Latest news"
)
class LatestNews : BaseTest() {
    @Before
    fun setUp() {
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openInvesting(R.id.wealthInvestingTab)
            }
        }
    }

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun viewLatestNewsCarrousel() = run {
        step("Verify Latest news carrousel cards and information are displayed") {
            InvestingDashboardScreen {
                latestNewsCard {
                    flakySafely(10000) {
                        assertIfLatestNewsCarrouselIsDisplayed()
                        assertIfLatestNewsCarrouselViewAllButtonIsDisplayed()
                        assertIfNewsCardInformationIsDisplayed()
                        tapOnLatestNewsViewAllButton()
                    }
                }
            }
        }
        step("Verify News information in News and Insights screen") {
            NewsAndInsightsScreen {
                flakySafely(8000) {
                    assertIfNewsCardInformationIsDisplayed()
                    tapOnFirstNewsArrowButton()
                }
            }
        }
        step("Verify News information in News full screen") {
            NewsFullScreen {
                assertIfNewsCardInformationIsDisplayed()
                tapOnCloseButton()
            }
        }
        step("Navigate back to Dashboard screen") {
            NewsAndInsightsScreen {
                assertIfNewsAndInsightScreenIsDisplayed()
                tapOnBackButton()
            }
            InvestingDashboardScreen {
                latestNewsCard {
                    flakySafely(8000) {
                        assertIfLatestNewsCarrouselIsDisplayed()
                        tapOnReadMoreOfFirstNewsCard()
                    }
                }
            }
        }
        step("Verify that I can navigate to News full screen from Latest news carrousel") {
            NewsFullScreen {
                assertIfNewsCardInformationIsDisplayed()
                tapOnCloseButton()
            }
        }
        step("Navigate back to Dashboard screen") {
            InvestingDashboardScreen {
                latestNewsCard {
                    flakySafely(8000) {
                        assertIfLatestNewsCarrouselIsDisplayed()
                    }
                }
            }
        }
    }
}