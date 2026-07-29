package androidx.compose.foundation.relocation;

import androidx.compose.ui.e;
import defpackage.ac1;
import defpackage.drg;
import defpackage.dza;
import defpackage.k1b;
import defpackage.ocd;
import defpackage.ri8;
import defpackage.tb1;
import defpackage.u55;
import defpackage.ww3;
import defpackage.zb1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b {
    @dza
    @u55
    public static final e bringIntoViewResponder(@dza e eVar, @dza zb1 zb1Var) {
        return eVar.then(new BringIntoViewResponderElement(zb1Var));
    }

    @k1b
    public static final tb1 findBringIntoViewParent(@dza ww3 ww3Var) {
        if (!ww3Var.getNode().isAttached()) {
            return null;
        }
        tb1 tb1Var = (tb1) drg.findNearestAncestor(ww3Var, c.g1);
        return tb1Var == null ? ac1.defaultBringIntoViewParent(ww3Var) : tb1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ocd localRectOf$BringIntoViewRequesterKt__BringIntoViewResponderKt(ri8 ri8Var, ri8 ri8Var2, ocd ocdVar) {
        return ocdVar.m3564translatek4lQ0M(ri8Var.localBoundingBoxOf(ri8Var2, false).m3562getTopLeftF1C5BW0());
    }
}
