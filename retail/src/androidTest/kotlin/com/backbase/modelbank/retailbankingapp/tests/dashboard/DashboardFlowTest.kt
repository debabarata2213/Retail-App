package com.backbase.modelbank.retailbankingapp.tests.dashboard

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardPersonalisationScreen
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import org.junit.After
import org.junit.Test

class DashboardFlowTest : BaseTest() {

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun validatePocketsAndInsightsTiles(){
        run {
            DashboardScreen {
                flakySafely(20000){
                    validateDashboardScreenIsDisplayed()
                    validateTopSpendTile()
                    validateCashFlowTileIsDisplayed()
                    validatePocketsTile()
                }
            }
        }
    }

    @Test
    fun validateDashboardPersonalisationNavigation() = run {
        step("Validate customize dashboard navigation") {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
                tapOnCustomizeDashboard()
            }
            DashboardPersonalisationScreen {
                tapOnCustomizeDashboard()
                tapOnUpdateDashboard()
            }
            DashboardScreen {
                flakySafely(20000) {
                    validateDashboardScreenIsDisplayed()
                }
            }
        }
    }

    @Test
    fun validateDashboardQuickActionPersonalisationNavigation() = run {
        step("Validate customize dashboard navigation") {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
                tapOnCustomizeDashboard()
            }
            DashboardPersonalisationScreen {
                tapOnCustomizeDashboard()
                if (checkQuickActionCustomizationAvailable()) {
                    clickOnQuickActionTileCustomization()
                    if (checkUpdateQuickActionVisible()) {
                        tapOnUpdateQuickActionUpdate()
                        tapOnUpdateDashboard()
                    } else {
                        tapOnUpdateDashboard()
                    }
                } else {
                    tapOnUpdateDashboard()
                }
            }
            DashboardScreen {
                flakySafely(30000) {
                    validateDashboardScreenIsDisplayed()
                }
            }

        }
    }
}