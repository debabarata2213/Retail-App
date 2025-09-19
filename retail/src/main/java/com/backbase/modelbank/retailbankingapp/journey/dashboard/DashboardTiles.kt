/*
* Created by Backbase R&D B.V. on 06/11/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.dashboard

import android.util.Log
import android.view.View
import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.app.feature_filter.productSummary_productSummary_view
import com.backbase.android.client.gen2.arrangementclient2.api.ProductSummaryApi
import com.backbase.android.client.gen2.arrangementclient2.api.ProductSummaryApiParams
import com.backbase.android.clients.common.CallResult
import com.backbase.android.clients.common.coroutines.executeAsSuspended
import com.backbase.android.dashboard.core.model.TileDefinition
import com.backbase.android.dashboard.core.model.TileParams
import com.backbase.android.dashboard.core.view.Tile
import com.backbase.android.design.country.provider.CountryFlagProvider
import com.backbase.android.journey.dashboard.bannertile.config.DashboardBannerTileConfiguration
import com.backbase.android.journey.dashboard.bannertile.view.BannerTile
import com.backbase.android.journey.dashboard.quickactions.config.QuickActionItemConfiguration
import com.backbase.android.journey.dashboard.quickactions.config.QuickActionTileConfiguration
import com.backbase.android.journey.dashboard.quickactions.view.QuickActionTile
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.tile.AccountsTile
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.tile.config.AccountsTileConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.total_balance.tile.TotalBalanceTile
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.total_balance.tile.config.TotalBalanceTileConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.banner.BannerType
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.tile.TransactionTile
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.tile.config.TransactionTileConfiguration
import com.backbase.android.retail.journey.cardsmanagement.tile.CardsTile
import com.backbase.android.retail.journey.cardsmanagement.tile.CardsTileArgs
import com.backbase.android.retail.journey.cardsmanagement.tile.CardsTileConfiguration
import com.backbase.android.retail.journey.experience_manager.model.DashboardTile
import com.backbase.android.retail.journey.financialinsights.tile.budget.BudgetsTile
import com.backbase.android.retail.journey.financialinsights.tile.budget.BudgetsTileConfiguration
import com.backbase.android.retail.journey.financialinsights.tile.cashflow.CashFlowTile
import com.backbase.android.retail.journey.financialinsights.tile.cashflow.CashFlowTileConfiguration
import com.backbase.android.retail.journey.financialinsights.tile.topspend.TopSpendTile
import com.backbase.android.retail.journey.financialinsights.tile.topspend.TopSpendTileConfiguration
import com.backbase.android.retail.journey.payments.PaymentJourney
import com.backbase.android.retail.journey.payments.PaymentJourneyArguments
import com.backbase.android.retail.journey.payments.PaymentJourneyMode
import com.backbase.android.retail.journey.payments.PaymentJourneyType
import com.backbase.android.retail.journey.payments.form.model.PaymentData
import com.backbase.android.retail.journey.payments.model.PaymentSchedule
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsJourney
import com.backbase.android.retail.journey.payments.upcoming.tile.allowance.AllowanceTile
import com.backbase.android.retail.journey.payments.upcoming.tile.allowance.AllowanceTileConfiguration
import com.backbase.android.retail.journey.pockets.tile.overview.PocketsOverviewTile
import com.backbase.android.retail.journey.pockets.tile.overview.PocketsOverviewTileConfiguration
import com.backbase.android.wealth.journey.diDashboard.tile.aum.AumFragmentTile
import com.backbase.android.wealth.journey.diDashboard.tile.aum.AumTileConfiguration
import com.backbase.android.wealth.journey.digitalinvesting.tile.orders.OrdersTile
import com.backbase.android.wealth.journey.digitalinvesting.tile.orders.WealthOrdersTileConfiguration
import com.backbase.android.wealth.journey.digitalinvesting.tile.watchlist.WatchlistTile
import com.backbase.android.wealth.journey.digitalinvesting.tile.watchlist.WatchlistTileConfiguration
import com.backbase.deferredresources.DeferredBoolean
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.engagementchannels.banners.BannersConfiguration
import com.backbase.engagementchannels.banners.tile.dto.BannersCarouselTileConfiguration
import com.backbase.engagementchannels.banners.tile.view.BannersCarouselTile
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.CUSTOM_ACCOUNTS_TILE_ID
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.ACCOUNTS_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.ACCOUNTS_TILE_ID
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.BANNER_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.BANNER_TILE_ID
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.BUDGETS_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.BUDGETS_TILE_ID
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.CARDS_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.CARDS_TILE_ID
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.CASHFLOW_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.CASHFLOW_TILE_ID
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.FINANCIAL_INSIGHTS_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.POCKETS_TILE_ID
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.QUICK_ACTION_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.QUICK_ACTION_TILE_ID
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.TOP_SPENDS_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.TOP_SPENDS_TILE_ID
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.TOTAL_BALANCE_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.TOTAL_BALANCE_TILE_ID
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.TRANSACTIONS_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.TRANSACTIONS_TILE_ID
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardDigitalInvestingQualifiers.DI_AUM_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardDigitalInvestingQualifiers.DI_AUM_TILE_ID
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardDigitalInvestingTradingQualifiers.TRADING_ORDERS_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardDigitalInvestingTradingQualifiers.TRADING_ORDERS_TILE_ID
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardDigitalInvestingTradingQualifiers.TRADING_WATCHLIST_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardDigitalInvestingTradingQualifiers.TRADING_WATCHLIST_TILE_ID
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardPocketsQualifiers.POCKETS_TILE
import com.backbase.modelbank.retailbankingapp.journey.dashboard.custom_tiles.CustomTile
import com.backbase.modelbank.retailbankingapp.journey.dashboard.custom_tiles.CustomTileConfiguration
import com.backbase.modelbank.retailbankingapp.journey.households.isJuniorInHouseholdContext
import com.backbase.modelbank.retailbankingapp.journey.households.targetLegalEntityIdentifier
import com.backbase.modelbank.retailbankingapp.journey.movemoney.DashboardPaymentQualifiers
import kotlinx.coroutines.Deferred
import org.koin.java.KoinJavaComponent.getKoin
import java.time.LocalDate

internal data class DashboardTileDefinition<C : Any, T : Tile<C>>(
    val title: DashboardTileTitle,
    val userEntitlementFeature: UserEntitlementFeature?,
    val tileDefinition: (DashboardTile?) -> TileDefinition<C, T>
)

sealed class DashboardTileTitle(val name: String) {
    data object TotalBalance : DashboardTileTitle("Total_Balance")
    data object Accounts : DashboardTileTitle("Accounts")
    data object customAccounts : DashboardTileTitle("Custom_Accounts")
    data object LatestTransactions : DashboardTileTitle("Latest_Transactions")
    data object Cards : DashboardTileTitle("Cards")
    data object TopSpend : DashboardTileTitle("Top_Spend")
    data object Budgets : DashboardTileTitle("Budgets")
    data object Pockets : DashboardTileTitle("Pockets")
    data object Banner : DashboardTileTitle("Banner")
    data object QuickAction : DashboardTileTitle("Quick_Action")
    data object CashFlow : DashboardTileTitle("Cashflow")
    data object Watchlist : DashboardTileTitle("Watchlist")
    data object OrdersTile : DashboardTileTitle("Orders")
    data object AumTile : DashboardTileTitle("Value_Over_Tile")
    data object FamilyAllowanceTile : DashboardTileTitle("Allowance")

    data object CustomGreetingTile : DashboardTileTitle("Custom_Greeting")
}

internal inline fun <reified C : Any, reified T : Tile<C>> createTileDefinition(
    crossinline tileConfigProvider: () -> C,
    crossinline tileParamsProvider: () -> TileParams
): TileDefinition<C, T> {
    return TileDefinition {
        tileConfiguration = tileConfigProvider()
        tileClass = T::class
        tileId = View.generateViewId()
        tileParams = tileParamsProvider()
    }
}

internal fun defaultMainTileDefinitions(
    allowedFeatures: Set<UserEntitlementFeature>,
    bannersConfiguration: BannersConfiguration
) = listOf(
//    totalBalanceTile,
    accountsTile,
    customAccountsTile,
    quickActionsTile(filteredQuickActions(allowedFeatures, defaultMainQuickActionsDefinitions())),
    transactionTile,
    pocketsTile,
    bannersTile(bannersConfiguration, bannerType = BannerType.CAROUSEL),
    topSpendTile,
    budgetsTile,
    cashFlowTile,
    cardsTile,
    watchListTile,
    ordersTile,
    aumTile,
    customGreetingTile,
    familyAllowanceTile(allowedFeatures),
)

private fun DashboardTileDefinition<*, *>.hasUserEntitlements(
    allowedFeatures: Set<UserEntitlementFeature>
): Boolean = userEntitlementFeature == null || allowedFeatures.contains(userEntitlementFeature)

internal fun filteredTileDefinitions(
    allowedFeatures: Set<UserEntitlementFeature>,
    dashboardTileConfigList: MutableList<DashboardTile>?,
    defaultTileDefinitions: List<DashboardTileDefinition<*, *>>
): List<TileDefinition<*, *>> =
    dashboardTileConfigList?.mapNotNull { tileFromRemote ->
        defaultTileDefinitions.find { defaultTileDefinition ->
            defaultTileDefinition.hasUserEntitlements(allowedFeatures)
                    && tileFromRemote.tile == defaultTileDefinition.title.name
        }?.tileDefinition?.let { it(tileFromRemote) }
    }
        ?: defaultTileDefinitions
            .filter { tileDefinition ->
                tileDefinition.hasUserEntitlements(allowedFeatures)
            }.map { it.tileDefinition(null) }


//region Tile Definitions

private val customGreetingTile =
    DashboardTileDefinition(
        title = DashboardTileTitle.CustomGreetingTile,
        userEntitlementFeature = null,
        tileDefinition = { dashboardConfig ->
            createTileDefinition<CustomTileConfiguration, CustomTile>(
                tileConfigProvider = {
                    CustomTileConfiguration {
                        title = com.backbase.deferredresources.DeferredText.Constant("My Custom Greeting")
                        message = com.backbase.deferredresources.DeferredText.Constant("👋 Welcome user!")
//                        iconRes = android.R.drawable.ic_dialog_info
                        instanceQualifier = "CUSTOM_GREETING_SCOPE"

                    }
                },
                tileParamsProvider = {
                    TileParams {
                        id = "CUSTOM_GREETING_TILE_ID"
                        tileName = "Custom Greeting"
                        tileTitle = DeferredText.Resource(R.string.ok)
                        hasFixedPosition = dashboardConfig?.isPositionFixed ?: false
                        visibility =
                            com.backbase.android.dashboard.core.model.VisibilityState.Visible
                    }
                }
            )
        }
    )

private val accountsTile =
    DashboardTileDefinition(
        title = DashboardTileTitle.Accounts,
        userEntitlementFeature = null,
        tileDefinition = { dashboardTileConfig ->
            createTileDefinition<AccountsTileConfiguration, AccountsTile>(
                tileConfigProvider = {
                AccountsTileConfiguration {
                    instanceQualifier = ACCOUNTS_TILE
                    legalEntityId = targetLegalEntityIdentifier()
                }
            }, tileParamsProvider = {
                TileParams {
                    id = ACCOUNTS_TILE_ID
                    tileName = ACCOUNTS_TILE
                    hasFixedPosition = dashboardTileConfig?.isPositionFixed
                }
            })
        }
    )


private val customAccountsTile=
    DashboardTileDefinition(
        title = DashboardTileTitle.customAccounts,
        userEntitlementFeature = null,
        tileDefinition = { dashboardTileConfig ->
            createTileDefinition<AccountsTileConfiguration, AccountsTile>(
                tileConfigProvider = {
                    AccountsTileConfiguration {
                        titleText=DeferredText.Resource(R.string.custom_accounts)
                        instanceQualifier = ACCOUNTS_TILE
                        legalEntityId = "sdbxaz-dev-021000035"
                    }
                },
                tileParamsProvider = {
                    TileParams {
                        id = CUSTOM_ACCOUNTS_TILE_ID
                        tileTitle = DeferredText.Resource(R.string.custom_accounts)
                        hasFixedPosition = dashboardTileConfig?.isPositionFixed
                    }
                }
            )
        }
    )



private fun quickActionsTile(
    quickActionItems: List<QuickActionItemConfiguration>
) = DashboardTileDefinition(
    title = DashboardTileTitle.QuickAction,
    userEntitlementFeature = null,
    tileDefinition = { dashboardConfig ->
        createTileDefinition<QuickActionTileConfiguration, QuickActionTile>(tileConfigProvider = {
            QuickActionTileConfiguration {
                items = quickActionItems
                instanceQualifier = DASHBOARD_JOURNEY_SCOPE_INSTANCE?.value
                enableQuickActionReordering = true
            }
        }, tileParamsProvider = {
            TileParams {
                id = QUICK_ACTION_TILE_ID
                tileName = QUICK_ACTION_TILE
                hasFixedPosition = dashboardConfig?.isPositionFixed
            }
        })
    }
)

private val transactionTile =
    DashboardTileDefinition(
        title = DashboardTileTitle.LatestTransactions,
        userEntitlementFeature = DefaultsUserEntitlementFeature.ACCOUNTS_TRANSACTIONS,
        tileDefinition = { dashboardConfig ->
            createTileDefinition<TransactionTileConfiguration, TransactionTile>(tileConfigProvider = {
                TransactionTileConfiguration {
                    instanceQualifier = TRANSACTIONS_TILE
                }
            }, tileParamsProvider = {
                TileParams {
                    id = TRANSACTIONS_TILE_ID
                    tileName = TRANSACTIONS_TILE
                    hasFixedPosition = dashboardConfig?.isPositionFixed
                }
            })
        }
    )

private val pocketsTile =
    DashboardTileDefinition(
        title = DashboardTileTitle.Pockets,
        userEntitlementFeature = DefaultsUserEntitlementFeature.POCKETS,
        tileDefinition = { dashboardConfig ->
            createTileDefinition<PocketsOverviewTileConfiguration, PocketsOverviewTile>(
                tileConfigProvider = {
                    PocketsOverviewTileConfiguration {
                        instanceQualifier = POCKETS_TILE
                    }
                },
                tileParamsProvider = {
                    TileParams {
                        id = POCKETS_TILE_ID
                        tileName = POCKETS_TILE
                        hasFixedPosition = dashboardConfig?.isPositionFixed
                    }
                })
        }
    )

private fun bannersTile(
    bannersConfiguration: BannersConfiguration,
    bannerType: BannerType,
): DashboardTileDefinition<out Any, *> {
    return if (bannerType == BannerType.CAROUSEL) {
        bannersCarouselTile(bannersConfiguration)
    } else {
        singleBannerTile
    }
}

private fun bannersCarouselTile(
    bannersConfiguration: BannersConfiguration
) = DashboardTileDefinition(
    title = DashboardTileTitle.Banner,
    userEntitlementFeature = null,
    tileDefinition = { dashboardConfig ->
        createTileDefinition<BannersCarouselTileConfiguration, BannersCarouselTile>(
            tileConfigProvider = {
                BannersCarouselTileConfiguration {
                    bannersCarouselConfiguration = bannersConfiguration
                }
            },
            tileParamsProvider = {
                TileParams {
                    id = BANNER_TILE_ID
                    tileName = BANNER_TILE
                    hasFixedPosition = dashboardConfig?.isPositionFixed
                }
            })
    }
)

private val singleBannerTile = DashboardTileDefinition(
    title = DashboardTileTitle.Banner,
    userEntitlementFeature = null,
    tileDefinition = { dashboardConfig ->
        createTileDefinition<DashboardBannerTileConfiguration, BannerTile>(
            tileConfigProvider = {
                DashboardBannerTileConfiguration {
                    enableBannerMetrics = true
                    instanceQualifier = DASHBOARD_JOURNEY_SCOPE_INSTANCE?.value
                }
            },
            tileParamsProvider = {
                TileParams {
                    id = BANNER_TILE_ID
                    tileName = BANNER_TILE
                    hasFixedPosition = dashboardConfig?.isPositionFixed
                }
            })
    }
)

private val topSpendTile =
    DashboardTileDefinition(
        title = DashboardTileTitle.TopSpend,
        userEntitlementFeature = DefaultsUserEntitlementFeature.FINANCIAL_INSIGHTS,
        tileDefinition = { dashboardConfig ->
            createTileDefinition<TopSpendTileConfiguration, TopSpendTile>(tileConfigProvider = {
                TopSpendTileConfiguration {
                    instanceQualifier = FINANCIAL_INSIGHTS_TILE
                }
            }, tileParamsProvider = {
                TileParams {
                    id = TOP_SPENDS_TILE_ID
                    tileName = TOP_SPENDS_TILE
                    hasFixedPosition = dashboardConfig?.isPositionFixed
                }
            })
        }
    )


private val budgetsTile =
    DashboardTileDefinition(
        title = DashboardTileTitle.Budgets,
        userEntitlementFeature = DefaultsUserEntitlementFeature.FINANCIAL_INSIGHTS,
        tileDefinition = { dashboardConfig ->
            createTileDefinition<BudgetsTileConfiguration, BudgetsTile>(tileConfigProvider = {
                BudgetsTileConfiguration {
                    instanceQualifier = FINANCIAL_INSIGHTS_TILE
                }
            }, tileParamsProvider = {
                TileParams {
                    id = BUDGETS_TILE_ID
                    tileName = BUDGETS_TILE
                    hasFixedPosition = dashboardConfig?.isPositionFixed
                }
            })
        }
    )


private val cashFlowTile =
    DashboardTileDefinition(
        title = DashboardTileTitle.CashFlow,
        userEntitlementFeature = DefaultsUserEntitlementFeature.FINANCIAL_INSIGHTS,
        tileDefinition = { dashboardConfig ->
            createTileDefinition<CashFlowTileConfiguration, CashFlowTile>(tileConfigProvider = {
                CashFlowTileConfiguration {
                    instanceQualifier = FINANCIAL_INSIGHTS_TILE
                }
            }, tileParamsProvider = {
                TileParams {
                    id = CASHFLOW_TILE_ID
                    tileName = CASHFLOW_TILE
                    hasFixedPosition = dashboardConfig?.isPositionFixed
                }
            })
        }
    )


private val cardsTile =
    DashboardTileDefinition(
        title = DashboardTileTitle.Cards,
        userEntitlementFeature = DefaultsUserEntitlementFeature.CARDS,
        tileDefinition = { dashboardConfig ->
            createTileDefinition<CardsTileConfiguration, CardsTile>(tileConfigProvider = {
                CardsTileConfiguration {
                    cardsTileArgs = CardsTileArgs {
                        this.cardHolderLegalEntityId = targetLegalEntityIdentifier()
                    }
                }
            }, tileParamsProvider = {
                TileParams {
                    id = CARDS_TILE_ID
                    tileName = CARDS_TILE
                    hasFixedPosition = dashboardConfig?.isPositionFixed
                }
            })
        }
    )

private val watchListTile =
    DashboardTileDefinition(
        title = DashboardTileTitle.Watchlist,
        userEntitlementFeature = DefaultsUserEntitlementFeature.MANAGE_PORTFOLIO,
        tileDefinition = { dashboardConfig ->
            createTileDefinition<WatchlistTileConfiguration, WatchlistTile>(tileConfigProvider = {
                WatchlistTileConfiguration { }
            }, tileParamsProvider = {
                TileParams {
                    id = TRADING_WATCHLIST_TILE_ID
                    tileName = TRADING_WATCHLIST_TILE
                    hasFixedPosition = dashboardConfig?.isPositionFixed
                }
            })
        }
    )

private val ordersTile =
    DashboardTileDefinition(
        title = DashboardTileTitle.OrdersTile,
        userEntitlementFeature = DefaultsUserEntitlementFeature.MANAGE_PORTFOLIO,
        tileDefinition = { dashboardConfig ->
            createTileDefinition<WealthOrdersTileConfiguration, OrdersTile>(tileConfigProvider = {
                WealthOrdersTileConfiguration {
                    viewAllText = null
                }
            }, tileParamsProvider = {
                TileParams {
                    id = TRADING_ORDERS_TILE_ID
                    tileName = TRADING_ORDERS_TILE
                    hasFixedPosition = dashboardConfig?.isPositionFixed
                }
            })
        }
    )

private val aumTile =
    DashboardTileDefinition(
        title = DashboardTileTitle.AumTile,
        userEntitlementFeature = DefaultsUserEntitlementFeature.MANAGE_PORTFOLIO,
        tileDefinition = { dashboardConfig ->
            createTileDefinition<AumTileConfiguration, AumFragmentTile>(tileConfigProvider = {
                AumTileConfiguration { }
            }, tileParamsProvider = {
                TileParams {
                    id = DI_AUM_TILE_ID
                    tileName = DI_AUM_TILE
                    hasFixedPosition = dashboardConfig?.isPositionFixed
                }
            })
        }
    )

private fun familyAllowanceTile(
    allowedFeatures: Set<UserEntitlementFeature>
) = DashboardTileDefinition(
    title = DashboardTileTitle.FamilyAllowanceTile,
    userEntitlementFeature = DefaultsUserEntitlementFeature.FAMILY_ALLOWANCE_VIEW,
    tileDefinition = { dashboardConfig ->
        createTileDefinition<AllowanceTileConfiguration, AllowanceTile>(
            tileConfigProvider = {
                FamilyAllowanceTileConfiguration(allowedFeatures)
            },
            tileParamsProvider = {
                TileParams {
                    id = DashboardPaymentQualifiers.FAMILY_ALLOWANCE_TILE_ID
                    tileName = DashboardPaymentQualifiers.FAMILY_ALLOWANCE_TILE
                    hasFixedPosition = dashboardConfig?.isPositionFixed
                }
            }
        )
    }
)

@Suppress("FunctionName") // factory method
private fun FamilyAllowanceTileConfiguration(
    allowedFeatures: Set<UserEntitlementFeature>
) = AllowanceTileConfiguration {
    showAllowanceSetupButton = DeferredBoolean.Constant(
        allowedFeatures.contains(DefaultsUserEntitlementFeature.FAMILY_ALLOWANCE_CREATE)
    )
    actionSetupAllowance = { _ ->
        getKoin().get<AppRouting>().getNavController().navigate(
            R.id.action_global_paymentJourney_transfer, bundleOf(
                PaymentJourney.PAYMENT_JOURNEY_TYPE to PaymentJourneyType.FamilyAllowance,
                PaymentJourney.PAYMENT_JOURNEY_MODE to PaymentJourneyMode.Create,
                PaymentJourney.PAYMENT_JOURNEY_ARGS to PaymentJourneyArguments {
                    paymentData = PaymentData(
                        paymentSchedule = PaymentSchedule.Recurring(
                            transferFrequency = PaymentSchedule.Recurring.TransferFrequency.Daily,
                            startDate = LocalDate.now(),
                            end = PaymentSchedule.Recurring.Ending.Never
                        )
                    )
                }
            )
        )
    }
    actionViewAllowance = { _, paymentOrderViewData ->
        if (!isJuniorInHouseholdContext()) {
            // requirement - footer message won't be visible upon entry point from allowance tile.
            paymentOrderViewData.showFooterMessage = false
            getKoin().get<AppRouting>().getNavController().navigate(
                R.id.action_mainScreen_to_upcomingPaymentsJourney, bundleOf(
                    UpcomingPaymentsJourney.LAUNCH_SCREEN to UpcomingPaymentsJourney.ScreenArgs.PAYMENT_DETAILS,
                    UpcomingPaymentsJourney.PAYMENT_ORDER_VIEW_DATA to paymentOrderViewData
                )
            )
        } else {
            // do nothing because a junior user is not allowed to view allowance details.
        }
    }
    fetchCounterpartyArrangementId = {
        val productSummaryApi = getKoin().get<ProductSummaryApi>()
        val legalEntityId = targetLegalEntityIdentifier()

        if (!legalEntityId.isNullOrBlank()) {
            val callResult = productSummaryApi.getArrangementsByBusinessFunction(
                ProductSummaryApiParams.GetArrangementsByBusinessFunction {
                    businessFunction = productSummary_productSummary_view.function
                    resourceName = productSummary_productSummary_view.resource
                    privilege = productSummary_productSummary_view.privilege
                    legalEntityIds = listOf(legalEntityId)
                }).executeAsSuspended()
            when (callResult) {
                is CallResult.Success -> {
                    callResult.data.first().id
                }

                else -> null
            }
        } else null
    }
}
//endregion