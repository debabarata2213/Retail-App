package com.backbase.modelbank.retailbankingapp.tests.dashboard.dashboard_tiles.investment_valuation_evolution_tile

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.dashboard.InvestingDashboardScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Test

@Tag("Dashboard")
@TestMapping(
    journey = "Dashboard",
    feature = "Dashboard Tiles",
    subfeature = "Investment valuation evolution tile"
)
class InvestmentValuationEvolutionTile: BaseTest() {
    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun investment_valuation_evolution_tile() = run {
        step("Verify Investment valuation evolution tile is displayed") {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
                validateValueOverTimeTile()
            }
        }
        step("Verify user can navigate to Investing Portfolio screen") {
            DashboardScreen {
                clickOnValueOverTimeViewAllButton()
            }
            MainBottomMenuScreen {
                checkIfBottomItemWithNameIsSelected(R.string.usApp_mainMenu_investing)
            }
            InvestingDashboardScreen {
                headerCard {
                    assertIfPortfoliosHeaderInformationIsDisplayed()
                }
            }
        }
    }
}