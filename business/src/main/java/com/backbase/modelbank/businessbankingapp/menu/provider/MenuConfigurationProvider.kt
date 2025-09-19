/*
 * Created by Backbase R&D B.V. on 29/07/2024
 */
package com.backbase.modelbank.businessbankingapp.menu.provider

import android.content.Context
import androidx.core.os.bundleOf
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.app.menu.bottom.configuration.BottomMenuItem
import com.backbase.android.design.header.NavigationConfiguration
import com.backbase.android.design.header.StartDestinationConfiguration
import com.backbase.android.design.header.TabConfiguration
import com.backbase.android.design.header.TabListConfiguration
import com.backbase.android.journey.dashboard.DashboardJourney
import com.backbase.android.retail.journey.accountstatements.AccountStatementsJourney
import com.backbase.android.retail.journey.more.MoreJourney
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.businessbankingapp.journey.account_statements.ACCOUNTS_AND_STATEMENTS_INSTANCE_ID_TABBED_HEADER
import com.backbase.modelbank.businessbankingapp.journey.dashboard.DASHBOARD_JOURNEY_SCOPE_INSTANCE
import com.backbase.modelbank.businessbankingapp.journey.remotedeposit.REMOTE_DEPOSIT_MENU_INSTANCE_ID
import com.backbase.android.business.journey.batches.R as BatchesR
import com.backbase.android.business.journey.contactsmanager.R as ContactsManagerR
import com.backbase.android.design.R as DesignR

/**
 * Configuration provider for bottom menu
 */
internal class MenuConfigurationProvider(private val context: Context) {

    fun getMenuList(allowedFeatures: Set<UserEntitlementFeature>) = listOfNotNull(
        getHomeBottomMenuItem(allowedFeatures),
        getMoveMoneyBottomMenuItem(allowedFeatures),
        getAccountsBottomMenuItem(allowedFeatures),
    )

    private fun getHomeBottomMenuItem(
        allowedFeatures: Set<UserEntitlementFeature>,
        initializer: BottomMenuItem.Builder.() -> Unit = {}
    ): BottomMenuItem? {
        val tabs = createTabsForHomeMenuItem(allowedFeatures)

        // Only create the BottomMenuItem if there is at least one TabConfiguration
        if (tabs.isEmpty()) return null
        return BottomMenuItem.Builder()
            .apply {
                title = DeferredText.Constant("Home")
                icon =
                    DeferredDrawable.Resource(DesignR.drawable.backbase_ic_home)
                navGraphResId = R.id.homeTabBusiness
                contentDescription = DeferredText.Resource(R.string.bb_dashboard_title)
                tabListConfiguration = TabListConfiguration {
                    this.tabs = tabs
                }
            }
            .apply(initializer)
            .build()
    }

    private fun getMoveMoneyBottomMenuItem(
        allowedFeatures: Set<UserEntitlementFeature>,
        initializer: BottomMenuItem.Builder.() -> Unit = {}
    ): BottomMenuItem? {
        val tabs = createTabForMoveMoneyItem(allowedFeatures)

        // Only create the BottomMenuItem if there is at least one TabConfiguration
        if (tabs.isEmpty()) return null
        return BottomMenuItem.Builder()
            .apply {
                title = DeferredText.Resource(R.string.bb_move_money_tab)
                icon = DeferredDrawable.Resource(R.drawable.bb_ic_move_money)
                navGraphResId = R.id.moveMoneyTabBusiness
                contentDescription = DeferredText.Resource(R.string.bb_move_money_tab)
                tabListConfiguration = TabListConfiguration {
                    this.tabs = tabs
                }
            }
            .apply(initializer)
            .build()
    }

    private fun getAccountsBottomMenuItem(
        allowedFeatures: Set<UserEntitlementFeature>,
        initializer: BottomMenuItem.Builder.() -> Unit = {}
    ): BottomMenuItem? {
        val tabs = createTabForAccountsMenuItem(allowedFeatures)

        // Only create the BottomMenuItem if there is at least one TabConfiguration
        if (tabs.isEmpty()) return null

        return BottomMenuItem.Builder()
            .apply {
                title = DeferredText.Resource(R.string.bb_accounts_tab)
                icon =
                    DeferredDrawable.Attribute(DesignR.attr.iconAccountBalance)
                navGraphResId = R.id.accountsTabBusiness
                contentDescription = DeferredText.Resource(R.string.bb_accounts_tab)
                tabListConfiguration = TabListConfiguration {
                    this.tabs = tabs
                }
            }
            .apply(initializer)
            .build()
    }

    private fun createTabsForHomeMenuItem(allowedFeatures: Set<UserEntitlementFeature>): List<TabConfiguration> {
        val tabConfiguration = TabConfiguration {
            name = context.getString(R.string.bb_approvals_tab)
            navigation = NavigationConfiguration {
                navGraphId = R.navigation.business_approvals_dashboard_journey
            }
        }
        val features = mapOf(
            DefaultsUserEntitlementFeature.APPROVALS to tabConfiguration,
            DefaultsUserEntitlementFeature.CONTACTS_APPROVALS to tabConfiguration,
            DefaultsUserEntitlementFeature.CONTACTS_MANAGEMENT to tabConfiguration
        )

        val dashboardTab = TabConfiguration {
            name = context.getString(R.string.bb_dashboard_title)
            navigation = NavigationConfiguration {
                navGraphId = R.navigation.dashboard_journey_business
                destination = StartDestinationConfiguration {
                    args = bundleOf(DashboardJourney.INSTANCE_ID to DASHBOARD_JOURNEY_SCOPE_INSTANCE)
                }
            }
        }


        // Use a set to ensure uniqueness of TabConfigurations
        val uniqueTabs = features
            .filterKeys { it in allowedFeatures }
            .values
            .toSet()

        return if (uniqueTabs.isNotEmpty()) {
            listOf(dashboardTab) + uniqueTabs.toList()
        } else {
            listOf(dashboardTab)
        }
    }

    private fun createTabForMoveMoneyItem(allowedFeatures: Set<UserEntitlementFeature>): List<TabConfiguration> {
        val features = mapOf(
            DefaultsUserEntitlementFeature.PAYMENTS to TabConfiguration {
                name = context.getString(R.string.bb_transfers_tab)
                navigation = NavigationConfiguration {
                    navGraphId = R.navigation.business_manage_payments_journey
                }
            },
            DefaultsUserEntitlementFeature.BATCHES to TabConfiguration {
                name = context.getString(R.string.bb_batches_tab)
                navigation = NavigationConfiguration {
                    navGraphId = BatchesR.navigation.batches_journey
                }
            },
            DefaultsUserEntitlementFeature.CONTACTS to TabConfiguration {
                name = context.getString(R.string.bb_more_menu_item_title_contacts)
                navigation = NavigationConfiguration {
                    navGraphId = ContactsManagerR.navigation.contacts_manager_journey
                }
            },
            DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE to TabConfiguration {
                name = context.getString(R.string.bb_checks_tab)
                navigation = NavigationConfiguration {
                    navGraphId = R.navigation.business_cheques_container
                    destination = StartDestinationConfiguration {
                        args = bundleOf(MoreJourney.INSTANCE_ID to REMOTE_DEPOSIT_MENU_INSTANCE_ID)
                    }
                }
            },
        )

        return features.filterKeys { it in allowedFeatures }.values.toList()
    }

    private fun createTabForAccountsMenuItem(allowedFeatures: Set<UserEntitlementFeature>): List<TabConfiguration> {
        val features = mapOf(
            DefaultsUserEntitlementFeature.ACCOUNTS_TRANSACTIONS to TabConfiguration {
                name = context.getString(R.string.bb_accounts_tab)
                navigation = NavigationConfiguration {
                    navGraphId = R.navigation.business_accounts_and_transactions_container
                }
            },
            DefaultsUserEntitlementFeature.CARDS to TabConfiguration {
                name = context.getString(R.string.bb_cards_tab)
                navigation = NavigationConfiguration {
                    navGraphId = R.navigation.business_cards_journey_container
                }
            },
            DefaultsUserEntitlementFeature.STATEMENTS to TabConfiguration {
                name = context.getString(R.string.bb_statements_tab)
                navigation = NavigationConfiguration {
                    navGraphId = R.navigation.business_statements_journey_container
                    destination = StartDestinationConfiguration{
                        args = bundleOf(
                            AccountStatementsJourney.INSTANCE_ID to ACCOUNTS_AND_STATEMENTS_INSTANCE_ID_TABBED_HEADER
                        )
                    }
                }
            })
        return features.filterKeys { it in allowedFeatures }.values.toList()
    }
}