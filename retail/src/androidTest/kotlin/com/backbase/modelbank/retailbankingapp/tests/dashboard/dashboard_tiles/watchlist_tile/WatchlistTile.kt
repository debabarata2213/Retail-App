package com.backbase.modelbank.retailbankingapp.tests.dashboard.dashboard_tiles.watchlist_tile

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingInstrumentViewScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Test

@Tag("Dashboard")
@TestMapping(
    journey = "Dashboard",
    feature = "Dashboard Tiles",
    subfeature = "Watchlist tile"
)
class WatchlistTile: BaseTest() {
    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun watchlist_tile() = run {
        step("Validate watchlist tile is displayed") {
            DashboardScreen {
                assertIfWatchlistTileIsDisplayed()
                tapOnFirstFollowedInstrument()
            }
            DigitalInvestingInstrumentViewScreen {
                checkIfInstrumentViewScreenDisplayed()
                pressBack()
            }
            DashboardScreen {
                assertIfWatchlistTileIsDisplayed()
                watchlistTile {
                    assertIfFollowedInstrumentDetailsAreDisplayed()
                }
            }
        }
    }
}