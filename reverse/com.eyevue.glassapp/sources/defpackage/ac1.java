package defpackage;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class ac1 {

    public static final class a implements tb1 {
        public final /* synthetic */ ww3 a;

        public a(ww3 ww3Var) {
            this.a = ww3Var;
        }

        @Override // defpackage.tb1
        @k1b
        public final Object bringChildIntoView(@dza ri8 ri8Var, @dza dm6<ocd> dm6Var, @dza uy2<? super u1h> uy2Var) {
            View viewRequireView = yw3.requireView(this.a);
            long jPositionInRoot = si8.positionInRoot(ri8Var);
            ocd ocdVarInvoke = dm6Var.invoke();
            ocd ocdVarM3564translatek4lQ0M = ocdVarInvoke != null ? ocdVarInvoke.m3564translatek4lQ0M(jPositionInRoot) : null;
            if (ocdVarM3564translatek4lQ0M != null) {
                viewRequireView.requestRectangleOnScreen(ac1.toRect(ocdVarM3564translatek4lQ0M), false);
            }
            return u1h.a;
        }
    }

    @dza
    public static final tb1 defaultBringIntoViewParent(@dza ww3 ww3Var) {
        return new a(ww3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Rect toRect(ocd ocdVar) {
        return new Rect((int) ocdVar.getLeft(), (int) ocdVar.getTop(), (int) ocdVar.getRight(), (int) ocdVar.getBottom());
    }
}
