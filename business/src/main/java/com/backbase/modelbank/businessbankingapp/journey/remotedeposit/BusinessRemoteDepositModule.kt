package com.backbase.modelbank.businessbankingapp.journey.remotedeposit

import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.retail.journey.more.MenuItem
import com.backbase.android.retail.journey.more.MenuSection
import com.backbase.android.retail.journey.more.MoreConfiguration
import com.backbase.android.retail.journey.more.MoreJourneyScope
import com.backbase.android.retail.journey.more.MoreMenuInstanceId
import com.backbase.android.retail.journey.more.MoreRouter
import com.backbase.android.retail.journey.more.OnActionComplete
import com.backbase.deferredresources.DeferredColor
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.core.parameter.parametersOf
import org.koin.dsl.module
import com.backbase.android.design.R as DesignSystemR

internal val REMOTE_DEPOSIT_MENU_INSTANCE_ID = MoreMenuInstanceId.Custom("business-app-deposits-menu")

internal fun Module.remoteDepositModule(block: RemoteDepositDependenciesScope.() -> Unit) {
    val dependencies = RemoteDepositDependenciesScope().apply(block)

    scope<MoreJourneyScope> {
        scoped(
            qualifier = REMOTE_DEPOSIT_MENU_INSTANCE_ID,
            definition = dependencies.menuConfiguration
        )
        factory<MoreRouter>(qualifier = REMOTE_DEPOSIT_MENU_INSTANCE_ID) {
            RemoteDepositRouterImpl(get { parametersOf(3) })
        }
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
internal fun remoteDepositModule(): Module = module {
    remoteDepositModule {
        menuConfiguration = {
            MoreConfiguration {
                screenTitle = DeferredText.Constant("")
                moreToolbarNavigationItem = null
                sections = listOf(
                    MenuSection(listOf(menuItemDepositACheck)),
                    MenuSection(listOf(menuItemDepositHistory))
                )
            }
        }
    }
}

/**
 * A scope class for defining Deposit Money dependencies.
 *
 * This class allows customization of the configuration for the Deposit menu.
 */
internal class RemoteDepositDependenciesScope {

    /**
     * The definition for the [MoreConfiguration] to be used for the deposit menu.
     */
    lateinit var menuConfiguration: Definition<MoreConfiguration>
}

private val menuItemDepositACheck = MenuItem(
    title = DeferredText.Resource(R.string.bb_more_menu_item_title_deposit_check),
    subtitle = DeferredText.Resource(R.string.bb_more_menu_item_subtitle_deposit_check),
    icon = DeferredDrawable.Attribute(DesignSystemR.attr.iconMoney) {
        setTint(
            DeferredColor.Attribute(DesignSystemR.attr.colorOnBackgroundBrandSubtle).resolve(it)
        )
    },
    iconBackgroundColor = DeferredColor.Attribute(DesignSystemR.attr.colorBackgroundBrandSubtle),
    actionBlock = {
        OnActionComplete.NavigateTo(R.id.action_retailMoreJourney_to_remote_deposit_capture_journey)
    }
)

private val menuItemDepositHistory = MenuItem(
    title = DeferredText.Resource(R.string.more_menu_item_title_deposit_history),
    subtitle = DeferredText.Resource(R.string.more_menu_item_subtitle_deposit_history),
    icon = DeferredDrawable.Attribute(DesignSystemR.attr.iconHistory) {
        setTint(
            DeferredColor.Attribute(DesignSystemR.attr.colorOnBackgroundBrandSubtle).resolve(it)
        )
    },
    iconBackgroundColor = DeferredColor.Attribute(DesignSystemR.attr.colorBackgroundBrandSubtle),
    actionBlock = {
        OnActionComplete.NavigateTo(R.id.action_retailMoreJourney_to_remote_deposit_history_journey)
    }
)