package com.backbase.modelbank.retailbankingapp.experiencemanager

import android.content.Context
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.app.menu.MenuConfiguration
import com.backbase.android.app.menu.bottom.configuration.BottomMenuConfiguration
import com.backbase.android.retail.journey.experience_manager.model.NavigationConfiguration
import com.backbase.modelbank.retailbankingapp.menu.provider.MenuConfigurationProvider
import org.koin.core.context.loadKoinModules
import org.koin.dsl.module

internal fun updateNavigationConfiguration(
    navigationConfigurationList: MutableList<NavigationConfiguration>,
    allowedFeatures: Set<UserEntitlementFeature>,
    menuConfiguration: MenuConfiguration,
    context: Context
) {
    val bottomMenuItems = menuConfiguration.bottomMenuConfiguration.items.toMutableList()
    bottomMenuItems.clear()
    val menuConfigurationProvider = MenuConfigurationProvider(context = context)

    val bottomMenuItemProviders = mapOf(
        BottomMenuItemsTitle.Home to { navigationConfiguration: NavigationConfiguration ->
            if (navigationConfiguration.navigation?.tabbedHeader.isNullOrEmpty() &&
                navigationConfiguration.navigation?.default.equals(
                    TabbedHeaderTitle.Dashboard.name,
                    true
                )
            ) {
                menuConfigurationProvider.getDashboardBottomMenuItem()
            } else {
                menuConfigurationProvider.getHomeBottomMenuItem(
                    allowedFeatures,
                    navigationConfiguration.navigation?.tabbedHeader
                )
            }
        },
        BottomMenuItemsTitle.MoveMoney to { navigationConfiguration: NavigationConfiguration ->
            menuConfigurationProvider.getMoveMoneyBottomMenuItem(
                allowedFeatures,
                navigationConfiguration.navigation?.tabbedHeader
            )
        },
        BottomMenuItemsTitle.Accounts to { navigationConfiguration: NavigationConfiguration ->
            menuConfigurationProvider.getAccountsBottomMenuItem(
                allowedFeatures,
                navigationConfiguration.navigation?.tabbedHeader
            )
        },
        BottomMenuItemsTitle.Pockets to { navigationConfiguration: NavigationConfiguration ->
            menuConfigurationProvider.getPocketsBottomMenuItem(
                allowedFeatures,
                navigationConfiguration.navigation?.tabbedHeader
            )
        },
        BottomMenuItemsTitle.Invest to { navigationConfiguration: NavigationConfiguration ->
            menuConfigurationProvider.getInvestingBottomMenuItem(
                allowedFeatures,
                navigationConfiguration.navigation?.tabbedHeader
            )
        },
        BottomMenuItemsTitle.Cards to { navigationConfiguration: NavigationConfiguration ->
            menuConfigurationProvider.getCardsBottomMenuItem(
                allowedFeatures,
                navigationConfiguration.navigation?.tabbedHeader
            )
        },
        BottomMenuItemsTitle.Family to { navigationConfiguration: NavigationConfiguration ->
            menuConfigurationProvider.getFamilyBottomMenuItem(
                allowedFeatures,
                navigationConfiguration.navigation?.tabbedHeader
            )
        },
        BottomMenuItemsTitle.Help to { navigationConfiguration: NavigationConfiguration ->
            menuConfigurationProvider.getHelpBottomMenuItem(
                allowedFeatures,
                navigationConfiguration.navigation?.tabbedHeader
            )
        },
        BottomMenuItemsTitle.Insights to { navigationConfiguration: NavigationConfiguration ->
            menuConfigurationProvider.getInsightsBottomMenuItem(
                allowedFeatures,
                navigationConfiguration.navigation?.tabbedHeader
            )
        },
        BottomMenuItemsTitle.Scheduled to { navigationConfiguration: NavigationConfiguration ->
            menuConfigurationProvider.getScheduledBottomMenuItem(
                allowedFeatures,
                navigationConfiguration.navigation?.tabbedHeader
            )
        },
        BottomMenuItemsTitle.History to { navigationConfiguration: NavigationConfiguration ->
            menuConfigurationProvider.getHistoryBottomMenuItem(
                allowedFeatures,
                navigationConfiguration.navigation?.tabbedHeader
            )
        },
    )

    for (navigationConfiguration in navigationConfigurationList) {
        val bottomMenuItemTitle = BottomMenuItemsTitle.fromString(navigationConfiguration.title)
        val provider = bottomMenuItemProviders[bottomMenuItemTitle]
        provider?.invoke(navigationConfiguration)?.let { bottomMenuItems.add(it) }
    }

    val customizedMenuConfiguration = MenuConfiguration {
        topBarConfiguration = menuConfiguration.topBarConfiguration
        bottomMenuConfiguration = BottomMenuConfiguration {
            rootNavigationRes = menuConfiguration.bottomMenuConfiguration.rootNavigationRes
            items = bottomMenuItems
        }
    }

    loadKoinModules(
        module {
            factory {
                customizedMenuConfiguration
            }
        }
    )
}

sealed class BottomMenuItemsTitle(val name: String) {
    data object Home : BottomMenuItemsTitle("home")
    data object MoveMoney : BottomMenuItemsTitle("move_money")
    data object Scheduled : BottomMenuItemsTitle("scheduled")
    data object History : BottomMenuItemsTitle("history")
    data object Accounts : BottomMenuItemsTitle("accounts")
    data object Pockets : BottomMenuItemsTitle("pockets")
    data object Invest : BottomMenuItemsTitle("invest")
    data object Cards : BottomMenuItemsTitle("cards")
    data object Insights : BottomMenuItemsTitle("insights")
    data object Help : BottomMenuItemsTitle("help")
    data object Family : BottomMenuItemsTitle("family")

    companion object {
        fun fromString(theme: String?): BottomMenuItemsTitle? {
            return when (theme) {
                Home.name -> Home
                MoveMoney.name -> MoveMoney
                Scheduled.name -> Scheduled
                History.name -> History
                Accounts.name -> Accounts
                Pockets.name -> Pockets
                Invest.name -> Invest
                Cards.name -> Cards
                Insights.name -> Insights
                Help.name -> Help
                Family.name -> Family
                else -> null
            }
        }
    }
}

sealed class TabbedHeaderTitle(val name: String) {
    data object Dashboard : TabbedHeaderTitle("dashboard")
    data object Insights : TabbedHeaderTitle("insights")
    data object Cards : TabbedHeaderTitle("cards")
    data object Help : TabbedHeaderTitle("help")
    data object MoveMoney : TabbedHeaderTitle("move_money")
    data object Scheduled : TabbedHeaderTitle("scheduled")
    data object History : TabbedHeaderTitle("history")
    data object Contacts : TabbedHeaderTitle("contacts")
    data object Accounts : TabbedHeaderTitle("accounts")
    data object Pockets : TabbedHeaderTitle("pockets")
    data object Statements : TabbedHeaderTitle("statements")
    data object Family : TabbedHeaderTitle("family")
    data object Invest : TabbedHeaderTitle("invest")

    companion object {
        fun fromString(theme: String?): TabbedHeaderTitle? {
            return when (theme) {
                Dashboard.name -> Dashboard
                Insights.name -> Insights
                Cards.name -> Cards
                Help.name -> Help
                MoveMoney.name -> MoveMoney
                Scheduled.name -> Scheduled
                History.name -> History
                Contacts.name -> Contacts
                Accounts.name -> Accounts
                Pockets.name -> Pockets
                Statements.name -> Statements
                Invest.name -> Invest
                Family.name -> Family
                else -> null
            }
        }
    }
}
