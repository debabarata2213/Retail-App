/*
 * Created by Backbase R&D B.V. on 17/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.localeselector

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.locale_selector.change.LocaleChangedRouter

/**
 * The router that is called when the locale has changed.
 *
 * @property appRouting
 */
internal class LocaleChangedRouterImpl(
    private val appRouting: AppRouting,
) : LocaleChangedRouter {

    override fun onExit() {
        appRouting.getNavController().popBackStack()
    }
}
