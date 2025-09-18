/*
* Created by Backbase R&D B.V. on 08/07/2024.
*/
package com.backbase.modelbank.retailbankingapp

import android.app.Application
import com.backbase.android.app.AppBottomMenuNavSelection
import com.backbase.android.app.AppRouting
import com.backbase.android.app.DeviceInfoWrapper
import com.backbase.android.app.appModule
import com.backbase.android.app.apprating.appRatingModule
import com.backbase.android.app.auth.identityAuthModule
import com.backbase.android.app.observability.observabilityModule
import com.backbase.android.app.remoteconfig.remoteConfigModule
import com.backbase.android.app.storage.storageModule
import com.backbase.android.app.user.userModule
import com.backbase.modelbank.retailbankingapp.appupdater.appUpdaterModule
import com.backbase.modelbank.retailbankingapp.auth.retailAuthModule
import com.backbase.modelbank.retailbankingapp.feature_filter.featureFilterModule
import com.backbase.modelbank.retailbankingapp.journey.contacts.contactsModule
import com.backbase.modelbank.retailbankingapp.pushnotifications.pushNotificationModule
import com.backbase.modelbank.retailbankingapp.splash.splashModule
import com.backbase.modelbank.retailbankingapp.workspaces.workspacesModule
import org.koin.core.module.Module
import org.koin.dsl.module

internal fun Application.getDependenciesDeclaration(): List<Module> =
    listOf(
        module {
            single<AppRouting> { RetailAppRouter() }
            single<AppBottomMenuNavSelection> { RetailBottomMenuNavSelector() }
            single<DeviceInfoWrapper> { RetailDeviceInfoWrapperImpl() }
        },
        appModule(),
        storageModule(this),
        observabilityModule(),
        appRatingModule(),
        userModule(),
        remoteConfigModule(
            projectName = "backbase-retail-prototypes",
            applicationName = packageName,
            defaultParameters = mapOf("show_contacts" to true)
        ),
        identityAuthModule {
            retailAuthModule()
        },
        appUpdaterModule(),
        pushNotificationModule(),
        splashModule(),
        featureFilterModule(),
        workspacesModule(),
        contactsModule()
    )
