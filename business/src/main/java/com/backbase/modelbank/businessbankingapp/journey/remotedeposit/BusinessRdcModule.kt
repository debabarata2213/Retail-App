package com.backbase.modelbank.businessbankingapp.journey.remotedeposit

import android.app.Application
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.app.apiRoot
import com.backbase.android.client.gen2.arrangementclient2.api.ProductSummaryApi
import com.backbase.android.dbs.dataproviders.NetworkDBSDataProvider
import com.backbase.android.retail.journey.rdc.DepositImageCaptureAction
import com.backbase.android.retail.journey.rdc.ExitNavigateAction
import com.backbase.android.retail.journey.rdc.RdcConfiguration
import com.backbase.android.retail.journey.rdc.RdcJourneyScope
import com.backbase.android.retail.journey.rdc.RdcServiceUseCase
import com.backbase.android.retail.journey.rdc.configuration.AccountSelectionScreenConfiguration
import com.backbase.android.retail.journey.rdc.configuration.EditDepositItemScreenConfiguration
import com.backbase.android.retail.journey.rdc.configuration.FormScreenConfiguration
import com.backbase.android.retail.journey.rdc.configuration.ReviewScreenConfiguration
import com.backbase.android.retail.journey.rdc.configuration.TutorialScreenConfiguration
import com.backbase.android.retail.journey.rdc.configuration.UnverifiedScreenConfiguration
import com.backbase.android.retail.journey.rdc.gen_remotedepositcapturer_client_2.Rdc2ServiceUseCase
import com.backbase.android.retail.journey.rdc.gen_remotedepositcapturer_client_2.model.DeviceInfo
import com.backbase.android.retail.journey.rdc.misnap_image_capture_action.MiSnapDepositImageCaptureAction
import com.backbase.android.clients.remotedepositcapturerapiv2.api.RemoteDepositCapturerClientApi
import com.backbase.android.retail.journey.rdc.model.DepositFlowType
import com.backbase.modelbank.businessbankingapp.R
import org.koin.android.ext.koin.androidContext
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.core.parameter.parametersOf
import org.koin.core.scope.Scope
import org.koin.dsl.ScopeDSL
import org.koin.dsl.module
import java.net.URI

internal fun Module.rdcModule(block: BusinessRemoteDepositCaptureModuleScope.() -> Unit) {

    val dependencies = BusinessRemoteDepositCaptureModuleScope().apply(block)

    scope<RdcJourneyScope> {

        scoped<DepositImageCaptureAction> { MiSnapDepositImageCaptureAction() }

        scoped { MiSnapDepositImageCaptureAction() }

        scoped(definition = dependencies.remoteDepositCaptureConfiguration)

        defineRouters()

        defineApis()
    }
}

private fun ScopeDSL.defineRouters() {

    scoped<ExitNavigateAction> {
        RdcExitNavigationActionImpl(rdcNavController())
    }
}

private fun ScopeDSL.defineApis() {

    scoped<RdcServiceUseCase> {

        val productUri = URI("${apiRoot()}/arrangement-manager")
        val productSummaryApi = ProductSummaryApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = productUri,
            provider = NetworkDBSDataProvider(androidContext()),
            backbase = get()
        )

        val serverUri = URI("${apiRoot()}/remote-deposit-capturer")
        val client = RemoteDepositCapturerClientApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = serverUri,
            provider = NetworkDBSDataProvider(androidContext()),
            backbase = get()
        )
        val version = try {
            val pInfo: PackageInfo =
                get<Application>().packageManager.getPackageInfo(get<Application>().packageName, 0)
            pInfo.versionName
        } catch (e: PackageManager.NameNotFoundException) {
            e.printStackTrace()
            "X"
        }
        Rdc2ServiceUseCase(
            deviceInfo = DeviceInfo { appVersion = version ?: "0.0.0" },
            rdcClientApiV2 = client,
            secureStorage = get(),
            productSummaryApiV2 = productSummaryApi,
        )
    }
}

internal fun rdcModule(): Module = module {
    rdcModule {
        remoteDepositCaptureConfiguration = {
            RdcConfiguration {
                depositFlowType = DepositFlowType.MULTIPLE
                tutorialScreenConfiguration = TutorialScreenConfiguration {}
                editDepositItemScreenConfiguration = EditDepositItemScreenConfiguration{}
                reviewScreenConfiguration = ReviewScreenConfiguration {}
                formScreenConfiguration = FormScreenConfiguration {}
                accountSelectionScreenConfiguration = AccountSelectionScreenConfiguration{}
                unverifiedScreenConfiguration = UnverifiedScreenConfiguration {}
            }
        }
    }
}

internal class BusinessRemoteDepositCaptureModuleScope() {

    lateinit var remoteDepositCaptureConfiguration: Definition<RdcConfiguration>

}

private fun Scope.rdcNavController(): NavController {
    val navController = if (get<AppRouting>().getNavController().currentDestination?.id == R.id.remoteDepositCaptureJourney) {
        get<AppRouting>().getNavController()
    } else null

    return navController ?: get { parametersOf(3) }
}
