package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nDrawModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawModifierNode.kt\nandroidx/compose/ui/node/DrawModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,44:1\n74#2:45\n*S KotlinDebug\n*F\n+ 1 DrawModifierNode.kt\nandroidx/compose/ui/node/DrawModifierNodeKt\n*L\n41#1:45\n*E\n"})
public final class uh4 {
    public static final void invalidateDraw(@dza th4 th4Var) {
        if (th4Var.getNode().isAttached()) {
            xw3.m5280requireCoordinator64DMado(th4Var, qxa.m4014constructorimpl(1)).invalidateLayer();
        }
    }
}
