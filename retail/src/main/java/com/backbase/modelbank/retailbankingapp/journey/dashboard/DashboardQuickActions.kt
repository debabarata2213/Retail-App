/*
* Created by Backbase R&D B.V. on 06/11/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.dashboard

import androidx.core.os.bundleOf
import androidx.navigation.NavController
import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.identity.journey.authentication.AuthenticationJourney
import com.backbase.android.identity.journey.authentication.device_authorization.DeviceAuthorizationUserData
import com.backbase.android.journey.dashboard.quickactions.config.QuickActionItemConfiguration
import com.backbase.android.observability.Tracker
import com.backbase.android.observability.event.ScreenViewEvent
import com.backbase.android.retail.journey.payments.PaymentJourney
import com.backbase.android.retail.journey.payments.PaymentJourneyType
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.households.isAdultInHouseholdContext
import com.backbase.modelbank.retailbankingapp.journey.households.isJuniorInHouseholdContext
import com.backbase.modelbank.retailbankingapp.journey.households.targetLegalEntityIdentifier
import com.backbase.modelbank.retailbankingapp.journey.movemoney.family.showFamilyTransferPaymentOptions
import com.google.mlkit.vision.codescanner.GmsBarcodeScanning
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.core.context.GlobalContext.get
import com.backbase.android.design.R as DesignSystem

internal data class DashboardQuickActionDefinition(
    val userEntitlementFeature: UserEntitlementFeature,
    val quickActionItem: () -> QuickActionItemConfiguration,
)

internal fun defaultMainQuickActionsDefinitions() = listOf(
    remoteDepositQuickActionDefinition,
    getChildsAppQuickActionDefinition,
)

internal fun filteredQuickActions(
    allowedFeatures: Set<UserEntitlementFeature>,
    defaultQuickActionsDefinitions: List<DashboardQuickActionDefinition>,
): List<QuickActionItemConfiguration> =
    defaultQuickActionsDefinitions.filter { allowedFeatures.contains(it.userEntitlementFeature) }
        .map { it.quickActionItem() }.toMutableList().apply {
            transferQuickActionItemConfiguration(allowedFeatures)?.let { add(0, it) }
        }

private fun transferQuickActionItemConfiguration(
    allowedFeatures: Set<UserEntitlementFeature>,
): QuickActionItemConfiguration? {
    return if (allowedFeatures.contains(DefaultsUserEntitlementFeature.MAKE_TRANSFER)
        || allowedFeatures.contains(DefaultsUserEntitlementFeature.FAMILY_TRANSFER)
    ) {
        if (!isJuniorInHouseholdContext()) {
            // transfer button could be shown.
            QuickActionItemConfiguration {
                id = DashboardQuickActionItemIdentifiers.TRANSFER
                icon = DeferredDrawable.Resource(DesignSystem.drawable.backbase_ic_arrow_outward)
                title =
                    DeferredText.Resource(R.string.usApp_mainMenu_dashboard_quickAction_payment)
                action = { navController ->
                    if (isAdultInHouseholdContext()) {
                        navController.showFamilyTransferPaymentOptions(R.id.action_global_familyTransferOptionsDialog)
                    } else {
                        navController.navigate(
                            R.id.action_global_paymentJourney_transfer, bundleOf(
                                PaymentJourney.PAYMENT_JOURNEY_TYPE to PaymentJourneyType.A2A,
                            )
                        )
                    }
                }
            }
        } else {
            null // don't show `Transfer` button for a family banking junior user.
        }
    } else null
}

//region Quick Action Definitions
internal val remoteDepositQuickActionDefinition =
    DashboardQuickActionDefinition(
        userEntitlementFeature = DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE,
        quickActionItem = {
            QuickActionItemConfiguration {
                id = DashboardQuickActionItemIdentifiers.DEPOSIT
                icon = DeferredDrawable.Resource(DesignSystem.drawable.backbase_ic_money)
                title =
                    DeferredText.Resource(R.string.usApp_mainMenu_dashboard_quickAction_depositCheck)
                action = {
                    it.navigate(R.id.action_global_to_depositCheck)
                }
            }
        }
    )

internal val getChildsAppQuickActionDefinition =
    DashboardQuickActionDefinition(
        userEntitlementFeature = DefaultsUserEntitlementFeature.KIDS_DEVICE_REGISTRATION,
        quickActionItem = {
            QuickActionItemConfiguration {
                id = DashboardQuickActionItemIdentifiers.CHILD_APP
                icon = DeferredDrawable.Resource(DesignSystem.drawable.backbase_ic_phone_iphone)
                title =
                    DeferredText.Resource(R.string.usApp_mainMenu_dashboard_quickAction_getChildsApp)
                action = { navController ->
                    startScan(navController) {
                        CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate).launch {
                            delay(500)

                            val legalEntityId = targetLegalEntityIdentifier()

                            val serviceAgreementId =
                                get().getOrNull<UserRepository>()?.getUserInfo()?.serviceAgreementId
                            get().getOrNull<UserManagementUseCase>()
                                ?.getUserManagerData(legalEntityId ?: "") { userId ->

                                    val bundle = bundleOf(
                                        AuthenticationJourney.LAUNCH_ACTION_APPROVE_DEVICE_AUTHORIZATION to DeviceAuthorizationUserData(
                                            it,
                                            userId,
                                            serviceAgreementId
                                        )
                                    )

                                    navController.navigate(
                                        R.id.action_global_authenticationJourney_withPopBack,
                                        bundle
                                    )
                                }
                        }
                    }
                }
            }
        }
    )

private fun startScan(navController: NavController, onSuccess: (String) -> Unit) {
    val scanner = GmsBarcodeScanning.getClient(navController.context)
    val tracker = get().getOrNull<Tracker>()
    tracker?.publish(
        CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate),
        ScreenViewEvent("scan_qr_code", "authentication_QR")
    )
    scanner.startScan()
        .addOnSuccessListener { barcode ->
            barcode?.displayValue?.let { userCode ->
                onSuccess(userCode)
            }
        }
}
//endregion