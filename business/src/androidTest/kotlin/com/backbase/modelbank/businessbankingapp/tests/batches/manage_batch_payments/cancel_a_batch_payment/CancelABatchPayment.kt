package com.backbase.modelbank.businessbankingapp.tests.batches.manage_batch_payments.cancel_a_batch_payment

import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub.openMoveMoneyHub
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.batches.api.ManualBatchesProvider
import com.backbase.android.uitest.screen.batches.model.BatchStatus.CANCELLED
import com.backbase.android.uitest.screen.batches.screen.ApproveRejectCommentScreen
import com.backbase.android.uitest.screen.batches.screen.BatchDetailsScreen
import com.backbase.android.uitest.screen.batches.screen.BatchesListScreen
import com.backbase.android.uitest.screen.batches.screen.BatchesSearchScreen
import com.backbase.android.uitest.screen.batches.screen.CancelAlert
import com.backbase.android.uitest.screen.batches.screen.ConfirmationScreen
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.PASSCODE
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.android.uitest.screen.identity.identityPasscodeScreen
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Batches")
@TestMapping (
    journey = "Batches",
    feature = "Manage Batch Payments",
    subfeature = "Cancel a batch payment"
)
class CancelBatchPayment : BaseTest() {
    private lateinit var batchName: String

    @Before
    fun addAndApproveBatch() = run {
        batchName = TestData().getUniqueBatchName()
        val batchExecutionDate = "21/11/2037"

        step("Authorize user") {
            authorize()
        }
        step("Add batch with api call") {
            ManualBatchesProvider()
                .createBatchWithUploadedFile(batchName, batchExecutionDate)
        }
        step("Navigate to Batches") {
            bottomHub {
                openMoveMoneyHub()
            }
            HeaderTab {
                tapOnHeaderTabWithText(R.string.bb_batches_tab)
            }
        }
        step("Validate batches screen is displayed with batches") {
            BatchesListScreen {
                checkBatchesJourneyIsDisplayed()
                isAnyBatchInTheList()
            }
        }
        step("Search for batch and open it") {
            BatchesListScreen {
                clickSearchBar()
            }
            BatchesSearchScreen {
                verifySearchFieldIsDisplayed()
                searchWithKeyword(batchName)
                flakySafely(7000) {
                    openFirstBatchInList()
                }
            }
        }
        step("Approve batch") {
            BatchDetailsScreen {
                checkApprovalLogSectionIsDisplayed()
                clickApprove()
            }
            ApproveRejectCommentScreen {
                clickApprove()
            }
            identityPasscodeScreen {
                enterPasscodeScreen(PASSCODE)
            }
            ConfirmationScreen {
                clickDone()
            }
        }
    }

    @Test
    fun cancelBatchPayment() = run {
        step("Open again batch") {
            BatchesSearchScreen {
                verifySearchFieldIsDisplayed()
                flakySafely(7000) {
                    openFirstBatchInList()
                }
            }
        }
        step("Cancel batch") {
            BatchDetailsScreen {
                checkApprovalLogSectionIsDisplayed()
                clickCancelBatch()
            }
            CancelAlert {
                clickOk()
            }
            ConfirmationScreen {
                clickDone()
            }
        }
        step("Validate batch status is cancelled") {
            BatchesSearchScreen {
                verifySearchFieldIsDisplayed()
                flakySafely(7000) {
                    openFirstBatchInList()
                }
            }
            BatchDetailsScreen {
                hasStatus(CANCELLED)
            }
        }
    }
}