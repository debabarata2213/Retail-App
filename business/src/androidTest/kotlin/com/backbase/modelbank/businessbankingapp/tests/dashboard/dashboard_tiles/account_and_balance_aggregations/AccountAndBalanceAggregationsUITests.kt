package com.backbase.modelbank.businessbankingapp.tests.dashboard.dashboard_tiles.account_and_balance_aggregations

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
    subfeature = "Account And Balance Aggregations"
)
class AccountAndBalanceAggregationsUITests : BaseTest() {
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
    fun dashboard_tiles_account_and_balance_aggregations() = run {
        step("Validate accounts and transactions tiles") {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
                if (isTotalBalanceTileDisplayed()) {
                    validateTotalBalanceTileIsDisplayed()
                    tapOnTotalBalance()
                    validateTotalBalanceDetailIsDisplayed()
                    pressBack()
                    validateDashboardScreenIsDisplayed()
                } else {
                    validateTotalBalanceTileIsDoesNotExist()
                }
                if (isAccountTileIsDisplayed()) {
                    validateAccountTileIsDisplayed()
                    tapOnFirstAccount()
                    validateAccountDetailIsOpened()
                } else {
                    validateAccountTileIsDoesNotExist()
                }
            }
        }
    }
}
