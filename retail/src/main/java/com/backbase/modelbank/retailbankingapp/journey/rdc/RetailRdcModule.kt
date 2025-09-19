/*
 * Created by Backbase R&D B.V. on 02/10/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.rdc

import android.app.Application
import com.backbase.android.app.AppRouting
import com.backbase.android.app.DeviceInfoWrapper
import com.backbase.android.app.apiRoot
import com.backbase.android.client.gen2.arrangementclient2.api.ProductSummaryApi
import com.backbase.android.retail.journey.rdc.DepositImageCaptureAction
import com.backbase.android.retail.journey.rdc.ExitNavigateAction
import com.backbase.android.retail.journey.rdc.RdcConfiguration
import com.backbase.android.retail.journey.rdc.RdcJourney
import com.backbase.android.retail.journey.rdc.RdcJourneyScope
import com.backbase.android.retail.journey.rdc.RdcServiceUseCase
import com.backbase.android.retail.journey.rdc.gen_remotedepositcapturer_client_2.Rdc2ServiceUseCase
import com.backbase.android.retail.journey.rdc.misnap_image_capture_action.MiSnapDepositImageCaptureAction
import com.backbase.android.retail.journey.rdc.model.DepositFlowType
import com.backbase.android.clients.remotedepositcapturerapiv2.api.RemoteDepositCapturerClientApi
import com.backbase.modelbank.retailbankingapp.toRdcDeviceInfo
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

/**
 * Provides a Koin module for configuring [RdcJourney] dependencies.
 * This module allows customization of the [RdcJourney] configuration.
 *
 * @param block A lambda function to configure the [RdcJourney] dependencies.
 */
internal fun Module.rdcModule(block: RdcDependenciesScope.() -> Unit) {
    val dependencies = RdcDependenciesScope().apply(block)

    scope<RdcJourneyScope> {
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

        scoped {
            ProductSummaryApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI("${apiRoot()}/arrangement-manager"),
                provider = get(),
                backbase = get()
            )
        }

        scoped(definition = dependencies.rdcConfiguration)
        scoped(definition = dependencies.rdcServiceUseCase)
        scoped(definition = dependencies.rdcDepositImageCaptureAction)
        scoped(definition = dependencies.rdcExitNavigateAction)
    }
}

/**
 * Creates a default Koin module for [RdcJourney] with a standard configuration.
 *
 * This module defines the configuration, usecase, and navigation actions for [RdcJourney].
 *
 * @return A Koin [Module] with [RdcJourney] dependencies.
 */
internal fun rdcModule(): Module = module {
    rdcModule {
        rdcConfiguration = {
            RdcConfiguration {
                depositFlowType = DepositFlowType.MULTIPLE
            }
        }
        rdcServiceUseCase = {
            val deviceInfoWrapper = get<DeviceInfoWrapper>()
            Rdc2ServiceUseCase(
                deviceInfo = deviceInfoWrapper.toRdcDeviceInfo(),
                rdcClientApiV2 = get<RemoteDepositCapturerClientApi>(),
                secureStorage = get(),
                productSummaryApiV2 = get<ProductSummaryApi>()
            )
        }
        rdcDepositImageCaptureAction = {
            MiSnapDepositImageCaptureAction()
        }
        rdcExitNavigateAction = {
            RdcExitNavigationAction(get<AppRouting>())
        }
    }
}

class RdcDependenciesScope internal constructor() {

    /**
     * The definition for the [RdcConfiguration] to be used within the scope.
     */
    lateinit var rdcConfiguration: Definition<RdcConfiguration>

    /**
     * The definition for the [RdcServiceUseCase] to be used within the scope.
     */
    lateinit var rdcServiceUseCase: Definition<RdcServiceUseCase>

    /**
     * The definition for the [DepositImageCaptureAction] to be used within the scope.
     */
    lateinit var rdcDepositImageCaptureAction: Definition<DepositImageCaptureAction>

    /**
     * The definition for the [ExitNavigateAction] to be used within the scope.
     */
    lateinit var rdcExitNavigateAction: Definition<ExitNavigateAction>
}
