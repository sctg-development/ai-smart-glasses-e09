package defpackage;

import androidx.compose.ui.focus.FocusTargetNode;

/* JADX INFO: loaded from: classes.dex */
public final class vb6 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final xb6 getFocusTransactionManager(FocusTargetNode focusTargetNode) {
        qj8 layoutNode;
        gtb owner$ui_release;
        hb6 focusOwner;
        nxa coordinator$ui_release = focusTargetNode.getNode().getCoordinator$ui_release();
        if (coordinator$ui_release == null || (layoutNode = coordinator$ui_release.getLayoutNode()) == null || (owner$ui_release = layoutNode.getOwner$ui_release()) == null || (focusOwner = owner$ui_release.getFocusOwner()) == null) {
            return null;
        }
        return focusOwner.getFocusTransactionManager();
    }

    public static final void invalidateFocusTarget(@dza FocusTargetNode focusTargetNode) {
        xw3.requireOwner(focusTargetNode).getFocusOwner().scheduleInvalidation(focusTargetNode);
    }

    @dza
    public static final xb6 requireTransactionManager(@dza FocusTargetNode focusTargetNode) {
        return xw3.requireOwner(focusTargetNode).getFocusOwner().getFocusTransactionManager();
    }
}
