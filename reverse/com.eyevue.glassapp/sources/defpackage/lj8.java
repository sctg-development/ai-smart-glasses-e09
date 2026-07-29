package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLayoutModifierNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinatorKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,321:1\n42#2,7:322\n*S KotlinDebug\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinatorKt\n*L\n299#1:322,7\n*E\n"})
public final class lj8 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int calculateAlignmentAndPlaceChildAsNeeded(b99 b99Var, pm pmVar) {
        b99 child = b99Var.getChild();
        if (!(child != null)) {
            op7.throwIllegalStateException("Child of " + b99Var + " cannot be null when calculating alignment line");
        }
        if (b99Var.getMeasureResult$ui_release().getAlignmentLines().containsKey(pmVar)) {
            Integer num = b99Var.getMeasureResult$ui_release().getAlignmentLines().get(pmVar);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int i = child.get(pmVar);
        if (i == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        child.setShallowPlacing$ui_release(true);
        b99Var.setPlacingForAlignment$ui_release(true);
        b99Var.replace$ui_release();
        child.setShallowPlacing$ui_release(false);
        b99Var.setPlacingForAlignment$ui_release(false);
        return i + (pmVar instanceof u87 ? gu7.m2080getYimpl(child.mo876getPositionnOccac()) : gu7.m2079getXimpl(child.mo876getPositionnOccac()));
    }
}
