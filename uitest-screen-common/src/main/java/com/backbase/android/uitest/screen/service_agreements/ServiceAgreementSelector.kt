package com.backbase.android.uitest.screen.service_agreements

import android.view.View
import androidx.constraintlayout.widget.ConstraintLayout
import com.backbase.android.business.journey.workspaces.R
import com.google.android.material.card.MaterialCardView
import com.google.android.material.textview.MaterialTextView
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object ServiceAgreementSelector : Screen<ServiceAgreementSelector>() {

    private val workspaceList: KRecyclerView = KRecyclerView({
        withId(R.id.workspaceListView)
    }, itemTypeBuilder = {
        itemType(ServiceAgreementSelector::WorkspaceItems)
    })

    private class WorkspaceItems(parent: Matcher<View>) : KRecyclerItem<WorkspaceItems>(parent) {
        private val item = KView {
            isDescendantOfA { MaterialCardView::class.java }
            isInstanceOf(ConstraintLayout::class.java)
            withId(R.id.workspaceName)
        }
    }

    fun selectWorkspace(index: Int) {
        workspaceList.childAt<WorkspaceItems>(index) {
            click()
        }
    }

    fun selectWorkspace(workspaceName: String) {
        KTextView {
            isDescendantOfA { MaterialCardView::class.java }
            isInstanceOf(MaterialTextView::class.java)
            withId(R.id.workspaceName)
            withText(workspaceName)
        }.click()
    }
}