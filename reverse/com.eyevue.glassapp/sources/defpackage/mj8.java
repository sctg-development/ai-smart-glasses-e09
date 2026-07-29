package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLayoutModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutModifierNode.kt\nandroidx/compose/ui/node/LayoutModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,405:1\n76#2:406\n*S KotlinDebug\n*F\n+ 1 LayoutModifierNode.kt\nandroidx/compose/ui/node/LayoutModifierNodeKt\n*L\n149#1:406\n*E\n"})
public final class mj8 {
    public static final void invalidateLayer(@dza jj8 jj8Var) {
        xw3.m5280requireCoordinator64DMado(jj8Var, qxa.m4014constructorimpl(2)).invalidateLayer();
    }

    public static final void invalidateMeasurement(@dza jj8 jj8Var) {
        xw3.requireLayoutNode(jj8Var).invalidateMeasurements$ui_release();
    }

    public static final void invalidatePlacement(@dza jj8 jj8Var) {
        qj8.requestRelayout$ui_release$default(xw3.requireLayoutNode(jj8Var), false, 1, null);
    }

    public static final void remeasureSync(@dza jj8 jj8Var) {
        xw3.requireLayoutNode(jj8Var).forceRemeasure();
    }

    public static final void requestRemeasure(@dza jj8 jj8Var) {
        qj8.requestRemeasure$ui_release$default(xw3.requireLayoutNode(jj8Var), false, false, false, 7, null);
    }
}
