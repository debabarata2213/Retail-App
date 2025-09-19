/*
 * Created by Backbase R&D B.V. on 02/10/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.rdh

import android.app.Application
import com.backbase.android.app.AppRouting
import com.backbase.android.app.DeviceInfoWrapper
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.remotedepositcapturerapiv2.api.RemoteDepositCapturerClientApi
import com.backbase.android.retail.journey.rdh.RemoteDepositHistoryConfiguration
import com.backbase.android.retail.journey.rdh.RemoteDepositHistoryExitNavigationAction
import com.backbase.android.retail.journey.rdh.RemoteDepositHistoryJourney
import com.backbase.android.retail.journey.rdh.RemoteDepositHistoryJourneyScope
import com.backbase.android.retail.journey.rdh.RemoteDepositHistoryServiceUseCase
import com.backbase.android.retail.journey.rdh.gen2_remotedeposithistory_client2.RemoteDepositHistory2ServiceUseCase
import com.backbase.modelbank.retailbankingapp.toRdhDeviceInfo
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

/**
 * Provides a Koin module for configuring [RemoteDepositHistoryJourney] dependencies.
 * This module allows customization of the [RemoteDepositHistoryJourney] configuration.
 *
 * @param block A lambda function to configure the [RemoteDepositHistoryJourney] dependencies.
 */
internal fun Module.rdhModule(block: RdhDependenciesScope.() -> Unit) {
    val dependencies = RdhDependenciesScope().apply(block)

    scope<RemoteDepositHistoryJourneyScope> {
        scoped {
            RemoteDepositCapturerClientApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI("${apiRoot()}/remote-deposit-capturer"),
                provider = get(),
                backbase = get()
            )
        }
        scoped(definition = dependencies.rdhConfiguration)
        scoped(definition = dependencies.rdhServiceUseCase)
        scoped(definition = dependencies.rdhExitNavigationAction)
    }
}

/**
 * Creates a default Koin module for [RemoteDepositHistoryJourney] with a standard configuration.
 *
 * This module defines the configuration, usecase, and navigation action for [RemoteDepositHistoryJourney].
 *
 * @return A Koin [Module] with [RemoteDepositHistoryJourney] dependencies.
 */
internal fun rdhModule(): Module = module {
    rdhModule {
        rdhConfiguration = {
            RemoteDepositHistoryConfiguration {}
        }
        rdhServiceUseCase = {
            val deviceInfoWrapper = get<DeviceInfoWrapper>()
            RemoteDepositHistory2ServiceUseCase(
                deviceInfo = deviceInfoWrapper.toRdhDeviceInfo(),
                rdcClientApi = get<RemoteDepositCapturerClientApi>(),
                secureStorage = get()
            )
        }
        rdhExitNavigationAction = {
            RdhExitNavigationAction(get<AppRouting>())
        }
    }
}

class RdhDependenciesScope internal constructor() {

    /**
     * The definition for the [RemoteDepositHistoryConfiguration] to be used within the scope.
     */
    lateinit var rdhConfiguration: Definition<RemoteDepositHistoryConfiguration>

    /**
     * The definition for the [RemoteDepositHistoryServiceUseCase] to be used within the scope.
     */
    lateinit var rdhServiceUseCase: Definition<RemoteDepositHistoryServiceUseCase>

    /**
     * The definition for the [RemoteDepositHistoryExitNavigationAction] to be used within the scope.
     */
    lateinit var rdhExitNavigationAction: Definition<RemoteDepositHistoryExitNavigationAction>
}
