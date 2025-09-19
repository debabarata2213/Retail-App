package com.backbase.android.uitest.screen.batches.api

import com.backbase.android.clients.arrangementmanagerapiv2.api.ProductSummaryApi
import com.backbase.android.clients.arrangementmanagerapiv2.api.ProductSummaryApiParams
import com.backbase.android.clients.arrangementmanagerapiv2.model.ProductSummaryItem
import com.backbase.android.clients.common.CallResult
import com.backbase.android.clients.paymentbatchapiv2.api.BatchOrdersApi
import com.backbase.android.clients.paymentbatchapiv2.api.BatchOrdersApiParams
import com.backbase.android.clients.paymentbatchapiv2.api.BatchUploadsApi
import com.backbase.android.clients.paymentbatchapiv2.api.BatchUploadsApiParams
import com.backbase.android.clients.paymentbatchapiv2.model.BatchOrderPutRequest
import com.backbase.android.clients.paymentbatchapiv2.model.BatchOrdersPostRequest
import com.backbase.android.clients.paymentbatchapiv2.model.BatchPaymentsPostRequest
import com.backbase.android.clients.paymentbatchapiv2.model.BatchStatus
import com.backbase.android.clients.paymentbatchapiv2.model.BatchUploadBulkFile
import com.backbase.android.clients.paymentbatchapiv2.model.CreditDebitIndicator
import com.backbase.android.clients.paymentbatchapiv2.model.Currency
import com.backbase.android.clients.paymentbatchapiv2.model.FileRequestDto
import com.backbase.android.clients.paymentbatchapiv2.model.StartUploadBatchBulkPostRequest
import com.backbase.android.uitest.screen.batches.model.AccountType
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import java.math.BigDecimal
import java.time.LocalDate
import java.time.OffsetDateTime

private const val fileName = "Universal_batches.csv"
private const val fileType = "BB_SEPACT_CSV"

/**
 * Generates and uploads batches as CSV file
 */
class ManualBatchesProvider : KoinComponent {

    private val batchesUploadsApi by inject<BatchUploadsApi>()
    private val batchesApi by inject<BatchOrdersApi>()
    private val productSummaryApi by inject<ProductSummaryApi>()
    private val fromAccount = getFirstArrangementFor(AccountType.FROM)

    fun addManualBatchWithName(batchName: String) {
        val batchDraftId = createBatchDraftWithName(batchName)

        addPaymentToBatchDraft(batchDraftId)
        confirmBatchWithDraftId(batchDraftId)
    }

    fun createBatchWithUploadedFile(batchName: String, batchExecutionDate: String) {
        val fileContent = prepareBatchUploadFileContent(batchName, batchExecutionDate)
        val batchUploadId = startBatchUpload(fileContent)
        createBatchOrder(batchUploadId, fileContent)
    }

    private fun prepareBatchWithName(batchName: String): BatchOrdersApiParams.PostBatchOrders {
        return BatchOrdersApiParams.PostBatchOrders {
            batchOrdersPostRequest = BatchOrdersPostRequest {
                type = BATCH_TYPE
                name = batchName
                arrangementId = fromAccount.id
                requestedExecutionDate = LocalDate.now().plusDays(120)
            }
        }
    }

    private fun createBatchDraftWithName(batchName: String): String {
        return when (val response = batchesApi.postBatchOrders(prepareBatchWithName(batchName))
            .parseExecute()) {
            is CallResult.Success -> response.data.id
            else -> throw RuntimeException("Batch draft creation failed with $response")
        }
    }

    private fun prepareBatchPayment(batchDraftId: String?): BatchOrdersApiParams.PostBatchPayments {
        val counterParty = getFirstArrangementFor(AccountType.TO)

        return BatchOrdersApiParams.PostBatchPayments {
            batchOrderId = batchDraftId
            batchPaymentsPostRequest = BatchPaymentsPostRequest {
                creditDebitIndicator = CreditDebitIndicator.CREDIT
                instructedAmount = Currency {
                    amount = BigDecimal("1.25")
                    currencyCode = "USD"
                }
                counterpartyArrangementId = counterParty.id
                counterpartyAccountNumber = counterParty.creditCardAccountNumber
                counterpartyBankBranchCode = counterParty.bankBranchCode
                counterpartyName = counterParty.name
            }
        }
    }

    private fun updateBatch(batchOrderDraftId: String): BatchOrdersApiParams.UpdateBatchOrderById {
        return BatchOrdersApiParams.UpdateBatchOrderById {
            batchOrderId = batchOrderDraftId
            batchOrderPutRequest = BatchOrderPutRequest {
                status = BatchStatus.VALID
            }
            dryRun = false
        }
    }

    private fun addPaymentToBatchDraft(batchDraftId: String): String {
        val paymentsResponse = batchesApi
            .postBatchPayments(prepareBatchPayment(batchDraftId))
            .parseExecute()
        return when (paymentsResponse) {
            is CallResult.Success -> paymentsResponse.data.id
            else -> throw RuntimeException("Add payment to batch draft failed with $paymentsResponse")
        }
    }

    private fun confirmBatchWithDraftId(batchDraftId: String) {
        batchesApi.updateBatchOrderById(updateBatch(batchDraftId)).execute()
    }

    private fun startBatchUpload(fileContent: String): String {
        return when (val response =
            batchesUploadsApi.startBatchUploadBulk(prepareBatchUpload(fileContent))
                .parseExecute()) {
            is CallResult.Success -> response.data.batchUploadIds[0]
            else -> throw RuntimeException("Failed to get the first batch upload with $response")
        }
    }

    private fun createBatchOrder(batchUploadId: String, fileContent: String) {
        val batchUpload = prepareBatchOrder(batchUploadId, fileContent)
        batchesUploadsApi.createBatchOrdersForId(batchUpload).parseExecute()
    }

    private fun prepareBatchOrder(
        uploadId: String,
        fileToUpload: String
    ): BatchUploadsApiParams.CreateBatchOrdersForId {
        return BatchUploadsApiParams.CreateBatchOrdersForId {
            batchUploadId = uploadId
            file = fileToUpload.toByteArray()
            fileFileName = fileName
            fileContentType = "text/csv"
        }
    }

    private fun prepareBatchUpload(fileContent: String): BatchUploadsApiParams.StartBatchUploadBulk {
        return BatchUploadsApiParams.StartBatchUploadBulk {
            startUploadBatchBulkPostRequest = StartUploadBatchBulkPostRequest {
                batchFileType = fileType
                files = listOf(
                    BatchUploadBulkFile {
                        file = FileRequestDto {
                            name = fileName
                            size = fileContent.length.toLong()
                            lastModified = OffsetDateTime.now()
                        }
                    }
                )
            }
        }
    }

    private fun prepareBatchUploadFileContent(
        batchName: String,
        batchExecutionDate: String
    ): String {
        val csv = listOf(
            listOf(fileType, "1"),
            listOf(
                "<<BB_HEADER>>",
                batchName,
                "SEPACT",
                "NL56BCKB5710258103",
                batchExecutionDate,
                "EUR",
                "100",
                "2"
            ),
            listOf(
                "Wilmer Hills",
                "GR937590662SLDMUW7SDLYTI0KE",
                "EUR",
                "50",
                "MqKROaAamQhGMbNYYBwcxTjWJEMDCxseYLl",
                "Vero maxime non."
            ),
            listOf(
                "Jefferson Swaniawski",
                "AT586108896768060071",
                "EUR",
                "50",
                "LPGlLNfkdgBAhFSiOlsATyEJJEprKzpGDkZ",
                "Est iste sunt."
            )
        )

        return csv.joinToString(System.lineSeparator()) {
            it.joinToString(",")
        }
    }

    private fun getFirstArrangementFor(accountType: AccountType): ProductSummaryItem {
        val arrangementsResponse: CallResult<List<ProductSummaryItem>> =
            when (accountType) {
                AccountType.TO -> getArrangementsForToAccount()
                AccountType.FROM -> getArrangementsForFromAccount()
            }

        val arrangements = when (arrangementsResponse) {
            is CallResult.Success -> arrangementsResponse.data
            else -> throw RuntimeException("Failed to get the first arrangement with $arrangementsResponse")
        }

        if (arrangements.isEmpty()) {
            throw RuntimeException("Get arrangements response was successful, but empty")
        } else {
            return if (accountType == AccountType.TO)
                arrangements
                    .first { s -> s.id != fromAccount.id }
            else
                arrangements.first()
        }
    }

    private fun getArrangementsForFromAccount(): CallResult<List<ProductSummaryItem>> {
       return productSummaryApi.getArrangementsByBusinessFunction(
            ProductSummaryApiParams.GetArrangementsByBusinessFunction {
                businessFunction = BUSINESS_FUNCTION
                resourceName = RESOURCE_NAME_FOR_BATCHES
                privilege = PRIVILEGE_NAME_FOR_BATCHES
            }).parseExecute()
    }

    private fun getArrangementsForToAccount(): CallResult<List<ProductSummaryItem>> {
        return productSummaryApi.getArrangementsByBusinessFunction(
            ProductSummaryApiParams.GetArrangementsByBusinessFunction {
                businessFunction = BUSINESS_FUNCTION
                resourceName = RESOURCE_NAME_FOR_BATCHES
                privilege = PRIVILEGE_NAME_FOR_BATCHES
                ignoredProductKindNames = setOf("Credit card", "Debit card", "Loan")
            }).parseExecute()
    }

    companion object {
        const val BATCH_TYPE = "INTRACOMPANY_PAYMENT_CREDIT_USA"
        const val BUSINESS_FUNCTION = "Batch - Intracompany Payments"
        const val RESOURCE_NAME_FOR_BATCHES = "Batch"
        const val PRIVILEGE_NAME_FOR_BATCHES = "create"
    }
}
