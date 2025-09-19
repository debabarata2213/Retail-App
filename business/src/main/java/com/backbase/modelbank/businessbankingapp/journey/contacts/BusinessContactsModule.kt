/*
* Created by Backbase R&D B.V. on 19/09/2024.
*/
package com.backbase.modelbank.businessbankingapp.journey.contacts

import android.app.Application
import android.content.Context
import com.backbase.android.app.apiRoot
import com.backbase.android.business.journey.contacts.BusinessContactsManagerJourney
import com.backbase.android.business.journey.contacts.config.BusinessContactsManagerJourneyConfiguration
import com.backbase.android.business.journey.contacts.config.ContactsListScreenConfiguration
import com.backbase.android.business.journey.contacts.config.FeatureToggle
import com.backbase.android.business.journey.contacts.config.FormManagerConfiguration
import com.backbase.android.business.journey.contacts.config.FormManagerValues
import com.backbase.android.business.journey.contacts.contactsmanager_client_2.ContactsUseCaseImpl
import com.backbase.android.business.journey.contacts.usecase.ContactsUseCase
import com.backbase.android.clients.contactmanagerapiv2.api.ApprovalsApi
import com.backbase.android.clients.contactmanagerapiv2.api.BankAddressesApi
import com.backbase.android.clients.contactmanagerapiv2.api.ContactsApi
import com.backbase.android.clients.contactmanagerapiv2.api.CountryConfigurationsApi
import com.backbase.android.clients.contactmanagerapiv2.api.SupportedCountriesApi
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.design.country.icons.BackbaseCountryFlagProvider
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import org.koin.core.context.loadKoinModules
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.core.qualifier.named
import org.koin.dsl.module
import org.koin.java.KoinJavaComponent.getKoin
import java.net.URI
import java.util.Locale

internal fun Module.contactsManagerModule(block: ContactsManagerModuleScope.() -> Unit) {
    val dependencies = ContactsManagerModuleScope().apply(block)

    single(definition =  dependencies.journeyConfiguration)
    single(definition = dependencies.contactsUseCase)
}

internal class ContactsManagerModuleScope internal constructor() {
    /**
     * This provides necessary configuration for the journey
     */
    lateinit var journeyConfiguration: Definition<BusinessContactsManagerJourneyConfiguration>

    lateinit var contactsUseCase: Definition<ContactsUseCase>

}

internal fun contactsManagerModule(): Module = module {
    contactsManagerModule {
        single {
            val serverUri = URI("${apiRoot()}/contact-manager")
            BankAddressesApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = serverUri,
                provider = get(),
                backbase = get()
            )
        }
        single {
            val serverUri = URI("${apiRoot()}/contact-manager")
            CountryConfigurationsApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = serverUri,
                provider = get(),
                backbase = get()
            )
        }
        single {
            val serverUri = URI("${apiRoot()}/contact-manager")
            SupportedCountriesApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = serverUri,
                provider = get(),
                backbase = get()
            )
        }

        single(named("contactsApi")) {
            val serverUri = URI("${apiRoot()}/contact-manager")
            ContactsApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = serverUri,
                provider = get(),
                backbase = get()
            )
        }

        single(named("approvalsApi")) {
            val serverUri = URI("${apiRoot()}/contact-manager")
            ApprovalsApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = serverUri,
                provider = get(),
                backbase = get()
            )
        }

        journeyConfiguration = {
            BusinessContactsManagerJourneyConfiguration {
                featureToggle = FeatureToggle {
                    showToolbar = false
                }
                contactsListScreenConfiguration = ContactsListScreenConfiguration {}

                formManagerConfiguration = FormManagerConfiguration {
                    values = FormManagerValues(
                        bankAddress = FormManagerValues.BankAddress().apply {
                            country = "NL"
                        }
                    )
                }

                countryNameHandler = { _, countryIso: String ->
                    DeferredText.Constant(
                        Locale(Locale.ROOT.language, countryIso).displayCountry
                    )
                }
                countryFlagHandler = { context: Context, countryIso: String ->
                    try {
                        val provider = BackbaseCountryFlagProvider().apply { this.context = context }
                        val drawable = provider[countryIso].resolve(context)
                        DeferredDrawable.Constant(drawable)
                    } catch (e: Exception) {
                        BBLogger.error(
                            "CountryResolver",
                            e,
                            "Failed to resolve country iso code to flag image"
                        )
                        null
                    }
                }
            }
        }

        contactsUseCase = {
            ContactsUseCaseImpl(
                get(named("contactsApi")),
                get(named("approvalsApi")),
                get(),
                get(),
                get()
            )
        }
    }
}

internal fun injectBusinessContactsManagerJourney() {
    loadKoinModules(
        BusinessContactsManagerJourney.create(
            configuration = getKoin().get()
        )
    )
}
