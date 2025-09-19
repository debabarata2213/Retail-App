/*
* Created by Backbase R&D B.V. on 07/07/2024.
*/
package com.backbase.modelbank.retailbankingapp.appupdater

import com.backbase.android.app.appupdater.appUpdaterModule
import com.backbase.android.updater.AppUpdaterConfiguration
import com.backbase.android.updater.usecase.RemoteConfigAppUpdaterUseCase
import org.koin.core.module.Module
import org.koin.dsl.module

internal fun appUpdaterModule(): Module = module {
    appUpdaterModule {
        configuration = {
            AppUpdaterConfiguration {}
        }
        appUpdaterRouter = {
            RetailAppUpdaterRouter(get(), get(), get())
        }
        appUpdaterUseCase = {
            RemoteConfigAppUpdaterUseCase {
                remoteConfig = get()
            }
        }
    }
}
