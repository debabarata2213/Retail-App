package com.backbase.modelbank.businessbankingapp.journey.approvals_dashboard

import android.app.Application
import com.backbase.android.app.apiRoot
import com.backbase.android.business.journey.approvals_dashboard.ApprovalsDashboardJourney
import com.backbase.android.business.journey.approvals_dashboard.approval_client_2.ApprovalsDashboardUseCaseImpl
import com.backbase.android.business.journey.approvals_dashboard.config.ApprovalsDashboardJourneyConfiguration
import com.backbase.android.business.journey.approvals_dashboard.config.ApprovalsDashboardScreenConfiguration
import com.backbase.android.business.journey.approvals_dashboard.navigation.ApprovalsDashboardRouting
import com.backbase.android.business.journey.approvals_dashboard.usecase.ApprovalsDashboardUseCase
import com.backbase.android.business.journey.approvals_dashboard.usecase.PositivePayAchUseCase
import com.backbase.android.clients.approvalapiv2.api.ConsolidatedApprovalsApi
import org.koin.core.context.loadKoinModules
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.java.KoinJavaComponent.getKoin
import java.net.URI

internal fun Module.businessApprovalsDashboardModule(
    block: BusinessApprovalsDashboardModuleScope.() -> Unit
) {
    val dependencies = BusinessApprovalsDashboardModuleScope().apply(block)

    single(definition = dependencies.approvalsDashboardJourneyConfiguration)
    factory(definition = dependencies.approvalsDashboardRouter)
}

internal class BusinessApprovalsDashboardModuleScope internal constructor() {

    /**
     * This provides necessary configuration for approvals dashboard journey
     */
    lateinit var approvalsDashboardJourneyConfiguration: Definition<ApprovalsDashboardJourneyConfiguration>

    /**
     * This router handles the navigation provided by approvals dashboard journey
     */
    lateinit var approvalsDashboardRouter: Definition<ApprovalsDashboardRouting>
}

internal fun businessApprovalsDashboardModule(): Module = module {
    single {
        ConsolidatedApprovalsApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI("${apiRoot()}/approval-service"),
            provider = get(),
            backbase = get()
        )
    }

    businessApprovalsDashboardModule {
        approvalsDashboardJourneyConfiguration = {
            ApprovalsDashboardJourneyConfiguration {
                approvalsDashboardScreen = ApprovalsDashboardScreenConfiguration {
                    counterFunctionFilter = ApprovalDashboardFilter::filter
                }
            }
        }
        approvalsDashboardRouter = { ApprovalsDashboardRouterImpl() }
    }

    factory<ApprovalsDashboardUseCase> { ApprovalsDashboardUseCaseImpl(get()) }
    factory<PositivePayAchUseCase> { FakePositivePayAchUseCase() }
}

internal fun injectBusinessApprovalsDashboardJourney() {
    loadKoinModules(
        ApprovalsDashboardJourney.create(
            router = getKoin().get(),
            journeyConfiguration = getKoin().get()
        )
    )
}