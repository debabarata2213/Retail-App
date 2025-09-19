/*
* Created by Backbase R&D B.V. on 17/07/2024.
*/
package com.backbase.modelbank.businessbankingapp.feature_filter

import android.view.View
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.dashboard.core.model.TileDefinition
import com.backbase.android.journey.dashboard.config.DashboardJourneyConfiguration
import com.backbase.android.journey.dashboard.quickactions.config.QuickActionItemConfiguration
import com.backbase.android.journey.dashboard.quickactions.config.QuickActionTileConfiguration
import com.backbase.android.journey.dashboard.quickactions.view.QuickActionTile
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.tile.TransactionTile
import com.backbase.android.retail.journey.cardsmanagement.tile.CardsTile
import com.backbase.deferredresources.DeferredText

internal class DashboardTileFeatureFilter(
    private val dashboardJourneyConfiguration: DashboardJourneyConfiguration,
) :
    ConfigurationFeatureFilter<UserEntitlementFeature, DashboardJourneyConfiguration> {

    // We must check permissions for tiles in the availableFeaturesMap and only add them to the configuration if they are allowed in the allowed features.
    // To include a quick action tile, we must specify it in the availableFeaturesMap; otherwise, it won't be added to the dashboard configuration.
    // Note: TotalBalance and Account tile is not part of UserEntitlementFeature check

    //AvailableFeaturesMap is mapped to a list of tile classes. This allows multiple tile classes to be associated with each UserEntitlementFeature, and all mappings are preserved.
    private val availableFeaturesMap = mapOf(
        DefaultsUserEntitlementFeature.ACCOUNTS_TRANSACTIONS to listOf(TransactionTile::class.java),
        DefaultsUserEntitlementFeature.CONTACTS to listOf(QuickActionTile::class.java),
        DefaultsUserEntitlementFeature.PAYMENTS to listOf(QuickActionTile::class.java),
        DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE to listOf(QuickActionTile::class.java),
        DefaultsUserEntitlementFeature.CARDS to listOf(CardsTile::class.java)
    )


    override suspend fun createConfigurationWithAllowedFeatures(allowedFeatures: Set<UserEntitlementFeature>): DashboardJourneyConfiguration {
        val filteredTileList = filterConfigurationWithAllowedFeatures(allowedFeatures)
        filterQuickActionConfigurationWithAllowedFeatures(filteredTileList, allowedFeatures)

        return DashboardJourneyConfiguration {
            tileDefinitions = filteredTileList
            listScreenConfiguration = dashboardJourneyConfiguration.listScreenConfiguration
            editDashboardConfiguration = dashboardJourneyConfiguration.editDashboardConfiguration
            alertViewConfiguration = dashboardJourneyConfiguration.alertViewConfiguration
        }
    }

    private fun filterConfigurationWithAllowedFeatures(
        allowedFeatures: Collection<UserEntitlementFeature>,
    ): MutableList<TileDefinition<*, *>> {
        val tilesList = dashboardJourneyConfiguration.tileDefinitions.toMutableList()
        for (feature in availableFeaturesMap.keys) {
            if (!allowedFeatures.contains(feature)) {
                availableFeaturesMap[feature]?.forEach { tileClass ->
                    if (tileClass.simpleName.toString() != QuickActionTile::class.simpleName) {
                        tilesList.removeAll { tileItem ->
                            tileClass.simpleName.toString() == tileItem.tileClass.simpleName.toString()
                        }
                    }
                }
            }
        }
        return tilesList
    }

    private fun filterQuickActionConfigurationWithAllowedFeatures(
        tileList: MutableList<TileDefinition<*, *>>,
        allowedFeatures: Collection<UserEntitlementFeature>,
    ) {
        var indexToRemove = -1 // Initialize with an invalid index
        tileList.mapIndexed { index, tileDefinition ->
            if (tileDefinition.tileClass.simpleName == QuickActionTile::class.simpleName) {
                (tileDefinition.tileConfiguration as QuickActionTileConfiguration).items.filter {
                    when (it.title) {
                        DeferredText.Resource(R.string.bb_dashboard_quick_action_item_add_contact) ->
                            availableFeaturesMap.containsKey(DefaultsUserEntitlementFeature.CONTACTS) &&
                                    allowedFeatures.contains(DefaultsUserEntitlementFeature.CONTACTS)

                        DeferredText.Resource(R.string.bb_dashboard_quick_action_deposit) ->
                            availableFeaturesMap.containsKey(DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE) &&
                                    allowedFeatures.contains(DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE)

                        DeferredText.Resource(R.string.bb_dashboard_quick_action_item_transfer) ->
                            availableFeaturesMap.containsKey(DefaultsUserEntitlementFeature.PAYMENTS) &&
                                    allowedFeatures.contains(DefaultsUserEntitlementFeature.PAYMENTS)

                        else -> true
                    }
                }.also {
                    if (it.isEmpty()) {
                        indexToRemove = index
                    } else {
                        tileList[index] = updateQuickActionItemConfiguration(
                            it,
                            tileDefinition,
                            (tileDefinition.tileConfiguration as QuickActionTileConfiguration).enableQuickActionReordering,
                            (tileDefinition.tileConfiguration as QuickActionTileConfiguration).instanceQualifier
                        )
                    }
                }
            }
        }
        if (indexToRemove != -1) {
            tileList.removeAt(indexToRemove)
        }
    }


    private fun updateQuickActionItemConfiguration(
        quickActionTileList: List<QuickActionItemConfiguration>,
        quickActionTileDefinition: TileDefinition<*, *>,
        enableQuickActionReordering: Boolean,
        instanceQualifier: String?
    ): TileDefinition<*, *> {
        return TileDefinition<QuickActionTileConfiguration, QuickActionTile> {
            tileConfiguration =
                QuickActionTileConfiguration {
                    items = quickActionTileList
                    this.instanceQualifier = instanceQualifier
                    this.enableQuickActionReordering =
                        enableQuickActionReordering
                }
            tileClass = QuickActionTile::class
            tileId = View.generateViewId()
            tileParams = quickActionTileDefinition.tileParams
        }
    }
}