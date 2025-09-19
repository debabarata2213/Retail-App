package com.backbase.modelbank.retailbankingapp.tests.investing_dashboard.customize.modify_portfolio_to_display

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestmentData.portfolioName
import com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.dashboard.CustomizeDashboardScreen
import com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.dashboard.InvestingDashboardScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Investing Dashboard")
@TestMapping(
    journey = "Investing Dashboard",
    feature = "Customize",
    subfeature = "Modify portfolio to display"
)
class ModifyPortfolioToDisplay : BaseTest() {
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
    fun modifyPortfolioToDisplay() = run {
        step("Update portfolio to display in Dashboard") {
            InvestingDashboardScreen {
                flakySafely(10000) {
                    tapOnCustomizeButton()
                }
            }
            CustomizeDashboardScreen {
                assertIfCustomizeDashboardIsDisplayed()
                assertIfDescriptionHeaderIsDisplayed()
                assertIfSelectAllButtonIsDisplayed()
                assertIfFPortfolioInformationIsDisplayed()
                uncheckAllPortfolios()
                val portfolioIndex = getPortfolioIndexByName(portfolioName)
                checkPortfolioByIndex(portfolioIndex)
                assertIfPortfolioByIndexIsSelected(portfolioIndex)
                tapOnApplyChangesButton()
            }
        }
        step("Verify Dashboard cards are displayed") {
            InvestingDashboardScreen {
                assertIfDashboardScreenIsDisplayed()
                headerCard {
                    assertIfPortfoliosHeaderInformationIsDisplayed()
                }
                valueOverTimeCard {
                    assertIfTotalValueOverTimeIsDisplayed()
                }
                allocationsCard {
                    assertIfAllocationsChartIsDisplayed()
                }
                portfolioListCard {
                    assertIfPortfolioWithNameInformation(portfolioName)
                }
                flakySafely(10000) {
                    latestNewsCard {
                        assertIfLatestNewsCarrouselIsDisplayed()
                    }
                }
            }
        }
    }
}