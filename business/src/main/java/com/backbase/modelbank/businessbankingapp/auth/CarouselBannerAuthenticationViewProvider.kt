package com.backbase.modelbank.businessbankingapp.auth

import android.content.Context
import android.view.View
import com.backbase.android.app.banner.carousel.BannerScreen
import com.backbase.android.app.banner.carousel.CarouselBannerViewProvider
import com.backbase.android.identity.journey.authentication.welcomeback.carousel.ViewProvider
import com.backbase.modelbank.businessbankingapp.journey.banner.carousel.BusinessCarouselBannerConfigurationProvider

/**
 * Created by Backbase R&D B.V. on 08/04/2025.
 *
 * Implementation of the [ViewProvider] interface for a banner carousel widget used in the Authentication Journey.
 * This class provides views for displaying banner carousels.
 */
class CarouselBannerAuthenticationViewProvider : ViewProvider {

    override fun getView(context: Context): View {
        return CarouselBannerViewProvider(
            context,
            screen = BannerScreen.LOGIN,
            bannerConfiguration = BusinessCarouselBannerConfigurationProvider()
        )
    }
}