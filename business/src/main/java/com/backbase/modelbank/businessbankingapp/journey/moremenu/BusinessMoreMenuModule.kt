/*
 * Created by Backbase R&D B.V. on 17/09/2024.
 */
package com.backbase.modelbank.businessbankingapp.journey.moremenu

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.app.auth.getAuthenticatedUserFullName
import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.app.menu.topbar.toNameInitials
import com.backbase.android.app.storage.SecureStorageWrapper
import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.identity.journey.authentication.AuthenticationJourney
import com.backbase.android.retail.journey.accountstatements.AccountStatementsInstanceId
import com.backbase.android.retail.journey.accountstatements.AccountStatementsJourney
import com.backbase.android.retail.journey.more.MenuItem
import com.backbase.android.retail.journey.more.MenuSection
import com.backbase.android.retail.journey.more.MenuSections
import com.backbase.android.retail.journey.more.MoreConfiguration
import com.backbase.android.retail.journey.more.MoreJourneyScope
import com.backbase.android.retail.journey.more.MoreMenuInstanceId
import com.backbase.android.retail.journey.more.MoreRouter
import com.backbase.android.retail.journey.more.MoreToolbarNavigationItem
import com.backbase.android.retail.journey.more.OnActionComplete
import com.backbase.android.retail.journey.more.menu.header.MoreHeaderConfiguration
import com.backbase.deferredresources.DeferredColor
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredFormattedString
import com.backbase.deferredresources.DeferredText
import com.backbase.deferredresources.text.withFormatArgs
import com.backbase.modelbank.businessbankingapp.BuildConfig
import com.backbase.modelbank.businessbankingapp.R
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.java.KoinJavaComponent
import com.backbase.android.design.R as DesignR

internal val BUSINESS_PROFILE_HEADER_MORE_JOURNEY_INSTANCE_ID =
    MoreMenuInstanceId.Custom("profile-header-screen")

internal fun Module.moreMenuModule(block: MoreMenuModuleScope.() -> Unit) {
    val dependencies = MoreMenuModuleScope().apply(block)

    scope<MoreJourneyScope> {
        scoped<MoreRouter>(
            qualifier = BUSINESS_PROFILE_HEADER_MORE_JOURNEY_INSTANCE_ID,
            definition = dependencies.moreRouter
        )
        scoped(
            qualifier = BUSINESS_PROFILE_HEADER_MORE_JOURNEY_INSTANCE_ID,
            definition = dependencies.moreMenuJourneyConfiguration
        )
    }
}

internal class MoreMenuModuleScope internal constructor() {
    /**
     * This provides necessary configuration for more menu
     */
    lateinit var moreMenuJourneyConfiguration: Definition<MoreConfiguration>

    /**
     * This router handles the navigation provided by more menu.
     */
    lateinit var moreRouter: Definition<BusinessMoreMenuRouter>
}

internal fun moreMenuModule(allowedFeatures: Set<UserEntitlementFeature> = emptySet()): Module =
    module {
        moreMenuModule {
            moreMenuJourneyConfiguration = {
                MoreConfiguration {
                    sections = MenuSections {
                        +MenuSection {
                            title =
                                DeferredText.Resource(R.string.bb_more_menu_section_profile)
                            +MenuItem(
                                title = DeferredText.Resource(R.string.bb_more_menu_item_title_personal_info),
                                subtitle = DeferredText.Resource(R.string.bb_more_menu_item_subtitle_personal_info),
                                icon = DeferredDrawable.Attribute(DesignR.attr.iconPerson) {
                                    setTint(DeferredColor.Attribute(DesignR.attr.colorOnBackgroundBrandSubtle).resolve(it))
                                },
                                trailingIcon = DeferredDrawable.Attribute(DesignR.attr.iconChevronRight),
                            ) {
                                OnActionComplete.NavigateTo(R.id.action_moreListFragment_to_userProfileJourney)
                            }
                        }
                        +MenuSection {
                            title =
                                DeferredText.Resource(R.string.bb_more_menu_section_communication)

                            if (allowedFeatures.contains(DefaultsUserEntitlementFeature.MESSAGES)) {
                                +MenuItem(
                                    title = DeferredText.Resource(R.string.bb_more_menu_item_title_messages),
                                    subtitle = DeferredText.Resource(R.string.bb_more_menu_item_subtitle_messages),
                                    icon = DeferredDrawable.Resource(DesignR.drawable.backbase_ic_mail) {
                                        setTint(DeferredColor.Attribute(DesignR.attr.colorOnBackgroundBrandSubtle).resolve(it))
                                    },
                                    trailingIcon = DeferredDrawable.Attribute(DesignR.attr.iconChevronRight),
                                ) {
                                    OnActionComplete.NavigateTo(R.id.action_moreListFragment2_to_messagesJourney)
                                }
                            }

                            if (allowedFeatures.contains(DefaultsUserEntitlementFeature.REAL_TIME_COMMUNICATIONS)) {
                                +MenuItem(
                                    title = DeferredText.Resource(R.string.bb_more_menu_item_title_rtc),
                                    subtitle = DeferredText.Resource(R.string.bb_more_menu_item_subtitle_rtc),
                                    icon = DeferredDrawable.Resource(DesignR.drawable.backbase_ic_chat_bubble_outline) {
                                        setTint(DeferredColor.Attribute(DesignR.attr.colorOnBackgroundBrandSubtle).resolve(it))
                                    },
                                    trailingIcon = DeferredDrawable.Attribute(DesignR.attr.iconChevronRight),
                                ) {
                                    OnActionComplete.NavigateTo(R.id.action_moreListFragment_to_rtcJourney)
                                }
                            }

                            +MenuItem(
                                title = DeferredText.Resource(R.string.bb_more_menu_item_title_notifications),
                                subtitle = DeferredText.Resource(R.string.bb_more_menu_item_subtitle_notifications),
                                icon = DeferredDrawable.Attribute(DesignR.attr.iconNotifications) {
                                    setTint(DeferredColor.Attribute(DesignR.attr.colorOnBackgroundBrandSubtle).resolve(it))
                                },
                                trailingIcon = DeferredDrawable.Attribute(DesignR.attr.iconChevronRight),
                            ) {
                                OnActionComplete.NavigateTo(R.id.action_moreListFragment_to_notificationsJourney)
                            }

                            +MenuItem(
                                title = DeferredText.Resource(R.string.bb_more_menu_item_title_marketing_preferences),
                                subtitle = DeferredText.Resource(R.string.bb_more_menu_item_subtitle_marketing_preferences),
                                icon = DeferredDrawable.Attribute(DesignR.attr.iconFactCheck){
                                    setTint(DeferredColor.Attribute(DesignR.attr.colorOnBackgroundBrandSubtle).resolve(it))
                                },
                                trailingIcon = DeferredDrawable.Attribute(DesignR.attr.iconChevronRight),
                            ) {
                                OnActionComplete.NavigateTo(R.id.action_moreListFragment_to_marketingPreferencesScreen)
                            }

                            if (allowedFeatures.contains(DefaultsUserEntitlementFeature.STATEMENTS)) {
                                +MenuItem(
                                    title = DeferredText.Resource(R.string.bb_more_menu_item_title_account_statements),
                                    subtitle = DeferredText.Resource(R.string.bb_more_menu_item_subtitle_account_statements),
                                    icon = DeferredDrawable.Resource(R.drawable.ic_account_statements) {
                                        setTint(DeferredColor.Attribute(DesignR.attr.colorOnBackgroundBrandSubtle).resolve(it))
                                    },
                                    trailingIcon = DeferredDrawable.Attribute(DesignR.attr.iconChevronRight),
                                ) {
                                    OnActionComplete.NavigateTo(
                                        args = bundleOf(
                                            AccountStatementsJourney.INSTANCE_ID to AccountStatementsInstanceId.Custom(
                                                "moremenu"
                                            )
                                        ),
                                        navigationActionId =
                                        R.id.action_moreListFragment_to_accountStatementsJourney,
                                    )
                                }
                            }

                            if (allowedFeatures.contains(DefaultsUserEntitlementFeature.SELF_SERVE_APPOINTMENTS)) {
                                +MenuItem(
                                    title = DeferredText.Resource(R.string.bb_more_menu_item_title_appointments),
                                    subtitle = DeferredText.Resource(R.string.bb_more_menu_item_subtitle_appointments),
                                    icon = DeferredDrawable.Attribute(DesignR.attr.iconDateRange) {
                                        setTint(DeferredColor.Attribute(DesignR.attr.colorOnBackgroundBrandSubtle).resolve(it))
                                    },
                                    trailingIcon = DeferredDrawable.Attribute(DesignR.attr.iconChevronRight),
                                ) {
                                    OnActionComplete.NavigateTo(R.id.action_moreListFragment_to_appointmentsJourney)
                                }
                            }
                        }
                        +MenuSection {
                            title =
                                DeferredText.Resource(R.string.bb_more_menu_section_security)
                            +MenuItem(
                                title = getBiometricsTitle(),
                                subtitle = getBiometricsSubtitle(),
                                icon = DeferredDrawable.Attribute(DesignR.attr.iconLock),
                                trailingIcon = DeferredDrawable.Attribute(DesignR.attr.iconChevronRight),
                            ) {
                                OnActionComplete
                                    .NavigateTo(
                                        navigationActionId = R.id.action_moreListFragment_to_authenticationJourney,
                                        bundleOf(AuthenticationJourney.LAUNCH_ACTION_FIDO_ENROLL_BIOMETRIC to true)
                                    )
                            }
                            +MenuItem(
                                title = DeferredText.Resource(R.string.bb_more_menu_item_title_passcode),
                                subtitle = DeferredText.Resource(R.string.bb_more_menu_item_subtitle_passcode),
                                icon = DeferredDrawable.Resource(R.drawable.bb_ic_passcode) {
                                    setTint(DeferredColor.Attribute(DesignR.attr.colorOnBackgroundBrandSubtle).resolve(it))
                                },
                                trailingIcon = DeferredDrawable.Attribute(DesignR.attr.iconChevronRight),
                            ) {
                                OnActionComplete
                                    .NavigateTo(
                                        navigationActionId = R.id.action_moreListFragment_to_authenticationJourney,
                                        bundleOf(AuthenticationJourney.LAUNCH_ACTION_CHANGE_PASSCODE to true)
                                    )
                            }
                            +MenuItem(
                                title = DeferredText.Resource(R.string.bb_more_menu_item_title_logout),
                                iconBackgroundColor = DeferredColor.Attribute(DesignR.attr.colorBackgroundDangerSubtle),
                                icon = DeferredDrawable.Resource(DesignR.drawable.backbase_ic_logout) {
                                    setTint(DeferredColor.Attribute(DesignR.attr.colorOnBackgroundDangerSubtle).resolve(it))
                                },
                                trailingIcon = DeferredDrawable.Attribute(DesignR.attr.iconChevronRight),
                            ) {
                                OnActionComplete
                                    .NavigateTo(navigationActionId = R.id.action_moreListFragment_to_endSessionFragment)
                            }
                        }
                    }

                    val koin = KoinJavaComponent.getKoin()
                    val userRepository = koin.get<UserRepository>()
                    val storage = koin.get<SecureStorageWrapper>()

                    val userInfo = userRepository.getUserInfo()
                    val userFullName = getAuthenticatedUserFullName(storage) ?: ""
                    val agreementSize = userInfo.serviceAgreementSize
                    val hasMultipleWorkspace = agreementSize > 1 || agreementSize == -1

                    moreHeaderConfiguration = MoreHeaderConfiguration {
                        initials = DeferredText.Constant(userFullName.toNameInitials())
                        userName = DeferredText.Constant(userFullName)
                        workspaceName = userInfo.serviceAgreementName?.let {
                            DeferredText.Constant(it)
                        }
                        workspaceIcon = DeferredDrawable.Attribute(
                            DesignR.attr.iconBusiness
                        )
                        isSwitcherVisible = hasMultipleWorkspace

                        moreToolbarNavigationItem = MoreToolbarNavigationItem {
                            onMoreToolbarNavigationItemSelected = {
                                get<AppRouting>().getNavController().popBackStack()
                            }
                        }
                    }
                    footer = DeferredFormattedString
                        .Resource(R.string.app_version)
                        .withFormatArgs(BuildConfig.VERSION_NAME)
                    showSeparators = true
                }
            }
            moreRouter = { BusinessMoreMenuRouter(getKoin().get()) }
        }
    }

private fun MutableList<MenuSection>.addSectionIfAllowed(
    allowedFeatures: Set<UserEntitlementFeature>,
    feature: UserEntitlementFeature,
    menuItems: List<MenuSection>
) {
    if (allowedFeatures.contains(feature)) {
        addAll(menuItems)
    }
}
