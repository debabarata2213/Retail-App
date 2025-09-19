package com.backbase.modelbank.retailbankingapp.journey.contacts

import android.app.Application
import android.content.Context
import com.backbase.android.app.apiRoot
import com.backbase.android.business.formbuilder.Input
import com.backbase.android.business.formbuilder.InputConfiguration
import com.backbase.android.business.journey.contacts.BusinessContactsManagerJourney
import com.backbase.android.business.journey.contacts.config.AccountDetailsScreenConfiguration
import com.backbase.android.business.journey.contacts.config.AccountDetailsTextConfiguration
import com.backbase.android.business.journey.contacts.config.BusinessContactsManagerJourneyConfiguration
import com.backbase.android.business.journey.contacts.config.ContactDetailsScreenConfiguration
import com.backbase.android.business.journey.contacts.config.ContactDetailsUIMapperConfiguration
import com.backbase.android.business.journey.contacts.config.ContactsListScreenConfiguration
import com.backbase.android.business.journey.contacts.config.FeatureToggle
import com.backbase.android.business.journey.contacts.config.FormManagerConfiguration
import com.backbase.android.business.journey.contacts.config.FormManagerMolecules
import com.backbase.android.business.journey.contacts.config.FormManagerMolecules.ComponentIdentifiers.AccountInformation
import com.backbase.android.business.journey.contacts.config.FormManagerMolecules.ComponentIdentifiers.ContactInformation
import com.backbase.android.business.journey.contacts.config.FormManagerValues
import com.backbase.android.business.journey.contacts.contactsmanager_client_2.ContactsUseCaseImpl
import com.backbase.android.business.journey.contacts.mapper.ContactDetailsFieldsFactory
import com.backbase.android.business.journey.contacts.usecase.ContactsUseCase
import com.backbase.android.clients.contactmanagerapiv2.api.ApprovalsApi
import com.backbase.android.clients.contactmanagerapiv2.api.BankAddressesApi
import com.backbase.android.clients.contactmanagerapiv2.api.ContactsApi
import com.backbase.android.clients.contactmanagerapiv2.api.CountryConfigurationsApi
import com.backbase.android.clients.contactmanagerapiv2.api.SupportedCountriesApi
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.design.country.icons.BackbaseCountryFlagProvider
import com.backbase.deferredresources.DeferredColor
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
import com.backbase.android.design.R as DesignR

/**
 * Configures and registers dependencies for the module for the [ContactsManagerJourney].
 *
 * This function sets up the dependencies required for the [ContactsManagerJourney]
 * within a Koin [Module]. It allows you to provide custom implementations for the
 * usecases, configuration, and routers, through a lambda block that initializes
 * the [ContactsManagerModuleScope].
 *
 * @param block A lambda with [ContactsManagerModuleScope] as its receiver to configure
 *              custom definitions for ContactsJourney dependencies.
 */
internal fun Module.contactsModule(block: ContactsManagerModuleScope.() -> Unit) {
    val dependencies = ContactsManagerModuleScope().apply(block)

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

    single(definition = dependencies.journeyConfiguration)

    single(definition = dependencies.contactsUseCase)
}

internal fun contactsModule(): Module = module {
    contactsModule {
        journeyConfiguration = {
            BusinessContactsManagerJourneyConfiguration {
                featureToggle = FeatureToggle {
                    showToolbar = false
                    formDynamicFields = false
                    retrieveBankAddress = false
                }
                contactsListScreenConfiguration = ContactsListScreenConfiguration {
                    isApprovalsSectionHidden = true
                    isAlphabeticallySectioned = true
                    navigationIcon = DeferredDrawable.Attribute(
                        resId = DesignR.attr.homeAsUpIndicator,
                        mutate = true,
                        transformations = { context: Context ->
                            setTint(
                                DeferredColor.Attribute(
                                    DesignR.attr.colorForegroundDefault
                                ).resolve(context)
                            )
                        }
                    )
                }
                contactDetailsScreenConfiguration = ContactDetailsScreenConfiguration {
                    isSegmentedControlHidden = true
                    uiDataMapper = ContactDetailsUIMapperConfiguration {
                        contactInfoItems = { contact ->
                            listOfNotNull(
                                ContactDetailsFieldsFactory.country(contact),
                                ContactDetailsFieldsFactory.name(contact),
                                ContactDetailsFieldsFactory.alias(contact),
                                ContactDetailsFieldsFactory.address(contact),
                            ) + ContactDetailsFieldsFactory.accountNumber(contact).orEmpty()
                        }
                    }
                }
                accountDetailsScreenConfiguration = AccountDetailsScreenConfiguration {
                    text = AccountDetailsTextConfiguration {
                        accountInfoIBANTitle = this@BusinessContactsManagerJourneyConfiguration
                            .formManagerConfiguration.text.accountNumberFieldTitle
                        accountInfoBBANTitle =
                            this@BusinessContactsManagerJourneyConfiguration
                                .formManagerConfiguration.text.accountNumberFieldTitle
                    }
                }
                formManagerConfiguration = FormManagerConfiguration {
                    values = FormManagerValues(
                        bankAddress = FormManagerValues.BankAddress().apply {
                            country = "NL"
                        }
                    )
                    moleculesV2 = { parameters ->
                        val contactNameField = Input {
                            configuration = InputConfiguration {
                                id = ContactInformation().name
                                title = parameters.text.contactNameFieldTitle
                                condition = parameters.conditions.contactName
                                validation = parameters.validations.contactName
                                accessibilityLabel = parameters.text.contactNameFieldTitle
                                state = parameters.states.contactName
                                formatter = parameters.formatters.contactName
                            }
                        }
                        val accountNumberField = Input {
                            configuration = InputConfiguration {
                                id = AccountInformation().accountNumberOrIBAN
                                title = parameters.text.accountNumberOrIbanFieldTitle
                                condition = parameters.conditions.accountNumberOrIban
                                validation = parameters.validations.accountNumberOrIban
                                accessibilityLabel = parameters.text.accountNumberOrIbanFieldTitle
                                state = parameters.states.accountNumberOrIban
                                formatter = parameters.formatters.accountNumberOrIban
                            }
                        }
                        FormManagerMolecules(parameters).also {
                            it.contactInfo.clear()
                            it.accountInfo.clear()
                            it.contactInfo.add(contactNameField)
                            it.contactInfo.add(accountNumberField)
                        }
                    }
                }
                countryNameHandler = { _, countryIso: String ->
                    DeferredText.Constant(
                        Locale(Locale.ROOT.language, countryIso).displayCountry
                    )
                }
                countryFlagHandler = { context: Context, countryIso: String ->
                    try {
                        val provider =
                            BackbaseCountryFlagProvider().apply { this.context = context }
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

/**
 * A scope class used to define dependencies for the [ContactsJourney] module.
 *
 * This class allows you to specify the providers for the configuration, routing, and other
 * components required by the journey.
 */
internal class ContactsManagerModuleScope internal constructor() {

    /**
     * The definition for the [BusinessContactsManagerJourneyConfiguration] to be used within the scope.
     */
    lateinit var journeyConfiguration: Definition<BusinessContactsManagerJourneyConfiguration>

    /**
     * The definition for the [ContactsUseCase] to be used within the scope.
     */
    lateinit var contactsUseCase: Definition<ContactsUseCase>
}
