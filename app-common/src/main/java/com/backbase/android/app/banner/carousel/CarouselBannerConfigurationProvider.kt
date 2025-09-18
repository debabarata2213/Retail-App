package com.backbase.android.app.banner.carousel

import com.backbase.engagementchannels.banners.BannersConfiguration

interface CarouselBannerConfigurationProvider {
    fun getBannerCarouselConfiguration(screen: BannerScreen = BannerScreen.DEFAULT): BannersConfiguration
}

class DefaultCarouselBannerConfigurationProvider : CarouselBannerConfigurationProvider {
    override fun getBannerCarouselConfiguration(screen: BannerScreen): BannersConfiguration {
        return BannersConfiguration { }
    }
}