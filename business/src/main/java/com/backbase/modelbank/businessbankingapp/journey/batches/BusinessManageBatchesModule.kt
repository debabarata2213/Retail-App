package com.backbase.modelbank.businessbankingapp.journey.batches

import android.app.Application
import com.backbase.android.app.apiRoot
import com.backbase.android.business.journey.batches.BusinessBatchesJourney
import com.backbase.android.business.journey.batches.approval_client_2.BatchApprovalsUseCaseImpl
import com.backbase.android.business.journey.batches.batch_client_2.PaymentBatchOrdersUseCaseImpl
import com.backbase.android.business.journey.batches.config.BatchesFilterScreenConfiguration
import com.backbase.android.business.journey.batches.config.BatchesJourneyConfiguration
import com.backbase.android.business.journey.batches.config.BatchesListScreenConfiguration
import com.backbase.android.business.journey.batches.config.Filters
import com.backbase.android.business.journey.batches.usecase.BatchApprovalsUseCase
import com.backbase.android.business.journey.batches.usecase.PaymentBatchOrdersUseCase
import com.backbase.android.clients.approvalapiv2.api.ApprovalsApi
import com.backbase.android.clients.paymentbatchapiv2.api.BatchOrdersApi
import com.backbase.android.clients.paymentbatchapiv2.api.BatchUploadsApi
import org.koin.core.context.loadKoinModules
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.java.KoinJavaComponent.getKoin
import java.net.URI

internal fun Module.businessBatchesModule(block: BusinessBatchesModuleScope.() -> Unit) {
    val dependencies = BusinessBatchesModuleScope().apply(block)

    single(definition = dependencies.batchesJourneyConfiguration)
}

internal class BusinessBatchesModuleScope internal constructor() {
    /**
     * This provides necessary configuration for batches journey
     */
    lateinit var batchesJourneyConfiguration: Definition<BatchesJourneyConfiguration>

}

internal fun businessBatchesModule(): Module = module {
    single {
        ApprovalsApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI("${apiRoot()}/approval-service"),
            provider = get(),
            backbase = get()
        )
    }
    single {
        BatchOrdersApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI("${apiRoot()}/payment-batch"),
            provider = get(),
            backbase = get(),
        )
    }
    single {
        BatchUploadsApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI("${apiRoot()}/payment-batch"),
            provider = get(),
            backbase = get(),
        )
    }

    businessBatchesModule {
        batchesJourneyConfiguration = {
            BatchesJourneyConfiguration {
                batchesListScreen = BatchesListScreenConfiguration {
                    // Config for USA
                    filteredBatchTypes = setOf(
                        "ACH_CREDIT",
                        "ACH_CREDIT_MANUAL",
                        "ACH_DEBIT",
                        "ACH_DEBIT_MANUAL",
                        "ACH_REVERSAL_MANUAL",
                        "INTRACOMPANY_PAYMENT_CREDIT_USA",
                        "NACHA_CREDIT",
                        "NACHA_DEBIT",
                        "BB_SEPACT_CSV",
                        "SEPACT"
                    )
                    filtersConfiguration = BatchesFilterScreenConfiguration {
                        filters = Filters {
                            batchTypes = setOf(
                                setOf("ACH_CREDIT", "ACH_CREDIT_MANUAL"),
                                setOf("ACH_DEBIT", "ACH_DEBIT_MANUAL"),
                                setOf("ACH_REVERSAL_MANUAL"),
                                setOf("INTRACOMPANY_PAYMENT_CREDIT_USA"),
                                setOf("NACHA_CREDIT"),
                                setOf("NACHA_DEBIT"),
                                setOf("SEPACT", "BB_SEPACT_CSV")
                            )
                        }
                    }
                }
            }
        }
    }

    factory<PaymentBatchOrdersUseCase> { PaymentBatchOrdersUseCaseImpl(get()) }
    factory<BatchApprovalsUseCase> { BatchApprovalsUseCaseImpl(get()) }

}

internal fun injectBusinessBatchesJourney() {
    loadKoinModules(
        BusinessBatchesJourney.create(journeyConfiguration = getKoin().get())
    )
}