package com.backbase.modelbank.retailbankingapp.tests.dashboard

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import org.junit.After
import org.junit.Test

class KidLoginDashboardFlowTest : BaseTest() {

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun validateDashboardCoreTiles() {
        run {
            step("Open kid dashboard") {
                DashboardScreen {
                    validateDashboardScreenIsDisplayed()
                }
            }
        }
    }
}