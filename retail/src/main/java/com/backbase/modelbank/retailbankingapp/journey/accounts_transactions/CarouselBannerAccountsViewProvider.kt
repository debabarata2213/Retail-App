/*
 * Created by Backbase R&D B.V. on 17/10/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import android.content.Context
import android.view.View
import com.backbase.android.app.banner.carousel.BannerScreen
import com.backbase.android.app.banner.carousel.CarouselBannerViewProvider
import com.backbase.android.retail.journey.accounts_and_transactions.ViewProvider
import com.backbase.modelbank.retailbankingapp.journey.banner.carousel.RetailCarouselBannerConfigurationProvider

/**
 * Implementation of the [ViewProvider] interface for a banner carousel widget.
 * This class provides views for displaying banner carousels.
 */
class CarouselBannerAccountsViewProvider : ViewProvider {
    override fun getView(context: Context): View {
        return CarouselBannerViewProvider(
            context,
            screen = BannerScreen.DEFAULT,
            bannerConfiguration = RetailCarouselBannerConfigurationProvider()
        )
    }
}
