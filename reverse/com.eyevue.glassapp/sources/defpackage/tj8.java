package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLayoutNodeDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScopeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,133:1\n78#2:134\n76#2:135\n*S KotlinDebug\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScopeKt\n*L\n119#1:134\n120#1:135\n*E\n"})
public final class tj8 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final e.d nextDrawNode(ww3 ww3Var) {
        int iM4014constructorimpl = qxa.m4014constructorimpl(4);
        int iM4014constructorimpl2 = qxa.m4014constructorimpl(2);
        e.d child$ui_release = ww3Var.getNode().getChild$ui_release();
        if (child$ui_release == null || (child$ui_release.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) == 0) {
            return null;
        }
        while (child$ui_release != null && (child$ui_release.getKindSet$ui_release() & iM4014constructorimpl2) == 0) {
            if ((child$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                return child$ui_release;
            }
            child$ui_release = child$ui_release.getChild$ui_release();
        }
        return null;
    }
}
