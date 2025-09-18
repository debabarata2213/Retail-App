/*
* Created by Backbase R&D B.V. on 21/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey

import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.modelbank.retailbankingapp.journey.households.householdsModule
import com.backbase.android.journey.dashboard.koin.dashboardModule
import com.backbase.android.retail.journey.experience_manager.model.UserPlan
import com.backbase.modelbank.retailbankingapp.engagement.engagementModule
import com.backbase.modelbank.retailbankingapp.experiencemanager.experienceManagerModule
import com.backbase.modelbank.retailbankingapp.journey.account_statements.accountStatementsModule
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.accountsAndTransactionsModule
import com.backbase.modelbank.retailbankingapp.journey.appointments.appointmentsModule
import com.backbase.modelbank.retailbankingapp.journey.banner.carouselBannerModule
import com.backbase.modelbank.retailbankingapp.journey.billpay.billPayModule
import com.backbase.modelbank.retailbankingapp.journey.cards.cardsManagementModule
import com.backbase.modelbank.retailbankingapp.journey.contacts.contactsModule
import com.backbase.modelbank.retailbankingapp.journey.creditscore.creditScoreModule
import com.backbase.modelbank.retailbankingapp.journey.dashboard.retailDashboardModule
import com.backbase.modelbank.retailbankingapp.journey.deposits.depositMoneyModule
import com.backbase.modelbank.retailbankingapp.journey.depositswitch.directDepositSwitchModule
import com.backbase.modelbank.retailbankingapp.journey.di_dashboard.diDashboardModule
import com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading.investingModule
import com.backbase.modelbank.retailbankingapp.journey.flowselector.flowSelectorModule
import com.backbase.modelbank.retailbankingapp.journey.help.helpModule
import com.backbase.modelbank.retailbankingapp.journey.insights.financialInsightsModule
import com.backbase.modelbank.retailbankingapp.journey.localeselector.localeSelectorModule
import com.backbase.modelbank.retailbankingapp.journey.messages.messagesModule
import com.backbase.modelbank.retailbankingapp.journey.movemoney.moveMoneyModule
import com.backbase.modelbank.retailbankingapp.journey.notifications.notificationsJourneyModule
import com.backbase.modelbank.retailbankingapp.journey.places.placesModule
import com.backbase.modelbank.retailbankingapp.journey.pockets.pocketsModule
import com.backbase.modelbank.retailbankingapp.journey.profile.profileModule
import com.backbase.modelbank.retailbankingapp.journey.rdc.rdcModule
import com.backbase.modelbank.retailbankingapp.journey.rdh.rdhModule
import com.backbase.modelbank.retailbankingapp.journey.rtc.rtcModule
import com.backbase.modelbank.retailbankingapp.journey.selfenrollment.selfEnrollmentModule
import com.backbase.modelbank.retailbankingapp.menu.menuModule
import com.backbase.modelbank.retailbankingapp.overlay.overlayModule
import org.koin.core.context.loadKoinModules
import org.koin.core.context.unloadKoinModules

internal fun dashboardJourneyModule() = dashboardModule

internal fun setupJourneys() {
    loadKoinModules(
        listOf(
            accountStatementsModule(),
            appointmentsModule(),
            carouselBannerModule(),
            dashboardJourneyModule(),
            engagementModule(),
            flowSelectorModule(),
            localeSelectorModule(),
            overlayModule(),
            placesModule(),
            profileModule(),
            selfEnrollmentModule(),
        )
    )
}


internal fun setupJourneysWithEntitlements(
    allowedFeatures: Set<UserEntitlementFeature>
) {
    // Load Koin modules based on the allowed features
    loadKoinModules(
        listOfNotNull(
            accountsAndTransactionsModule(allowedFeatures),
            experienceManagerModule(allowedFeatures),
            menuModule(allowedFeatures),
            moveMoneyModule(allowedFeatures),
            helpModule(allowedFeatures),
            notificationsJourneyModule(allowedFeatures),
            retailDashboardModule(allowedFeatures, dashboardTileList = null),
            loadModuleIfAllowed(
                DefaultsUserEntitlementFeature.BILL_PAY_SSO,
                allowedFeatures,
                ::billPayModule
            ),
            loadModuleIfAllowed(
                DefaultsUserEntitlementFeature.CARDS,
                allowedFeatures,
                ::cardsManagementModule
            ),
            loadModuleIfAllowed(
                DefaultsUserEntitlementFeature.CONTACTS,
                allowedFeatures,
                ::contactsModule
            ),
            loadModuleIfAllowed(
                DefaultsUserEntitlementFeature.CREDIT_SCORE_SAVVYMONEY,
                allowedFeatures,
                ::creditScoreModule
            ),
            loadModuleIfAllowed(
                DefaultsUserEntitlementFeature.DIRECT_DEPOSIT_SWITCH,
                allowedFeatures,
                ::directDepositSwitchModule
            ),
            loadModuleIfAllowed(
                DefaultsUserEntitlementFeature.FINANCIAL_INSIGHTS,
                allowedFeatures,
                ::financialInsightsModule
            ),
            loadModuleIfAllowed(
                DefaultsUserEntitlementFeature.FAMILY_BANKING,
                allowedFeatures,
                ::householdsModule
            ),
            loadModuleIfAllowed(
                DefaultsUserEntitlementFeature.MESSAGES,
                allowedFeatures,
                ::messagesModule
            ),
            loadModuleIfAllowed(
                DefaultsUserEntitlementFeature.POCKETS,
                allowedFeatures,
                ::pocketsModule
            ),
            loadModuleIfAllowed(
                DefaultsUserEntitlementFeature.REAL_TIME_COMMUNICATIONS,
                allowedFeatures,
                ::rtcModule
            ),
            loadModuleIfAllowed(
                DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE,
                allowedFeatures,
                ::depositMoneyModule
            ),
            loadModuleIfAllowed(
                DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE,
                allowedFeatures,
                ::rdcModule
            ),
            loadModuleIfAllowed(
                DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE,
                allowedFeatures,
                ::rdhModule
            ),
            loadModuleIfAllowed(
                DefaultsUserEntitlementFeature.MANAGE_PORTFOLIO,
                allowedFeatures,
                ::investingModule
            ),
            loadModuleIfAllowed(
                DefaultsUserEntitlementFeature.MANAGE_PORTFOLIO,
                allowedFeatures,
                ::diDashboardModule
            )
        )
    )
}

fun resetJourneyModulesPostUserPlan(
    allowedFeatures: Set<UserEntitlementFeature>
) {
    // Unload koin modules if they are required to be reloaded post userPlan fetch.
    unloadKoinModules(listOfNotNull(
        accountsAndTransactionsModule(allowedFeatures)
    ))
}

fun setUpJourneysWithWithEntitlementsAndPlan(
    allowedFeatures: Set<UserEntitlementFeature>,
    userPlan: UserPlan
) {
    val modules = listOfNotNull(
        //Journey Module
        accountsAndTransactionsModule(allowedFeatures)
    )

    // Load Koin modules based on the allowed features and planId
    loadKoinModules(modules)
}

// Helper to load a module only if the corresponding feature is allowed
private inline fun <T : Any> loadModuleIfAllowed(
    feature: UserEntitlementFeature,
    allowedFeatures: Set<UserEntitlementFeature>,
    moduleProvider: () -> T
): T? {
    return if (allowedFeatures.contains(feature)) {
        moduleProvider()
    } else {
        null
    }
}
