/*
* Created by Backbase R&D B.V. on 12/09/2024.
*/
package com.backbase.modelbank.retailbankingapp.engagement

import android.app.Application
import com.backbase.android.app.apiRoot
import com.backbase.android.client.gen2.engagementclient1.api.CreativeResourceApi
import com.backbase.android.client.gen2.engagementclient1.api.EngagementMetricsApi
import com.backbase.android.client.gen2.engagementclient1.api.SelectBannerApi
import com.backbase.android.clients.contentcardapiv1.api.BannersApi
import com.backbase.android.clients.metricapiv1.api.InteractionApi
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

internal fun Module.engagementModule() {
    single {
        SelectBannerApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI("${apiRoot()}/engagement"),
            provider = get(),
            backbase = get()
        )
    }

    single {
        EngagementMetricsApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI("${apiRoot()}/engagement"),
            provider = get(),
            backbase = get()
        )
    }

    single {
        InteractionApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI("${apiRoot()}/metric"),
            provider = get(),
            backbase = get()
        )
    }

    single {
        CreativeResourceApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI("${apiRoot()}/engagement"),
            provider = get(),
            backbase = get()
        )
    }
    single {
        BannersApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI("${apiRoot()}/content-card"),
            provider = get(),
            backbase = get()
        )
    }
}

internal fun engagementModule(): Module = module {
    engagementModule()
}
