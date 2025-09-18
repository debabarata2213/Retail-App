package com.backbase.modelbank.retailbankingapp.journey.banner.carousel

import android.app.Application
import android.content.Context
import com.backbase.android.app.banner.carousel.BannerScreen
import com.backbase.deferredresources.DeferredBoolean
import com.backbase.engagementchannels.banners.data_provider.BannersDataProvider
import com.backbase.engagementchannels.banners.routers.CarouselBannerDeepRouter
import com.backbase.engagementchannels.banners.usecase.dto.CampaignParams
import com.backbase.modelbank.retailbankingapp.journey.banner.RetailCarouselBannerDeepRouter
import io.mockk.mockk
import org.junit.Assert
import org.junit.Rule
import org.junit.Test
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import org.koin.test.AutoCloseKoinTest
import org.koin.test.KoinTestRule

/**
 * Created by Backbase R&D B.V. on 17/10/2024.
 */
class RetailCarouselBannerConfigurationProviderTest : AutoCloseKoinTest() {
    private val application = mockk<Application>()

    private val defaultConfiguration = RetailCarouselBannerConfigurationProvider()
    private val campaignParams = CampaignParams {
        projectName = "backbase-retail-android"
        version = "0"
        appName = "backbase-retail-android"
        screenId = "index"
        campaignSlotId = "bb-retail-android-banner-at-0"
        dimensions = "343x114"
    }

    private val loginCampaignParams = CampaignParams {
        projectName = "backbase-retail-android"
        version = "0"
        appName = "backbase-retail-android"
        screenId = "index"
        campaignSlotId = "bb-retail-android-banner-login-0"
        dimensions = "312x102"
    }

    @get:Rule
    val koinTestRule = KoinTestRule.create {
        this.androidContext(application)
        val context = mockk<Context>()
        modules(module {
            single {
                context
            }
            single<BannersDataProvider>(definition = mockk())
            single<CarouselBannerDeepRouter> {
                RetailCarouselBannerDeepRouter(mockk())
            }
        })
    }

    @Test
    fun getDefaultBannerCarouselConfigurationProvider() {
        Assert.assertEquals(
            DeferredBoolean.Constant(true),
            defaultConfiguration.getBannerCarouselConfiguration().isPageIndicatorEnabled
        )
        Assert.assertEquals(
            campaignParams,
            defaultConfiguration.getBannerCarouselConfiguration().campaignParams
        )
    }

    @Test
    fun getLoginBannerCarouselConfigurationProvider() {
        Assert.assertEquals(
            DeferredBoolean.Constant(true),
            defaultConfiguration.getBannerCarouselConfiguration(screen = BannerScreen.LOGIN).isPageIndicatorEnabled
        )
        Assert.assertEquals(
            loginCampaignParams,
            defaultConfiguration.getBannerCarouselConfiguration(screen = BannerScreen.LOGIN).campaignParams
        )
    }
}
