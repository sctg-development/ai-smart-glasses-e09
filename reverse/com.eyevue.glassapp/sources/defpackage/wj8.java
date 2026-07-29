package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLayoutNodeLayoutDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegateKt\n+ 2 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,1962:1\n205#2:1963\n476#3,11:1964\n*S KotlinDebug\n*F\n+ 1 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegateKt\n*L\n1857#1:1963\n1857#1:1964,11\n*E\n"})
public final class wj8 {

    @dza
    public static final String a = "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()";

    public static final boolean isOutMostLookaheadRoot(@dza qj8 qj8Var) {
        if (qj8Var.getLookaheadRoot$ui_release() != null) {
            qj8 parent$ui_release = qj8Var.getParent$ui_release();
            if ((parent$ui_release != null ? parent$ui_release.getLookaheadRoot$ui_release() : null) == null || qj8Var.getLayoutDelegate$ui_release().getDetachedFromParentLookaheadPass$ui_release()) {
                return true;
            }
        }
        return false;
    }

    private static final <T extends fy9> void updateChildMeasurables(qj8 qj8Var, pqa<T> pqaVar, gm6<? super qj8, ? extends T> gm6Var) {
        pqa<qj8> pqaVar2 = qj8Var.get_children$ui_release();
        int size = pqaVar2.getSize();
        if (size > 0) {
            qj8[] content = pqaVar2.getContent();
            int i = 0;
            do {
                qj8 qj8Var2 = content[i];
                if (pqaVar.getSize() <= i) {
                    pqaVar.add(gm6Var.invoke(qj8Var2));
                } else {
                    pqaVar.set(i, gm6Var.invoke(qj8Var2));
                }
                i++;
            } while (i < size);
        }
        pqaVar.removeRange(qj8Var.getChildren$ui_release().size(), pqaVar.getSize());
    }
}
