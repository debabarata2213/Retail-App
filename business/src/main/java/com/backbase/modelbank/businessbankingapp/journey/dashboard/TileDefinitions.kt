package com.backbase.modelbank.businessbankingapp.journey.dashboard

import android.view.View
import com.backbase.android.dashboard.core.model.TileDefinition
import com.backbase.android.dashboard.core.model.TileParams
import com.backbase.android.dashboard.core.view.Tile
import com.backbase.android.journey.dashboard.bannertile.config.DashboardBannerTileConfiguration
import com.backbase.android.journey.dashboard.bannertile.view.BannerTile
import com.backbase.android.journey.dashboard.quickactions.config.QuickActionItemConfiguration
import com.backbase.android.journey.dashboard.quickactions.config.QuickActionTileConfiguration
import com.backbase.android.journey.dashboard.quickactions.view.QuickActionTile
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.tile.AccountsTile
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.tile.config.AccountsTileConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.total_balance.tile.TotalBalanceTile
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.total_balance.tile.config.TotalBalanceTileConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.tile.TransactionTile
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.tile.config.TransactionTileConfiguration
import com.backbase.android.retail.journey.cardsmanagement.tile.CardsTile
import com.backbase.android.retail.journey.cardsmanagement.tile.CardsTileConfiguration
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.engagementchannels.banners.BannersConfiguration
import com.backbase.engagementchannels.banners.tile.dto.BannersCarouselTileConfiguration
import com.backbase.engagementchannels.banners.tile.view.BannersCarouselTile
import com.backbase.engagementchannels.banners.usecase.dto.CampaignParams
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.journey.BusinessCarouselBannerDeepRouter
import org.koin.java.KoinJavaComponent
import java.util.Locale
import com.backbase.android.design.R as DesignSystemR

object TileDefinitions {

    private val quickActionItems = listOf(
        QuickActionItemConfiguration {
            id = DashboardQuickActionItemIdentifiers.TRANSFER
            icon = DeferredDrawable.Resource(DesignSystemR.drawable.backbase_ic_arrow_outward)
            title = DeferredText.Resource(R.string.bb_dashboard_quick_action_item_transfer)
            action = { navController ->
                navController.navigate(R.id.action_bb_dashboard_journey_dashboardFragment_to_business_payments_journey)
            }
        },
        QuickActionItemConfiguration {
            id = DashboardQuickActionItemIdentifiers.DEPOSIT
            icon = DeferredDrawable.Resource(DesignSystemR.drawable.backbase_ic_swap_vert)
            title = DeferredText.Resource(R.string.bb_dashboard_quick_action_deposit)
            action = { navController ->
                navController.navigate(R.id.action_bb_dashboard_journey_dashboardFragment_to_retail_rdc_journey)
            }
        },
        QuickActionItemConfiguration {
            id = DashboardQuickActionItemIdentifiers.ADD_CONTACT
            icon = DeferredDrawable.Attribute(DesignSystemR.attr.iconPersonAdd)
            title = DeferredText.Resource(R.string.bb_dashboard_quick_action_item_add_contact)
        })

    fun getTileDefinitions(bannerType: BannerType = BannerType.CAROUSEL): List<TileDefinition<out Any, out Tile<Any>>> {
        return listOf(
            TileDefinition<TotalBalanceTileConfiguration, TotalBalanceTile> {
                tileConfiguration = TotalBalanceTileConfiguration {
                    instanceQualifier = "TotalBalanceTile"
                }
                tileClass = TotalBalanceTile::class
                tileId = View.generateViewId()
                tileParams = TileParams {
                    id = "total-balance-tile"
                    tileName = "TotalBalanceTile"
                }
            },
            TileDefinition<QuickActionTileConfiguration, QuickActionTile> {
                tileConfiguration = QuickActionTileConfiguration {
                    items = quickActionItems
                    enableQuickActionReordering = true
                    instanceQualifier = DASHBOARD_JOURNEY_SCOPE_INSTANCE?.value
                }
                tileClass = QuickActionTile::class
                tileId = View.generateViewId()
                tileParams = TileParams {
                    id = "quick-action-tile"
                    tileName = "QuickActionTile"
                }
            },
            TileDefinition<AccountsTileConfiguration, AccountsTile> {
                tileConfiguration = AccountsTileConfiguration {
                    instanceQualifier = "AccountsTile"
                }
                tileClass = AccountsTile::class
                tileId = View.generateViewId()
                tileParams = TileParams {
                    id = "accounts-tile"
                    tileName = "AccountsTile"
                }
            },
            TileDefinition<TransactionTileConfiguration, TransactionTile> {
                tileConfiguration = TransactionTileConfiguration {
                    instanceQualifier = "TransactionTile"
                }
                tileClass = TransactionTile::class
                tileId = View.generateViewId()
                tileParams = TileParams {
                    id = "transaction-tile"
                    tileName = "TransactionTile"
                }
            },
            TileDefinition<CardsTileConfiguration, CardsTile> {
                tileConfiguration = CardsTileConfiguration { }
                tileClass = CardsTile::class
                tileId = View.generateViewId()
                tileParams = TileParams {
                    id = "cards-tile"
                    tileName = "CardsTile"
                }
            },
            if (bannerType == BannerType.CAROUSEL) {
                TileDefinition<BannersCarouselTileConfiguration, BannersCarouselTile> {
                    tileConfiguration = BannersCarouselTileConfiguration {
                        bannersCarouselConfiguration = BannersConfiguration {
                            campaignParams = CampaignParams {
                                projectName = "backbase-business-android"
                                version = "0"
                                appName = "backbase-business-android"
                                screenId = "index"
                                campaignSlotId = "bb-business-android-banner-dashboard-0"
                                locale = Locale.getDefault()
                                dimensions = "343x114"
                            }
                            deepRouter =
                                BusinessCarouselBannerDeepRouter(KoinJavaComponent.getKoin().get())
                        }
                    }
                    tileClass = BannersCarouselTile::class
                    tileId = View.generateViewId()
                    tileParams = TileParams {
                        id = "banner-tile"
                        tileName = "BannerTile"
                        hasFixedPosition = true
                    }
                }
            } else {
                TileDefinition<DashboardBannerTileConfiguration, BannerTile> {
                    tileConfiguration =
                        DashboardBannerTileConfiguration {
                            enableBannerMetrics = true
                            instanceQualifier =  DASHBOARD_JOURNEY_SCOPE_INSTANCE?.value
                        }
                    tileClass = BannerTile::class
                    tileId = View.generateViewId()
                    tileParams = TileParams {
                        id = "banner-tile"
                        tileName = "BannerTile"
                        hasFixedPosition = true
                    }
                }
            },
        )
    }
}

enum class BannerType { SINGLE, CAROUSEL }