package com.backbase.modelbank.retailbankingapp.tests.pockets.manage_pockets.create_one_or_more_pockets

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
    subfeature = "Create One Or More Pockets"
)
class CreateOneOrMorePockets: BaseTest() {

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


        }

        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun manage_pockets_create_one_or_more_pockets() =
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

                PocketsListScreen {
                    assertIfPocketsListDisplayedWithPocket(PocketsData.pocketName)
                    tapOnPocketByName(PocketsData.pocketName)
                }
            }
        }
}