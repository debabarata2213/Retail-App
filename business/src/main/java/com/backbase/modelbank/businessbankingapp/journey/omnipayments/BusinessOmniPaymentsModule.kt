package com.backbase.modelbank.businessbankingapp.journey.omnipayments

import android.app.Application
import com.backbase.android.app.apiRoot
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.International
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.PaymentWizard
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.USWire
import com.backbase.android.business.journey.managepayments.payment_orders_client_3.PaymentOrdersUseCase3Impl
import com.backbase.android.business.journey.managepayments.usecase.PaymentOrdersUseCase
import com.backbase.android.business.journey.omnipayments.OmniPaymentJourney
import com.backbase.android.business.journey.omnipayments.arrangements_client_3.ArrangementUseCaseImpl
import com.backbase.android.business.journey.omnipayments.bank_calendar_client_1.BusinessOmniPaymentsBankCalendarUseCaseImpl
import com.backbase.android.business.journey.omnipayments.configuration.BusinessPaymentsConfiguration
import com.backbase.android.business.journey.omnipayments.contactmanager_client_2.ContactsUseCaseImpl
import com.backbase.android.business.journey.omnipayments.payment_order_options_client_v1.PaymentOrderOptionsUseCaseImpl
import com.backbase.android.business.journey.omnipayments.payment_orders_client_3.PaymentOrdersUseCaseImpl
import com.backbase.android.business.journey.omnipayments.usecase.ArrangementsUseCase
import com.backbase.android.business.journey.omnipayments.usecase.BusinessOmniPaymentsBankCalendarUseCase
import com.backbase.android.business.journey.omnipayments.usecase.ContactsUseCase
import com.backbase.android.business.journey.omnipayments.usecase.PaymentOrderOptionsUseCase
import com.backbase.android.business.journey.omnipayments.view.util.DateFormatter
import com.backbase.android.clients.arrangementmanagerapiv2.api.ProductSummaryApi
import com.backbase.android.clients.contactmanagerapiv2.api.ContactsApi
import com.backbase.android.clients.bankcalendarapiv1.api.CalendarHolidaysApi
import com.backbase.android.clients.paymentorderapiv3.api.PaymentOrdersApi
import com.backbase.android.clients.paymentorderoptionsapiv1.api.PaymentOptionsApi
import com.backbase.android.clients.paymentorderoptionsapiv1.api.SanctionedCountriesApi
import com.backbase.android.clients.paymentorderoptionsapiv1.api.SanctionedCurrenciesApi
import com.backbase.android.clients.common.MoshiResponseBodyParser
import com.backbase.android.clients.common.base64Adapter
import com.backbase.android.clients.common.bigDecimalAdapter
import com.backbase.android.clients.common.dateAdapter
import com.backbase.android.clients.common.dateTimeAdapter
import com.squareup.moshi.FromJson
import com.squareup.moshi.JsonAdapter
import com.squareup.moshi.JsonReader
import com.squareup.moshi.JsonWriter
import com.squareup.moshi.Moshi
import com.squareup.moshi.ToJson
import org.koin.core.context.loadKoinModules
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.java.KoinJavaComponent.getKoin
import java.net.URI
import java.time.OffsetDateTime
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import com.backbase.android.business.journey.omnipayments.usecase.PaymentOrdersUseCase as OmniPaymentPaymentOrderUseCase

internal fun Module.businessOmniPaymentsModule(block: BusinessOmniPaymentsModuleScope.() -> Unit) {
    val dependencies = BusinessOmniPaymentsModuleScope().apply(block)

    single(definition = dependencies.journeyConfiguration)
}

internal class BusinessOmniPaymentsModuleScope internal constructor() {
    /**
     * This provides necessary configuration for the journey
     */
    lateinit var journeyConfiguration: Definition<BusinessPaymentsConfiguration>

}

internal fun businessOmniPaymentsModule(): Module = module {

    val calendarHolidaysDateAdapter = object : JsonAdapter<OffsetDateTime>() {
        val pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSSSSSSS"
        val formatter = DateTimeFormatter.ofPattern(pattern)
            .withZone(DateFormatter.bankTimeZoneId)

        @FromJson
        override fun fromJson(reader: JsonReader): OffsetDateTime? {
            return try {
                val dateAsString = reader.nextString()
                ZonedDateTime.parse(dateAsString, formatter).toOffsetDateTime()
            } catch (e: Exception) {
                null
            }
        }

        @ToJson
        override fun toJson(writer: JsonWriter, value: OffsetDateTime?) {
            value?.format(formatter)
        }

    }

    single {
        val serverUri = URI("${apiRoot()}/arrangement-manager")
        ProductSummaryApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            backbase = get(),
            provider = get(),
            serverUri = serverUri,
        )
    }

    single {
        val serverUri = URI("${apiRoot()}/payment-order-service")
        PaymentOrdersApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            backbase = get(),
            provider = get(),
            serverUri = serverUri,
        )
    }

    single {
        val serverUri = URI("${apiRoot()}/payment-order-options")
        PaymentOptionsApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            backbase = get(),
            provider = get(),
            serverUri = serverUri,
        )
    }

    single {
        val serverUri = URI("${apiRoot()}/bank-calendar")
        val calendarHolidaysMoshi = Moshi.Builder()
            .add(OffsetDateTime::class.java, calendarHolidaysDateAdapter)
            .add(bigDecimalAdapter)
            .add(dateAdapter)
            .add(dateTimeAdapter)
            .add(base64Adapter)
            .build()
        CalendarHolidaysApi(
            context = get<Application>(),
            moshi = calendarHolidaysMoshi,
            parser = MoshiResponseBodyParser(calendarHolidaysMoshi),
            backbase = get(),
            provider = get(),
            serverUri = serverUri,
        )
    }

    single {
        val serverUri = URI("${apiRoot()}/contact-manager")
        ContactsApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            backbase = get(),
            provider = get(),
            serverUri = serverUri,
        )
    }

    single {
        val serverUri = URI("${apiRoot()}/payment-order-options")
        SanctionedCountriesApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            backbase = get(),
            provider = get(),
            serverUri = serverUri,
        )
    }

    single {
        val serverUri = URI("${apiRoot()}/payment-order-options")
        SanctionedCurrenciesApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            backbase = get(),
            provider = get(),
            serverUri = serverUri,
        )
    }

    businessOmniPaymentsModule {
        journeyConfiguration = {
            BusinessPaymentsConfiguration {
                router = { OmniPaymentRouter() }
                +PaymentWizard.payment
                +USWire.payment
                +International.payment
                shouldDirectlyLaunchPaymentWithoutShowingBottomSheet = false
            }
        }
    }

    factory<ArrangementsUseCase> { ArrangementUseCaseImpl(get()) }
    factory<PaymentOrdersUseCase> { PaymentOrdersUseCase3Impl(getKoin().get()) }
    factory<OmniPaymentPaymentOrderUseCase> { PaymentOrdersUseCaseImpl(get()) }
    factory<PaymentOrderOptionsUseCase> { PaymentOrderOptionsUseCaseImpl(get(), get(), get()) }
    factory<ContactsUseCase> { ContactsUseCaseImpl(get()) }
    factory<BusinessOmniPaymentsBankCalendarUseCase> {
        BusinessOmniPaymentsBankCalendarUseCaseImpl(
            get()
        )
    }
}

internal fun injectBusinessOmniPaymentsJourney() {
    loadKoinModules(
        OmniPaymentJourney.create(
            configuration = getKoin().get()
        )
    )
}