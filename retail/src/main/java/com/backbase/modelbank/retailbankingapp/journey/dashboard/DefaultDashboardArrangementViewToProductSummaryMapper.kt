/*
 * Created by Backbase R&D B.V. on 21/08/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.dashboard

import com.backbase.android.retail.journey.accounts_and_transactions.account_use_case.models.arrangement_view.ArrangementView
import com.backbase.android.retail.journey.accounts_and_transactions.account_use_case.models.arrangement_view.ArrangementViewGroup
import com.backbase.android.retail.journey.accounts_and_transactions.account_use_case.models.arrangement_view.ArrangementViewGroupElement
import com.backbase.android.retail.journey.accounts_and_transactions.account_use_case.models.arrangement_view.ArrangementViewGroupVariant
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.arrangement_view.ArrangementViewUiDataMapper
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.arrangement_view.mappers.ArrangementGroupToProductKindItemsMapperParams
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.arrangement_view.mappers.ArrangementViewToProductSummaryMapper
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.arrangement_view.mappers.ArrangementViewToProductSummaryMapperParams
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.ProductSummary

/**
 * A mapper that transforms an [ArrangementView] to a [ProductSummary] for the board arrangement view.
 *
 * This mapper iterates through the arrangement view groups, prioritizing "favorites" and then "non-favorites".
 * It extracts elements based on product types (current account, savings account, etc.) and uses the provided
 * [ArrangementViewUiDataMapper] to convert them into corresponding product kind items for the [ProductSummary].
 */
internal class DefaultDashboardArrangementViewToProductSummaryMapper :
    ArrangementViewToProductSummaryMapper {

    override fun convert(params: ArrangementViewToProductSummaryMapperParams): ProductSummary {
        val arrangementView: ArrangementView = params.arrangementView
        val uiDataMapper: ArrangementViewUiDataMapper =
            params.configuration.accountsScreen.uiDataMapper.arrangementViewUiDataMapper
        return ProductSummary {
            this.customProducts = emptyList()
            arrangementView.groups?.let { arrangementViewGroups ->
                val favGroup = arrangementViewGroups["favorites"]
                val favGroupElements = favGroup?.elements
                if (favGroupElements?.isNotEmpty() == true) {
                    getFavoriteOrNonFavoriteProductSummary(
                        group = favGroup,
                        elements = favGroupElements,
                        uiDataMapper = uiDataMapper,
                    )
                } else {
                    arrangementViewGroups["non-favorites"]?.let { group ->
                        group.elements?.let { elements ->
                            getFavoriteOrNonFavoriteProductSummary(
                                group, elements, uiDataMapper = uiDataMapper
                            )
                        }
                    }
                }
            }
            this.additions = null
        }
    }

    private fun ProductSummary.Builder.getFavoriteOrNonFavoriteProductSummary(
        group: ArrangementViewGroup,
        elements: List<ArrangementViewGroupElement>,
        uiDataMapper: ArrangementViewUiDataMapper
    ) {
        val currentAccountElements = elements.filter { it.getProductType() == CURRENT_ACCOUNT }
        val currentAccountGroup =
            if (currentAccountElements.isEmpty()) null else ArrangementViewGroup {
                this.metadata = group.metadata
                this.elements = currentAccountElements
            }
        this.currentAccounts =
            uiDataMapper.arrangementGroupToCurrentAccounts.convert(currentAccountGroup.toConversionParams())

        val savingsAccountElements = elements.filter { it.getProductType() == SAVINGS_ACCOUNT }
        val savingsAccountGroup =
            if (savingsAccountElements.isEmpty()) null else ArrangementViewGroup {
                this.metadata = group.metadata
                this.elements = savingsAccountElements
            }
        this.savingsAccounts =
            uiDataMapper.arrangementGroupToSavingsAccounts.convert(savingsAccountGroup.toConversionParams())

        val termDepositElements = elements.filter { it.getProductType() == TERM_DEPOSIT }
        val termDepositGroup = if (termDepositElements.isEmpty()) null else ArrangementViewGroup {
            this.metadata = group.metadata
            this.elements = termDepositElements
        }
        this.termDeposits =
            uiDataMapper.arrangementGroupToTermDeposits.convert(termDepositGroup.toConversionParams())

        val loanElements = elements.filter { it.getProductType() == LOAN }
        val loanGroup = if (loanElements.isEmpty()) null else ArrangementViewGroup {
            this.metadata = group.metadata
            this.elements = loanElements
        }
        this.loans =
            uiDataMapper.arrangementGroupToLoans.convert(loanGroup.toConversionParams())

        val creditCardElements = elements.filter { it.getProductType() == CREDIT_CARD }
        val creditCardGroup = if (creditCardElements.isEmpty()) null else ArrangementViewGroup {
            this.metadata = group.metadata
            this.elements = creditCardElements
        }
        this.creditCards =
            uiDataMapper.arrangementGroupToCreditCards.convert(creditCardGroup.toConversionParams())

        val debitCardElements = elements.filter { it.getProductType() == DEBIT_CARD }
        val debitCardGroup = if (debitCardElements.isEmpty()) null else ArrangementViewGroup {
            this.metadata = group.metadata
            this.elements = debitCardElements
        }
        this.debitCards =
            uiDataMapper.arrangementGroupToDebitCards.convert(debitCardGroup.toConversionParams())

        val investmentAccountElements =
            elements.filter { it.getProductType() == INVESTMENT_ACCOUNT }
        val investmentAccountGroup =
            if (investmentAccountElements.isEmpty()) null else ArrangementViewGroup {
                this.metadata = group.metadata
                this.elements = investmentAccountElements
            }
        this.investmentAccounts =
            uiDataMapper.arrangementGroupToInvestmentAccounts.convert(investmentAccountGroup.toConversionParams())
    }

    private fun ArrangementViewGroup?.toConversionParams(): ArrangementGroupToProductKindItemsMapperParams =
        ArrangementGroupToProductKindItemsMapperParams {
            this.arrangementViewGroup = this@toConversionParams
        }

    private fun ArrangementViewGroupElement.getProductType() =
        attributes?.getValue("productKindUri")

    private fun Map<String, ArrangementViewGroupVariant>?.getValue(key: String) =
        this?.get(key)?.value

    private companion object {
        private const val CURRENT_ACCOUNT = "current-account"
        private const val SAVINGS_ACCOUNT = "savings-account"
        private const val TERM_DEPOSIT = "term-deposit"
        private const val LOAN = "loan"
        private const val CREDIT_CARD = "credit-card"
        private const val DEBIT_CARD = "debit-card"
        private const val INVESTMENT_ACCOUNT = "investment-account"
    }
}
