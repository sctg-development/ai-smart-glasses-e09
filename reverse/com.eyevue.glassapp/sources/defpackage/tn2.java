package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nCompositionLocalConsumerModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompositionLocalConsumerModifierNode.kt\nandroidx/compose/ui/node/CompositionLocalConsumerModifierNodeKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,78:1\n42#2,7:79\n*S KotlinDebug\n*F\n+ 1 CompositionLocalConsumerModifierNode.kt\nandroidx/compose/ui/node/CompositionLocalConsumerModifierNodeKt\n*L\n73#1:79,7\n*E\n"})
public final class tn2 {
    public static final <T> T currentValueOf(@dza sn2 sn2Var, @dza qn2<T> qn2Var) {
        if (!sn2Var.getNode().isAttached()) {
            op7.throwIllegalStateException("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        return (T) xw3.requireLayoutNode(sn2Var).getCompositionLocalMap().get(qn2Var);
    }
}
