package com.backbase.modelbank.businessbankingapp.journey.banner

import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.engagementchannels.banners.BannersConfiguration
import com.backbase.engagementchannels.banners.data_provider.BannersDataProvider
import com.backbase.engagementchannels.banners.dto.data_provider.DefaultBannerCarouselDataProviderImpl
import com.backbase.engagementchannels.banners.routers.CarouselBannerDeepRouter
import com.backbase.engagementchannels.gen_2_engagement_client_1_creatives_usecase.Gen2EngagementClient1CreativesUseCaseImpl
import com.backbase.engagementchannels.gen_2_metric_client_1_interactions_usecase.Gen2MetricClient1InteractionsUseCaseImpl
import com.backbase.modelbank.businessbankingapp.journey.banner.carousel.BusinessCarouselBannerDeepRouter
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
                creativesUseCase = Gen2EngagementClient1CreativesUseCaseImpl(creativesApi = get())

                metricInteractionsUseCase = Gen2MetricClient1InteractionsUseCaseImpl(interactionApi = get())
            }
        }
        deepRouter = {
            BusinessCarouselBannerDeepRouter(get<NotificationRouter>())
        }
        bannersCarouselConfiguration = {
            BannersConfiguration {
                dataProvider = get()
                deepRouter = get()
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
