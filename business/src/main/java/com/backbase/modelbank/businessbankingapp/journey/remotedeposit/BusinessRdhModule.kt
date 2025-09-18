package com.backbase.modelbank.businessbankingapp.journey.remotedeposit

import android.app.Application
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import androidx.navigation.NavController
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.remotedepositcapturerapiv2.api.RemoteDepositCapturerClientApi
import com.backbase.android.dbs.dataproviders.NetworkDBSDataProvider
import com.backbase.android.retail.journey.rdh.RemoteDepositHistoryConfiguration
import com.backbase.android.retail.journey.rdh.RemoteDepositHistoryExitNavigationAction
import com.backbase.android.retail.journey.rdh.RemoteDepositHistoryJourneyScope
import com.backbase.android.retail.journey.rdh.RemoteDepositHistoryServiceUseCase
import com.backbase.android.retail.journey.rdh.gen2_remotedeposithistory_client2.DefaultRemoteDepositHistoryIdentifierUseCase
import com.backbase.android.retail.journey.rdh.gen2_remotedeposithistory_client2.RemoteDepositHistory2ServiceUseCase
import com.backbase.android.retail.journey.rdh.gen2_remotedeposithistory_client2.model.DeviceInfo
import org.koin.android.ext.koin.androidContext
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.core.parameter.parametersOf
import org.koin.dsl.module
import java.net.URI

internal fun Module.rdcHistoryModule(block: BusinessRemoteDepositHistoryModuleScope.() -> Unit) {
    val dependencies = BusinessRemoteDepositHistoryModuleScope().apply(block)

    scope<RemoteDepositHistoryJourneyScope> {

        scoped(definition = dependencies.remoteDepositHistoryConfiguration)

        scoped<RemoteDepositHistoryExitNavigationAction> {
            RdhExitNavigationActionImpl(get<NavController> { parametersOf(3) })
        }

        scoped<RemoteDepositHistoryServiceUseCase> {
            val uri = URI("${apiRoot()}/remote-deposit-capturer")

            val client = RemoteDepositCapturerClientApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = uri,
                provider = NetworkDBSDataProvider(androidContext()),
                backbase = get()
            )

            val version = try {
                val pInfo: PackageInfo =
                    get<Application>().packageManager.getPackageInfo(
                        get<Application>().packageName,
                        0
                    )
                pInfo.versionName
            } catch (e: PackageManager.NameNotFoundException) {
                e.printStackTrace()
                "X"
            }

            //Version number is set to  0.0.0 only for UI test.
            // For application usage it should return proper version number
            RemoteDepositHistory2ServiceUseCase(
                deviceInfo = DeviceInfo { appVersion = version ?: "0.0.0" },
                rdcClientApi = client,
                secureStorage = get(),
                identifierUseCase = DefaultRemoteDepositHistoryIdentifierUseCase(get())
            )
        }

    }
}

internal fun rdcHistoryModule() = module {
    rdcHistoryModule {
        remoteDepositHistoryConfiguration = {
            RemoteDepositHistoryConfiguration {}
        }
    }
}

internal class BusinessRemoteDepositHistoryModuleScope internal constructor() {

    lateinit var remoteDepositHistoryConfiguration: Definition<RemoteDepositHistoryConfiguration>
}