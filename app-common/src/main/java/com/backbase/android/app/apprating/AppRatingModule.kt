package com.backbase.android.app.apprating

import org.koin.core.module.Module
import org.koin.dsl.module


fun appRatingModule(): Module =
    module {
        single<AppRatingHandler> {
            AppRatingHandlerImpl(
                storage = get()
            )
        }
    }
