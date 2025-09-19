package com.backbase.modelbank.retailbankingapp.tests.dashboard.dashboard_tiles.orders_tile

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingOrderDetailsScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Test

@Tag("Dashboard")
@TestMapping(
    journey = "Dashboard",
    feature = "Dashboard Tiles",
    subfeature = "Orders tile"
)
class OrdersTile: BaseTest() {
    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun orders_tile() = run {
        step("Validate Orders tile is displayed") {
            DashboardScreen {
                assertIfOrderTileIsDisplayed()
                tapOnFirstOrder()
            }
            DigitalInvestingOrderDetailsScreen {
                assertIfOrderDetailsAreDisplayed()
                tapOnCloseButton()
            }
            DashboardScreen {
                assertIfOrderTileIsDisplayed()
            }
        }
    }
}