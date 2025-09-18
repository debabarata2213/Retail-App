package com.backbase.modelbank.retailbankingapp.experiencemanager

import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.retail.journey.experience_manager.model.DashboardTile
import com.backbase.modelbank.retailbankingapp.journey.dashboard.retailDashboardModule
import org.koin.core.context.loadKoinModules

internal fun reloadDashboardModule(
    dashboardTileList: MutableList<DashboardTile>,
    allowedFeatures: Set<UserEntitlementFeature>
) {
    loadKoinModules(
        listOf(
            retailDashboardModule(allowedFeatures, dashboardTileList)
        )
    )
}
