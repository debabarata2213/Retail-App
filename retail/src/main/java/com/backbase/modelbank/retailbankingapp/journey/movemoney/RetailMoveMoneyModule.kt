/*
 * Created by Backbase R&D B.V. on 11/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.movemoney

import android.app.Application
import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.app.apiRoot
import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.clients.arrangementmanagerapiv2.api.ArrangementsApi
import com.backbase.android.client.gen2.arrangementclient2.api.ProductSummaryApi as OldProductSummaryApi
import com.backbase.android.clients.arrangementmanagerapiv2.api.ProductSummaryApi
import com.backbase.android.clients.beneficiaryvalidationapiv2.api.BeneficiaryValidationApi
import com.backbase.android.clients.contactmanagerapiv2.api.ContactsApi as ContactsApiV2
import com.backbase.android.clients.paymentordera2aapiv1.api.A2aClientApi
import com.backbase.android.clients.paymentorderapiv3.api.PaymentOrdersApi
import com.backbase.android.retail.journey.more.MenuItem
import com.backbase.android.retail.journey.more.MenuSection
import com.backbase.android.retail.journey.more.MoreConfiguration
import com.backbase.android.retail.journey.more.MoreJourney
import com.backbase.android.retail.journey.more.MoreJourneyScope
import com.backbase.android.retail.journey.more.MoreMenuInstanceId
import com.backbase.android.retail.journey.more.MoreRouter
import com.backbase.android.retail.journey.more.OnActionComplete
import com.backbase.android.retail.journey.payments.EditPaymentCompleteNavigationAction
import com.backbase.android.retail.journey.payments.ExternalPaymentAccountsServiceUseCase
import com.backbase.android.retail.journey.payments.PaymentAccountsUseCase
import com.backbase.android.retail.journey.payments.PaymentContactsUseCase
import com.backbase.android.retail.journey.payments.PaymentJourney
import com.backbase.android.retail.journey.payments.PaymentJourneyConfiguration
import com.backbase.android.retail.journey.payments.PaymentJourneyMode
import com.backbase.android.retail.journey.payments.PaymentJourneyScope
import com.backbase.android.retail.journey.payments.PaymentJourneyType
import com.backbase.android.retail.journey.payments.PaymentRouter
import com.backbase.android.retail.journey.payments.PaymentUseCase
import com.backbase.android.retail.journey.payments.PaymentUserInfoUseCase
import com.backbase.android.retail.journey.payments.RecipientPaymentPartyValidationUseCase
import com.backbase.android.retail.journey.payments.buildUpon
import com.backbase.android.retail.journey.payments.configuration.LoanAccountBalanceType
import com.backbase.android.retail.journey.payments.configuration.a2aPaymentConfiguration
import com.backbase.android.retail.journey.payments.configuration.buildUpon
import com.backbase.android.retail.journey.payments.configuration.familyAllowancePaymentConfiguration
import com.backbase.android.retail.journey.payments.configuration.familyTransferAddPaymentConfiguration
import com.backbase.android.retail.journey.payments.configuration.familyTransferWithdrawPaymentConfiguration
import com.backbase.android.retail.journey.payments.configuration.loanAdvanceConfiguration
import com.backbase.android.retail.journey.payments.configuration.loanPaymentConfiguration
import com.backbase.android.retail.journey.payments.configuration.m2mPaymentConfiguration
import com.backbase.android.retail.journey.payments.configuration.p2pPaymentConfiguration
import com.backbase.android.retail.journey.payments.gen2_beneficiary_validation_client_2.BeneficiaryValidationClient2UseCase
import com.backbase.android.retail.journey.payments.gen2_paymentorder_client_3.PaymentOrderClient3PaymentServiceUseCase
import com.backbase.android.retail.journey.payments.gen_arrangements_client_2.ArrangementsClient2PaymentAccountsUseCase
import com.backbase.android.retail.journey.payments.gen_contactmanager_client_2.ContactManagerClient2PaymentContactsUseCase
import com.backbase.android.retail.journey.payments.gen_paymentordera2a_client_1.PaymentOrderA2AClient1ServiceUseCase
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsActivityToDetailsNavigationAction
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsAppConfiguration
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsDetailsOnCancelNavigationAction
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsDetailsToActivityNavigationAction
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsEditPaymentNavigationAction
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsJourney
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsJourneyScope
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsUseCase
import com.backbase.android.retail.journey.payments.upcoming.gen2_paymentorder_client_3.PaymentOrderClient3UpcomingPaymentsServiceUseCase
import com.backbase.deferredresources.DeferredColor
import com.backbase.deferredresources.DeferredDimension
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.deposits.DEPOSITS_MENU_INSTANCE_ID
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI
import com.backbase.android.design.R as DesignSystem
import com.backbase.android.client.gen2.paymentorderclient3.api.PaymentOrdersApi as OldPaymentOrdersApi

internal val MOVE_MONEY_INSTANCE_ID = MoreMenuInstanceId.Custom("retail-app-move-money")

/**
 * Configures and registers dependencies for the module for the [PaymentJourney] and [UpcomingPaymentsJourney].
 *
 * This function sets up the dependencies required for the payment related journeys within a Koin [Module].
 * It allows you to provide custom implementations for the
 * use cases, configurations, and routers, through a lambda block that initializes
 * the [MoveMoneyDependenciesScope].
 *
 * Example usage:
 * ```
 * moveMoneyModule {
 *         moveMoneyConfiguration = {
 *             MoreConfiguration {
 *                 ...
 *             }
 *         }
 *         paymentJourneyConfiguration = {
 *             a2aPaymentConfiguration()
 *         }
 *         p2pPaymentJourneyConfiguration = {
 *             p2pPaymentConfiguration()
 *         }
 *         m2mPaymentJourneyConfiguration = {
 *             m2mPaymentConfiguration()
 *         }
 *         loanPaymentJourneyConfiguration = {
 *             loanPaymentConfiguration()
 *         }
 *         loanAdvancePaymentJourneyConfiguration = {
 *             loanAdvanceConfiguration()
 *         }
 *         paymentUseCase = {
 *             PaymentOrderClient3PaymentServiceUseCase(
 *                 paymentOrdersApi = get<PaymentOrdersApi>()
 *             )
 *         }
 *         paymentAccountsUseCase = {
 *             ArrangementsClient2PaymentAccountsUseCase(
 *                 productSummaryApiV2 = get(),
 *                 arrangementsApi = get<ArrangementsApi>()
 *             )
 *         }
 *         externalPaymentAccountsServiceUseCase = {
 *             PaymentOrderA2AClient1ServiceUseCase(
 *                 a2aClientApi = get<A2aClientApi>()
 *             )
 *         }
 *         paymentContactsUseCase = {
 *             ContactManagerClient2PaymentContactsUseCase(
 *                 contactsApi = get<ContactsApi>()
 *             )
 *         }
 *         paymentRecipientPaymentPartyValidationUseCase = {
 *             BeneficiaryValidationClient2UseCase(
 *                 beneficiaryValidationApi = get()
 *             )
 *         }
 *         upcomingPaymentsAppConfiguration = {
 *             UpcomingPaymentsAppConfiguration {}
 *         }
 *         upcomingPaymentsUseCase = {
 *             PaymentOrderClient3UpcomingPaymentsServiceUseCase(
 *                 paymentOrdersApi = get<PaymentOrdersApi>()
 *             )
 *         }
 *         moveMoneyRouter = {
 *             MoveMoneyRouter(get())
 *         }
 *         paymentRouter = {
 *             RetailPaymentRouter(get())
 *         }
 *     }
 * ```
 *
 * @param block A lambda with [MoveMoneyDependenciesScope] as its receiver to configure
 *              custom definitions for Payment and UpcomingPayments journeys' dependencies.
 */
internal fun Module.moveMoneyModule(block: MoveMoneyDependenciesScope.() -> Unit) {
    val dependencies = MoveMoneyDependenciesScope().apply(block)

    scope<MoreJourneyScope> {
        scoped(MOVE_MONEY_INSTANCE_ID, definition = dependencies.moveMoneyConfiguration)
        scoped(MOVE_MONEY_INSTANCE_ID, definition = dependencies.moveMoneyRouter)
    }

    scope<PaymentJourneyScope> {
        scoped {
            OldPaymentOrdersApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI.create("${apiRoot()}/payment-order-service"),
                provider = get(),
                backbase = get()
            )
        }
        scoped {
            PaymentOrdersApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI.create("${apiRoot()}/payment-order-service"),
                provider = get(),
                backbase = get()
            )
        }
        scoped {
            A2aClientApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI.create("${apiRoot()}/payment-order-a2a"),
                provider = get(),
                backbase = get()
            )
        }
        scoped {
            ContactsApiV2(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI.create("${apiRoot()}/contact-manager"),
                provider = get(),
                backbase = get(),
            )
        }
        scoped {
            ArrangementsApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI.create("${apiRoot()}/arrangement-manager"),
                provider = get(),
                backbase = get()
            )
        }
        scoped {
            ProductSummaryApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI.create("${apiRoot()}/arrangement-manager"),
                provider = get(),
                backbase = get()
            )
        }

        scoped {
            BeneficiaryValidationApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI("${apiRoot()}/beneficiary-validation-service"),
                provider = get(),
                backbase = get()
            )
        }

        scoped(
            qualifier = PaymentJourneyType.A2A,
            definition = dependencies.paymentJourneyConfiguration
        )
        scoped(
            qualifier = PaymentJourneyType.P2P,
            definition = dependencies.p2pPaymentJourneyConfiguration
        )
        scoped(
            qualifier = PaymentJourneyType.M2M,
            definition = dependencies.m2mPaymentJourneyConfiguration
        )
        scoped(
            qualifier = PaymentJourneyType.Loan,
            definition = dependencies.loanPaymentJourneyConfiguration
        )
        scoped(
            qualifier = PaymentJourneyType.LoanAdvance,
            definition = dependencies.loanAdvancePaymentJourneyConfiguration
        )

        scoped(
            qualifier = PaymentJourneyType.FamilyTransfer(type = PaymentJourneyType.FamilyTransfer.TransferType.ADD_MONEY),
            definition = dependencies.familyTransferAddMoneyJourneyConfiguration
        )

        scoped(
            qualifier = PaymentJourneyType.FamilyTransfer(type = PaymentJourneyType.FamilyTransfer.TransferType.WITHDRAW_MONEY),
            definition = dependencies.familyTransferWithdrawMoneyJourneyConfiguration
        )

        scoped(
            qualifier = PaymentJourneyType.FamilyAllowance,
            definition = dependencies.familyAllowanceJourneyConfiguration
        )

        scoped(definition = dependencies.paymentUseCase)
        scoped(definition = dependencies.paymentAccountsUseCase)
        scoped(definition = dependencies.externalPaymentAccountsServiceUseCase)
        scoped(definition = dependencies.paymentContactsUseCase)
        scoped(
            definition = dependencies.paymentRecipientPaymentPartyValidationUseCase,
            qualifier = PaymentJourneyType.M2M
        )
        scoped(definition = dependencies.paymentRouter)
        scoped(definition = dependencies.paymentUserInfoUseCase)
        scoped(definition = dependencies.editPaymentCompleteNavigationAction)
    }

    scope<UpcomingPaymentsJourneyScope> {
        scoped {
            PaymentOrdersApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = URI("${apiRoot()}/payment-order-service"),
                provider = get(),
                backbase = get()
            )
        }

        scoped(definition = dependencies.upcomingPaymentsAppConfiguration)
        scoped(definition = dependencies.upcomingPaymentsUseCase)
        scoped(definition = dependencies.upcomingPaymentActivityToDetailsNavigationAction)
        scoped(definition = dependencies.upcomingPaymentsDetailsOnCancelNavigationAction)
        scoped(definition = dependencies.upcomingPaymentsDetailsToActivityNavigationAction)
        scoped(definition = dependencies.upcomingPaymentsEditPaymentNavigationAction)
    }

    // added to fetch product summary required for Family Allowance feature.
    single {
        OldProductSummaryApi(
            context = get<Application>(),
            moshi = get(),
            parser = get(),
            serverUri = URI.create("${apiRoot()}/arrangement-manager"),
            provider = get(),
            backbase = get()
        )
    }
}

internal fun moveMoneyModule(allowedFeatures: Set<UserEntitlementFeature>): Module = module {
    moveMoneyModule {
        moveMoneyConfiguration = {
            MoreConfiguration {
                screenTitle = DeferredText.Constant("")
                contentDescription =
                    DeferredText.Resource(R.string.usApp_moveMoney_contentDescription)
                sections = mutableListOf<MenuSection>().apply {
                    addSectionIfAllowed(
                        allowedFeatures = allowedFeatures,
                        feature = DefaultsUserEntitlementFeature.MAKE_TRANSFER,
                        menuItems = listOf(
                            MenuSection(
                                listOf(makeTransferItem),
                                topMargin = DeferredDimension.Attribute(DesignSystem.attr.spacerMedium)
                            ),
                            MenuSection(listOf(sendMoneyToSomeoneItem)),
                            MenuSection(listOf(m2mTransfer))
                        )
                    )

                    addSectionIfAllowed(
                        allowedFeatures = allowedFeatures,
                        feature = DefaultsUserEntitlementFeature.BILL_PAY_SSO,
                        menuItems = listOf(MenuSection(listOf(billPaySsoItem)))
                    )

                    addSectionIfAllowed(
                        allowedFeatures = allowedFeatures,
                        feature = DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE,
                        menuItems = listOf(MenuSection(listOf(depositsMenuItem)))
                    )
                }
            }
        }
        paymentJourneyConfiguration = {
            a2aPaymentConfiguration()
        }
        p2pPaymentJourneyConfiguration = {
            p2pPaymentConfiguration()
        }
        m2mPaymentJourneyConfiguration = {
            m2mPaymentConfiguration(getOrNull<PaymentJourneyMode>() == PaymentJourneyMode.Edit)
        }
        loanPaymentJourneyConfiguration = {
            loanPaymentConfiguration()
        }
        loanAdvancePaymentJourneyConfiguration = {
            // we need the ootb config for existing settings that we don't want to override or reset
            val ootbConfig = loanAdvanceConfiguration()
            val ootbPaymentPartyBalanceConfigurationProvider =
                ootbConfig.paymentPartyBalanceConfiguration
            ootbConfig.buildUpon {
                this.paymentPartyBalanceConfiguration = { paymentPartyRole, paymentParty ->
                    ootbPaymentPartyBalanceConfigurationProvider.invoke(
                        paymentPartyRole,
                        paymentParty
                    ).buildUpon {
                        this.loanAccountBalanceType = LoanAccountBalanceType.AvailableBalance()
                    }
                }
            }
        }
        paymentUseCase = {
            PaymentOrderClient3PaymentServiceUseCase(
                paymentOrdersApi = get<PaymentOrdersApi>()
            )
        }
        paymentAccountsUseCase = {
            ArrangementsClient2PaymentAccountsUseCase(
                productSummaryApiV2 = get<ProductSummaryApi>(),
                arrangementsApi = get<ArrangementsApi>()
            )
        }
        externalPaymentAccountsServiceUseCase = {
            PaymentOrderA2AClient1ServiceUseCase(
                a2aClientApi = get<A2aClientApi>()
            )
        }
        paymentContactsUseCase = {
            ContactManagerClient2PaymentContactsUseCase(
                contactsApi = get<ContactsApiV2>()
            )
        }
        paymentRecipientPaymentPartyValidationUseCase = {
            BeneficiaryValidationClient2UseCase(
                beneficiaryValidationApi = get<BeneficiaryValidationApi>()
            )
        }
        upcomingPaymentsAppConfiguration = {
            UpcomingPaymentsAppConfiguration {}
        }
        upcomingPaymentsUseCase = {
            PaymentOrderClient3UpcomingPaymentsServiceUseCase(
                paymentOrdersApi = get<PaymentOrdersApi>()
            )
        }
        upcomingPaymentActivityToDetailsNavigationAction = {
            RetailUpcomingPaymentActivityToDetailsNavigationAction(get<AppRouting>())
        }
        upcomingPaymentsDetailsOnCancelNavigationAction = {
            RetailUpcomingPaymentDetailsOnCancelNavigationAction(get<AppRouting>())
        }
        upcomingPaymentsDetailsToActivityNavigationAction = {
            RetailUpcomingPaymentDetailsToActivityNavigationAction(get<AppRouting>())
        }
        upcomingPaymentsEditPaymentNavigationAction = {
            RetailUpcomingPaymentEditPaymentNavigationAction(get<AppRouting>())
        }
        moveMoneyRouter = {
            MoveMoneyRouter(get<AppRouting>())
        }
        paymentRouter = {
            RetailPaymentRouter(get<AppRouting>())
        }
        familyTransferAddMoneyJourneyConfiguration = {
            familyTransferAddPaymentConfiguration()
        }
        familyTransferWithdrawMoneyJourneyConfiguration = {
            familyTransferWithdrawPaymentConfiguration()
        }
        familyAllowanceJourneyConfiguration = {
            familyAllowancePaymentConfiguration()
        }
        paymentUserInfoUseCase = {
            PaymentUserInfoUseCaseImpl()
        }
        editPaymentCompleteNavigationAction = {
            RetailEditPaymentCompleteNavigationAction(get<AppRouting>())
        }
    }
}

/**
 * A scope class used to define dependencies for the MoveMoneyHub module.
 *
 * This class allows you to specify the providers for the configuration and usecase
 * required by the MoveMoneyHub feature.
 */
internal class MoveMoneyDependenciesScope internal constructor() {

    /**
     * The definition for the MoveMoneyHub to be used within the scope.
     */
    lateinit var moveMoneyConfiguration: Definition<MoreConfiguration>

    /**
     * The definition for the [PaymentJourneyConfiguration] to be used within the scope.
     * Defaults to `OOTBPaymentConfigurations.a2aPaymentConfiguration()`.
     */
    lateinit var paymentJourneyConfiguration: Definition<PaymentJourneyConfiguration>

    /**
     * The definition for the [PaymentJourneyConfiguration] to be used for p2p payments.
     * Defaults to `OOTBPaymentConfigurations.p2pPaymentConfiguration()`.
     */
    lateinit var p2pPaymentJourneyConfiguration: Definition<PaymentJourneyConfiguration>

    /**
     * The definition for the [PaymentJourneyConfiguration] to be used for m2m payments.
     * Defaults to `OOTBPaymentConfigurations.m2mPaymentConfiguration()`.
     */
    lateinit var m2mPaymentJourneyConfiguration: Definition<PaymentJourneyConfiguration>

    /**
     * The definition for the [PaymentJourneyConfiguration] to be used for loan payments.
     * Defaults to `OOTBPaymentConfigurations.loanPaymentConfiguration()`.
     */
    lateinit var loanPaymentJourneyConfiguration: Definition<PaymentJourneyConfiguration>

    /**
     * The definition for the [PaymentJourneyConfiguration] to be used for loan advance payments.
     * Defaults to `OOTBPaymentConfigurations.loanAdvanceConfiguration()`.
     */
    lateinit var loanAdvancePaymentJourneyConfiguration: Definition<PaymentJourneyConfiguration>

    /**
     * The definition for the [PaymentUseCase] to be used within the scope.
     */
    lateinit var paymentUseCase: Definition<PaymentUseCase>

    /**
     * The definition for the [PaymentAccountsUseCase] to be used within the scope.
     */
    lateinit var paymentAccountsUseCase: Definition<PaymentAccountsUseCase>

    /**
     * The definition for the [ExternalPaymentAccountsServiceUseCase] to be used within the scope.
     */
    lateinit var externalPaymentAccountsServiceUseCase: Definition<ExternalPaymentAccountsServiceUseCase>

    /**
     * The definition for the [PaymentContactsUseCase] to be used within the scope.
     */
    lateinit var paymentContactsUseCase: Definition<PaymentContactsUseCase>

    /**
     * The definition for the [RecipientPaymentPartyValidationUseCase] to be used within the scope.
     */
    lateinit var paymentRecipientPaymentPartyValidationUseCase: Definition<RecipientPaymentPartyValidationUseCase>

    /**
     * The definition for the [UpcomingPaymentsJourney] to be used within the scope.
     */
    lateinit var upcomingPaymentsAppConfiguration: Definition<UpcomingPaymentsAppConfiguration>

    /**
     * The definition for the [UpcomingPaymentsUseCase] to be used within the scope.
     */
    lateinit var upcomingPaymentsUseCase: Definition<UpcomingPaymentsUseCase>

    /**
     * The definition for the [UpcomingPaymentsActivityToDetailsNavigationAction] to be used for the MoveMoney related actions .
     */
    lateinit var upcomingPaymentActivityToDetailsNavigationAction: Definition<UpcomingPaymentsActivityToDetailsNavigationAction>

    /**
     * The definition for the [UpcomingPaymentsDetailsOnCancelNavigationAction] to be used for the MoveMoney related actions .
     */
    lateinit var upcomingPaymentsDetailsOnCancelNavigationAction: Definition<UpcomingPaymentsDetailsOnCancelNavigationAction>

    /**
     * The definition for the [UpcomingPaymentsDetailsToActivityNavigationAction] to be used for the MoveMoney related actions .
     */
    lateinit var upcomingPaymentsDetailsToActivityNavigationAction: Definition<UpcomingPaymentsDetailsToActivityNavigationAction>

    /**
     * The definition for the [UpcomingPaymentsEditPaymentNavigationAction] to be used for the MoveMoney related actions .
     */
    lateinit var upcomingPaymentsEditPaymentNavigationAction: Definition<UpcomingPaymentsEditPaymentNavigationAction>

    /**
     * The definition for the [MoreRouter] to be used for the MoveMoney related actions .
     */
    lateinit var moveMoneyRouter: Definition<MoreRouter>

    /**
     * The definition for the [PaymentRouter] to be used for the [PaymentJourney] related actions .
     */
    lateinit var paymentRouter: Definition<PaymentRouter>

    /**
     * The definition for the [PaymentJourneyConfiguration] to be used for family transfer add payments.
     * Defaults to `OOTBFamilyTransferConfigurations.familyTransferAddPaymentConfiguration()`.
     */
    lateinit var familyTransferAddMoneyJourneyConfiguration: Definition<PaymentJourneyConfiguration>

    /**
     * The definition for the [PaymentJourneyConfiguration] to be used for family transfer withdraw payments.
     * Defaults to `OOTBFamilyTransferConfigurations.familyTransferWithdrawPaymentConfiguration()`.
     */
    lateinit var familyTransferWithdrawMoneyJourneyConfiguration: Definition<PaymentJourneyConfiguration>

    /**
     * The definition for the [PaymentJourneyConfiguration] to be used for family allowance payments.
     * Defaults to `OOTBPaymentConfigurations.familyAllowancePaymentConfiguration()`.
     */
    lateinit var familyAllowanceJourneyConfiguration: Definition<PaymentJourneyConfiguration>

    /**
     * The definition for the [PaymentUserInfoUseCase] to be used within the scope.
     */
    lateinit var paymentUserInfoUseCase: Definition<PaymentUserInfoUseCase>

    /**
     * The definition for the [EditPaymentCompleteNavigationAction] to be used within the scope.
     */
    lateinit var editPaymentCompleteNavigationAction: Definition<EditPaymentCompleteNavigationAction>
}

internal val makeTransferItem = MenuItem(
    title = DeferredText.Resource(R.string.usApp_moveMoney_item_makeATransfer_title),
    subtitle = DeferredText.Resource(R.string.usApp_moveMoney_item_makeATransfer_subtitle),
    icon = DeferredDrawable.Resource(DesignSystem.drawable.backbase_ic_compare_arrows),
) {
    OnActionComplete.NavigateTo(
        R.id.action_mainScreen_to_paymentsJourney, bundleOf(
            PaymentJourney.PAYMENT_JOURNEY_TYPE to PaymentJourneyType.A2A
        )
    )
}

internal val sendMoneyToSomeoneItem = MenuItem(
    title = DeferredText.Resource(R.string.usApp_moveMoney_item_sendMoneyToSomeone_title),
    subtitle = DeferredText.Resource(R.string.usApp_moveMoney_item_sendMoneyToSomeone_subtitle),
    icon = DeferredDrawable.Resource(DesignSystem.drawable.backbase_ic_person_outline) {
        setTint(DeferredColor.Attribute(DesignSystem.attr.colorOnBackgroundBrandSubtle).resolve(it))
    },
    iconBackgroundColor = DeferredColor.Attribute(DesignSystem.attr.colorBackgroundBrandSubtle)
) {
    OnActionComplete.NavigateTo(
        R.id.action_mainScreen_to_paymentsJourney, bundleOf(
            PaymentJourney.PAYMENT_JOURNEY_TYPE to PaymentJourneyType.P2P
        )
    )
}

internal val m2mTransfer = MenuItem(
    title = DeferredText.Resource(R.string.usApp_moveMoney_item_sendMoneyToMember_title),
    subtitle = DeferredText.Resource(R.string.usApp_moveMoney_item_sendMoneyToMember_subtitle),
    icon = DeferredDrawable.Resource(DesignSystem.drawable.backbase_ic_account_box) {
        setTint(DeferredColor.Attribute(DesignSystem.attr.colorOnBackgroundBrandSubtle).resolve(it))
    },
    iconBackgroundColor = DeferredColor.Attribute(DesignSystem.attr.colorBackgroundBrandSubtle)
) {
    OnActionComplete.NavigateTo(
        R.id.action_mainScreen_to_paymentsJourney, bundleOf(
            PaymentJourney.PAYMENT_JOURNEY_TYPE to PaymentJourneyType.M2M
        )
    )
}

internal val billPaySsoItem = MenuItem(
    title = DeferredText.Resource(R.string.usApp_moveMoney_item_billPaySso_title),
    subtitle = null,
    icon = DeferredDrawable.Resource(DesignSystem.drawable.backbase_ic_request_quote) {
        setTint(DeferredColor.Attribute(DesignSystem.attr.colorOnBackgroundBrandSubtle).resolve(it))
    },
    iconBackgroundColor = DeferredColor.Attribute(DesignSystem.attr.colorBackgroundBrandSubtle)
) {
    OnActionComplete.NavigateTo(R.id.action_mainScreen_to_billPaySsoJourney)
}

internal val depositsMenuItem = MenuItem(
    title = DeferredText.Resource(R.string.usApp_moreMenu_item_remote_deposits_title),
    subtitle = null,
    icon = DeferredDrawable.Resource(DesignSystem.drawable.backbase_ic_money) {
        setTint(DeferredColor.Attribute(DesignSystem.attr.colorOnBackgroundBrandSubtle).resolve(it))
    },
    actionBlock = suspend {
        OnActionComplete.NavigateTo(
            R.id.action_global_to_depositsMenu, bundleOf(
                MoreJourney.INSTANCE_ID to DEPOSITS_MENU_INSTANCE_ID,
            )
        )
    }
)

private fun MutableList<MenuSection>.addSectionIfAllowed(
    allowedFeatures: Set<UserEntitlementFeature>,
    feature: UserEntitlementFeature,
    menuItems: List<MenuSection>
) {
    if (allowedFeatures.contains(feature)) {
        addAll(menuItems)
    }
}
