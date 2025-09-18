/*
* Created by Backbase R&D B.V. on 24/09/2024.
*/
package com.backbase.modelbank.businessbankingapp.journey.cards

import android.app.Application
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.app.apiRoot
import com.backbase.android.app.ext.isFragmentInBackStack
import com.backbase.android.clients.cardmanagerapiv2.api.CardProductsApi
import com.backbase.android.clients.cardmanagerapiv2.api.CardsApi
import com.backbase.android.clients.cardmanagerapiv2.api.TravelNoticesApi
import com.backbase.android.clients.cardmanagerwalletapiv1.api.WalletApi
import com.backbase.android.clients.usermanagerapiv2.api.UserProfileManagementApi
import com.backbase.android.journey.dashboard.quickactions.router.DashboardRouting
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementConfiguration
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourneyScope
import com.backbase.android.retail.journey.cardsmanagement.CardsNavControllerProvider
import com.backbase.android.retail.journey.cardsmanagement.activatecard.success.ActivateCardSuccessScreenOnDoneNavigationAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnChangePinAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnReplaceCardSelectReasonAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnRequestPinAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnSpendingLimitAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateUpAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenOnGetNewCardAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenOnInlineAlertButtonAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenOnTravelNoticeAction
import com.backbase.android.retail.journey.cardsmanagement.gen_2_cards_client_2_card_products_use_case.CardProductsUseCaseImpl
import com.backbase.android.retail.journey.cardsmanagement.gen_cards_client_2_travel_notice_use_case.TravelNoticeUseCaseImpl
import com.backbase.android.retail.journey.cardsmanagement.gen_cards_client_2_use_case.CardsUseCaseImpl
import com.backbase.android.retail.journey.cardsmanagement.gen_cards_client_2_use_case.ChangePinUseCaseImpl
import com.backbase.android.retail.journey.cardsmanagement.gen_usermanager_client_2_user_use_case.UserUseCaseImpl
import com.backbase.android.retail.journey.cardsmanagement.newcard.success.NewCardSuccessScreenOnDoneNavigationAction
import com.backbase.android.retail.journey.cardsmanagement.replacecard.success.ReplaceCardSuccessScreenDoneNavigationAction
import com.backbase.android.retail.journey.cardsmanagement.success.ChangePinSuccessScreenNavigateToCardDetails
import com.backbase.android.retail.journey.cardsmanagement.success.RequestPinSuccessScreenOnNextNavigationAction
import com.backbase.android.retail.journey.cardsmanagement.usecase.CardProductsUseCase
import com.backbase.android.retail.journey.cardsmanagement.usecase.CardsUseCase
import com.backbase.android.retail.journey.cardsmanagement.usecase.ChangePinUseCase
import com.backbase.android.retail.journey.cardsmanagement.usecase.TravelNoticeUseCase
import com.backbase.android.retail.journey.cardsmanagement.usecase.UserUseCase
import com.backbase.modelbank.businessbankingapp.R
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.core.parameter.parametersOf
import org.koin.core.scope.Scope
import org.koin.dsl.module
import java.net.URI

internal fun Module.cardsModule(block: CardsModuleScope.() -> Unit) {
    val dependenciesScope = CardsModuleScope().apply(block)

    scope<CardsManagementJourneyScope> {
        scoped {
            val serverUri = URI("${apiRoot()}/cards-presentation-service")
            CardsApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = serverUri,
                backbase = get(),
                provider = get(),
            )
        }

        scoped {
            val serverUri = URI("${apiRoot()}/user-manager")
            UserProfileManagementApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = serverUri,
                backbase = get(),
                provider = get(),
            )
        }

        scoped {
            val serverUri = URI("${apiRoot()}/cards-presentation-service")
            TravelNoticesApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = serverUri,
                backbase = get(),
                provider = get(),
            )
        }

        scoped {
            WalletApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI("${apiRoot()}/card-manager"),
                provider = get()
            )
        }

        scoped {
            val serverUri = URI("${apiRoot()}/cards-presentation-service")
            CardProductsApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = serverUri,
                provider = get(),
            )
        }

        scoped(definition = dependenciesScope.journeyConfiguration)
        scoped(definition = dependenciesScope.cardsUseCase)
        scoped(definition = dependenciesScope.changePinUseCase)
        scoped(definition = dependenciesScope.travelNoticeUseCase)
        scoped(definition = dependenciesScope.cardsUserManagerUseCase)
        scoped(definition = dependenciesScope.cardProductsUseCase)
        scoped(definition = dependenciesScope.cardsNavControllerProvider)

        factory<CardDetailsScreenNavigateOnReplaceCardSelectReasonAction?> {
            CardDetailsScreenNavigateOnReplaceCardSelectReasonActionImpl(cardsTabNavController())
        }
        factory<CardDetailsScreenNavigateOnChangePinAction> {
            CardDetailsScreenNavigateOnChangePinActionImpl(cardsTabNavController())
        }
        factory<CardDetailsScreenNavigateOnRequestPinAction> {
            CardDetailsScreenNavigateOnRequestPinActionImpl(cardsTabNavController())
        }
        factory<CardDetailsScreenNavigateOnSpendingLimitAction?> {
            CardDetailsScreenNavigateOnSpendingLimitActionImpl(cardsTabNavController())
        }
        factory<CardDetailsScreenNavigateOnSpendingLimitAction> {
            CardDetailsScreenNavigateOnSpendingLimitActionImpl(cardsTabNavController())
        }
        factory<CardDetailsScreenOnInlineAlertButtonAction> {
            CardDetailsScreenOnInlineAlertButtonActionImpl(cardsTabNavController())
        }
        factory<CardDetailsScreenOnTravelNoticeAction> {
            CardDetailsScreenOnTravelNoticeActionImpl(cardsTabNavController())
        }
        factory<CardDetailsScreenOnGetNewCardAction> {
            CardDetailsScreenOnGetNewCardActionImpl(cardsTabNavController())
        }
        factory<ReplaceCardSuccessScreenDoneNavigationAction> {
            ReplaceCardSuccessScreenDoneNavigationActionImpl(cardsTabNavController())
        }
        factory<ActivateCardSuccessScreenOnDoneNavigationAction> {
            ActivateCardSuccessScreenOnDoneNavigationActionImpl(cardsTabNavController())
        }
        factory<ChangePinSuccessScreenNavigateToCardDetails> {
            ChangePinSuccessScreenNavigateToCardDetailsImpl(cardsTabNavController())
        }
        factory<RequestPinSuccessScreenOnNextNavigationAction> {
            RequestPinSuccessScreenOnNextNavigationActionImpl(cardsTabNavController())
        }
        factory<NewCardSuccessScreenOnDoneNavigationAction> {
            NewCardSuccessScreenOnDoneNavigationActionImpl(cardsTabNavController())
        }
        factory<CardDetailsScreenNavigateUpAction> {
            CardDetailsScreenNavigateUpActionImpl(cardsTabNavController())
        }
    }
}

internal class CardsModuleScope internal constructor() {
    /**
     * The definition for the [CardsManagementConfiguration] to be used within the scope.
     */
    lateinit var journeyConfiguration: Definition<CardsManagementConfiguration>

    /**
     * The definition for the [CardsUseCase] to be used within the scope.
     */
    lateinit var cardsUseCase: Definition<CardsUseCase>

    /**
     * The definition for the [ChangePinUseCase] to be used within the scope.
     */
    lateinit var changePinUseCase: Definition<ChangePinUseCase>

    /**
     * The definition for the [TravelNoticeUseCase] to be used within the scope.
     */
    lateinit var travelNoticeUseCase: Definition<TravelNoticeUseCase>

    /**
     * The definition for the [UserUseCase] to be used within the scope.
     */
    lateinit var cardsUserManagerUseCase: Definition<UserUseCase>

    /**
     * The definition for the [CardProductsUseCase] to be used within the scope.
     */
    lateinit var cardProductsUseCase: Definition<CardProductsUseCase>

    /**
     * The definition for the [CardsNavControllerProvider] to be used within the scope.
     */
    lateinit var cardsNavControllerProvider: Definition<CardsNavControllerProvider>
}

internal fun cardsModule(): Module = module {
    cardsModule {
        journeyConfiguration = { getCardsManagementConfiguration() }
        cardsUseCase = {
            CardsUseCaseImpl(
                client = get<CardsApi>()
            )
        }
        changePinUseCase = {
            ChangePinUseCaseImpl(
                client = get<CardsApi>()
            )
        }
        travelNoticeUseCase = {
            TravelNoticeUseCaseImpl(
                client = get<TravelNoticesApi>()
            )
        }
        cardsUserManagerUseCase = {
            UserUseCaseImpl(
                userManagerClient = get()
            )
        }
        cardProductsUseCase = {
            CardProductsUseCaseImpl(
                client = get<CardProductsApi>()
            )
        }
        cardsNavControllerProvider = {
            CardsNavControllerProvider {
                cardsTabNavController()
            }
        }
    }
}

private fun Scope.cardsTabNavController(): NavController {
    return when {
        isFromPush() -> get<AppRouting>().getNavController()
        else -> get { parametersOf(1) }
    } ?: get { parametersOf(1) }
}

private fun Scope.isFromDashboard() =
    (get<DashboardRouting>().getNavController()?.isFragmentInBackStack(R.id.cards) == true)

private fun Scope.isFromPush() =
    (get<AppRouting>().getNavController().isFragmentInBackStack(R.id.cards))