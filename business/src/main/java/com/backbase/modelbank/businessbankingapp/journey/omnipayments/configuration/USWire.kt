package com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration

import android.content.Context
import com.airbnb.epoxy.EpoxyModel
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentReviewScreenTextProvider
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentReviewScreenTextProvider.toAddressString
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.formatAccountAmount
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.getBalanceViewDataNoLabel
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.ReviewWarningsBuilder.buildReviewWarnings
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.CountryResolver.buildCountryImageResolver
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.CountryResolver.buildCountryNameResolver
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.buildValidationResult
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.isNotZero
import com.backbase.android.business.journey.common.extensions.getDimensionFromAttr
import com.backbase.android.business.journey.common.extensions.navigateSafe
import com.backbase.android.business.journey.omnipayments.configuration.AccountFetchParameters
import com.backbase.android.business.journey.omnipayments.configuration.AccountFetchParameters.AccountType
import com.backbase.android.business.journey.omnipayments.configuration.AccountFetchParameters.BusinessFunction
import com.backbase.android.business.journey.omnipayments.configuration.AccountFetchParameters.Privilege
import com.backbase.android.business.journey.omnipayments.configuration.AccountFetchParameters.ResourceName
import com.backbase.android.business.journey.omnipayments.configuration.AccountListUiDataMapper
import com.backbase.android.business.journey.omnipayments.configuration.AccountMapper
import com.backbase.android.business.journey.omnipayments.configuration.AccountsListLayout
import com.backbase.android.business.journey.omnipayments.configuration.AccountsListTextConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.AddressInputPreviewConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.AddressInputPreviewTextConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.ContactListUiDataMapper
import com.backbase.android.business.journey.omnipayments.configuration.ContactsListImageConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.ContactsListLayout
import com.backbase.android.business.journey.omnipayments.configuration.ContactsListTextConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.InlineTextInputConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.OmniPaymentsConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.Payment
import com.backbase.android.business.journey.omnipayments.configuration.PaymentReviewLayout
import com.backbase.android.business.journey.omnipayments.configuration.PaymentReviewTextConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.ProofOfPaymentLayout
import com.backbase.android.business.journey.omnipayments.configuration.RoutingInputPreviewTextConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.SanctionedEntriesPickerTextConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.SanctionedEntryPickerConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.ScheduleInputAnalyticsConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.ScheduleInputPreviewTextConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.StackLayout
import com.backbase.android.business.journey.omnipayments.configuration.StackLayoutTextConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.Step
import com.backbase.android.business.journey.omnipayments.configuration.Steps
import com.backbase.android.business.journey.omnipayments.configuration.TextInputPreviewTextConfiguration
import com.backbase.android.business.journey.omnipayments.helper.StringHelper
import com.backbase.android.business.journey.omnipayments.model.OmniPayment
import com.backbase.android.business.journey.omnipayments.model.OmniPaymentResult
import com.backbase.android.business.journey.omnipayments.model.OmniPaymentResultV2
import com.backbase.android.business.journey.omnipayments.model.PaymentAccount
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.CREATE_BENEFICIARY
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.EDIT_BENEFICIARY
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.PAYMENT_REVIEW
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.SELECT_BENEFICIARY
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.SELECT_ORIGINATOR
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.TRANSFER_DETAILS
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.ViewComponent.ADDRESS
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.ViewComponent.BANK_ADDRESS
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.ViewComponent.CORRESPONDENT_BANK_ADDRESS
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.ViewComponent.MESSAGE_TO_PAYEE
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.ViewComponent.MESSAGE_TO_PAYEE_BANK
import com.backbase.android.business.journey.omnipayments.model.ViewMargin
import com.backbase.android.business.journey.omnipayments.model.paymentoption.ExecutionTime
import com.backbase.android.business.journey.omnipayments.model.paymentoption.InstructionPriority
import com.backbase.android.business.journey.omnipayments.model.paymentoption.PriorityOption
import com.backbase.android.business.journey.omnipayments.model.paymentoption.Schedule
import com.backbase.android.business.journey.omnipayments.model.usecase.AccountInformation
import com.backbase.android.business.journey.omnipayments.model.usecase.Contact
import com.backbase.android.business.journey.omnipayments.model.usecase.ProductSummary
import com.backbase.android.business.journey.omnipayments.model.usecase.SchemeNames
import com.backbase.android.business.journey.omnipayments.model.usecase.response.PostValidatePaymentOrdersResponse
import com.backbase.android.business.journey.omnipayments.util.FormatterUtil
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.AddressInputPreview_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.AmountView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.CenterTextView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.HorizontalTitleSubtitlePreviewView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.InlineTextInputV2_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.SeparatorView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.TextView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.TransferAccountPreviewView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.TransferAccountReviewView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.TransferRoutingInputPreviewView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.TransferScheduleInputPreviewView
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.TransferScheduleInputPreviewView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.TransferTextInputPreviewView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.TransferTitleSubtitlePreviewView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.viewdata.FromAccountViewData
import com.backbase.android.retail.feature_filter.entitlements.UserEntitlement
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredFormattedString
import com.backbase.deferredresources.DeferredPlurals
import com.backbase.deferredresources.DeferredText
import com.backbase.deferredresources.DeferredTextArray
import com.backbase.deferredresources.text.resolveToString
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PayloadBuilder
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.clearPaymentDetailsData
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.clearPaymentRoutingData
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.insufficientFundsValidator
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.saveTransferToAccountInitialCurrency
import java.util.*
import com.backbase.android.business.journey.omnipayments.R as OmniPaymentsR

/**
 * Created by Backbase R&D B.V on 03/11/2020.
 * US Domestic wire payments configurations
 */
object USWire {
    private const val DEFAULT_COUNTRY_CODE = "US"
    private const val PAYMENT_CURRENCY = "USD"
    private const val PAYMENT_TYPE = "US_DOMESTIC_WIRE"

    /** Balance configuration start **/

    private val accountToBalanceViewDataMapping = { context : Context, productSummary : ProductSummary ->
        val balances: ArrayList<AccountListUiDataMapper.BalanceViewData> = ArrayList()
        getBalanceViewDataNoLabel(context, productSummary.availableBalance, productSummary.currency)?.let { balances.add(it) }
        balances
    }

    private val accountToBalanceMapping = { productSummary : ProductSummary ->
        PaymentTypesUtils.getAvailableBalance(productSummary)
    }

    private val availableFundsLabel = { context : Context, omniPayment : OmniPayment ->
        val fromAccountOrigin = omniPayment.fromAccount.originObject

        if(fromAccountOrigin != null && fromAccountOrigin is ProductSummary) {
            val balanceViewData = accountToBalanceViewDataMapping(context, fromAccountOrigin).firstOrNull()
            balanceViewData?.let {
                balanceViewData.balanceLabel?.let {
                    "${balanceViewData.balanceLabel} ${balanceViewData.balanceValue}"
                } ?: "Available ${balanceViewData.balanceValue}"
            } ?: ""
        } else ""
    }

    /** Balance configuration end **/

    val payment = Payment {
        icon = DeferredDrawable.Resource(OmniPaymentsR.drawable.ic_account_balance)
        title = DeferredText.Resource(R.string.business_omnipayments_payment_menu_us_domestic_wire)
        subtitle = DeferredText.Resource(R.string.business_omnipayments_payment_menu_us_domestic_wire_desc)
        routerName = "us_wire"
        configuration = OmniPaymentsConfiguration {
            navigationGraph = R.navigation.navigation_us_wire
            relatedEntitlements = listOf(
                UserEntitlement("Payments", "US Domestic Wire", "create")
            )
            steps = Steps {
                +Step {
                    id = R.id.fromAccount
                    analyticsLabel = { SELECT_ORIGINATOR }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_from_account_screen_title)
                    layoutBuilder = { _, _, _, _ ->
                        AccountsListLayout {
                            enableSearch = true

                            accountFetchParameters = AccountFetchParameters {
                                businessFunction = BusinessFunction.US_DOMESTIC_WIRE
                                resourceName = ResourceName.PAYMENTS
                                privilege = Privilege.CREATE
                                accountType = AccountType.DEBIT
                            }

                            text = AccountsListTextConfiguration {
                                searchHint = DeferredText.Resource(R.string.business_omnipayments_accounts_search_hint)
                            }

                            uiMapper = AccountListUiDataMapper {
                                subtitle = { model ->
                                    val formattedBban = FormatterUtil.getFormattedAccountNumber(
                                        model.bban,
                                        SchemeNames.BBAN
                                    )
                                    val abaNumber = model.bankBranchCode ?: ""
                                    StringHelper.joinNotEmptyOf(abaNumber,formattedBban, separator = " / ")
                                }
                                balances = accountToBalanceViewDataMapping
                            }

                            accountMapper = AccountMapper {
                                balances = accountToBalanceMapping
                            }
                        }
                    }
                    onComplete =
                        { _, navController, _, _, _ ->
                            navController.navigateSafe(R.id.action_fromAccount_to_transferTo)
                        }
                }
                +Step {
                    id = R.id.transferTo
                    analyticsLabel = { SELECT_BENEFICIARY }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_transfer_to_screen_title)
                    layoutBuilder = { context, fragmentManager, navController, omniPaymentModel ->
                        ContactsListLayout {
                            enableSearch = true
                            listButton = { isVisible, onClick ->
                                isVisible(true)
                                onClick {
                                    omniPaymentModel.toAccount = PaymentAccount()
                                    navController.navigateSafe(R.id.action_transferTo_to_newBeneficiary)
                                }
                            }
                            text = ContactsListTextConfiguration {
                                searchHint = DeferredText.Resource(R.string.business_omnipayments_beneficiaries_search_hint)
                                listButtonText = DeferredText.Resource(R.string.business_omnipayments_add_payee_button)
                            }
                            image = ContactsListImageConfiguration {
                                listButtonImage =
                                    DeferredDrawable.Resource(R.drawable.ic_outline_person_add_24)
                            }
                            uiMapper = ContactListUiDataMapper {
                                subtitle =
                                    { contactModel: Contact, accountModel: AccountInformation ->
                                        val formattedBban =
                                            FormatterUtil.getFormattedAccountNumber(
                                                accountModel.accountNumber,
                                                SchemeNames.BBAN
                                            )
                                        val abaNumber = accountModel.bankCode ?: ""

                                        StringHelper.joinNotEmptyOf(abaNumber,formattedBban, separator = " / ")
                                    }
                            }
                        }
                    }
                    onComplete =
                        { _, navController, _, omniPaymentModel, _ ->
                            saveTransferToAccountInitialCurrency(omniPaymentModel)
                            navController.navigateSafe(R.id.action_transferTo_to_newBeneficiary)
                        }
                }
                +Step {
                    id = R.id.newBeneficiary
                    analyticsLabel = { omniPayment ->
                        if (omniPayment.toAccount.accountName.isBlank() && omniPayment.toAccount.contactName.isBlank())
                            CREATE_BENEFICIARY
                        else
                            EDIT_BENEFICIARY
                    }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_payee_details_screen_title)
                    shouldSubTitleBeExpandable = false
                    layoutBuilder = { context, fragmentManager, navController, omniPaymentModel ->
                        val spacerSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerSmall)
                        val topMarginDp = ViewMargin(spacerSmall, spacerSmall, spacerSmall, 0)
                        val defaultMarginDp = ViewMargin(spacerSmall, 0, spacerSmall, 0)

                        StackLayout {
                            text = StackLayoutTextConfiguration {
                                continueButton =
                                    DeferredText.Resource(R.string.business_omnipayments_continue_label)
                            }
                            stackDynamic = { stackState ->

                                val contactNameInputView = InlineTextInputV2_().apply {
                                    val primaryLabelValue = DeferredText.Resource(
                                        OmniPaymentsR.string.business_omnipayments_beneficiary_account_name)

                                    id(1L)
                                    state = State {
                                        margin = { topMarginDp }
                                        initialInput = { omniPaymentModel.toAccount.contactName }
                                        primaryLabel = { primaryLabelValue }
                                        submitValidators = { listOf { value ->
                                            buildValidationResult(
                                                value.isNotBlank(),
                                                DeferredText.Resource(
                                                    OmniPaymentsR.string.business_omnipayments_beneficiary_account_name_requirement_error
                                                )
                                            )
                                        }}
                                    }
                                    listeners = Listeners {
                                        onInputChange = {
                                            omniPaymentModel.toAccount.contactName = it.toString()
                                        }
                                    }
                                }

                                val countryPickerConfiguration = SanctionedEntryPickerConfiguration {
                                    text = SanctionedEntriesPickerTextConfiguration {
                                        inputLabel = DeferredText.Resource(R.string.business_omnipayments_country_label)
                                    }
                                    isSearchEnabled = { true }
                                    countryNameResolver = buildCountryNameResolver()
                                    countryImageResolver = buildCountryImageResolver(context)
                                }

                                val addressInputPreview = AddressInputPreview_().apply {
                                    id(2L)
                                    margin(defaultMarginDp)
                                    countryPicker(countryPickerConfiguration)
                                    countryPickerEnabled(false)
                                    defaultCountry(DEFAULT_COUNTRY_CODE)
                                    text(
                                        AddressInputPreviewTextConfiguration {
                                            newAddressTitle =
                                                DeferredText.Resource(R.string.business_omnipayments_us_wire_payee_address_new)
                                            editAddressTitle =
                                                DeferredText.Resource(R.string.business_omnipayments_us_wire_payee_address_edit)
                                        }
                                    )
                                    postalAddress { omniPaymentModel.toAccount.accountPostalAddress }
                                    onPostalAddressInput {
                                        omniPaymentModel.toAccount.accountPostalAddress = it
                                    }
                                    requiredValue(false)
                                    analyticsLabel(ADDRESS)
                                }
                                val accountInfoTextView = TextView_().apply {
                                    id(3L)
                                    margin(ViewMargin(spacerSmall, spacerSmall, spacerSmall, spacerSmall))
                                    textValue {
                                        DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_beneficiary_account_info)
                                            .resolveToString(context)
                                    }
                                    textAppearance(OmniPaymentsR.attr.textAppearanceHeadline6)
                                }
                                val accountNumberInputView = InlineTextInputV2_().apply {
                                    val primaryLabelValue = DeferredText.Resource(
                                        OmniPaymentsR.string.business_omnipayments_beneficiary_account_number_BBAN)

                                    id(4L)
                                    state = State {
                                        margin = { defaultMarginDp }
                                        initialInput = { omniPaymentModel.toAccount.bban }
                                        primaryLabel = { primaryLabelValue }
                                        submitValidators = {
                                            listOf { value ->
                                                buildValidationResult(
                                                    value.isNotBlank(),
                                                    DeferredText.Resource(
                                                        OmniPaymentsR.string.business_omnipayments_beneficiary_account_number_BBAN_requirement_error
                                                    )
                                                )
                                            }
                                        }
                                    }
                                    listeners = Listeners {
                                        onInputChange = {
                                            omniPaymentModel.toAccount.bban = it.toString()
                                        }
                                    }
                                }
                                val routingNumberInputView = InlineTextInputV2_().apply {
                                    val primaryLabelValue = DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_beneficiary_bank_code_routing_number_US)

                                    id(5L)
                                    state = State {
                                        margin = { defaultMarginDp }
                                        initialInput = { omniPaymentModel.toAccount.bankCode }
                                        primaryLabel = { primaryLabelValue }
                                        submitValidators = { listOf(
                                            { value ->
                                                buildValidationResult(
                                                    value.isNotBlank(),
                                                    DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_beneficiary_bank_code_routing_number_US_requirement_error)
                                                )
                                            },
                                            { value ->
                                                val regex = "/^[0-9]{9}\$/"
                                                val label = primaryLabelValue.resolve(context)
                                                val errorFormat =
                                                    DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_general_regex_error_label)
                                                        .resolveToString(context)
                                                buildValidationResult(
                                                    Regex(regex.replace("/", "")).matches(value),
                                                    DeferredText.Constant(
                                                        String.format(
                                                            errorFormat,
                                                            label
                                                        )
                                                    )
                                                )
                                            }
                                        )}
                                    }
                                    listeners = Listeners {
                                        onInputChange = {
                                            omniPaymentModel.toAccount.bankCode = it.toString()
                                        }
                                    }
                                }
                                val bankNameInputView = InlineTextInputV2_().apply {
                                    id(6L)
                                    state = State {
                                        margin = { defaultMarginDp }
                                        initialInput = { omniPaymentModel.toAccount.bankName }
                                        primaryLabel = { DeferredText.Resource(R.string.business_omnipayments_international_bank_name) }
                                        secondaryLabel = { DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_general_optional_indicator_label) }
                                    }
                                    listeners = Listeners {
                                        onInputChange = {
                                            omniPaymentModel.toAccount.bankName = it.toString()
                                        }
                                    }
                                }
                                val bankAddressInputPreview = AddressInputPreview_().apply {
                                    id(7L)
                                    margin(defaultMarginDp)
                                    countryPicker(countryPickerConfiguration)
                                    countryPickerEnabled(false)
                                    defaultCountry(DEFAULT_COUNTRY_CODE)
                                    text(
                                        AddressInputPreviewTextConfiguration {
                                            newAddressTitle =
                                                DeferredText.Resource(R.string.business_omnipayments_international_bank_address_new)
                                            editAddressTitle =
                                                DeferredText.Resource(R.string.business_omnipayments_international_bank_address_edit)
                                        }
                                    )
                                    postalAddress { omniPaymentModel.toAccount.bankPostalAddress }
                                    onPostalAddressInput {
                                        omniPaymentModel.toAccount.bankPostalAddress = it
                                    }
                                    requiredValue(false)
                                    analyticsLabel(BANK_ADDRESS)
                                }

                                stackState.viewMutator.setViews(listOf(
                                    contactNameInputView,
                                    addressInputPreview,
                                    accountInfoTextView,
                                    accountNumberInputView,
                                    routingNumberInputView,
                                    bankNameInputView,
                                    bankAddressInputPreview
                                ))
                            }
                        }
                    }
                    onComplete =
                        { _, navController, _, omniPaymentModel, _ ->
                            clearPaymentDetailsData(omniPaymentModel)
                            clearPaymentRoutingData(omniPaymentModel)
                            navController.navigateSafe(R.id.action_newBeneficiary_to_paymentDetails)
                        }
                }
                +Step {
                    id = R.id.paymentDetails
                    analyticsLabel = { TRANSFER_DETAILS }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_transfer_details_screen_title)
                    shouldSubTitleBeExpandable = false
                    layoutBuilder = { context, fragmentManager, navController, omniPaymentModel ->
                        val spacerSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerSmall)
                        val spacerXSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerXSmall)

                        val countryPickerConfiguration = SanctionedEntryPickerConfiguration {
                            text = SanctionedEntriesPickerTextConfiguration {
                                inputLabel = DeferredText.Resource(R.string.business_omnipayments_country_label)
                            }
                            isSearchEnabled = { true }
                            countryNameResolver = buildCountryNameResolver()
                            countryImageResolver = buildCountryImageResolver(context)
                        }

                        StackLayout {
                            text = StackLayoutTextConfiguration { }
                            stackDynamic = { stackState ->
                                val amountView = AmountView_().apply {
                                    id(2)
                                    initialAmountValue(omniPaymentModel.amount)
                                    shouldSelectorDisplayCurrencySymbol = { PaymentTypesUtils.enableIsoFormat.not() }
                                    availableFunds {
                                        availableFundsLabel(context, omniPaymentModel)
                                    }
                                    initialCurrencyIso { PAYMENT_CURRENCY }
                                    currencyPickerEnabled { false }
                                    submitValidators(
                                        listOf(
                                            insufficientFundsValidator(
                                                omniPaymentModel
                                            ), ::isNotZero
                                        )
                                    )
                                    amountViewListener { _, _, rate ->
                                        omniPaymentModel.exchangeRate = rate
                                        validateInRealtime(
                                            listOf(insufficientFundsValidator(omniPaymentModel))
                                        )
                                    }
                                    onValidatedAmount { value ->
                                        omniPaymentModel.amount = value
                                    }
                                }

                                val accountsPreviewView = TransferAccountPreviewView_().apply {
                                    id(1)
                                    fromAccount(omniPaymentModel.fromAccount.displayName)
                                    toAccount(omniPaymentModel.toAccount.contactName)
                                    margin(
                                        ViewMargin(
                                            spacerSmall,
                                            spacerXSmall,
                                            spacerSmall,
                                            spacerSmall
                                        )
                                    )
                                }
                                val transferDescriptionPreviewView = TransferTextInputPreviewView_().apply {
                                    id(3)
                                    text(TextInputPreviewTextConfiguration {
                                        //preview
                                        previewTitle =
                                            DeferredText.Resource(R.string.business_omnipayments_us_wire_message_to_payee)
                                        previewDescription =
                                            DeferredText.Resource(R.string.business_omnipayments_payment_optional)
                                        //input
                                        inputTitle =
                                            DeferredText.Resource(R.string.business_omnipayments_us_wire_message_to_payee)
                                        inputDescription =
                                            DeferredText.Resource(R.string.business_omnipayments_us_wire_message_to_payee_input_desc)
                                        inputAllowedCharactersDescription =
                                            DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_text_input_allowed_character_label)
                                        inputSuggestions = DeferredTextArray.Resource(
                                            R.array.description_suggestions,
                                            DeferredTextArray.Resource.Type.STRING
                                        )
                                    })
                                    // TODO NTRSTLLR-912: re-enable allowedCharacters functionality
                                    // allowedCharacters(configuration.allowedCharacters)
                                    value { omniPaymentModel.description }
                                    requiredValue(false)
                                    onTextInput { text -> omniPaymentModel.description = text }
                                    analyticsLabel(MESSAGE_TO_PAYEE)
                                }
                                val transferBankDescriptionPreviewView = TransferTextInputPreviewView_().apply {
                                    id(4)
                                    text(TextInputPreviewTextConfiguration {
                                        //preview
                                        previewTitle =
                                            DeferredText.Resource(R.string.business_omnipayments_us_wire_message_to_payee_bank)
                                        previewDescription =
                                            DeferredText.Resource(R.string.business_omnipayments_payment_optional)
                                        //input
                                        inputTitle =
                                            DeferredText.Resource(R.string.business_omnipayments_us_wire_message_to_payee_bank)
                                        inputDescription =
                                            DeferredText.Resource(R.string.business_omnipayments_us_wire_message_to_payee_bank_input_desc)
                                        inputAllowedCharactersDescription =
                                            DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_text_input_allowed_character_label)
                                        inputSuggestions = DeferredTextArray.Resource(
                                            R.array.description_suggestions,
                                            DeferredTextArray.Resource.Type.STRING
                                        )
                                    })
                                    // TODO NTRSTLLR-912: re-enable allowedCharacters functionality
                                    // allowedCharacters(configuration.allowedCharacters)
                                    value { omniPaymentModel.messageToBank }
                                    requiredValue(false)
                                    onTextInput { text -> omniPaymentModel.messageToBank = text }
                                    analyticsLabel(MESSAGE_TO_PAYEE_BANK)
                                }
                                val transferRoutingPreviewView = TransferRoutingInputPreviewView_().apply {
                                    id(5)
                                    text(RoutingInputPreviewTextConfiguration {
                                        previewTitle = DeferredText.Resource(R.string.business_omnipayments_us_wire_bank_routing)
                                        inputTitle = DeferredText.Resource(R.string.business_omnipayments_us_wire_bank_routing)
                                        inputSubtitle =
                                            DeferredText.Resource(R.string.business_omnipayments_us_wire_payment_routing_subtitle)
                                        inputCorrespondentAddress =
                                            AddressInputPreviewConfiguration {
                                                text = AddressInputPreviewTextConfiguration {
                                                    newAddressTitle =
                                                        DeferredText.Resource(R.string.business_omnipayments_international_bank_address_new)
                                                    editAddressTitle =
                                                        DeferredText.Resource(R.string.business_omnipayments_international_bank_address_edit)
                                                }
                                                countryPicker = countryPickerConfiguration
                                                isCountryPickerEnabled = false
                                                defaultCountry = DEFAULT_COUNTRY_CODE
                                                analyticsLabel = CORRESPONDENT_BANK_ADDRESS
                                            }
                                        inputCorrespondentSwiftLabel =
                                            InlineTextInputConfiguration {
                                                primaryLabel =
                                                    DeferredText.Resource(R.string.business_omnipayments_us_wire_routing_transit_number)
                                            }
                                        inputCorrespondentNameLabel = InlineTextInputConfiguration {
                                            primaryLabel =
                                                DeferredText.Resource(R.string.business_omnipayments_us_wire_name)
                                            secondaryLabel =
                                                DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_general_optional_indicator_label)
                                        }
                                    })
                                    correspondentBankDetail { omniPaymentModel.correspondentBank }
                                    onInput { correspondentBank, _ ->
                                        omniPaymentModel.correspondentBank = correspondentBank
                                    }
                                    enableIntermediaryBank(false)
                                    bankIdentificationRegex("/^[0-9]{9}\$/")
                                    analyticsLabel("transfer_routing")
                                }
                                val transferSchedulePreviewView = TransferScheduleInputPreviewView_().apply {
                                    id(6)
                                    text(ScheduleInputPreviewTextConfiguration { })
                                    showDotExitLine(false)
                                    scheduleV2 { omniPaymentModel.schedule }
                                    onScheduleInputV2 { schedule ->
                                        omniPaymentModel.schedule = schedule
                                        amountView.validateInRealtime(
                                            listOf(insufficientFundsValidator(omniPaymentModel))
                                        )
                                    }
                                    analytics(ScheduleInputAnalyticsConfiguration {
                                        rootAnalyticsLabel = "execution_date"
                                        todayAnalyticsLabel = "execution_date_today"
                                        scheduleAnalyticsLabel = "execution_date_schedule"
                                        repeatAnalyticsLabel = "execution_date_repeat"
                                    })
                                    scheduleSections = setOf(
                                        Schedule.ScheduleSection.TODAY,
                                        Schedule.ScheduleSection.SCHEDULE,
                                        Schedule.ScheduleSection.REPEAT,
                                    )
                                    paymentTypeIdentifier = PAYMENT_TYPE
                                    executionStrategy = TransferScheduleInputPreviewView.ExecutionStrategy.BLOCKING
                                }

                                stackState.viewMutator.setViews(listOf(
                                    accountsPreviewView,
                                    amountView,
                                    transferDescriptionPreviewView,
                                    transferBankDescriptionPreviewView,
                                    transferRoutingPreviewView,
                                    transferSchedulePreviewView
                                ))
                            }
                        }
                    }
                    onComplete =
                        { _, navController, _, omniPaymentModel, _ ->
                            createPayloadBuilder(omniPaymentModel).validatePayment {
                                navController.navigateSafe(R.id.action_paymentDetails_to_review)
                            }
                        }
                }
                +Step {
                    id = R.id.review
                    analyticsLabel = { PAYMENT_REVIEW }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_review_transfer_screen_title)
                    layoutBuilder = { context, fragmentManager, _, omniPaymentModel ->
                        val spacerSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerSmall)
                        val spacerXSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerXSmall)

                        PaymentReviewLayout {
                            text = PaymentReviewTextConfiguration {
                                continueButton = DeferredText.Resource(R.string.business_omnipayments_submit_label)
                            }
                            retryHandler = { onComplete ->
                                val onCompleteV2: (OmniPaymentResultV2<PostValidatePaymentOrdersResponse>) -> Unit = { result ->
                                    when(result) {
                                        is OmniPaymentResultV2.OnSuccess -> {
                                            onComplete(OmniPaymentResult.OnSuccess)
                                        }
                                        is OmniPaymentResultV2.OnError -> {
                                            onComplete(OmniPaymentResult.OnError(result.response))
                                        }
                                    }
                                }

                                createPayloadBuilder(omniPaymentModel).validatePayment(onCompleteV2)
                            }
                            stackDynamic = { stackState ->

                                val list : MutableList<EpoxyModel<*>> = mutableListOf()

                                operator fun EpoxyModel<*>.unaryPlus() {
                                    list.add(this)
                                }


                                val rootWarningView = buildReviewWarnings(
                                    context, fragmentManager, omniPaymentModel.warnings,
                                    60, spacerXSmall)

                                if(rootWarningView != null) {
                                    +rootWarningView
                                }

                                val balanceViewDataList =
                                    (omniPaymentModel.fromAccount.originObject as? ProductSummary)
                                        ?.let { fromAccountOrigin ->
                                            accountToBalanceViewDataMapping(
                                                context,
                                                fromAccountOrigin
                                            ).map {
                                                FromAccountViewData.BalanceViewData(
                                                    it.balanceLabel,
                                                    it.balanceValue
                                                )
                                            }
                                        } ?: emptyList()

                                +TransferAccountReviewView_().apply {
                                    id(1)
                                    margin(ViewMargin(spacerXSmall, spacerXSmall, spacerXSmall, spacerXSmall))
                                    fromLabel(DeferredText.Resource(R.string.business_omnipayments_from_label))
                                    fromAccountName(omniPaymentModel.fromAccount.displayName)
                                    fromAccountNumber(omniPaymentModel.fromAccount.getABAWithBBAN())
                                    fromBalances(balanceViewDataList)
                                    toLabel(DeferredText.Resource(R.string.business_omnipayments_to_label))
                                    toAccountName(omniPaymentModel.toAccount.contactAccountName)
                                    toAccountNumber(omniPaymentModel.toAccount.getABAWithBBAN())
                                }
                                +TransferTitleSubtitlePreviewView_().apply {
                                    id(2)
                                    margin(ViewMargin(0, spacerSmall, 0, 0))
                                    title(DeferredText.Resource(R.string.business_omnipayments_amount_to_transfer))
                                    blankSubtitlePlaceholder(DeferredText.Resource(R.string.business_omnipayments_no_amount))
                                    subtitle {
                                        formatAccountAmount(context, omniPaymentModel.amount, PAYMENT_CURRENCY)
                                    }
                                    subtitleTextAppearance(R.style.PaymentReviewAmount)
                                    hideBottomSeparator { false }
                                }

                                if (omniPaymentModel.transferFeeCurrencyCode != null) {
                                    +HorizontalTitleSubtitlePreviewView_().apply {
                                        id(4)
                                        margin(ViewMargin(16, spacerXSmall, spacerSmall, 0))
                                        titleTextAppearance(R.style.PaymentReviewBody2MSecondary)
                                        subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                        titleValue { context.getString(R.string.business_omnipayments_transfer_fee_review_label) }
                                        subtitleValue {
                                            formatAccountAmount(context,
                                                omniPaymentModel.transferFee,
                                                omniPaymentModel.transferFeeCurrencyCode)
                                        }
                                    }
                                }

                                if (omniPaymentModel.chargeBearer.isNotBlank()) {
                                    +TextView_().apply {
                                        id(31)
                                        margin(ViewMargin(16, spacerXSmall, spacerSmall, 0))
                                        textAppearance(R.style.PaymentReviewSubtitle2Secondary)
                                        textValue {
                                            val chargeBearer =
                                                when (omniPaymentModel.chargeBearer) {
                                                    "OUR" -> context.getString(R.string.business_omnipayments_international_charge_bearer_our_title)
                                                    "BEN" -> context.getString(R.string.business_omnipayments_international_charge_bearer_ben_title)
                                                    "SHA" -> context.getString(R.string.business_omnipayments_international_charge_bearer_sha_title)
                                                    else -> ""
                                                }

                                            val priorityTypeTitle =
                                                when (omniPaymentModel.priority?.instructionPriority) {
                                                    InstructionPriority.NORM ->
                                                        context.getString(R.string.business_omnipayments_international_priority_title_norm)

                                                    InstructionPriority.HIGH ->
                                                        context.getString(R.string.business_omnipayments_international_priority_title_high)

                                                    else -> ""
                                                }

                                            val priorityTypeSubTitle = generatePrioritySubtitle(
                                                context,
                                                omniPaymentModel.priority
                                            )

                                            val priority = DeferredFormattedString
                                                .Resource(R.string.business_omnipayments_international_priority_title)
                                                .resolve(
                                                    context,
                                                    priorityTypeTitle,
                                                    priorityTypeSubTitle,
                                                    chargeBearer
                                                )

                                            priority
                                        }
                                    }
                                    +SeparatorView_().apply {
                                        id(32)
                                        margin(ViewMargin(16, spacerSmall, 0, 0))
                                    }
                                }

                                omniPaymentModel.correspondentBank?.apply {
                                    val hasName = !name.isNullOrEmpty()
                                    val hasPostalAddress = !bankAddress?.postCode.isNullOrEmpty()

                                    when {
                                        hasName && hasPostalAddress -> {
                                            +TransferTitleSubtitlePreviewView_().apply {
                                                id(41)
                                                margin(ViewMargin(0, spacerXSmall, 0, 0))
                                                title(DeferredText.Resource(R.string.business_omnipayments_international_correspondent_bank))
                                                subtitle { name }
                                                subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                                hideBottomSeparator { true }
                                            }
                                            +TextView_().apply {
                                                id(42)
                                                margin(ViewMargin(16, 4, spacerXSmall, 0))
                                                textAppearance(R.style.PaymentReviewSubtitle2Secondary)
                                                textValue {
                                                    val label =
                                                        context.getString(R.string.business_omnipayments_us_wire_routing_transit_number)
                                                    "$label $bankBranchCode"
                                                }
                                            }
                                            +TextView_().apply {
                                                id(43)
                                                margin(ViewMargin(16, 4, spacerXSmall, 0))
                                                textAppearance(R.style.PaymentReviewSubtitle2Secondary)
                                                textValue {
                                                    bankAddress.toAddressString()
                                                }
                                            }
                                        }
                                        hasPostalAddress -> {
                                            +TransferTitleSubtitlePreviewView_().apply {
                                                id(41)
                                                margin(ViewMargin(0, spacerXSmall, 0, 0))
                                                title(DeferredText.Resource(R.string.business_omnipayments_international_correspondent_bank))
                                                subtitle {
                                                    val label =
                                                        context.getString(R.string.business_omnipayments_us_wire_routing_transit_number)
                                                    "$label $bankBranchCode"
                                                }
                                                subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                                hideBottomSeparator { true }
                                            }
                                            +TextView_().apply {
                                                id(42)
                                                margin(ViewMargin(spacerSmall, 4, spacerXSmall, 0))
                                                textAppearance(R.style.PaymentReviewSubtitle2Secondary)
                                                textValue {
                                                    bankAddress.toAddressString()
                                                }
                                            }
                                        }
                                        hasName -> {
                                            +TransferTitleSubtitlePreviewView_().apply {
                                                id(41)
                                                margin(ViewMargin(0, spacerXSmall, 0, 0))
                                                title(DeferredText.Resource(R.string.business_omnipayments_international_correspondent_bank))
                                                subtitle { name }
                                                subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                                hideBottomSeparator { true }
                                            }
                                            +TextView_().apply {
                                                id(42)
                                                margin(ViewMargin(16, 4, spacerXSmall, 0))
                                                textAppearance(R.style.PaymentReviewSubtitle2Secondary)
                                                textValue {
                                                    val label =
                                                        context.getString(R.string.business_omnipayments_us_wire_routing_transit_number)
                                                    "$label $bankBranchCode"
                                                }
                                            }
                                        }
                                        else -> {
                                            +TransferTitleSubtitlePreviewView_().apply {
                                                id(43)
                                                margin(ViewMargin(0, spacerSmall, 0, 0))
                                                title(DeferredText.Resource(R.string.business_omnipayments_international_correspondent_bank))
                                                subtitle {
                                                    val label =
                                                        context.getString(R.string.business_omnipayments_us_wire_routing_transit_number)
                                                    "$label $bankBranchCode"
                                                }
                                                subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                                hideBottomSeparator { true }
                                            }
                                        }
                                    }
                                    +SeparatorView_().apply {
                                        id(44)
                                        margin(ViewMargin(16, spacerSmall, 0, 0))
                                    }
                                }
                                +TransferTitleSubtitlePreviewView_().apply {
                                    id(5)
                                    margin(ViewMargin(0, spacerSmall, 0, 0))
                                    title(DeferredText.Resource(R.string.business_omnipayments_execution_date))
                                    subtitle {
                                        PaymentReviewScreenTextProvider.formatExecutionDate(context, omniPaymentModel)
                                    }
                                    subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                    hideBottomSeparator { false }
                                }
                                +TransferTitleSubtitlePreviewView_().apply {
                                    id(6)
                                    title(DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_scheduler_frequency))
                                    margin(ViewMargin(0, spacerSmall, 0, 0))
                                    subtitle {
                                        PaymentReviewScreenTextProvider.formatExecutionDate(
                                            context,
                                            omniPaymentModel
                                        )
                                    }
                                    subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                    hideBottomSeparator { omniPaymentModel.description.isBlank() && omniPaymentModel.messageToBank.isBlank() }
                                }
                                if (omniPaymentModel.description.isNotEmpty()) {
                                    +TransferTitleSubtitlePreviewView_().apply {
                                        id(7)
                                        margin(ViewMargin(0, spacerSmall, 0, 0))
                                        title(DeferredText.Resource(R.string.business_omnipayments_us_wire_message_to_payee))
                                        subtitle { omniPaymentModel.description }
                                        subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                        hideBottomSeparator { omniPaymentModel.messageToBank.isBlank() }
                                    }
                                }
                                if (omniPaymentModel.messageToBank.isNotEmpty()) {
                                    +TransferTitleSubtitlePreviewView_().apply {
                                        id(8)
                                        margin(ViewMargin(0, spacerSmall, 0, 0))
                                        title(DeferredText.Resource(R.string.business_omnipayments_us_wire_message_to_payee_bank))
                                        subtitle { omniPaymentModel.messageToBank }
                                        subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                        hideBottomSeparator { true }
                                    }
                                }
                                +CenterTextView_().apply {
                                    id(5)
                                    margin(ViewMargin(0, 16, 0, 0))
                                    textAppearance(R.style.PaymentReviewSubtitle2Secondary)
                                    textValue {
                                        context.getString(R.string.business_omnipayments_transfer_dates_timezone)
                                    }
                                }

                                stackState.viewMutator.setViews(list)
                            }
                        }
                    }
                    onComplete =
                        { _, navController, createPayment, omniPaymentModel, _ ->
                            val payload = createPayloadBuilder(omniPaymentModel).buildPaymentOrderPost()
                            createPayment(payload) {
                                navController.navigateSafe(R.id.action_review_to_result)
                            }
                        }
                }
                +Step {
                    id = R.id.paymentConfirmationPdfFragment
                    analyticsLabel = { TrackerScreenName.PaymentStep.PAYMENT_CONFIRMATION }
                    layoutBuilder = { context, fragmentManager, navController, omniPaymentModel ->
                        ProofOfPaymentLayout {

                        }
                    }
                }
            }
        }
    }

    private fun createPayloadBuilder(omniPayment: OmniPayment) =
        PayloadBuilder(omniPayment,
            paymentTypeCustom = PAYMENT_TYPE,
            amountCurrencyCodeCustom = PAYMENT_CURRENCY)

    private fun PaymentAccount.getABAWithBBAN() = "$bankCode / $bban"

    private fun generatePrioritySubtitle(context: Context, priority: PriorityOption?): String {
        priority?.executionTime?.let { executionTime ->
            val minDays = executionTime.min
            val maxDays = executionTime.max
            maxDays?.let {
                val unit = when (executionTime.unit) {
                    ExecutionTime.Unit.HOUR -> DeferredPlurals.Resource(R.plurals.business_omnipayments_international_priority_unit_hour)
                    ExecutionTime.Unit.BUSINESSDAY -> DeferredPlurals.Resource(R.plurals.business_omnipayments_international_priority_unit_business_days)
                    ExecutionTime.Unit.CALENDARDAY -> DeferredPlurals.Resource(R.plurals.business_omnipayments_international_priority_unit_calendar_days)
                    else -> null
                }?.resolve(context, maxDays) ?: ""
                val cutOffTime = priority.cutOffTime

                return when {
                    cutOffTime.isNullOrBlank() -> when (minDays) {
                        null -> DeferredFormattedString.Resource(R.string.business_omnipayments_international_priority_subtitle_max)
                            .resolve(context, maxDays, unit)
                        else -> DeferredFormattedString.Resource(R.string.business_omnipayments_international_priority_subtitle_min_max)
                            .resolve(context, minDays, maxDays, unit)
                    }
                    else -> when (minDays) {
                        null ->
                            DeferredFormattedString.Resource(R.string.business_omnipayments_international_priority_subtitle_max_cutoff)
                                .resolve(context, maxDays, unit, cutOffTime)
                        else -> DeferredFormattedString.Resource(R.string.business_omnipayments_international_priority_subtitle_min_max_cutoff)
                            .resolve(context, minDays, maxDays, unit, cutOffTime)
                    }
                }
            }
        }
        return ""
    }
}