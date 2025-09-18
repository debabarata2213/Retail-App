package com.backbase.android.app.banner.carousel

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentFactory
import com.backbase.engagementchannels.banners.carousel.BannersCarousel

class CarouselBannerFragmentFactory(
    private val screen: BannerScreen,
    private val configurationProvider: CarouselBannerConfigurationProvider
) : FragmentFactory() {

    override fun instantiate(classLoader: ClassLoader, className: String): Fragment {
        return when (className) {
            BannersCarousel::class.java.name -> {
                BannersCarousel(
                    configuration = configurationProvider.getBannerCarouselConfiguration(screen)
                )
            }

            else -> super.instantiate(classLoader, className)
        }
    }
}