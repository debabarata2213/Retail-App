package com.backbase.modelbank.businessbankingapp.tests.batches.manage_batch_payments.view_batches

import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub.openMoveMoneyHub
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.batches.api.ManualBatchesProvider
import com.backbase.android.uitest.screen.batches.screen.BatchesListScreen
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Test

@Tag("Batches")
@TestMapping (
    journey = "Batches",
    feature = "Manage Batch Payments",
    subfeature = "View Batches list"
)
class ViewBatchesList : BaseTest() {

    @Test
    fun viewBatchesList() = run {
        val batchName = TestData().getUniqueBatchName()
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
    }
}