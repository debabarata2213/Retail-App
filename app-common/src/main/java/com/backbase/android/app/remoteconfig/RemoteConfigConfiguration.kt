/*
* Created by Backbase R&D B.V. on 05/07/2024.
*/
package com.backbase.android.app.remoteconfig

import android.app.Application
import com.backbase.android.app.apiRoot
import com.backbase.android.remoteconfig.RemoteConfig
import kotlinx.coroutines.Dispatchers
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

/**
 *  Method to declare Koin modules defined for [RemoteConfig].
 */
fun remoteConfigModule(
    projectName: String,
    applicationName: String,
    defaultParameters: Map<String, Any> = emptyMap()
): Module = module {
    single {
        val context = get<Application>()
        RemoteConfig(
            context = context,
            serviceUri = URI(
                "${apiRoot()}/remote-config"
            ),
            projectName = projectName,
            appName = applicationName,
            dataProvider = get(),
            coroutineContext = Dispatchers.IO,
        ).apply {
            setDefaultConfiguration(defaultParameters)
        }
    }

    factory<RemoteConfigInitializer> {
        RemoteConfigInitializerImpl(get())
    }
}
