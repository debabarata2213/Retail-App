package com.backbase.modelbank.retailbankingapp.tests.pockets.manage_pockets.view_the_list_of_pockets

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.screen.pockets.NewPocketScreen
import com.backbase.modelbank.retailbankingapp.screen.pockets.PocketDetailsScreen
import com.backbase.modelbank.retailbankingapp.screen.pockets.PocketsData
import com.backbase.modelbank.retailbankingapp.screen.pockets.PocketsListScreen
import com.backbase.modelbank.retailbankingapp.screen.pockets.PocketsScreen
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
    subfeature = "View The List Of Pockets"
)
class ViewTheListOfPockets: BaseTest() {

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
    fun tearDown() = run {
        step("Delete the created pocket") {
            PocketDetailsScreen {
                tapOnMore()
                tapOnDelete()
                tapConfirmDelete()
            }

            PocketsListScreen {
                assertPocketListDoesNotContainPocket(PocketsData.pocketName)
            }
        }

        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun manage_pockets_view_list_of_pockets() =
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

                PocketDetailsScreen {
                    navigateBack()
                }
            }

            step("Assert if pockets list displayed") {
                PocketsListScreen {
                    assertIfPocketsListDisplayedWithPocket(PocketsData.pocketName)
                    tapOnPocketByName(PocketsData.pocketName)
                }
            }
        }
}