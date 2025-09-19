package com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration

import android.content.Context
import com.airbnb.epoxy.EpoxyModel
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentReviewScreenTextProvider
import com.backbase.android.business.journey.omnipayments.R as OmniPaymentsR
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.formatAccountAmount
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.getAvailableBalanceViewData
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.getBookedBalanceViewData
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.getSystemLocale
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.ReviewWarningsBuilder.buildReviewWarnings
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.isNotZero
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.isValidIban
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.isNotEmpty
import com.backbase.android.business.journey.common.extensions.getDimensionFromAttr
import com.backbase.android.business.journey.common.extensions.navigateSafe
import com.backbase.android.business.journey.omnipayments.configuration.AccountFetchParameters
import com.backbase.android.business.journey.omnipayments.configuration.AccountFetchParameters.AccountType.DEBIT
import com.backbase.android.business.journey.omnipayments.configuration.AccountFetchParameters.BusinessFunction
import com.backbase.android.business.journey.omnipayments.configuration.AccountFetchParameters.BusinessFunction.SEPA_CT
import com.backbase.android.business.journey.omnipayments.configuration.AccountFetchParameters.Privilege
import com.backbase.android.business.journey.omnipayments.configuration.AccountFetchParameters.Privilege.CREATE
import com.backbase.android.business.journey.omnipayments.configuration.AccountFetchParameters.ResourceName
import com.backbase.android.business.journey.omnipayments.configuration.AccountFetchParameters.ResourceName.PAYMENTS
import com.backbase.android.business.journey.omnipayments.configuration.AccountListUiDataMapper
import com.backbase.android.business.journey.omnipayments.configuration.AccountMapper
import com.backbase.android.business.journey.omnipayments.configuration.AccountsListLayout
import com.backbase.android.business.journey.omnipayments.configuration.AccountsListTextConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.AmountViewTextConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.ContactsListImageConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.ContactsListLayout
import com.backbase.android.business.journey.omnipayments.configuration.ContactsListTextConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.OmniPaymentsConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.Payment
import com.backbase.android.business.journey.omnipayments.configuration.PaymentReviewLayout
import com.backbase.android.business.journey.omnipayments.configuration.PaymentReviewTextConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.ProofOfPaymentLayout
import com.backbase.android.business.journey.omnipayments.configuration.ScheduleInputAnalyticsConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.ScheduleInputPreviewTextConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.StackLayout
import com.backbase.android.business.journey.omnipayments.configuration.StackLayoutTextConfiguration
import com.backbase.android.business.journey.omnipayments.configuration.Step
import com.backbase.android.business.journey.omnipayments.configuration.Steps
import com.backbase.android.business.journey.omnipayments.configuration.TextInputPreviewTextConfiguration
import com.backbase.android.business.journey.omnipayments.ext.getAvailableAccountNumber
import com.backbase.android.business.journey.omnipayments.model.CreateContactResult
import com.backbase.android.business.journey.omnipayments.model.OmniPayment
import com.backbase.android.business.journey.omnipayments.model.OmniPaymentResult
import com.backbase.android.business.journey.omnipayments.model.OmniPaymentResultV2
import com.backbase.android.business.journey.omnipayments.model.PaymentAccount
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.CREATE_BENEFICIARY
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.PAYMENT_REVIEW
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.SELECT_BENEFICIARY
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.SELECT_ORIGINATOR
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.PaymentStep.TRANSFER_DETAILS
import com.backbase.android.business.journey.omnipayments.model.TrackerScreenName.ViewComponent.DESCRIPTION
import com.backbase.android.business.journey.omnipayments.model.ViewMargin
import com.backbase.android.business.journey.omnipayments.model.paymentoption.Schedule
import com.backbase.android.business.journey.omnipayments.model.usecase.PaymentOrderPost
import com.backbase.android.business.journey.omnipayments.model.usecase.ProductSummary
import com.backbase.android.business.journey.omnipayments.model.usecase.response.PostValidatePaymentOrdersResponse
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.AmountView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.AvatarView
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.AvatarView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.CenterTextView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.CheckBoxView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.TextInput_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.TransferAccountPreviewView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.TransferAccountReviewView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.TransferScheduleInputPreviewView
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.TransferScheduleInputPreviewView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.TransferTextInputPreviewView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.model.TransferTitleSubtitlePreviewView_
import com.backbase.android.business.journey.omnipayments.view.epoxy.viewdata.FromAccountViewData
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.retail.feature_filter.entitlements.UserEntitlement
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.deferredresources.DeferredTextArray
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PayloadBuilder
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.clearPaymentDetailsData
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.getInitials
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.insufficientFundsValidator
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.saveTransferToAccountInitialCurrency
import java.util.ArrayList
import java.util.Locale
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

/**
 * Created by Backbase R&D B.V on 2020-11-19.
 *
 * OmniPayments configuration for SEPA Credit Transfer
 */
object Sepa {
    // Additions keys
    private const val ADDITIONS_AVATAR = "avatar"
    private const val ADDITIONS_SAVE_NEW_CONTACT = "saveNewContact"
    private const val PAYMENT_CURRENCY = "EUR"
    private const val PAYMENT_TYPE = "SEPA_CREDIT_TRANSFER"

    /** Balance configuration start **/

    private val accountToBalanceViewDataMapping = { context : Context, productSummary : ProductSummary ->
        val balances: ArrayList<AccountListUiDataMapper.BalanceViewData> = ArrayList()
        getAvailableBalanceViewData(context, productSummary)?.let { balances.add(it) }
        getBookedBalanceViewData(context, productSummary)?.let { balances.add(it) }
        balances
    }

    private val accountToBalanceMapping = { productSummary : ProductSummary ->
        PaymentTypesUtils.getBothBalances(productSummary)
    }

    private val availableFundsLabel = { context : Context, omniPayment : OmniPayment ->
        val fromAccountOrigin = omniPayment.fromAccount.originObject

        if(fromAccountOrigin != null && fromAccountOrigin is ProductSummary) {
            val balanceViewData = accountToBalanceViewDataMapping(context, fromAccountOrigin).firstOrNull()
            balanceViewData?.let {
                balanceViewData.balanceLabel?.let {
                    "${balanceViewData.balanceLabel} ${balanceViewData.balanceValue}"
                } ?: balanceViewData.balanceValue
            } ?: ""
        } else ""
    }

    /** Balance configuration end **/

    val payment = Payment {
        icon = DeferredDrawable.Resource(OmniPaymentsR.drawable.ic_account_balance)
        title = DeferredText.Resource(R.string.business_omnipayments_payment_menu_sepa)
        subtitle = DeferredText.Resource(R.string.business_omnipayments_payment_menu_sepa_desc)
        routerName = "sepa"
        configuration = OmniPaymentsConfiguration {
            navigationGraph = R.navigation.navigation_sepa
            relatedEntitlements = listOf(
                UserEntitlement("Payments", "SEPA CT", "create"),
                UserEntitlement("Payments", "SEPA CT - closed", "create"),
                UserEntitlement("Payments", "SEPA CT - Intracompany", "create")
            )
            steps = Steps {
                // Step 1 - Choose From account
                +Step {
                    id = R.id.fromAccount
                    analyticsLabel = { SELECT_ORIGINATOR }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_from_account_screen_title)
                    layoutBuilder = { _, _, _, _ ->
                        AccountsListLayout {
                            enableSearch = true

                            accountFetchParameters = AccountFetchParameters {
                                businessFunction = BusinessFunction.SEPA_CT
                                resourceName = ResourceName.PAYMENTS
                                privilege = Privilege.CREATE
                                accountType = DEBIT
                            }

                            text = AccountsListTextConfiguration {
                                searchHint = DeferredText.Resource(R.string.business_omnipayments_accounts_search_hint)
                            }
                            uiMapper = AccountListUiDataMapper {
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

                // Step 2a - Select beneficiary
                +Step {
                    id = R.id.transferTo
                    analyticsLabel = { SELECT_BENEFICIARY }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_transfer_to_screen_title)
                    layoutBuilder = { _, _, navController, omniPayment ->
                        ContactsListLayout {
                            enableSearch = true

                            listButton = { inVisible, onClick ->
                                inVisible(true)
                                onClick {
                                    omniPayment.toAccount = PaymentAccount { }
                                    omniPayment.contact = null
                                    navController.navigateSafe(R.id.action_transferTo_to_newBeneficiary)
                                }
                            }
                            text = ContactsListTextConfiguration {
                                searchHint = DeferredText.Resource(R.string.business_omnipayments_accounts_search_hint)
                                listButtonText = DeferredText.Resource(R.string.business_omnipayments_add_beneficiary_button)
                            }
                            image = ContactsListImageConfiguration {
                                listButtonImage =
                                    DeferredDrawable.Resource(R.drawable.ic_outline_person_add_24)
                            }
                        }
                    }

                    onComplete =
                        { _, navController, _, omniPayment, _ ->
                            saveTransferToAccountInitialCurrency(omniPayment)
                            clearPaymentDetailsData(omniPayment)
                            // Do not try to save existing contact
                            omniPayment.addNewRecipientToContacts = false
                            navController.navigateSafe(R.id.action_transferTo_to_paymentDetails)
                        }
                }

                // Step 2b - New Beneficiary screen
                +Step {
                    id = R.id.newBeneficiary
                    analyticsLabel = { CREATE_BENEFICIARY }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_beneficiary_details_screen_title)
                    shouldSubTitleBeExpandable = false
                    layoutBuilder = { context, fragmentManager, navController, omniPayment ->
                        val spacerSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerSmall)
                        val spacerMedium = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerMedium)
                        val spacerLarge = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerLarge)

                        StackLayout {
                            text = StackLayoutTextConfiguration { }
                            stackDynamic = { stackState ->
                                val avatarView = asAdditionV2(omniPayment, ADDITIONS_AVATAR, AvatarView_().apply {
                                    id(1)
                                    margin = ViewMargin(0, spacerLarge, 0, spacerLarge)
                                })
                                val contactCheckBoxView = CheckBoxView_().apply {
                                    margin = ViewMargin(spacerMedium, 0, spacerMedium, 0)
                                    id(2)
                                    label = DeferredText.Resource(R.string.business_omnipayments_sepa_save_new_recipient)
                                    isCheckedByDefault = {
                                        (omniPayment.anyAdditions[ADDITIONS_SAVE_NEW_CONTACT] as? Boolean) ?: false
                                    }
                                    onCheckedChange { ticked ->
                                        // New contact saving state into temporary storage
                                        omniPayment.anyAdditions[ADDITIONS_SAVE_NEW_CONTACT] = ticked
                                    }
                                }
                                val contactNameInputView = TextInput_().apply {
                                    id(3)
                                    margin = ViewMargin(spacerMedium, spacerMedium, spacerMedium, 0)
                                    label = DeferredText.Resource(R.string.business_omnipayments_sepa_beneficiary_name_label)
                                    maxLength = 140
                                    initialInput(omniPayment.toAccount.contactName)
                                    onValidatedInput {
                                        omniPayment.toAccount.contactName = it.trim()
                                    }
                                    submitValidators(listOf(::isNotEmpty))
                                    onInputChange { beneficiaryName ->
                                        beneficiaryNameChanged(beneficiaryName, omniPayment)
                                    }
                                }
                                val accountNumberInputView = TextInput_().apply {
                                    id(4)
                                    margin = ViewMargin(spacerMedium, spacerSmall, spacerMedium, 0)
                                    label =
                                        DeferredText.Resource(R.string.business_omnipayments_sepa_beneficiary_account_label)
                                    initialInput(omniPayment.toAccount.iban)
                                    submitValidators(listOf(::isValidIban))
                                    onValidatedInput {
                                        omniPayment.toAccount.iban = it.toString().uppercase()
                                    }
                                }

                                stackState.viewMutator.setViews(listOf(
                                    avatarView,
                                    contactCheckBoxView,
                                    contactNameInputView,
                                    accountNumberInputView
                                ))
                            }
                        }
                    }
                    onComplete =
                        { _, navController, _, omniPayment, _ ->
                            clearPaymentDetailsData(omniPayment)

                            // Fix name formatting trimming extra spaces
                            omniPayment.toAccount.accountName =
                                omniPayment.toAccount.accountName.split(" ")
                                    .filter(String::isNotBlank).joinToString(" ")

                            // Commit new contact saving state only on continue button
                            omniPayment.addNewRecipientToContacts =
                                (omniPayment.anyAdditions[ADDITIONS_SAVE_NEW_CONTACT] as? Boolean)
                                    ?: false
                            navController.navigateSafe(R.id.action_newBeneficiary_to_paymentDetails)

                        }
                }

                // Step 3 - Enter payment details
                +Step {
                    id = R.id.paymentDetails
                    analyticsLabel = { TRANSFER_DETAILS }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_transfer_details_screen_title)
                    shouldSubTitleBeExpandable = false
                    layoutBuilder = { context, _, _, omniPayment ->
                        val spacerSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerSmall)
                        val spacerXSmall = context.getDimensionFromAttr(OmniPaymentsR.attr.spacerXSmall)

                        StackLayout {
                            text = StackLayoutTextConfiguration { }
                            stackDynamic = { stackState ->
                                val amountView = AmountView_().apply {
                                    id(3)
                                    initialAmountValue(omniPayment.amount)
                                    shouldSelectorDisplayCurrencySymbol = { PaymentTypesUtils.enableIsoFormat.not() }
                                    text(AmountViewTextConfiguration {
                                        amountLabel = DeferredText.Resource(R.string.business_omnipayments_amount)
                                        amountHint = DeferredText.Resource(R.string.business_omnipayments_amount_hint)
                                        locale = context.getSystemLocale()
                                    })
                                    initialCurrencyIso { PAYMENT_CURRENCY }
                                    submitValidators(
                                        listOf(
                                            insufficientFundsValidator(omniPayment),
                                            ::isNotZero
                                        )
                                    )
                                    amountViewListener { _, _, rate ->
                                        omniPayment.exchangeRate = rate
                                        validateInRealtime(
                                            listOf(
                                                insufficientFundsValidator(
                                                    omniPayment
                                                )
                                            )
                                        )
                                    }
                                    onValidatedAmount { value ->
                                        omniPayment.amount = value
                                    }
                                    currencyPickerEnabled { false }
                                    availableFunds {
                                        availableFundsLabel(context, omniPayment)
                                    }
                                }

                                val accountsPreviewView = TransferAccountPreviewView_().apply {
                                    id(1)
                                    fromAccount(omniPayment.fromAccount.displayName)
                                    toAccount(omniPayment.toAccount.contactName)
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
                                    id(4)
                                    text(TextInputPreviewTextConfiguration {
                                        //preview
                                        previewTitle = DeferredText.Resource(R.string.business_omnipayments_transfer_desc)
                                        previewDescription =
                                            DeferredText.Resource(R.string.business_omnipayments_payment_optional)
                                        //input
                                        inputTitle =
                                            DeferredText.Resource(R.string.business_omnipayments_payment_input_title)
                                        inputDescription =
                                            DeferredText.Resource(R.string.business_omnipayments_payment_input_desc)
                                        inputAllowedCharactersDescription =
                                            DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_text_input_allowed_character_label)
                                        inputSuggestions = DeferredTextArray.Resource(
                                            R.array.description_suggestions,
                                            DeferredTextArray.Resource.Type.STRING
                                        )
                                    })
                                    value { omniPayment.description }
                                    requiredValue(false)
                                    //forbiddenCharacters(charArrayOf('\\')) //TODO NTRSTLLR-912: change to allowedCharacters
                                    onTextInput { text ->
                                        omniPayment.description = text
                                    }
                                    analyticsLabel(DESCRIPTION)
                                }
                                val transferSchedulePreviewView = TransferScheduleInputPreviewView_().apply {
                                    id(5)
                                    text(ScheduleInputPreviewTextConfiguration { })
                                    showDotExitLine(false)
                                    scheduleV2 { omniPayment.schedule }
                                    onScheduleInputV2 { scheduleV2 ->
                                        omniPayment.schedule = scheduleV2
                                        amountView.validateInRealtime(
                                            listOf(
                                                insufficientFundsValidator(omniPayment)
                                            )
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
                                    transferSchedulePreviewView
                                ))
                            }
                        }
                    }
                    onComplete =
                        { _, navController, _, omniPayment, _ ->
                            createPayloadBuilder(omniPayment).validatePayment {
                                navController.navigateSafe(R.id.action_paymentDetails_to_review)
                            }
                        }
                }

                // Step 4 - Review payment
                +Step {
                    id = R.id.review
                    analyticsLabel = { PAYMENT_REVIEW }
                    subTitle = DeferredText.Resource(R.string.business_omnipayments_review_transfer_screen_title)
                    layoutBuilder = { context, fragmentManager, _, omniPayment ->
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

                                createPayloadBuilder(omniPayment).validatePayment(onCompleteV2)
                            }
                            stackDynamic = { stackState ->
                                val list : MutableList<EpoxyModel<*>> = mutableListOf()

                                operator fun EpoxyModel<*>.unaryPlus() {
                                    list.add(this)
                                }


                                val rootWarningView = buildReviewWarnings(
                                    context, fragmentManager, omniPayment.warnings,
                                    60, spacerXSmall)

                                if(rootWarningView != null) {
                                    +rootWarningView
                                }

                                val balanceViewDataList =
                                    (omniPayment.fromAccount.originObject as? ProductSummary)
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
                                    margin(ViewMargin(16, 16, 16, 16))
                                    fromLabel(DeferredText.Resource(R.string.business_omnipayments_from_label))
                                    fromAccountName(omniPayment.fromAccount.displayName)
                                    fromAccountNumber(omniPayment.fromAccount.getAvailableAccountNumber())
                                    fromBalances(balanceViewDataList)
                                    toLabel(DeferredText.Resource(R.string.business_omnipayments_to_label))
                                    toAccountName(omniPayment.toAccount.contactAccountName)
                                    toAccountNumber(omniPayment.toAccount.getAvailableAccountNumber())
                                }
                                +TransferTitleSubtitlePreviewView_().apply {
                                    id(2)
                                    title(DeferredText.Resource(R.string.business_omnipayments_amount_to_transfer))
                                    margin(ViewMargin(0, 16, 0, 0))
                                    blankSubtitlePlaceholder(DeferredText.Resource(R.string.business_omnipayments_no_amount))
                                    subtitle {
                                        formatAccountAmount(context, omniPayment.amount, PAYMENT_CURRENCY)
                                    }
                                    subtitleTextAppearance(R.style.PaymentReviewAmount)
                                    hideBottomSeparator { false }
                                }
                                +TransferTitleSubtitlePreviewView_().apply {
                                    id(3)
                                    title(DeferredText.Resource(R.string.business_omnipayments_execution_date))
                                    margin(ViewMargin(0, 16, 0, 0))
                                    subtitle {
                                        PaymentReviewScreenTextProvider.formatExecutionDate(context, omniPayment)
                                    }
                                    subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                    hideBottomSeparator { false }
                                }
                                +TransferTitleSubtitlePreviewView_().apply {
                                    id(4)
                                    title(DeferredText.Resource(OmniPaymentsR.string.business_omnipayments_scheduler_frequency))
                                    margin(ViewMargin(0, 16, 0, 0))
                                    subtitle {
                                        PaymentReviewScreenTextProvider.formatTransferFrequency(
                                            context,
                                            omniPayment
                                        )
                                    }
                                    subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                    hideBottomSeparator { false }
                                }
                                if (omniPayment.description.isNotEmpty()) {
                                    +TransferTitleSubtitlePreviewView_().apply {
                                        id(3)
                                        margin(ViewMargin(0, 16, 0, 0))
                                        title(DeferredText.Resource(R.string.business_omnipayments_transfer_desc))
                                        subtitle { omniPayment.description }
                                        hideBottomSeparator { true }
                                        subtitleTextAppearance(R.style.PaymentReviewBody1MSecondary)
                                    }
                                }

                                stackState.viewMutator.setViews(list)
                            }
                        }
                    }

                    onComplete = { _, navController, createPayment, omniPayment, _ ->
                        // Latch to wait for before going to results screen
                        val createContactLatch = CountDownLatch(1)

                        // Try to save the contact
                        if (omniPayment.addNewRecipientToContacts) {
                            // TODO: Fix this contact creation hack in SIN-361 when we can have breaking change again
                            @kotlin.Suppress("UNCHECKED_CAST")
                            val createContact =
                                omniPayment.anyAdditions["createContact"] as (PaymentAccount, onResult: (CreateContactResult) -> Unit) -> Unit
                            createContact(omniPayment.toAccount) { result ->
                                // Release latch
                                createContactLatch.countDown()
                            }
                        } else {
                            createContactLatch.countDown()
                        }

                        val payload = createPayloadBuilder(omniPayment).buildPaymentOrderPost()

                        if (omniPayment.canBeApproved) {
                            val showBottomSheet =
                                omniPayment.anyAdditions["submitBottomSheet"] as (PaymentOrderPost, onResult: (OmniPaymentResult) -> Unit) -> Unit
                            showBottomSheet(payload) {
                                // Wait for contact creation operation
                                try {
                                    val completed = createContactLatch.await(2500, TimeUnit.MILLISECONDS)
                                    if (!completed) {
                                        BBLogger.warning("CreateContact API Call", "Timeout occurred while waiting for contact creation")
                                    }
                                } catch (e: InterruptedException) {
                                    BBLogger.error("CreateContact API Call", e)
                                    createContactLatch.countDown()
                                }

                                navController.navigateSafe(R.id.action_review_to_result)
                            }
                        } else {
                            createPayment(payload) {
                                // Wait for contact creation operation
                                try {
                                    val completed = createContactLatch.await(2500, TimeUnit.MILLISECONDS)
                                    if (!completed) {
                                        BBLogger.warning("CreateContact API Call", "Timeout occurred while waiting for contact creation")
                                    }
                                } catch (e: InterruptedException) {
                                    BBLogger.error("CreateContact API Call", e)
                                    createContactLatch.countDown()
                                }
                                navController.navigateSafe(R.id.action_review_to_result)
                            }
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

    private fun beneficiaryNameChanged(name: CharSequence, omniPayment: OmniPayment) {
        omniPayment.toAccount.contactName = name.toString().trim()
        (omniPayment.anyAdditions[ADDITIONS_AVATAR] as AvatarView).apply {
            initials = getInitials(name.toString())
            update()
        }
    }
}
