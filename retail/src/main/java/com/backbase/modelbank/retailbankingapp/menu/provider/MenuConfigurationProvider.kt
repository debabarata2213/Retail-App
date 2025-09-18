/*
 * Created by Backbase R&D B.V. on 29/07/2024
 */
package com.backbase.modelbank.retailbankingapp.menu.provider

import android.content.Context
import androidx.core.os.bundleOf
import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.app.menu.bottom.configuration.BottomMenuItem
import com.backbase.android.design.header.DestinationByIdConfiguration
import com.backbase.android.design.header.NavigationConfiguration
import com.backbase.android.design.header.StartDestinationConfiguration
import com.backbase.android.design.header.TabConfiguration
import com.backbase.android.design.header.TabListConfiguration
import com.backbase.android.journey.dashboard.DashboardJourney
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyLegalEntityArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.accountstatements.AccountStatementsJourney
import com.backbase.android.retail.journey.more.MoreJourney
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsJourney
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.experiencemanager.TabbedHeaderTitle
import com.backbase.modelbank.retailbankingapp.journey.account_statements.ACCOUNTS_AND_STATEMENTS_INSTANCE_ID_TABBED_HEADER
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DASHBOARD_JOURNEY_SCOPE_INSTANCE
import com.backbase.modelbank.retailbankingapp.journey.help.HELP_INSTANCE_ID
import com.backbase.modelbank.retailbankingapp.journey.households.targetLegalEntityIdentifier
import com.backbase.modelbank.retailbankingapp.journey.movemoney.MOVE_MONEY_INSTANCE_ID
import com.backbase.android.design.R as DesignR
import com.backbase.android.business.journey.contactsmanager.R as ContactsManagerR

// Data class for holding tab configuration logic
private data class TabConfigurationData(
    val feature: DefaultsUserEntitlementFeature?,
    val createTab: (Context) -> TabConfiguration
)

/**
 * Provides configurations for the bottom menu items in the application, based on
 * the allowed features granted to the user. It dynamically constructs menu items
 * such as "Home," "Move Money," and "Accounts" based on user entitlements.
 *
 * @property context The application context used for retrieving resources such as strings and drawables.
 */
internal class MenuConfigurationProvider(
    private val context: Context
) {

    // Configuration for Tab creation based on TabbedHeaderTitle and Allowed Features
    private val tabConfigurations = mapOf(
        TabbedHeaderTitle.Dashboard to TabConfigurationData(
            feature = null,
            createTab = { context ->
                TabConfiguration {
                    name = context.getString(R.string.usApp_mainMenu_dashboard)
                    navigation = NavigationConfiguration {
                        navGraphId = R.navigation.navigation_dashboard_tab
                        destination = StartDestinationConfiguration {
                            args = bundleOf(DashboardJourney.INSTANCE_ID to DASHBOARD_JOURNEY_SCOPE_INSTANCE)
                        }
                    }
                }
            }
        ),
        TabbedHeaderTitle.Insights to TabConfigurationData(
            feature = DefaultsUserEntitlementFeature.FINANCIAL_INSIGHTS,
            createTab = { context ->
                TabConfiguration {
                    name = context.getString(R.string.usApp_mainMenu_home_insights)
                    navigation = NavigationConfiguration {
                        navGraphId = R.navigation.navigation_insights_tab
                    }
                }
            }
        ),
        TabbedHeaderTitle.Cards to TabConfigurationData(
            feature = DefaultsUserEntitlementFeature.CARDS,
            createTab = { context ->
                TabConfiguration {
                    name = context.getString(R.string.usApp_mainMenu_cards)
                    navigation = NavigationConfiguration {
                        navGraphId = R.navigation.navigation_cards_tab
                        destination = StartDestinationConfiguration {
                            args = bundleOf(CardsManagementJourney.LEGAL_ENTITY_ARGS to CardsJourneyLegalEntityArgs {
                                cardHolderLegalEntityId = targetLegalEntityIdentifier()
                            })
                        }
                    }
                }
            }
        ),
        TabbedHeaderTitle.Help to TabConfigurationData(
            feature = null,
            createTab = { context ->
                TabConfiguration {
                    name = context.getString(R.string.usApp_mainMenu_help)
                    navigation = NavigationConfiguration {
                        navGraphId = R.navigation.navigation_help_tab
                        destination = StartDestinationConfiguration {
                            args = bundleOf(MoreJourney.INSTANCE_ID to HELP_INSTANCE_ID)
                        }
                    }
                }
            }
        ),
        TabbedHeaderTitle.MoveMoney to TabConfigurationData(
          feature = DefaultsUserEntitlementFeature.MOVE_MONEY,
            createTab = { context ->
                TabConfiguration {
                    name =
                        context.getString(R.string.usApp_moveMoney_tab_moveMoney_title)
                    navigation = NavigationConfiguration {
                        navGraphId = R.navigation.navigation_movemoney_tab
                        destination = StartDestinationConfiguration {
                            args =
                                bundleOf(MoreJourney.INSTANCE_ID to MOVE_MONEY_INSTANCE_ID)
                        }
                    }
                }
            }
        ),
        TabbedHeaderTitle.Scheduled to TabConfigurationData(
            feature = DefaultsUserEntitlementFeature.SCHEDULED_PAYMENTS,
            createTab = { context ->
                TabConfiguration {
                    name =
                        context.getString(R.string.usApp_moveMoney_item_scheduledTransfers_title)
                    navigation = NavigationConfiguration {
                        navGraphId = R.navigation.navigation_scheduled_payments_tab
                        destination = DestinationByIdConfiguration {
                            id = R.id.upcomingPaymentsJourney
                            args = bundleOf(
                                UpcomingPaymentsJourney.LAUNCH_SCREEN to UpcomingPaymentsJourney.ScreenArgs.SCHEDULED_PAYMENTS
                            )
                        }
                    }
                }
            }
        ),
        TabbedHeaderTitle.History to TabConfigurationData(
            feature = DefaultsUserEntitlementFeature.HISTORY_PAYMENTS,
            createTab = { context ->
                TabConfiguration {
                    name = context.getString(R.string.usApp_moveMoney_tab_history_title)
                    navigation = NavigationConfiguration {
                        navGraphId = R.navigation.navigation_scheduled_payments_tab
                        destination = DestinationByIdConfiguration {
                            id = R.id.upcomingPaymentsJourney
                            args = bundleOf(
                                UpcomingPaymentsJourney.LAUNCH_SCREEN to UpcomingPaymentsJourney.ScreenArgs.HISTORY_PAYMENTS
                            )
                        }
                    }
                }
            }
        ),
        TabbedHeaderTitle.Contacts to TabConfigurationData(
            feature = DefaultsUserEntitlementFeature.CONTACTS,
            createTab = { context ->
                TabConfiguration {
                    name = context.getString(R.string.usApp_moveMoney_tab_contacts_title)
                    navigation = NavigationConfiguration {
                        navGraphId = ContactsManagerR.navigation.contacts_manager_journey
                    }
                }
            }
        ),
        TabbedHeaderTitle.Accounts to TabConfigurationData(
            feature = DefaultsUserEntitlementFeature.ACCOUNTS_TRANSACTIONS,
            createTab = { context ->
                TabConfiguration {
                    name =
                        context.getString(R.string.usApp_accounts_tabMenu_accounts)
                    navigation = NavigationConfiguration {
                        navGraphId = R.navigation.navigation_accounts_tab
                    }
                }
            }
        ),
        TabbedHeaderTitle.Statements to TabConfigurationData(
            feature = DefaultsUserEntitlementFeature.STATEMENTS,
            createTab = { context ->
                TabConfiguration {
                    name =
                        context.getString(R.string.usApp_accounts_tabMenu_statements)
                    navigation = NavigationConfiguration {
                        navGraphId = R.navigation.navigation_statements_tab
                        destination = StartDestinationConfiguration{
                            args = bundleOf(
                                AccountStatementsJourney.INSTANCE_ID to ACCOUNTS_AND_STATEMENTS_INSTANCE_ID_TABBED_HEADER
                            )
                        }
                    }
                }
            }
        ),
        TabbedHeaderTitle.Pockets to TabConfigurationData(
            feature = DefaultsUserEntitlementFeature.POCKETS,
            createTab = { context ->
                TabConfiguration {
                    name =
                        context.getString(R.string.usApp_accounts_tabMenu_pockets)
                    navigation = NavigationConfiguration {
                        navGraphId = R.navigation.navigation_pockets_tab
                    }
                }
            }
        ),
        TabbedHeaderTitle.Family to TabConfigurationData(
            feature = DefaultsUserEntitlementFeature.FAMILY_BANKING,
            createTab = { context ->
                TabConfiguration {
                    name =
                        context.getString(R.string.usApp_accounts_tabMenu_family)
                    navigation = NavigationConfiguration {
                        navGraphId = R.navigation.navigation_households_tab
                    }
                }
            }
        ),
        TabbedHeaderTitle.Invest to TabConfigurationData(
            feature = DefaultsUserEntitlementFeature.MANAGE_PORTFOLIO,
            createTab = { context ->
                TabConfiguration {
                    name =
                        context.getString(R.string.usApp_investing_tabMenu_overview)
                    navigation = NavigationConfiguration {
                        navGraphId = R.navigation.navigation_investing_overview_tab
                        destination = DestinationByIdConfiguration {
                            id = com.backbase.android.wealth.journey.diDashboard.R.id.wealth_di_dashboard_journey_navigation
                        }
                    }
                }
            }
        ),
    )

    /**
     * Retrieves the list of bottom menu items to be displayed, based on the user's allowed features.
     * The list includes the "Home," "Move Money," and "Accounts" menu items, each containing
     * their own tab configurations.
     *
     * @param allowedFeatures A set of user entitlements representing the features that should be accessible.
     * @return A list of [BottomMenuItem]s that should be displayed in the bottom navigation.
     */
    fun getMenuList(allowedFeatures: Set<UserEntitlementFeature>) = listOfNotNull(
        getHomeBottomMenuItem(allowedFeatures),
        getMoveMoneyBottomMenuItem(allowedFeatures),
        getAccountsBottomMenuItem(allowedFeatures),
        getInvestingBottomMenuItem(allowedFeatures)
    )

    /**
     * Configures and returns the "Home" bottom menu item.
     *
     * @param allowedFeatures A set of user entitlements representing the features that should be accessible.
     * @param initializer An optional lambda for further customizing the [BottomMenuItem] via the builder pattern.
     * @return The configured "Home" [BottomMenuItem].
     */
    internal fun getHomeBottomMenuItem(
        allowedFeatures: Set<UserEntitlementFeature>,
        tabbedHeaderTitles: MutableList<String>? = mutableListOf(
            TabbedHeaderTitle.Dashboard.name,
            TabbedHeaderTitle.Insights.name,
            TabbedHeaderTitle.Cards.name,
            TabbedHeaderTitle.Help.name,
        ),
        initializer: BottomMenuItem.Builder.() -> Unit = {}
    ): BottomMenuItem {
        return BottomMenuItem.Builder()
            .apply {
                title = DeferredText.Constant(context.getString(R.string.usApp_mainMenu_home))
                icon =
                    DeferredDrawable.Attribute(DesignR.attr.iconHome)
                navGraphResId = R.id.retailHomeTab
                contentDescription =
                    DeferredText.Resource(R.string.usApp_mainMenu_dashboard_contentDescription)
                tabListConfiguration = TabListConfiguration {
                    tabs = createTabsForMenuItem(allowedFeatures, tabbedHeaderTitles, context)
                }
            }
            .apply(initializer)
            .build()
    }

    /**
     * Configures and returns the "Move Money" bottom menu item if the user has access to any of the
     * features associated with it. If no features are allowed, it returns null.
     *
     * @param allowedFeatures A set of user entitlements representing the features that should be accessible.
     * @param initializer An optional lambda for further customizing the [BottomMenuItem] via the builder pattern.
     * @return The configured "Move Money" [BottomMenuItem] or null if no features are allowed.
     */
    internal fun getMoveMoneyBottomMenuItem(
        allowedFeatures: Set<UserEntitlementFeature>,
        tabbedHeaderTitles: MutableList<String>? = mutableListOf(
            TabbedHeaderTitle.MoveMoney.name,
            TabbedHeaderTitle.Scheduled.name,
            TabbedHeaderTitle.History.name,
            TabbedHeaderTitle.Contacts.name,
        ),
        initializer: BottomMenuItem.Builder.() -> Unit = {}
    ): BottomMenuItem? {
        val moveMoneyTabs = createTabsForMenuItem(allowedFeatures, tabbedHeaderTitles, context)
        if (moveMoneyTabs.isEmpty()) return null

        return BottomMenuItem.Builder()
            .apply {
                title = DeferredText.Resource(R.string.usApp_moveMoney_title)
                icon = DeferredDrawable.Attribute(DesignR.attr.iconSwapVert)
                navGraphResId = R.id.retailMoveMoneyTab
                contentDescription = DeferredText.Resource(R.string.usApp_mainMenu_moveMoney)
                tabListConfiguration = TabListConfiguration {
                    tabs = moveMoneyTabs
                }
                startDestinationArgs = bundleOf(MoreJourney.INSTANCE_ID to MOVE_MONEY_INSTANCE_ID)
            }
            .apply(initializer)
            .build()
    }

    internal fun getDashboardBottomMenuItem(
        initializer: BottomMenuItem.Builder.() -> Unit = {}
    ): BottomMenuItem {
        return BottomMenuItem.Builder()
            .apply {
                title = DeferredText.Resource(R.string.usApp_mainMenu_dashboard)
                icon =
                    DeferredDrawable.Attribute(DesignR.attr.iconDashboard)
                navGraphResId = R.id.navigation_dashboard_tab
                contentDescription = DeferredText.Resource(R.string.usApp_mainMenu_dashboard)
            }
            .apply(initializer)
            .build()
    }

    /**
     * Configures and returns the "Accounts" bottom menu item if the user has access to any of the
     * features associated with it. If no features are allowed, it returns null.
     *
     * @param allowedFeatures A set of user entitlements representing the features that should be accessible.
     * @param initializer An optional lambda for further customizing the [BottomMenuItem] via the builder pattern.
     * @return The configured "Accounts" [BottomMenuItem] or null if no features are allowed.
     */
    internal fun getAccountsBottomMenuItem(
        allowedFeatures: Set<UserEntitlementFeature>,
        tabbedHeaderTitles: MutableList<String>? = mutableListOf(
            TabbedHeaderTitle.Accounts.name,
            TabbedHeaderTitle.Pockets.name,
            TabbedHeaderTitle.Statements.name,
            TabbedHeaderTitle.Family.name,
        ),
        initializer: BottomMenuItem.Builder.() -> Unit = {}
    ): BottomMenuItem? {
        val accountsTabs = createTabsForMenuItem(allowedFeatures, tabbedHeaderTitles, context)
        if (accountsTabs.isEmpty()) return null

        return BottomMenuItem.Builder()
            .apply {
                title = DeferredText.Resource(R.string.usApp_mainMenu_accounts)
                icon =
                    DeferredDrawable.Attribute(DesignR.attr.iconAccountBalanceWallet)
                navGraphResId = R.id.retailAccountsTab
                contentDescription =
                    DeferredText.Resource(R.string.usApp_mainMenu_accounts_contentDescription)
                tabListConfiguration = TabListConfiguration {
                    tabs = accountsTabs
                }
            }
            .apply(initializer)
            .build()
    }

    internal fun getInvestingBottomMenuItem(
        allowedFeatures: Set<UserEntitlementFeature>,
        tabbedHeaderTitles: MutableList<String>? = mutableListOf(
            TabbedHeaderTitle.Invest.name
        ),
        initializer: BottomMenuItem.Builder.() -> Unit = {}
    ): BottomMenuItem? {
        val investingTabs = createTabsForMenuItem(allowedFeatures, tabbedHeaderTitles, context)
        if (investingTabs.isEmpty()) return null

        return BottomMenuItem.Builder()
            .apply {
                title = DeferredText.Resource(R.string.usApp_mainMenu_investing)
                icon = DeferredDrawable.Attribute(DesignR.attr.iconTrendingUp)
                navGraphResId = R.id.wealthInvestingTab
                contentDescription =
                    DeferredText.Resource(R.string.usApp_mainMenu_investing_contentDescription)
                tabListConfiguration = TabListConfiguration {
                    tabs = investingTabs
                }
            }
            .apply(initializer)
            .build()
    }

    /**
     * Configures and returns the "Pockets" bottom menu item if the user has access to any of the
     * features associated with it. If no features are allowed, it returns null.
     *
     * @param allowedFeatures A set of user entitlements representing the features that should be accessible.
     * @param initializer An optional lambda for further customizing the [BottomMenuItem] via the builder pattern.
     * @return The configured "Pockets" [BottomMenuItem] or null if no features are allowed.
     */
    internal fun getPocketsBottomMenuItem(
        allowedFeatures: Set<UserEntitlementFeature>,
        tabbedHeaderTitles: MutableList<String>? = mutableListOf(
            TabbedHeaderTitle.Pockets.name,
        ),
        initializer: BottomMenuItem.Builder.() -> Unit = {}
    ): BottomMenuItem? {
        val pocketsTab = createTabsForMenuItem(allowedFeatures, tabbedHeaderTitles, context)
        if (pocketsTab.isEmpty()) return null

        return BottomMenuItem.Builder()
            .apply {
                title = DeferredText.Resource(R.string.usApp_mainMenu_pockets)
                icon = DeferredDrawable.Resource(R.drawable.app_ic_menu_pockets)
                navGraphResId = R.id.retailPocketsTab
                contentDescription =
                    DeferredText.Resource(R.string.usApp_mainMenu_pockets_contentDescription)
                tabListConfiguration = TabListConfiguration {
                    tabs = pocketsTab
                }
            }
            .apply(initializer)
            .build()
    }

    /**
     * Configures and returns the "Cards" bottom menu item if the user has access to any of the
     * features associated with it. If no features are allowed, it returns null.
     *
     * @param allowedFeatures A set of user entitlements representing the features that should be accessible.
     * @param initializer An optional lambda for further customizing the [BottomMenuItem] via the builder pattern.
     * @return The configured "Cards" [BottomMenuItem] or null if no features are allowed.
     */
    internal fun getCardsBottomMenuItem(
        allowedFeatures: Set<UserEntitlementFeature>,
        tabbedHeaderTitles: MutableList<String>? = mutableListOf(
            TabbedHeaderTitle.Cards.name,
        ),
        initializer: BottomMenuItem.Builder.() -> Unit = {}
    ): BottomMenuItem? {
        val cardsTabs = createTabsForMenuItem(allowedFeatures, tabbedHeaderTitles, context)
        if (cardsTabs.isEmpty()) return null

        return BottomMenuItem.Builder()
            .apply {
                title = DeferredText.Resource(R.string.usApp_mainMenu_cards)
                icon = DeferredDrawable.Attribute(DesignR.attr.iconCreditCard)
                navGraphResId = R.id.retailCardsTab
                contentDescription =
                    DeferredText.Resource(R.string.usApp_mainMenu_cards_contentDescription)
                tabListConfiguration = TabListConfiguration {
                    tabs = cardsTabs
                }
                startDestinationArgs =
                    bundleOf(CardsManagementJourney.LEGAL_ENTITY_ARGS to CardsJourneyLegalEntityArgs {
                        this.cardHolderLegalEntityId =
                            targetLegalEntityIdentifier()
                    })
            }
            .apply(initializer)
            .build()
    }

    /**
     * Configures and returns the "Family" bottom menu item if the user has access to any of the
     * features associated with it. If no features are allowed, it returns null.
     *
     * @param allowedFeatures A set of user entitlements representing the features that should be accessible.
     * @param initializer An optional lambda for further customizing the [BottomMenuItem] via the builder pattern.
     * @return The configured "Family" [BottomMenuItem] or null if no features are allowed.
     */
    internal fun getFamilyBottomMenuItem(
        allowedFeatures: Set<UserEntitlementFeature>,
        tabbedHeaderTitles: MutableList<String>? = mutableListOf(
            TabbedHeaderTitle.Family.name,
        ),
        initializer: BottomMenuItem.Builder.() -> Unit = {}
    ): BottomMenuItem? {
        val familyTabs = createTabsForMenuItem(allowedFeatures, tabbedHeaderTitles, context)
        if (familyTabs.isEmpty()) return null

        return BottomMenuItem.Builder()
            .apply {
                title = DeferredText.Resource(R.string.usApp_mainMenu_family)
                icon = DeferredDrawable.Attribute(DesignR.attr.iconGroups)
                navGraphResId = R.id.retailFamilyTab
                contentDescription =
                    DeferredText.Resource(R.string.usApp_mainMenu_family_contentDescription)
                tabListConfiguration = TabListConfiguration {
                    tabs = familyTabs
                }
            }
            .apply(initializer)
            .build()
    }

    /**
     * Configures and returns the "Help" bottom menu item if the user has access to any of the
     * features associated with it. If no features are allowed, it returns null.
     *
     * @param allowedFeatures A set of user entitlements representing the features that should be accessible.
     * @param initializer An optional lambda for further customizing the [BottomMenuItem] via the builder pattern.
     * @return The configured "Help" [BottomMenuItem] or null if no features are allowed.
     */
    internal fun getHelpBottomMenuItem(
        allowedFeatures: Set<UserEntitlementFeature>,
        tabbedHeaderTitles: MutableList<String>? = mutableListOf(
            TabbedHeaderTitle.Help.name,
        ),
        initializer: BottomMenuItem.Builder.() -> Unit = {}
    ): BottomMenuItem? {
        val helpTabs = createTabsForMenuItem(allowedFeatures, tabbedHeaderTitles, context)
        if (helpTabs.isEmpty()) return null

        return BottomMenuItem.Builder()
            .apply {
                title = DeferredText.Resource(R.string.usApp_mainMenu_help)
                icon = DeferredDrawable.Attribute(DesignR.attr.iconHelpOutline)
                navGraphResId = R.id.retailHelpTab
                contentDescription =
                    DeferredText.Resource(R.string.usApp_help_contentDescription)
                tabListConfiguration = TabListConfiguration {
                    tabs = helpTabs
                }
                startDestinationArgs = bundleOf(MoreJourney.INSTANCE_ID to HELP_INSTANCE_ID)
            }
            .apply(initializer)
            .build()
    }

    /**
     * Configures and returns the "Insights" bottom menu item if the user has access to any of the
     * features associated with it. If no features are allowed, it returns null.
     *
     * @param allowedFeatures A set of user entitlements representing the features that should be accessible.
     * @param initializer An optional lambda for further customizing the [BottomMenuItem] via the builder pattern.
     * @return The configured "Insights" [BottomMenuItem] or null if no features are allowed.
     */
    internal fun getInsightsBottomMenuItem(
        allowedFeatures: Set<UserEntitlementFeature>,
        tabbedHeaderTitles: MutableList<String>? = mutableListOf(
            TabbedHeaderTitle.Insights.name,
        ),
        initializer: BottomMenuItem.Builder.() -> Unit = {}
    ): BottomMenuItem? {
        val insightTabs = createTabsForMenuItem(allowedFeatures, tabbedHeaderTitles, context)
        if (insightTabs.isEmpty()) return null

        return BottomMenuItem.Builder()
            .apply {
                title = DeferredText.Resource(R.string.usApp_mainMenu_home_insights)
                icon = DeferredDrawable.Attribute(DesignR.attr.iconInsights)
                navGraphResId = R.id.retailInsightsTab
                contentDescription =
                    DeferredText.Resource(R.string.usApp_mainMenu_insights_contentDescription)
                tabListConfiguration = TabListConfiguration {
                    tabs = insightTabs
                }
            }
            .apply(initializer)
            .build()
    }

    /**
     * Configures and returns the "Scheduled" bottom menu item if the user has access to any of the
     * features associated with it. If no features are allowed, it returns null.
     *
     * @param allowedFeatures A set of user entitlements representing the features that should be accessible.
     * @param initializer An optional lambda for further customizing the [BottomMenuItem] via the builder pattern.
     * @return The configured "Scheduled" [BottomMenuItem] or null if no features are allowed.
     */
    internal fun getScheduledBottomMenuItem(
        allowedFeatures: Set<UserEntitlementFeature>,
        tabbedHeaderTitles: MutableList<String>? = mutableListOf(
            TabbedHeaderTitle.Scheduled.name,
        ),
        initializer: BottomMenuItem.Builder.() -> Unit = {}
    ): BottomMenuItem? {
        val scheduledTabs = createTabsForMenuItem(allowedFeatures, tabbedHeaderTitles, context)
        if (scheduledTabs.isEmpty()) return null

        return BottomMenuItem.Builder()
            .apply {
                title = DeferredText.Resource(R.string.usApp_moveMoney_tab_scheduled_title)
                icon = DeferredDrawable.Attribute(DesignR.attr.iconToday)
                navGraphResId = R.id.retailScheduledTab
                contentDescription =
                    DeferredText.Resource(R.string.usApp_moveMoney_tab_scheduled_title)
                tabListConfiguration = TabListConfiguration {
                    tabs = scheduledTabs
                }
                startDestinationArgs = bundleOf(
                    UpcomingPaymentsJourney.LAUNCH_SCREEN to UpcomingPaymentsJourney.ScreenArgs.SCHEDULED_PAYMENTS
                )
            }
            .apply(initializer)
            .build()
    }

    /**
     * Configures and returns the "History" bottom menu item if the user has access to any of the
     * features associated with it. If no features are allowed, it returns null.
     *
     * @param allowedFeatures A set of user entitlements representing the features that should be accessible.
     * @param initializer An optional lambda for further customizing the [BottomMenuItem] via the builder pattern.
     * @return The configured "History" [BottomMenuItem] or null if no features are allowed.
     */
    internal fun getHistoryBottomMenuItem(
        allowedFeatures: Set<UserEntitlementFeature>,
        tabbedHeaderTitles: MutableList<String>? = mutableListOf(
            TabbedHeaderTitle.History.name,
        ),
        initializer: BottomMenuItem.Builder.() -> Unit = {}
    ): BottomMenuItem? {
        val historyTabs = createTabsForMenuItem(allowedFeatures, tabbedHeaderTitles, context)
        if (historyTabs.isEmpty()) return null

        return BottomMenuItem.Builder()
            .apply {
                title = DeferredText.Resource(R.string.usApp_moveMoney_tab_history_title)
                icon = DeferredDrawable.Attribute(DesignR.attr.iconHistory)
                navGraphResId = R.id.retailHistoryTab
                contentDescription =
                    DeferredText.Resource(R.string.usApp_moveMoney_tab_history_title)
                tabListConfiguration = TabListConfiguration {
                    tabs = historyTabs
                }
                startDestinationArgs = bundleOf(
                    UpcomingPaymentsJourney.LAUNCH_SCREEN to UpcomingPaymentsJourney.ScreenArgs.HISTORY_PAYMENTS
                )
            }
            .apply(initializer)
            .build()
    }

    /**
     * Creates the list of tabs for the bottom menu item based on the user's allowed features and also the tabbedHeaderTitles.
     *
     * @param allowedFeatures A set of user entitlements representing the features that should be accessible.
     * @param tabbedHeaderTitles A List of string representing the tabbedHeader that should be displayed.
     * @param context The context used for getting string resources.
     * @return A list of [TabConfiguration] for the  bottom menu item.
     */
    private fun createTabsForMenuItem(
        allowedFeatures: Set<UserEntitlementFeature>,
        tabbedHeaderTitles: MutableList<String>?,
        context: Context
    ): List<TabConfiguration> {
        if (tabbedHeaderTitles == null) return emptyList()

        return tabbedHeaderTitles.mapNotNull { title ->
            val tabHeaderTitle = TabbedHeaderTitle.fromString(title) ?: return@mapNotNull null
            val tabData = tabConfigurations[tabHeaderTitle] ?: return@mapNotNull null
            if (tabData.feature == null || tabData.feature in allowedFeatures) {
                tabData.createTab(context)
            } else {
                null
            }
        }
    }
}
