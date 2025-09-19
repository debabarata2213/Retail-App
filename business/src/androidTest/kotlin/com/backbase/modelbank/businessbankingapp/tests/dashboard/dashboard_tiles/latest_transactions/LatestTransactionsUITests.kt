package com.backbase.modelbank.businessbankingapp.tests.dashboard.dashboard_tiles.latest_transactions

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Dashboard")
@TestMapping(
    journey = "Dashboard",
    feature = "Dashboard Tiles",
    subfeature = "Latest Transactions"
)
class LatestTransactionsUITests : BaseTest() {
    @Before
    fun setUp() {
        authorize()
    }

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
