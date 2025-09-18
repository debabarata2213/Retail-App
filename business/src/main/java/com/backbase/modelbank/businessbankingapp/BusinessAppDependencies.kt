/*
* Created by Backbase R&D B.V. on 15/07/2024.
*/
package com.backbase.modelbank.businessbankingapp

import android.app.Application
import com.backbase.android.app.AppRouting
import com.backbase.android.app.appModule
import com.backbase.android.app.auth.identityAuthModule
import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.app.observability.observabilityModule
import com.backbase.android.app.remoteconfig.remoteConfigModule
import com.backbase.android.app.storage.storageModule
import com.backbase.android.app.user.userModule
import com.backbase.android.journey.dashboard.koin.dashboardModule
import com.backbase.modelbank.businessbankingapp.appupdater.appUpdaterModule
import com.backbase.modelbank.businessbankingapp.auth.businessAuthModule
import com.backbase.modelbank.businessbankingapp.feature_filter.featureFilterModule
import com.backbase.modelbank.businessbankingapp.journey.account_statements.accountStatementsModule
import com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions.accountsAndTransactionsModule
import com.backbase.modelbank.businessbankingapp.journey.appointments.appointmentsModule
import com.backbase.modelbank.businessbankingapp.journey.approvals_dashboard.businessApprovalsDashboardModule
import com.backbase.modelbank.businessbankingapp.journey.banner.carouselBannerModule
import com.backbase.modelbank.businessbankingapp.journey.batches.businessBatchesModule
import com.backbase.modelbank.businessbankingapp.journey.cards.cardsModule
import com.backbase.modelbank.businessbankingapp.journey.contacts.contactsManagerModule
import com.backbase.modelbank.businessbankingapp.journey.dashboard.dashboardModule
import com.backbase.modelbank.businessbankingapp.journey.engagement.engagementModule
import com.backbase.modelbank.businessbankingapp.journey.managepayments.businessPaymentsModule
import com.backbase.modelbank.businessbankingapp.journey.messages.messagesModule
import com.backbase.modelbank.businessbankingapp.journey.moremenu.moreMenuModule
import com.backbase.modelbank.businessbankingapp.journey.notifications.notificationsJourneyModule
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.businessOmniPaymentsModule
import com.backbase.modelbank.businessbankingapp.journey.overlay.overlayModule
import com.backbase.modelbank.businessbankingapp.journey.remotedeposit.rdcModule
import com.backbase.modelbank.businessbankingapp.journey.remotedeposit.rdcHistoryModule
import com.backbase.modelbank.businessbankingapp.journey.remotedeposit.remoteDepositModule
import com.backbase.modelbank.businessbankingapp.journey.rtc.rtcModule
import com.backbase.modelbank.businessbankingapp.journey.userprofile.userProfileModule
import com.backbase.modelbank.businessbankingapp.menu.menuModule
import com.backbase.modelbank.businessbankingapp.notifications.pushNotificationModule
import com.backbase.modelbank.businessbankingapp.splash.splashModule
import com.backbase.modelbank.businessbankingapp.workspaces.workspacesModule
import org.koin.core.module.Module
import org.koin.dsl.module

internal fun Application.getDependenciesDeclaration(): List<Module> =
    listOf(
        module { single<AppRouting> { BusinessAppRouter() } },
        appModule(),
        storageModule(this),
        observabilityModule(),
        userModule(),
        remoteConfigModule(
            // TODO find proper values of remote config
            projectName = "bb-business-app",
            applicationName = packageName
        ),
        identityAuthModule {
            businessAuthModule()
        },
        appUpdaterModule(),
        appointmentsModule(),
        dashboardModule(),
        dashboardModule,
        engagementModule(),
        pushNotificationModule(),
        carouselBannerModule(),
        moreMenuModule(),
        remoteDepositModule(),
        rdcHistoryModule(),
        rdcModule(),
        rtcModule(),
        splashModule(),
        featureFilterModule(),
        menuModule(setOf()),
        workspacesModule(),
        userProfileModule(),
        businessPaymentsModule(),
        businessBatchesModule(),
        businessApprovalsDashboardModule(),
        messagesModule(),
        contactsManagerModule(),
        accountsAndTransactionsModule(setOf()),
        accountStatementsModule(),
        cardsModule(),
        businessOmniPaymentsModule(),
        notificationsJourneyModule(setOf(DefaultsUserEntitlementFeature.NOTIFICATIONS)),
        overlayModule(),
    )
