package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSemanticsModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsModifierNode.kt\nandroidx/compose/ui/node/SemanticsModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,107:1\n80#2:108\n80#2:109\n*S KotlinDebug\n*F\n+ 1 SemanticsModifierNode.kt\nandroidx/compose/ui/node/SemanticsModifierNodeKt\n*L\n102#1:108\n105#1:109\n*E\n"})
public final class ree {
    public static final boolean getUseMinimumTouchTarget(@dza mee meeVar) {
        return nee.getOrNull(meeVar, lee.a.getOnClick()) != null;
    }

    public static final void invalidateSemantics(@dza qee qeeVar) {
        xw3.requireLayoutNode(qeeVar).invalidateSemantics$ui_release();
    }

    @dza
    public static final ocd touchBoundsInRoot(@dza e.d dVar, boolean z) {
        if (dVar.getNode().isAttached()) {
            return !z ? si8.boundsInRoot(xw3.m5280requireCoordinator64DMado(dVar, qxa.m4014constructorimpl(8))) : xw3.m5280requireCoordinator64DMado(dVar, qxa.m4014constructorimpl(8)).touchBoundsInRoot();
        }
        return ocd.e.getZero();
    }
}
