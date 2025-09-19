package com.backbase.modelbank.retailbankingapp.tests.pockets.manage_pockets.view_pocket_details_with_transactions

import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.screen.pockets.NewPocketScreen
import com.backbase.modelbank.retailbankingapp.screen.pockets.PocketDetailsScreen
import com.backbase.modelbank.retailbankingapp.screen.pockets.PocketsData
import com.backbase.modelbank.retailbankingapp.screen.pockets.PocketsListScreen
import com.backbase.modelbank.retailbankingapp.screen.pockets.TransferMoneyScreen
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
    subfeature = "View Pocket Details With Transactions"
)
class ViewPocketDetailsWithTransactions: BaseTest() {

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
    fun manage_pockets_view_pocket_details_with_transactions() =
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

            step("Add money to the pocket") {
                PocketDetailsScreen {
                    tapAddMoney()
                }

                TransferMoneyScreen {
                    tapOnAccountSelector()
                    tapOnTestFirstArrangement()
                    typeAmount(PocketsData.amount)
                    tapLaterTab()
                    tapRecurringTab()
                    tapNowTab()
                    tapConfirmAction()
                    tapConfirmAndTransferButton()
                    tapViewPocketOnSuccess()
                }
            }

            step("Assert transaction list and quick action buttons are displayed") {
                PocketDetailsScreen {
                    assertTransactionListDisplayed()
                    assertAddMoneyButtonIsDisplayed()
                    assertWithdrawMoneyButtonIsDisplayed()
                }
            }

            step("withdraw money") {
                PocketDetailsScreen {
                    tapOnMore()
                    tapOnDelete()
                    tapConfirmWithdraw()
                }

                TransferMoneyScreen {
                    tapOnAccountSelector()
                    tapOnTestFirstArrangement()
                    typeAmount(PocketsData.amount)
                    tapConfirmAction()
                    tapConfirmAndTransferButton()
                    tapViewPocketOnSuccess()
                }
            }
        }
}