/*
* Created by Backbase R&D B.V. on 21/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.cards

import android.app.Application
import com.backbase.android.app.AppRouting
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.cardmanagerapiv2.api.CardProductsApi
import com.backbase.android.clients.cardmanagerapiv2.api.CardsApi
import com.backbase.android.clients.cardmanagerapiv2.api.TravelNoticesApi
import com.backbase.android.clients.cardmanagerwalletapiv1.api.WalletApi
import com.backbase.android.clients.usermanagerapiv2.api.UserProfileManagementApi
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementConfiguration
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourneyScope
import com.backbase.android.retail.journey.cardsmanagement.CardsNavControllerProvider
import com.backbase.android.retail.journey.cardsmanagement.activatecard.success.ActivateCardSuccessScreenOnDoneNavigationAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenConfigurationBuilder
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnChangePinAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnReplaceCardSelectReasonAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnRequestPinAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnSpendingLimitAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnViewCardNumberAndCvvAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnViewCardPinAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateOnViewPushCardToWalletSuccessAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenNavigateUpAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenOnGetNewCardAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenOnInlineAlertButtonAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenOnTravelNoticeAction
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsUiDataMapper
import com.backbase.android.retail.journey.cardsmanagement.entrust_wallet_use_case.EntrustWalletUseCase
import com.backbase.android.retail.journey.cardsmanagement.gen_2_cards_client_2_card_products_use_case.CardProductsUseCaseImpl
import com.backbase.android.retail.journey.cardsmanagement.gen_cards_client_2_travel_notice_use_case.TravelNoticeUseCaseImpl
import com.backbase.android.retail.journey.cardsmanagement.gen_cards_client_2_use_case.CardsUseCaseImpl
import com.backbase.android.retail.journey.cardsmanagement.gen_cards_client_2_use_case.ChangePinUseCaseImpl
import com.backbase.android.retail.journey.cardsmanagement.gen_usermanager_client_2_user_use_case.UserUseCaseImpl
import com.backbase.android.retail.journey.cardsmanagement.newcard.success.NewCardSuccessScreenOnDoneNavigationAction
import com.backbase.android.retail.journey.cardsmanagement.replacecard.success.ReplaceCardSuccessScreenDoneNavigationAction
import com.backbase.android.retail.journey.cardsmanagement.success.ChangePinSuccessScreenNavigateToCardDetails
import com.backbase.android.retail.journey.cardsmanagement.success.PushCardToWalletSuccessScreenNavigateToCardDetails
import com.backbase.android.retail.journey.cardsmanagement.success.RequestPinSuccessScreenOnNextNavigationAction
import com.backbase.android.retail.journey.cardsmanagement.tile.CardsTileToCardDetailsAction
import com.backbase.android.retail.journey.cardsmanagement.tile.CardsTileToOrderNewCardAction
import com.backbase.android.retail.journey.cardsmanagement.travelnotice.visualization.TravelNoticeVisualizationScreenConfiguration
import com.backbase.android.retail.journey.cardsmanagement.usecase.CardProductsUseCase
import com.backbase.android.retail.journey.cardsmanagement.usecase.CardsUseCase
import com.backbase.android.retail.journey.cardsmanagement.usecase.ChangePinUseCase
import com.backbase.android.retail.journey.cardsmanagement.usecase.TravelNoticeUseCase
import com.backbase.android.retail.journey.cardsmanagement.usecase.UserUseCase
import com.backbase.deferredresources.DeferredBoolean
import com.backbase.modelbank.retailbankingapp.BuildConfig
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

internal fun Module.cardsManagementModule(block: RetailCardsManagementDependenciesScope.() -> Unit) {
    val dependenciesScope = RetailCardsManagementDependenciesScope().apply(block)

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

        scoped<CardsTileToCardDetailsAction> {
            CardsTileToCardDetailsActionImpl(get<AppRouting>())
        }
        scoped<CardsTileToOrderNewCardAction> {
            CardsTileToOrderNewCardActionImpl(get<AppRouting>())
        }
        scoped<CardDetailsScreenNavigateOnReplaceCardSelectReasonAction> {
            CardDetailsScreenNavigateOnReplaceCardSelectReasonActionImpl(get<AppRouting>())
        }
        scoped<CardDetailsScreenNavigateOnChangePinAction> {
            CardDetailsScreenNavigateOnChangePinActionImpl(get<AppRouting>())
        }
        scoped<CardDetailsScreenNavigateOnRequestPinAction> {
            CardDetailsScreenNavigateOnRequestPinActionImpl(get<AppRouting>())
        }
        scoped<CardDetailsScreenNavigateOnSpendingLimitAction> {
            CardDetailsScreenNavigateOnSpendingLimitActionImpl(get<AppRouting>())
        }
        scoped<CardDetailsScreenOnInlineAlertButtonAction> {
            CardDetailsScreenOnInlineAlertButtonActionImpl(get<AppRouting>())
        }
        scoped<CardDetailsScreenOnTravelNoticeAction> {
            CardDetailsScreenOnTravelNoticeActionImpl(get<AppRouting>())
        }
        scoped<CardDetailsScreenOnGetNewCardAction> {
            CardDetailsScreenOnGetNewCardActionImpl(get<AppRouting>())
        }
        scoped<CardDetailsScreenNavigateOnViewCardNumberAndCvvAction> {
            CardDetailsScreenNavigateOnViewCardNumberAndCvvActionImpl(get<AppRouting>())
        }
        scoped<CardDetailsScreenNavigateOnViewCardPinAction> {
            CardDetailsScreenNavigateOnViewCardPinActionImpl(get<AppRouting>())
        }
        scoped<CardDetailsScreenNavigateOnViewPushCardToWalletSuccessAction> {
            CardDetailsScreenNavigateOnViewPushCardToWalletSuccessActionImpl(get<AppRouting>())
        }
        scoped<ReplaceCardSuccessScreenDoneNavigationAction> {
            ReplaceCardSuccessScreenDoneNavigationActionImpl(get<AppRouting>())
        }
        scoped<ActivateCardSuccessScreenOnDoneNavigationAction> {
            ActivateCardSuccessScreenOnDoneNavigationActionImpl(get<AppRouting>())
        }
        scoped<ChangePinSuccessScreenNavigateToCardDetails> {
            ChangePinSuccessScreenNavigateToCardDetailsImpl(get<AppRouting>())
        }
        scoped<RequestPinSuccessScreenOnNextNavigationAction> {
            RequestPinSuccessScreenOnNextNavigationActionImpl(get<AppRouting>())
        }
        scoped<NewCardSuccessScreenOnDoneNavigationAction> {
            NewCardSuccessScreenOnDoneNavigationActionImpl(get<AppRouting>())
        }
        scoped<CardDetailsScreenNavigateUpAction> {
            CardDetailsScreenUpNavigationActionImpl(get<AppRouting>())
        }
        scoped<PushCardToWalletSuccessScreenNavigateToCardDetails> {
            PushCardToWalletSuccessScreenNavigateToCardDetailsImpl(get<AppRouting>())
        }
    }
}

internal fun cardsManagementModule(): Module = module {
    cardsManagementModule {
        journeyConfiguration = {
            getCardsManagementConfigurationForPrototype().apply {
                if (BuildConfig.FLAVOR == "1rtStg" || BuildConfig.FLAVOR == "1rtProd" || BuildConfig.FLAVOR == "1rtDev") {
                    walletUseCaseFactory = { activityComponent ->
                        EntrustWalletUseCase {
                            setActivity(activityComponent)
                            cardsWalletClient = CardsManagementJourneyScope.get().get()
                        }
                    }
                }
            }.build()
        }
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
                get<AppRouting>().getNavController()
            }
        }
    }
}

/**
 * A scope class used to define dependencies for the CardsManagement module.
 *
 * This class allows you to specify the providers for the configuration and usecase
 * required by the CardsManagement feature.
 */
internal class RetailCardsManagementDependenciesScope internal constructor() {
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
