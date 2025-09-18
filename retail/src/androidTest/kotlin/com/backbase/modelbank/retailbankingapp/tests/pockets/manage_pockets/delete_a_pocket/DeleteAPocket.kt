package com.backbase.modelbank.retailbankingapp.tests.pockets.manage_pockets.delete_a_pocket

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.screen.pockets.NewPocketScreen
import com.backbase.modelbank.retailbankingapp.screen.pockets.PocketDetailsScreen
import com.backbase.modelbank.retailbankingapp.screen.pockets.PocketsData
import com.backbase.modelbank.retailbankingapp.screen.pockets.PocketsListScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Pockets")
@TestMapping(
    journey = "Pockets",
    feature = "Manage Pockets",
    subfeature = "Delete A Pocket"
)
class DeleteAPocket: BaseTest() {

    @Before
    fun setUp() {
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
            }
            AccountsScreen {
                assertIfAccountsScreenIsDisplayed()
            }
            TopBar {
                openPockets()
            }
            PocketsListScreen {
                skipWelcomeScreen()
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
    fun manage_pockets_delete_a_pocket() =
        run {
            step("Create pocket") {
                PocketsListScreen {
                    clickOnCreatePocketButton()
                }

                NewPocketScreen {
                    typePocketName(PocketsData.pocketName)
                    tapPocketCreationPocketImageAndNameContinue()
                    typeAmount(PocketsData.amount)
                    tapContinuePocketCreationPocketGoal()
                    tapConfirm()
                    tapViewPocketOnSuccess()
                }
            }

            step("Delete the created pocket") {
                PocketDetailsScreen {
                    tapOnMore()
                    tapOnDelete()
                    tapConfirmDelete()
                    assertPocketListDoesNotContainPocket(PocketsData.pocketName)
                }
            }
        }
}