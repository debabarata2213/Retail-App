/*
 * Created by Backbase R&D B.V. on 17/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.profile

import android.app.Application
import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.app.apiRoot
import com.backbase.android.app.auth.getAuthenticatedUserFullName
import com.backbase.android.app.locale.LocaleDeferredText
import com.backbase.android.app.menu.topbar.toNameInitials
import com.backbase.android.app.storage.SecureStorageWrapper
import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.client.gen2.addressautocompleteclient1.api.AddressAutocompleteApi
import com.backbase.android.clients.usermanagerapiv2.api.IdentityManagementApi
import com.backbase.android.clients.usermanagerapiv2.api.UserProfileManagementApi
import com.backbase.android.design.address.results.AddressSearchResultsProvider
import com.backbase.android.identity.journey.authentication.AuthenticationJourney
import com.backbase.android.identity.journey.authentication.use_case.api.AuthenticationUseCase
import com.backbase.android.identity.journey.userprofile.AddressAutocompleteUseCase
import com.backbase.android.identity.journey.userprofile.IdentityManagementUseCase
import com.backbase.android.identity.journey.userprofile.UserProfileConfiguration
import com.backbase.android.identity.journey.userprofile.UserProfileJourney
import com.backbase.android.identity.journey.userprofile.UserProfileJourneyScope
import com.backbase.android.identity.journey.userprofile.UserProfileUseCase
import com.backbase.android.identity.journey.userprofile.address.autocomplete.UserProfileAddressSearchResultsProvider
import com.backbase.android.identity.journey.userprofile.autocomplete.usecase.AddressAutocompleteUserProfileUseCase
import com.backbase.android.identity.journey.userprofile.family.UserProfileEntitlementData
import com.backbase.android.identity.journey.userprofile.idmanagement.usecase.IdentityManagementUserProfileUseCase
import com.backbase.android.identity.journey.userprofile.usecase.UserManagerUserProfileUseCase
import com.backbase.android.retail.feature_filter.UserEntitlementFeatureFilterUseCase
import com.backbase.android.retail.feature_filter.entitlements.UserEntitlement
import com.backbase.android.retail.feature_filter.entitlements.asFeatureCondition
import com.backbase.android.retail.journey.locale_selector.LocaleSelectorConfiguration
import com.backbase.android.retail.journey.locale_selector.LocaleSelectorJourney
import com.backbase.android.retail.journey.more.MenuItem
import com.backbase.android.retail.journey.more.MenuSection
import com.backbase.android.retail.journey.more.MenuSections
import com.backbase.android.retail.journey.more.MoreConfiguration
import com.backbase.android.retail.journey.more.MoreJourney
import com.backbase.android.retail.journey.more.MoreJourneyScope
import com.backbase.android.retail.journey.more.MoreMenuInstanceId
import com.backbase.android.retail.journey.more.MoreRouter
import com.backbase.android.retail.journey.more.MoreToolbarNavigationItem
import com.backbase.android.retail.journey.more.OnActionComplete
import com.backbase.android.retail.journey.more.OnActionComplete.NavigateTo
import com.backbase.android.retail.journey.more.menu.header.MoreHeaderConfiguration
import com.backbase.deferredresources.DeferredBoolean
import com.backbase.deferredresources.DeferredColor
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredFormattedString
import com.backbase.deferredresources.DeferredText
import com.backbase.deferredresources.text.withFormatArgs
import com.backbase.modelbank.retailbankingapp.BuildConfig
import com.backbase.modelbank.retailbankingapp.R
import com.google.android.material.switchmaterial.SwitchMaterial
import kotlinx.coroutines.FlowPreview
import org.koin.android.ext.koin.androidContext
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.java.KoinJavaComponent
import java.net.URI
import com.backbase.android.design.R as DesignSystem

internal val SETTINGS_MORE_JOURNEY_INSTANCE_ID = MoreMenuInstanceId.Custom("settings-screen")
internal val PROFILE_HEADER_MORE_JOURNEY_INSTANCE_ID =
    MoreMenuInstanceId.Custom("profile-header-screen")

internal val EDIT_USER_PROFILE_ENTITLEMENT = UserEntitlement("Identities", "Manage Own Profile", "edit")

@OptIn(FlowPreview::class)
internal fun Module.profileModule(block: HeaderProfileDependenciesScope.() -> Unit) {
    val dependencies = HeaderProfileDependenciesScope().apply(block)

    scope<MoreJourneyScope> {
        scoped(
            qualifier = PROFILE_HEADER_MORE_JOURNEY_INSTANCE_ID,
            definition = dependencies.headerProfileConfiguration
        )
        scoped(
            qualifier = SETTINGS_MORE_JOURNEY_INSTANCE_ID,
            definition = dependencies.settingsConfiguration
        )

        factory<MoreRouter>(
            definition = dependencies.profileAndSettingsRouter
        )
    }

    scope<UserProfileJourneyScope> {
        scoped {
            UserProfileManagementApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI("${apiRoot()}/user-manager"),
                backbase = get(),
            )
        }
        scoped {
            AddressAutocompleteApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI("${apiRoot()}/address-autocomplete"),
                backbase = get()
            )
        }

        scoped {
            IdentityManagementApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI("${apiRoot()}/user-manager"),
                backbase = get(),
            )
        }

        scoped(definition = dependencies.userProfileConfiguration)
        scoped(definition = dependencies.userProfileUseCase)
        scoped(definition = dependencies.identityManagementUseCase)
        scoped(definition = dependencies.addressAutocompleteUseCase)

        scoped {
            UserProfileAddressSearchResultsProvider(
                configuration = get<UserProfileConfiguration>().addAddressScreen.addressAutocompleteConfiguration,
                useCase = get(),
                context = androidContext()
            )
        } bind AddressSearchResultsProvider::class

        scoped {
            UserProfileEntitlementData(
                isUserProfileReadOnly = !UserEntitlementFeatureFilterUseCase(get())
                    .hasEntitlement(EDIT_USER_PROFILE_ENTITLEMENT.asFeatureCondition())
            )
        }
    }
}

internal fun profileModule(): Module = module {
    profileModule {
        headerProfileConfiguration = {
            MoreConfiguration {
                screenTitle = DeferredText.Resource(R.string.usApp_moreMenu_item_settings_title)
                contentDescription =
                    DeferredText.Resource(R.string.usApp_moreMenu_item_settings_contentDescription)
                moreToolbarNavigationItem = MoreToolbarNavigationItem {
                    icon = DeferredDrawable.Attribute(android.R.attr.homeAsUpIndicator) {
                        setTint(
                            DeferredColor.Attribute(DesignSystem.attr.colorForegroundDefault)
                                .resolve(it)
                        )
                    }
                }
                sections = MenuSections {
                    +DefaultSettingsMoreMenuSection(get())
                    +DefaultSettingsCommunicationSection()
                    +DefaultSecurityMoreMenuSection()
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
                    workspaceName =
                        if (hasMultipleWorkspace) userInfo.serviceAgreementName?.let {
                            DeferredText.Constant(it)
                        }
                        else DeferredText.Resource(R.string.usApp_moreMenu_header_personalWorkspace)
                    isSwitcherVisible = hasMultipleWorkspace

                    moreToolbarNavigationItem = MoreToolbarNavigationItem {
                        onMoreToolbarNavigationItemSelected = {
                            get<AppRouting>().getNavController().popBackStack()
                        }
                    }
                    footer = DeferredFormattedString
                        .Resource(R.string.app_version)
                        .withFormatArgs(BuildConfig.VERSION_NAME)
                }
            }
        }
        userProfileConfiguration = {
            UserProfileConfiguration { }
        }
        settingsConfiguration = {
            DefaultSettingsMoreConfiguration(
                authenticationUseCase = getOrNull(),
                userEntitlementFeatureFilterUseCase = UserEntitlementFeatureFilterUseCase(get())
            )
        }
        profileAndSettingsRouter = {
            ProfileAndSettingsRouter(get<AppRouting>())
        }
        userProfileUseCase = {
            UserManagerUserProfileUseCase(
                userProfileManagementApi = get<UserProfileManagementApi>()
            )
        }
        identityManagementUseCase = {
            IdentityManagementUserProfileUseCase(
                identityManagementApi = get<IdentityManagementApi>()
            )
        }
        addressAutocompleteUseCase = {
            AddressAutocompleteUserProfileUseCase(
                addressAutocompleteApi = get<AddressAutocompleteApi>()
            )
        }
    }
}

internal class HeaderProfileDependenciesScope {

    /**
     * The definition for the [MoreConfiguration] to be used within the scope.
     */
    lateinit var headerProfileConfiguration: Definition<MoreConfiguration>

    /**
     * The definition settings menu configuration to be used within the scope.
     */
    lateinit var settingsConfiguration: Definition<MoreConfiguration>

    /**
     * The definition for the [UserProfileJourney].
     */
    lateinit var userProfileConfiguration: Definition<UserProfileConfiguration>

    /**
     * The definition for the [MoreRouter] to be used within the scope.
     */
    lateinit var profileAndSettingsRouter: Definition<MoreRouter>

    /**
     * The definition for the [UserProfileUseCase] to be used within the scope.
     */
    lateinit var userProfileUseCase: Definition<UserProfileUseCase>

    /**
     * The definition for the [IdentityManagementUseCase] to be used within the scope.
     */
    lateinit var identityManagementUseCase: Definition<IdentityManagementUseCase>

    /**
     * The definition for the [AddressAutocompleteUseCase] to be used within the scope.
     */
    lateinit var addressAutocompleteUseCase: Definition<AddressAutocompleteUseCase>
}

// region Settings More Menu
/**
 * The default Settings section in the Header profile menu.
 *
 * @return [MenuSection]
 */
@Suppress("FunctionName") // Factory
@JvmSynthetic
fun DefaultSettingsMoreMenuSection(
    localeSelectorConfiguration: LocaleSelectorConfiguration,
    initializer: MenuSection.Builder.() -> Unit = {}
): MenuSection = MenuSection.Builder()
    .apply {
        title = DeferredText.Constant("")
        items = mutableListOf(
            DefaultSettingsMoreMenuItem(),
        ).apply {
            if (localeSelectorConfiguration.availableLocales.size > 1) {
                add(DefaultLocaleMoreMenuItem())
            }
        }
    }
    .apply(initializer)
    .build()

/**
 * The default Settings item in the More menu of the application.
 * This is the entry point to the Settings instance of the More menu.
 *
 * @return [MenuItem]
 */
@Suppress("FunctionName")
@JvmSynthetic
fun DefaultSettingsMoreMenuItem(
    title: DeferredText = DeferredText.Resource(R.string.usApp_moreMenu_item_profileAndSecurity_title),
    subtitle: DeferredText? = null,
    icon: DeferredDrawable = DeferredDrawable.Resource(DesignSystem.drawable.backbase_ic_settings) {
        setTint(DeferredColor.Attribute(DesignSystem.attr.colorOnBackgroundBrandSubtle).resolve(it))
    },
    iconBackgroundColor: DeferredColor = DeferredColor.Attribute(DesignSystem.attr.colorBackgroundBrandSubtle),
    actionBlock: suspend () -> OnActionComplete = SuspendedNavigateToSettingsMoreJourney,
): MenuItem = MenuItem(
    title = title,
    subtitle = subtitle,
    icon = icon,
    iconBackgroundColor = iconBackgroundColor,
    actionBlock = actionBlock,
)

private val SuspendedNavigateToSettingsMoreJourney = suspend {
    NavigateTo(
        R.id.action_profileHeader_to_settingsMoreJourney,
        bundleOf(MoreJourney.INSTANCE_ID to SETTINGS_MORE_JOURNEY_INSTANCE_ID)
    )
}

/**
 * The default Locale item in the More menu of the application, which launches the Locale Selector Journey. The
 * provided [title], [subtitle], [icon], and [actionBlock] are forwarded to the [MenuItem]
 * constructor.
 */
@Suppress("FunctionName") // Factory
@JvmSynthetic
fun DefaultLocaleMoreMenuItem(
    title: DeferredText = DeferredText.Resource(R.string.usApp_moreMenu_item_language_title),
    subtitle: DeferredText? = LocaleDeferredText,
    icon: DeferredDrawable = DeferredDrawable.Resource(DesignSystem.drawable.backbase_ic_language),
    iconBackgroundColor: DeferredColor = DeferredColor.Attribute(DesignSystem.attr.colorBackgroundBrandSubtle),
    actionBlock: suspend () -> OnActionComplete = SuspendedNavigateToLocaleSelectorJourney,
): MenuItem = MenuItem(
    title = title,
    subtitle = subtitle,
    icon = icon,
    iconBackgroundColor = iconBackgroundColor,
    actionBlock = actionBlock,
)

private val SuspendedNavigateToLocaleSelectorJourney = suspend {
    NavigateTo(
        R.id.action_profileHeader_to_localeSelectorJourney,
        bundleOf(LocaleSelectorJourney.MODE to LocaleSelectorJourney.Mode.CHANGE)
    )
}
// endregion

// region Security Menu
/**
 * The default Security section in the More menu of the application.
 */
@Suppress("FunctionName") // Factory
@JvmSynthetic
fun DefaultSecurityMoreMenuSection(
    initializer: MenuSection.Builder.() -> Unit = {}
): MenuSection = MenuSection.Builder()
    .apply {
        +DefaultLogoutMoreMenuItem()
    }
    .apply(initializer)
    .build()

/**
 * The default Logout item in the More menu of the application, which ends the user's session and returns to the
 * Authentication Journey. The provided [title], [subtitle], [icon], [iconBackgroundColor], and [actionBlock] are
 * forwarded to the [MenuItem] constructor.
 *
 * @return [MenuItem]
 */
@Suppress("FunctionName") // Factory
@JvmSynthetic
fun DefaultLogoutMoreMenuItem(
    title: DeferredText = DeferredText.Resource(R.string.usApp_moreMenu_item_logout_title),
    subtitle: DeferredText? = null,
    icon: DeferredDrawable = DeferredDrawable.Resource(R.drawable.app_ic_logout),
    iconBackgroundColor: DeferredColor = DeferredColor.Attribute(DesignSystem.attr.colorBackgroundDangerSubtle),
    actionBlock: suspend () -> OnActionComplete = SuspendedNavigateToEndSession,
) = MenuItem(
    title = title,
    subtitle = subtitle,
    icon = icon,
    iconBackgroundColor = iconBackgroundColor,
    actionBlock = actionBlock,
)

private val SuspendedNavigateToEndSession = suspend {
    NavigateTo(
        R.id.action_global_authenticationJourney,
        bundleOf(AuthenticationJourney.LAUNCH_ACTION_END_SESSION to true),
    )
}
// endregion

// region Settings menu
/**
 * The default configuration of the Settings instance of the More menu of the application.
 *
 * @param authenticationUseCase The authentication use case used to retrieve information about the registration status of the logged-in user.
 * @param initializer Extra Builder function to pass over-ridding values.
 *
 * @return [MoreConfiguration]
 */
@Suppress("FunctionName") // Factory
@JvmSynthetic
fun DefaultSettingsMoreConfiguration(
    authenticationUseCase: AuthenticationUseCase? = null,
    userEntitlementFeatureFilterUseCase: UserEntitlementFeatureFilterUseCase? = null,
    initializer: MoreConfiguration.Builder.() -> Unit = {}
): MoreConfiguration = MoreConfiguration.Builder()
    .apply {
        contentDescription =
            DeferredText.Resource(R.string.usApp_moreMenu_item_settings_contentDescription)
        screenTitle = DeferredText.Resource(R.string.usApp_moreMenu_item_settings_title)
        sections = mutableListOf(
            DefaultUserProfileMoreMenuSection(userEntitlementFeatureFilterUseCase = userEntitlementFeatureFilterUseCase),
            DefaultPersonalSecurityMoreMenuSection(authenticationUseCase = authenticationUseCase),
        )
        moreToolbarNavigationItem = MoreToolbarNavigationItem {
            icon = DeferredDrawable.Attribute(android.R.attr.homeAsUpIndicator)
        }
    }
    .apply(initializer)
    .build()

/**
 * The default User Profile section in the Settings instance of the More menu.
 */
@Suppress("FunctionName") // Factory
@JvmSynthetic
fun DefaultUserProfileMoreMenuSection(
    userEntitlementFeatureFilterUseCase: UserEntitlementFeatureFilterUseCase? = null,
    initializer: MenuSection.Builder.() -> Unit = {}
): MenuSection = MenuSection.Builder()
    .apply {
        val isProfileEditable = userEntitlementFeatureFilterUseCase
            ?.hasEntitlement(EDIT_USER_PROFILE_ENTITLEMENT.asFeatureCondition()) ?: true

        val subtitle = if (isProfileEditable) {
            DeferredText.Resource(R.string.usApp_moreMenu_item_settings_userprofile_subtitle)
        } else {
            DeferredText.Resource(R.string.usApp_moreMenu_item_settings_userprofile_readonly_subtitle)
        }
        items = mutableListOf(
            MenuItem(
                title = DeferredText.Resource(R.string.usApp_moreMenu_item_settings_userprofile_title),
                subtitle = subtitle,
                icon = DeferredDrawable.Resource(R.drawable.app_ic_user),
                actionBlock = SuspendedNavigateToUserProfileJourney,
            )
        )
    }
    .apply(initializer)
    .build()

private val SuspendedNavigateToUserProfileJourney =
    suspend { NavigateTo(R.id.action_settings_to_userProfileJourney) }

/**
 * The default Personal Security section in the Settings instance of the More menu of the application.
 */
@Suppress("FunctionName") // Factory
@JvmSynthetic
fun DefaultPersonalSecurityMoreMenuSection(
    authenticationUseCase: AuthenticationUseCase? = null,
    initializer: MenuSection.Builder.() -> Unit = {}
): MenuSection = MenuSection.Builder()
    .apply {
        items = mutableListOf<MenuItem>().apply {
            val isBiometricRegistered = authenticationUseCase?.isBiometricRegistered()
            add(
                DefaultBiometricsToggleMoreMenuItem(
                    initialToggleState = DeferredBoolean.Constant(
                        isBiometricRegistered ?: false
                    ),
                    toggleAction = {
                        if (it.isChecked) {
                            SuspendedNavigateToEnableBiometrics()
                        } else {
                            authenticationUseCase?.disableBiometrics()
                                .let { OnActionComplete.DoNothing }
                        }
                    }
                )
            )

            val isPasscodeRegistered = authenticationUseCase?.isPasscodeRegistered()
            if (isPasscodeRegistered == true) {
                add(
                    MenuItem(
                        title = DeferredText.Resource(R.string.usApp_moreMenu_item_settings_passcode_title),
                        subtitle = DeferredText.Resource(R.string.usApp_moreMenu_item_settings_passcode_subtitle),
                        icon = DeferredDrawable.Resource(R.drawable.app_ic_passcode),
                        actionBlock = SuspendedNavigateToChangePasscode,
                    )
                )
            }

            add(
                MenuItem(
                    title = DeferredText.Resource(R.string.usApp_moreMenu_item_settings_password_title),
                    subtitle = DeferredText.Resource(R.string.usApp_moreMenu_item_settings_password_subtitle),
                    icon = DeferredDrawable.Resource(DesignSystem.drawable.backbase_ic_security) {
                        setTint(
                            DeferredColor.Attribute(DesignSystem.attr.colorOnBackgroundBrandSubtle)
                                .resolve(it)
                        )
                    },
                    actionBlock = SuspendedNavigateToChangePassword,
                )
            )
        }
        title = DeferredText.Resource(R.string.usApp_moreMenu_sectionTitle_settings_security)
    }
    .apply(initializer)
    .build()

/**
 * The toggle Biometrics item in the Settings instance of the More menu of the application, which launches the Authentication
 * Journey in the "Enable Biometrics" mode to enable Biometrics and allows to disable Biometrics. The provided [title], [subtitle], [icon], [initialToggleState], and [toggleAction]
 * are forwarded to the [MenuItem] constructor.
 *
 * @return [MenuItem]
 */
@Suppress("FunctionName")
@JvmSynthetic
fun DefaultBiometricsToggleMoreMenuItem(
    title: DeferredText = DeferredText.Resource(R.string.usApp_moreMenu_item_settings_biometrics_toggle_title),
    subtitle: DeferredText = DeferredText.Resource(R.string.usApp_moreMenu_item_settings_biometrics_toggle_subtitle),
    icon: DeferredDrawable = DeferredDrawable.Resource(DesignSystem.drawable.backbase_ic_lock) {
        setTint(DeferredColor.Attribute(DesignSystem.attr.colorOnBackgroundBrandSubtle).resolve(it))
    },
    iconBackgroundColor: DeferredColor = DeferredColor.Attribute(DesignSystem.attr.colorBackgroundBrandSubtle),
    initialToggleState: DeferredBoolean = DeferredBoolean.Constant(false),
    toggleAction: suspend (SwitchMaterial) -> OnActionComplete
): MenuItem = MenuItem(
    title = title,
    subtitle = subtitle,
    icon = icon,
    iconBackgroundColor = iconBackgroundColor,
    initialToggleState = initialToggleState,
    toggleAction = toggleAction
)

private val SuspendedNavigateToEnableBiometrics = suspend {
    NavigateTo(
        R.id.action_global_authenticationJourney,
        bundleOf(AuthenticationJourney.LAUNCH_ACTION_FIDO_ENROLL_BIOMETRIC to true)
    )
}

private val SuspendedNavigateToChangePasscode = suspend {
    NavigateTo(
        R.id.action_settingsMoreMenu_authenticationJourney,
        bundleOf(AuthenticationJourney.LAUNCH_ACTION_CHANGE_PASSCODE to true)
    )
}

private val SuspendedNavigateToChangePassword = suspend {
    NavigateTo(R.id.action_settingsMoreMenu_changePasswordFlow)
}
// endregion

//region setting communication menu section
/**
 * The default Settings section in the Header profile menu.
 *
 * @return [MenuSection]
 */
@Suppress("FunctionName") // Factory
@JvmSynthetic
fun DefaultSettingsCommunicationSection(
    initializer: MenuSection.Builder.() -> Unit = {}
): MenuSection = MenuSection.Builder()
    .apply {
        title = DeferredText.Constant("")
        items = mutableListOf(
            DefaultMarketingPreferencesMenuItem(),
        )
    }
    .apply(initializer)
    .build()

/**
 * The default marketing preferences item in the More menu of the application, routs to the Marketing Preferences screen. The provided [title], [subtitle], [icon], [iconBackgroundColor], and [actionBlock] are
 * forwarded to the [MenuItem] constructor.
 *
 * @return [MenuItem]
 */
@Suppress("FunctionName") // Factory
@JvmSynthetic
fun DefaultMarketingPreferencesMenuItem(
    title: DeferredText = DeferredText.Resource(R.string.usApp_moreMenu_item_marketingPreferences_title),
    subtitle: DeferredText? = DeferredText.Resource(R.string.usApp_moreMenu_item_marketingPreferences_subtitle),
    icon: DeferredDrawable = DeferredDrawable.Attribute(DesignSystem.attr.iconFactCheck){
        setTint(
            DeferredColor.Attribute(DesignSystem.attr.colorForegroundBrand)
                .resolve(it)
        )
    },
    iconBackgroundColor: DeferredColor = DeferredColor.Attribute(DesignSystem.attr.colorBackgroundBrandSubtle),
    actionBlock: suspend () -> OnActionComplete = SuspendedNavigateToMarketingPreferencesScreen,
) = MenuItem(
    title = title,
    subtitle = subtitle,
    icon = icon,
    iconBackgroundColor = iconBackgroundColor,
    actionBlock = actionBlock,
)

private val SuspendedNavigateToMarketingPreferencesScreen = suspend {
    (
        NavigateTo(R.id.action_profileHeader_to_marketing_preferences_screen)
    )
}
// endregion