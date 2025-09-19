/*
* Created by Backbase R&D B.V. on 11/09/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.deposits

import com.backbase.android.retail.journey.more.MenuItem
import com.backbase.android.retail.journey.more.MenuSection
import com.backbase.android.retail.journey.more.MoreConfiguration
import com.backbase.android.retail.journey.more.MoreJourneyScope
import com.backbase.android.retail.journey.more.MoreMenuInstanceId
import com.backbase.android.retail.journey.more.MoreToolbarNavigationItem
import com.backbase.android.retail.journey.more.OnActionComplete
import com.backbase.deferredresources.DeferredColor
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.R
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import com.backbase.android.design.R as DesignSystem

internal val DEPOSITS_MENU_INSTANCE_ID = MoreMenuInstanceId.Custom("retail-app-deposits-menu")

/**
 * Provides a Koin module for configuring Deposit Money dependencies within the More journey.
 * This module allows customization of the Deposit menu configuration.
 *
 * @param block A lambda function to configure the Deposit Money dependencies.
 */
internal fun Module.depositMoneyModule(block: DepositMoneyDependenciesScope.() -> Unit) {
    val dependencies = DepositMoneyDependenciesScope().apply(block)

    scope<MoreJourneyScope> {
        scoped(
            qualifier = DEPOSITS_MENU_INSTANCE_ID,
            definition = dependencies.depositMenuConfiguration
        )
    }
}

/**
 * Creates a default Koin module for Deposit Money with a standard menu configuration.
 *
 * This module defines the menu items for "Deposit a Check" and "Deposit History" with their respective icons,
 * subtitles, and navigation actions.
 *
 * @return A Koin [Module] with Deposit Money dependencies.
 */
internal fun depositMoneyModule(): Module = module {
    depositMoneyModule {
        depositMenuConfiguration = {
            MoreConfiguration {
                contentDescription =
                    DeferredText.Resource(R.string.usApp_depositMenu_contentDescription)
                screenTitle =
                    DeferredText.Resource(R.string.usApp_depositMenu_title)
                sections = listOf(
                    MenuSection(listOf(menuItemDepositACheck)),
                    MenuSection(listOf(menuItemNeoNavDepositHistory))
                )
                moreToolbarNavigationItem = MoreToolbarNavigationItem {
                    icon = DeferredDrawable.Attribute(DesignSystem.attr.homeAsUpIndicator)
                }
            }
        }
    }
}

/**
 * A scope class for defining Deposit Money dependencies.
 *
 * This class allows customization of the configuration for the Deposit menu.
 */
internal class DepositMoneyDependenciesScope {

    /**
     * Configuration for the deposit menu.
     */
    lateinit var depositMenuConfiguration: Definition<MoreConfiguration>
}

private val menuItemDepositACheck = MenuItem(
    title = DeferredText.Resource(R.string.usApp_depositMenu_item_depositCheck_title),
    subtitle = DeferredText.Resource(R.string.usApp_depositMenu_item_depositCheck_subtitle),
    icon = DeferredDrawable.Resource(DesignSystem.drawable.backbase_ic_money) {
        setTint(DeferredColor.Attribute(DesignSystem.attr.colorOnBackgroundBrandSubtle).resolve(it))
    },
    iconBackgroundColor = DeferredColor.Attribute(DesignSystem.attr.colorBackgroundBrandSubtle)
) {
    OnActionComplete.NavigateTo(R.id.action_global_to_depositCheck)
}

private val menuItemNeoNavDepositHistory = MenuItem(
    title = DeferredText.Resource(R.string.usApp_depositMenu_item_depositHistory_title),
    subtitle = DeferredText.Resource(R.string.usApp_depositMenu_item_depositHistory_subtitle),
    icon = DeferredDrawable.Resource(DesignSystem.drawable.backbase_ic_update) {
        setTint(DeferredColor.Attribute(DesignSystem.attr.colorOnBackgroundBrandSubtle).resolve(it))
    },
    iconBackgroundColor = DeferredColor.Attribute(DesignSystem.attr.colorBackgroundBrandSubtle)
) {
    OnActionComplete.NavigateTo(R.id.action_global_to_depositHistory)
}
