package com.backbase.modelbank.retailbankingapp.tests.payments

import com.backbase.android.flow.testing.ui.waitForUiThread
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsJourneyScope
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.contacts_business.ContactSearchScreen
import com.backbase.android.uitest.screen.contacts_retail.ContactsDetailScreen
import com.backbase.android.uitest.screen.contacts_retail.ContactsScreen
import com.backbase.android.uitest.screen.contacts_retail.M2MContactsScreen
import com.backbase.android.uitest.screen.contacts_retail.testM2MAccountNumber
import com.backbase.android.uitest.screen.contacts_retail.testM2MContactName
import com.backbase.android.uitest.screen.identity.IdentityPasscodeScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferResultScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferReviewScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferScreen
import com.backbase.android.uitest.screen.retail_payments.MoveMoneyScreen
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.ScheduledTransferDetailScreen
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.ScheduledTransferScreen
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.ScheduledTransfersData
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.ScheduledTransfersData.editedScheduledAmount
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.TestPaymentState
import com.backbase.android.uitest.screen.retail_payments.sendMoneyToSomeone.AddRecipientScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.koin.core.context.loadKoinModules
import org.koin.core.module.Module
import org.koin.dsl.module

class MoneyToMemberFlowTest: BaseTest() {

    private val testPaymentState = TestPaymentState()
    private val testModule: Module = module {
        scope<UpcomingPaymentsJourneyScope> {
            scoped {
                testPaymentState
            }
        }
    }

    @Before
    fun setup() {
        loadKoinModules(testModule)
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openAccounts(R.id.retailMoveMoneyTab)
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
    fun givenMoveMoneyLaunched_whenUserSendMoneyToNewRecipient_thenTransactionCanBeSuccess() =
        run {
            testPaymentState.isEdited = false

            MoveMoneyScreen {
                openSendMoneyToMember()
            }
            step("Creating M2M payment by adding new contact") {
                M2MContactsScreen {
                    clickOnAddNewM2MContact()
                }
                AddRecipientScreen {
                    checkIfAddMoneyToMemberRecipientScreenIsDisplayed()
                    enterTextToAddContactNameInputEditText(testM2MContactName)
                    enterTextToAddContactAccountNumberInputEditText(testM2MAccountNumber)
                    switchOnSaveContact()
                    clickContinue()
                }
                MakeTransferScreen {
                    selectAccount(index = 1)
                    clickContinue()
                    fillAmount(ScheduledTransfersData.scheduledAmount)
                    tapOnReview()
                }
                MakeTransferReviewScreen {
                    tapSubmit()
                }

                MakeTransferResultScreen {
                    checkIfMakeM2MTransferResultScreenIsDisplayed()
                    checkIfM2MMessageNewContactSavedIsDisplayed(testM2MContactName)
                    tapDone()
                }
            }
            MoveMoneyScreen {
                openSendMoneyToMember()
            }
            step("Creating M2M payment for an existing recipient") {
                M2MContactsScreen {
                    tapOnM2MContact(testM2MContactName)
                }
                MakeTransferScreen {
                    selectAccount(index = 1)
                    clickContinue()
                    fillAmount(ScheduledTransfersData.scheduledAmount)
                    tapOnReview()
                }
                MakeTransferReviewScreen {
                    tapSubmit()
                }

                MakeTransferResultScreen {
                    checkIfMakeM2MTransferResultScreenIsDisplayed()
                    tapDone()
                }

                step("Deleting contact that is used for M2M") {
                    TopBar {
                        openMoveMoney()
                    }
                    MoveMoneyScreen {
                        openContacts()
                    }
                    ContactsScreen {
                        swipeToRefresh()
                        tapSearchButton()
                    }
                    ContactSearchScreen {
                        searchWithKeyword(testM2MContactName)
                        clickContactWithIndex(0)
                    }
                    ContactsDetailScreen {
                        tapDeleteButton()
                        tapDeleteAlert()
                        tapDoneButton()
                    }
                }
            }
        }

    @Test
    fun givenMoveMoneyLaunched_whenUserSendMoneyToNewRecipient_thenEditM2MTransactionCanBeSuccess() =
        run {
            testPaymentState.isEdited = false
            MoveMoneyScreen {
                openSendMoneyToMember()
            }

            step("Creating M2M payment by adding new contact") {
                M2MContactsScreen {
                    clickOnAddNewM2MContact()
                }
                AddRecipientScreen {
                    checkIfAddMoneyToMemberRecipientScreenIsDisplayed()
                    enterTextToAddContactNameInputEditText(testM2MContactName)
                    enterTextToAddContactAccountNumberInputEditText(testM2MAccountNumber)
                    switchOnSaveContact()
                    clickContinue()
                }
                MakeTransferScreen {
                    selectAccount(index = 0)
                    clickContinue()
                    fillAmount(ScheduledTransfersData.scheduledAmount)
                    selectLaterScheduleOption()
                    selectDate()
                    tapOnReview()
                }
                MakeTransferReviewScreen {
                    tapSubmit()
                }

                MakeTransferResultScreen {
                    checkIfScheduledTransferCompletedTitleIsDisplayed()
                    tapDone()
                }
            }
            step("Editing the Scheduled Transfer of M2M payment") {
                TopBar {
                    openScheduledTransfers()
                }
                ScheduledTransferScreen {
                    swipeRefresh()
                    tapOnScheduledTransferWithText(testM2MContactName)
                }
                ScheduledTransferDetailScreen {
                    tapOnEdit()
                }
                MakeTransferScreen {
                    editAmount(editedScheduledAmount)
                    tapOnReview()
                }
                MakeTransferReviewScreen {
                    tapSubmit()
                }

                MakeTransferResultScreen {
                    checkIfScheduledTransferCompletedTitleIsDisplayed()
                    tapDone()
                }
                TopBar {
                    openScheduledTransfers()
                }
                ScheduledTransferScreen {
                    swipeRefresh()
                    tapOnScheduledTransferWithText(testM2MContactName)
                    checkIfUpdatedAmountIsDisplayed(editedScheduledAmount)
                }
            }
            step("Deleting the Scheduled Transfer of M2M payment") {
                ScheduledTransferDetailScreen {
                    tapOnCancel()
                    tapOnCancelTransferOnPopup()
                    tapOnBack()
                }
            }
            step("Deleting contact that is used for M2M") {
                TopBar {
                    openMoveMoney()
                }
                MoveMoneyScreen {
                    openContacts()
                }
                ContactsScreen {
                    swipeToRefresh()
                    tapSearchButton()
                }
                ContactSearchScreen {
                    searchWithKeyword(testM2MContactName)
                    clickContactWithIndex(0)
                }

                ContactsDetailScreen {
                    tapDeleteButton()
                    tapDeleteAlert()
                    tapDoneButton()
                }
            }
        }
}

