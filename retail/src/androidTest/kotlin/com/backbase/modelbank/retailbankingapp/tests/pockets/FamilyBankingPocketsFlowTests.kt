package com.backbase.modelbank.retailbankingapp.tests.pockets

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.households.ParticipantListScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.screen.pockets.PocketsData
import com.backbase.modelbank.retailbankingapp.screen.pockets.PocketsScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import org.junit.After
import org.junit.Before
import org.junit.Test

class FamilyBankingPocketsFlowTests: BaseTest() {

    @Before
    override fun launchApp() {
        userName = userData.usernameFamily
        super.launchApp()

        application(appInitializationRule) {
            MainBottomMenuScreen {
                openTab(R.id.retailAccountsTab)
            }
            TopBar {
                openFamily()
            }
            ParticipantListScreen {
                tapOnFirstAccount()
            }
            DashboardScreen{
                validatePocketsTileIsDisplayed()
            }
            PocketsScreen {
                navigateToPocketsFromDashboard()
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
    fun givenParentOpenedChildContext_whenCreatePocketAddMoneyWithDrawDeletePocketToChildAccount() =
        run {
            step("Create Pocket") {
                PocketsScreen {
                    createPocketFamily()
                }
                step("Add money") {
                    PocketsScreen {
                        performAddMoneyNowFlow(PocketsData.amount)
                    }
                }
                step("Withdraw and Delete pocket") {
                    PocketsScreen.performPocketDeleteFlow(PocketsData.amount)
                }
            }
        }
}