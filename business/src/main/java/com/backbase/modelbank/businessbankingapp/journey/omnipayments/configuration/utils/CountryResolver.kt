package com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils

import android.content.Context
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.design.country.icons.BackbaseCountryFlagProvider
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import java.util.*

/**
 * Created by Backbase R&D B.V on 3/2/21
 * Default country image and name resolver
 */
internal object CountryResolver {

    fun buildCountryNameResolverStr() = { countryIso: String ->
        Locale(Locale.ROOT.language, countryIso).displayCountry
    }

    fun buildCountryNameResolver() = { countryIso: String ->
        DeferredText.Constant(
            buildCountryNameResolverStr().invoke(countryIso)
        )
    }

    fun buildCountryImageResolver(context: Context): (String) -> DeferredDrawable? =
        { isoCode: String ->
            try {
                val provider = BackbaseCountryFlagProvider().apply { this.context = context }
                val drawable = provider[isoCode].resolve(context)
                DeferredDrawable.Constant(drawable)
            } catch (e: Exception) {
                BBLogger.error(
                    "CountryResolver",
                    e,
                    "Failed to resolve country iso code of $isoCode to flag image"
                )
                null
            }
        }
}