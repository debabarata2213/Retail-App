/*
 * Created by Backbase R&D B.V. on 21/08/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.banner

import android.util.Log
import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.engagementchannels.banners.BannersConfiguration
import com.backbase.engagementchannels.banners.data_provider.BannersDataProvider
import com.backbase.engagementchannels.banners.dto.data_provider.DefaultBannerCarouselDataProviderImpl
import com.backbase.engagementchannels.banners.routers.CarouselBannerDeepRouter
import com.backbase.engagementchannels.banners.usecase.dto.CampaignParams
import com.backbase.engagementchannels.content_card_client_1_creatives_usecase.ContentCardClient1CreativesUseCaseImpl
import com.backbase.engagementchannels.gen_2_engagement_client_1_creatives_usecase.Gen2EngagementClient1CreativesUseCaseImpl
import com.backbase.engagementchannels.gen_2_metric_client_1_interactions_usecase.Gen2MetricClient1InteractionsUseCaseImpl
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module

internal fun Module.carouselBannerModule(block: BannerDependenciesScope.() -> Unit) {
    val dependencies = BannerDependenciesScope().apply(block)

    single(definition = dependencies.bannersCarouselConfiguration)
    single(definition = dependencies.deepRouter)
    factory(definition = dependencies.dataProvider)
}

internal fun carouselBannerModule(): Module = module {
    carouselBannerModule {
        dataProvider = {
            DefaultBannerCarouselDataProviderImpl {
                // Uncomment this if we need to fetch the banner response from the Engagement Banner API.
//                creativesUseCase = Gen2EngagementClient1CreativesUseCaseImpl(creativesApi = get())

                // Uncomment this if we need to fetch the banner response from the content-card Banner API.
              creativesUseCase = ContentCardClient1CreativesUseCaseImpl(creativesApi = get())

                //Metric usecase
                metricInteractionsUseCase = Gen2MetricClient1InteractionsUseCaseImpl(interactionApi = get())
            }
        }
        deepRouter = {
            RetailCarouselBannerDeepRouter(get<NotificationRouter>())
        }
        bannersCarouselConfiguration = {
            BannersConfiguration {
                dataProvider = get()
                deepRouter = get()
                campaignParams = CampaignParams {
                    projectName = "backbase-retail-android"
                    version = "0"
                    appName = "backbase-retail-android"
                    screenId = "index"
                    campaignSlotId = "bb-retail-android-banner-dashboard-0"
                    dimensions = "343x114"
                }
            }
        }
    }
}

internal class BannerDependenciesScope internal constructor() {

    /**
     * The configuration for the carousel banners.
     */
    lateinit var bannersCarouselConfiguration: Definition<BannersConfiguration>

    /**
     * The data provider for the carousel banners.
     */
    lateinit var dataProvider: Definition<BannersDataProvider>

    /**
     * The deep router for the carousel banners.
     */
    lateinit var deepRouter: Definition<CarouselBannerDeepRouter>
}
