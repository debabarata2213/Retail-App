/*
 * Created by Backbase R&D B.V. on 17/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.localeselector

import com.backbase.android.retail.journey.locale_selector.LocaleSelectorConfiguration
import com.backbase.android.retail.journey.locale_selector.LocaleSelectorJourneyScope
import com.backbase.android.retail.journey.locale_selector.LocaleSelectorUseCase
import com.backbase.android.retail.journey.locale_selector.change.LocaleChangedRouter
import com.backbase.android.retail.journey.locale_selector.persistent.PersistentLocaleSelectorUseCase
import com.backbase.android.retail.journey.locale_selector.select.LocaleSelectedRouter
import org.koin.android.ext.koin.androidContext
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.util.Locale

internal fun Module.localeSelectorModule(block: LocaleSelectorDependenciesScope.() -> Unit) {
    val dependencies = LocaleSelectorDependenciesScope().apply(block)

    factory(definition = dependencies.localeSelectorConfiguration)
    factory<LocaleSelectedRouter>(definition = dependencies.localeSelectedRouter)
    single<LocaleSelectorUseCase> {
        PersistentLocaleSelectorUseCase(androidContext())
    }
    scope<LocaleSelectorJourneyScope> {
        factory(definition = dependencies.localeChangedRouter)
    }
}

internal fun localeSelectorModule(): Module = module {
    localeSelectorModule {
        localeSelectorConfiguration = {
            LocaleSelectorConfiguration {
                availableLocales = listOf(Locale.US, Locale("ar"))
            }
        }
        localeSelectedRouter = {
            LocaleSelectedRouterImpl(appRouting = get(), authenticationUseCase = get())
        }
        localeChangedRouter = {
            LocaleChangedRouterImpl(get())
        }
    }
}

internal class LocaleSelectorDependenciesScope {

    /**
     * The definition for the [LocaleSelectorConfiguration] to be used within the scope.
     */
    lateinit var localeSelectorConfiguration: Definition<LocaleSelectorConfiguration>

    /**
     * The definition for the [LocaleSelectedRouter] to be used after locale has been selected.
     */
    lateinit var localeSelectedRouter: Definition<LocaleSelectedRouter>

    /**
     * The definition for the [LocaleChangedRouter] to be used after locale has changed.
     */
    lateinit var localeChangedRouter: Definition<LocaleChangedRouter>
}

fun LocaleSelectorConfiguration?.isLocaleSelectionEnabled(): Boolean {
    return this != null && this.availableLocales.size > 1
}
