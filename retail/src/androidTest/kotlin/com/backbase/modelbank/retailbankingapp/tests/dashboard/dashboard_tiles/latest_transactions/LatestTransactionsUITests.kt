package com.backbase.modelbank.retailbankingapp.tests.dashboard.dashboard_tiles.latest_transactions

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Test

@Tag("Dashboard")
@TestMapping(
    journey = "Dashboard",
    feature = "Dashboard Tiles",
    subfeature = "Latest Transactions"
)
class LatestTransactionsUITests : BaseTest() {

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun dashboard_tiles_latest_transactions() = run {
        step("Validate latest transactions tile") {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
                if (isLatestTransactionTileDisplayed()) {
                    validateLatestTransactionIsDisplayed()
                } else {
                    validateLatestTransactionTileIsDoesNotExist()
                }
            }
        }
    }
}