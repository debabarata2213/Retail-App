package com.backbase.android.uitest.screen.account_and_transactions

import com.backbase.android.retail.journey.accounts_and_transactions.R
import com.backbase.android.uitest.screen.common.waitForView
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import java.util.concurrent.TimeUnit

/**
 * Created by Backbase RnD BV on 18/12/2023.
 */
object TransactionsExportScreen : Screen<TransactionsExportScreen>() {

    private val loadingIndicator =
        KView { withId(R.id.accountsAndTransactionsJourney_exportedTransactionsScreen_progress) }
    private val preview =
        KView { withId(R.id.accountsAndTransactionsJourney_exportedTransactionsScreen_pdfViewer) }
    private val shareMenuItem = KView { withId(R.id.sharePdf) }

    fun checkIsLoading() {
        loadingIndicator.isVisible()
    }

    fun checkDocumentIsGenerated() {
        waitForView(
            R.id.accountsAndTransactionsJourney_exportedTransactionsScreen_pdfViewer,
            5,
            TimeUnit.SECONDS
        )
        preview.isVisible()
    }

    fun checkDocumentIsShareable() {
        shareMenuItem.isVisible()
        shareMenuItem.isClickable()
    }
}