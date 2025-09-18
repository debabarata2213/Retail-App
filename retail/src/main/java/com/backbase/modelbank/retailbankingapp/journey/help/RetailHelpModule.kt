package com.backbase.modelbank.retailbankingapp.journey.help

import com.backbase.android.app.AppRouting
import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.retail.journey.more.MenuItem
import com.backbase.android.retail.journey.more.MenuSection
import com.backbase.android.retail.journey.more.MenuSections
import com.backbase.android.retail.journey.more.MoreConfiguration
import com.backbase.android.retail.journey.more.MoreJourneyScope
import com.backbase.android.retail.journey.more.MoreMenuInstanceId
import com.backbase.android.retail.journey.more.MoreRouter
import com.backbase.android.retail.journey.more.OnActionComplete
import com.backbase.android.retail.journey.more.OnActionComplete.NavigateTo
import com.backbase.deferredresources.DeferredColor
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.R
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import com.backbase.android.design.R as DesignSystemR

internal val HELP_INSTANCE_ID = MoreMenuInstanceId.Custom("retail-app-help")

internal fun Module.helpModule(block: HelpDependenciesScope.() -> Unit) {
    val dependencies = HelpDependenciesScope().apply(block)

    scope<MoreJourneyScope> {
        scoped(HELP_INSTANCE_ID, definition = dependencies.helpConfiguration)
        scoped(HELP_INSTANCE_ID, definition = dependencies.helpRouter)
    }
}

internal fun helpModule(allowedFeatures: Set<UserEntitlementFeature>): Module = module {
    helpModule {
        helpConfiguration = {
            MoreConfiguration {
                screenTitle = DeferredText.Constant("")
                contentDescription =
                    DeferredText.Resource(R.string.usApp_help_contentDescription)
                sections = MenuSections {
                    +DefaultContactUsMoreMenuSection(
                        isMessagesAllowed = allowedFeatures.contains(DefaultsUserEntitlementFeature.MESSAGES),
                        isRTCAllowed = allowedFeatures.contains(DefaultsUserEntitlementFeature.REAL_TIME_COMMUNICATIONS),
                        isAppointmentsAllowed = allowedFeatures.contains(
                            DefaultsUserEntitlementFeature.SELF_SERVE_APPOINTMENTS
                        ),
                    )
                }

            }
        }
        helpRouter = {
            HelpRouter(get<AppRouting>())
        }

    }

}

internal class HelpDependenciesScope internal constructor() {

    /**
     * The definition for the [MoreConfiguration] to be used within the scope.
     */
    lateinit var helpConfiguration: Definition<MoreConfiguration>

    /**
     * The definition for the [MoreRouter] to be used for the Help related actions .
     */
    lateinit var helpRouter: Definition<MoreRouter>
}

// region Contact Us Menu
/**
 * The default Contact Us section in the More menu.
 *
 * @return A [MenuSection] representing the Contact Us section in the More menu.
 */
@Suppress("FunctionName") // Factory
@JvmSynthetic
fun DefaultContactUsMoreMenuSection(
    isMessagesAllowed: Boolean = false,
    isRTCAllowed: Boolean = false,
    isAppointmentsAllowed: Boolean = false,
    initializer: MenuSection.Builder.() -> Unit = {}
): MenuSection = MenuSection.Builder()
    .apply {
        title = DeferredText.Resource(R.string.usApp_help_contact_title)
        items = mutableListOf()

        if (isMessagesAllowed) {
            items.add(DefaultMessagesMoreMenuItem())
        }

        items.add(DefaultPlacesMoreMenuItem())

        if (isRTCAllowed) {
            items.add(DefaultRTCMoreMenuItem())
        }

        if (isAppointmentsAllowed) {
            items.add(DefaultAppointmentsMoreMenuItem())
        }
    }
    .apply(initializer)
    .build()

/**
 * The default Messages item in the More menu of the application, which launches the Messages Journey. The provided
 * [title], [subtitle], [icon], and [actionBlock] are forwarded to the [MenuItem] construct,
 *
 * * @return A [MenuItem] representing the Messages item in the More menu.
 */
@Suppress("FunctionName") // Factory
@JvmSynthetic
fun DefaultMessagesMoreMenuItem(
    title: DeferredText = DeferredText.Resource(R.string.usApp_moreMenu_item_messages_title),
    subtitle: DeferredText? = null,
    icon: DeferredDrawable = DeferredDrawable.Resource(R.drawable.app_ic_messages),
    iconBackgroundColor: DeferredColor = DeferredColor.Attribute(DesignSystemR.attr.colorBackgroundBrandSubtle),
    actionBlock: suspend () -> OnActionComplete = SuspendedNavigateToMessagesJourney,
): MenuItem = MenuItem(
    title = title,
    subtitle = subtitle,
    icon = icon,
    iconBackgroundColor = iconBackgroundColor,
    actionBlock = actionBlock,
)

private val SuspendedNavigateToMessagesJourney =
    suspend { NavigateTo(R.id.action_to_messagesJourney) }

/**
 * The default Places item in the More menu of the application, which launches the Places Journey. The provided
 * [title], [subtitle], [icon], and [actionBlock] are forwarded to the [MenuItem] constructor.
 *
 * @return A [MenuItem] representing the Places item in the More menu.
 */
@Suppress("FunctionName") // Factory
@JvmSynthetic
fun DefaultPlacesMoreMenuItem(
    title: DeferredText = DeferredText.Resource(R.string.usApp_moreMenu_item_places_title),
    subtitle: DeferredText? = null,
    icon: DeferredDrawable = DeferredDrawable.Resource(R.drawable.app_ic_places),
    iconBackgroundColor: DeferredColor = DeferredColor.Attribute(DesignSystemR.attr.colorBackgroundBrandSubtle),
    actionBlock: suspend () -> OnActionComplete = SuspendedNavigateToPlacesJourney,
): MenuItem = MenuItem(
    title = title,
    subtitle = subtitle,
    icon = icon,
    iconBackgroundColor = iconBackgroundColor,
    actionBlock = actionBlock,
)

private val SuspendedNavigateToPlacesJourney =
    suspend { NavigateTo(R.id.action_global_to_placesJourney) }

/**
 * The default Live Chat item in the More menu of the application, which launches the RTC Journey. The provided
 * [title], [subtitle], [icon], and [actionBlock] are forwarded to the [MenuItem] constructor.
 *
 * @return A [MenuItem] representing the Live Chat item in the More menu.
 */
@Suppress("FunctionName") // Factory
@JvmSynthetic
fun DefaultRTCMoreMenuItem(
    title: DeferredText = DeferredText.Resource(R.string.usApp_moreMenu_item_rtc_title),
    subtitle: DeferredText? = null,
    icon: DeferredDrawable = DeferredDrawable.Resource(com.backbase.android.design.R.drawable.backbase_ic_chat_bubble_outline) {
        setTint(
            DeferredColor.Attribute(DesignSystemR.attr.colorOnBackgroundBrandSubtle)
                .resolve(it)
        )
    },
    iconBackgroundColor: DeferredColor = DeferredColor.Attribute(DesignSystemR.attr.colorBackgroundBrandSubtle),
    actionBlock: suspend () -> OnActionComplete = SuspendedNavigateToRTCJourney,
): MenuItem = MenuItem(
    title = title,
    subtitle = subtitle,
    icon = icon,
    iconBackgroundColor = iconBackgroundColor,
    actionBlock = actionBlock,
)

private val SuspendedNavigateToRTCJourney =
    suspend { NavigateTo(R.id.action_global_to_rtcJourney) }

/**
 * The default Appointments item in the More menu of the application, which launches the Appointments Journey. The provided
 * [title], [subtitle], [icon], and [actionBlock] are forwarded to the [MenuItem] constructor.
 *
 * @return A [MenuItem] representing the Appointments item in the More menu.
 */
@Suppress("FunctionName") // Factory
@JvmSynthetic
fun DefaultAppointmentsMoreMenuItem(
    title: DeferredText = DeferredText.Resource(R.string.usApp_moreMenu_item_appointments_title),
    subtitle: DeferredText? = null,
    icon: DeferredDrawable = DeferredDrawable.Attribute(DesignSystemR.attr.iconDateRange) {
        setTint(
            DeferredColor.Attribute(DesignSystemR.attr.colorOnBackgroundBrandSubtle).resolve(it)
        )
    },
    iconBackgroundColor: DeferredColor = DeferredColor.Attribute(DesignSystemR.attr.colorBackgroundBrandSubtle),
    actionBlock: suspend () -> OnActionComplete = SuspendedNavigateToAppointmentsJourney,
): MenuItem = MenuItem(
    title = title,
    subtitle = subtitle,
    icon = icon,
    iconBackgroundColor = iconBackgroundColor,
    actionBlock = actionBlock,
)

private val SuspendedNavigateToAppointmentsJourney =
    suspend { NavigateTo(R.id.action_global_to_appointmentsJourney) }
// endregion
