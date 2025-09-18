package com.backbase.modelbank.businessbankingapp.feature_filter

import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.business.journey.approvals_dashboard.ApprovalsDashboardJourney
import com.backbase.android.journey.dashboard.DashboardJourney
import com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.accountsAndTransactionsModule
import com.backbase.modelbank.businessbankingapp.journey.dashboard.DASHBOARD_JOURNEY_SCOPE_INSTANCE
import com.backbase.modelbank.businessbankingapp.journey.dashboard.dashboardJourneyConfiguration
import com.backbase.modelbank.businessbankingapp.journey.moremenu.moreMenuModule
import com.backbase.modelbank.businessbankingapp.menu.menuModule
import org.koin.core.context.loadKoinModules
import org.koin.java.KoinJavaComponent.getKoin

internal suspend fun setupJourneysWithEntitlements(allowedFeatures: Set<UserEntitlementFeature>) {
    val allowedDashboardJourneyConfiguration =
        DashboardTileFeatureFilter(dashboardJourneyConfiguration())
            .createConfigurationWithAllowedFeatures(allowedFeatures)
    val allowedApprovalsDashboardConfiguration = ApprovalsDashboardConfigurationFeatureFilter()
        .createConfigurationWithAllowedFeatures(allowedFeatures)

    loadKoinModules(
        listOfNotNull(
            DashboardJourney.create(
                instanceId = DASHBOARD_JOURNEY_SCOPE_INSTANCE,
                configuration = allowedDashboardJourneyConfiguration
            ),
            ApprovalsDashboardJourney.create(
                router = getKoin().get(),
                journeyConfiguration = allowedApprovalsDashboardConfiguration
            ),
            menuModule(allowedFeatures),
            moreMenuModule(allowedFeatures),
            accountsAndTransactionsModule(allowedFeatures)
        )
    )
}