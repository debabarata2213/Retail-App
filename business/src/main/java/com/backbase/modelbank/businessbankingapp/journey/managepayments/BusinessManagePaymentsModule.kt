package com.backbase.modelbank.businessbankingapp.journey.managepayments

import android.app.Application
import com.backbase.android.app.apiRoot
import com.backbase.android.business.journey.managepayments.BusinessManagePaymentsJourney
import com.backbase.android.business.journey.managepayments.config.PaymentsJourneyConfiguration
import com.backbase.android.business.journey.managepayments.navigation.PaymentsRouting
import com.backbase.android.business.journey.managepayments.payment_orders_client_3.PaymentOrdersUseCase3Impl
import com.backbase.android.business.journey.managepayments.usecase.ApprovalsUseCase
import com.backbase.android.business.journey.managepayments.usecase.PaymentOrdersUseCase
import com.backbase.android.clients.approvalapiv2.api.ApprovalsApi
import com.backbase.android.clients.paymentorderapiv3.api.PaymentOrdersApi
import org.koin.core.context.loadKoinModules
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.java.KoinJavaComponent.getKoin
import java.net.URI
import com.backbase.android.business.journey.managepayments.approval_client_2.ApprovalsUseCaseImpl as PaymentsApprovalsUseCaseImpl

internal fun Module.businessPaymentsModule(block: BusinessPaymentsModuleScope.() -> Unit) {
    val dependencies = BusinessPaymentsModuleScope().apply(block)

    single(definition = dependencies.paymentsJourneyConfiguration)
    factory(definition = dependencies.paymentsRouter)
}

internal class BusinessPaymentsModuleScope internal constructor() {

    /**
     * This provides necessary configuration for payments journey
     */
    lateinit var paymentsJourneyConfiguration: Definition<PaymentsJourneyConfiguration>

    /**
     * This router handles the navigation provided by payments journey
     */
    lateinit var paymentsRouter: Definition<PaymentsRouting>
}

internal fun businessPaymentsModule(): Module = module {
    single {
        PaymentOrdersApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI("${apiRoot()}/payment-order-service"),
            provider = get(),
            backbase = get()
        )
    }
    single {
        ApprovalsApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI("${apiRoot()}/approval-service"),
            provider = get(),
            backbase = get(),
        )
    }

    businessPaymentsModule {
        paymentsJourneyConfiguration = { PaymentsJourneyConfiguration { } }
        paymentsRouter = { PaymentsRouterImpl() }
    }

    factory<PaymentOrdersUseCase> { PaymentOrdersUseCase3Impl(get()) }
    factory<ApprovalsUseCase> { PaymentsApprovalsUseCaseImpl(get()) }
}

internal fun injectBusinessManagePaymentsJourney() {
    loadKoinModules(
        listOf(
            BusinessManagePaymentsJourney.create(
                journeyConfiguration = getKoin().get(),
                router = getKoin().get()
            )
        )
    )
}