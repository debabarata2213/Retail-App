/*
 * Created by Backbase R&D B.V. on 17/10/24.
 */
package com.backbase.modelbank.retailbankingapp.journey.banner.carousel

import com.backbase.android.app.banner.carousel.BannerScreen
import com.backbase.android.app.banner.carousel.CarouselBannerConfigurationProvider
import com.backbase.deferredresources.DeferredBoolean
import com.backbase.engagementchannels.banners.BannersConfiguration
import com.backbase.engagementchannels.banners.usecase.dto.CampaignParams
import org.koin.java.KoinJavaComponent

/**
 *  Retrieves the configuration for the banner carousel.
 *
 *  This function returns a BannersConfiguration instance, which allows customization of the banner carousel.
 *
 *  @return The configuration for the banner carousel.
 */
class RetailCarouselBannerConfigurationProvider : CarouselBannerConfigurationProvider {

    /**
     * Retrieves the banner carousel configuration .
     * @return [BannersConfiguration]
     */
    override fun getBannerCarouselConfiguration(screen: BannerScreen): BannersConfiguration {
        return when (screen) {
            BannerScreen.LOGIN -> {
                BannersConfiguration {
                    isPageIndicatorEnabled = DeferredBoolean.Constant(true)
                    deepRouter = KoinJavaComponent.getKoin().get()
                    campaignParams = CampaignParams {
                        projectName = "backbase-retail-android"
                        version = "0"
                        appName = "backbase-retail-android"
                        screenId = "index"
                        campaignSlotId = "bb-retail-android-banner-login-0"
                        dimensions = "312x102"
                    }
                }
            }

            BannerScreen.POCKETS -> {
                BannersConfiguration {
                    isPageIndicatorEnabled = DeferredBoolean.Constant(true)
                    deepRouter = KoinJavaComponent.getKoin().get()
                    campaignParams = CampaignParams {
                        projectName = "backbase-retail-android"
                        version = "0"
                        appName = "backbase-retail-android"
                        screenId = "index"
                        campaignSlotId = "bb-retail-android-banner-pockets-0"
                        dimensions = "343x114"
                    }
                }
            }

            else -> {
                BannersConfiguration {
                    isPageIndicatorEnabled = DeferredBoolean.Constant(true)
                    deepRouter = KoinJavaComponent.getKoin().get()
                    campaignParams = CampaignParams {
                        projectName = "backbase-retail-android"
                        version = "0"
                        appName = "backbase-retail-android"
                        screenId = "index"
                        campaignSlotId = "bb-retail-android-banner-at-0"
                        dimensions = "343x114"
                    }
                }
            }
        }
    }
}