package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLayoutNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNodeKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,1554:1\n66#2,9:1555\n*S KotlinDebug\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNodeKt\n*L\n1540#1:1555,9\n*E\n"})
public final class uj8 {
    public static final boolean a = false;

    @dza
    public static final cz3 b = ez3.Density$default(1.0f, 0.0f, 2, null);

    public static final void add(@dza qj8 qj8Var, @dza qj8 qj8Var2) {
        qj8Var.insertAt$ui_release(qj8Var.getChildren$ui_release().size(), qj8Var2);
    }

    @dza
    public static final gtb requireOwner(@dza qj8 qj8Var) {
        gtb owner$ui_release = qj8Var.getOwner$ui_release();
        if (owner$ui_release != null) {
            return owner$ui_release;
        }
        op7.throwIllegalStateExceptionForNullCheck("LayoutNode should be attached to an owner");
        throw new bg8();
    }
}
