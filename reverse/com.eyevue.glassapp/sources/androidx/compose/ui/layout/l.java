package androidx.compose.ui.layout;

import defpackage.c99;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.e99;
import defpackage.k1b;
import defpackage.nxa;
import defpackage.oo3;
import defpackage.ri8;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class l implements k {
    public static final int b = 8;

    @k1b
    public dm6<? extends ri8> a;

    /* JADX WARN: Multi-variable type inference failed */
    public l() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // androidx.compose.ui.layout.k
    @dza
    public ri8 getLookaheadScopeCoordinates(@dza t.a aVar) {
        dm6<? extends ri8> dm6Var = this.a;
        t08.checkNotNull(dm6Var);
        return dm6Var.invoke();
    }

    @k1b
    public final dm6<ri8> getScopeCoordinates() {
        return this.a;
    }

    public final void setScopeCoordinates(@k1b dm6<? extends ri8> dm6Var) {
        this.a = dm6Var;
    }

    @Override // androidx.compose.ui.layout.k
    @dza
    public ri8 toLookaheadCoordinates(@dza ri8 ri8Var) {
        e99 lookaheadLayoutCoordinates;
        e99 e99Var = ri8Var instanceof e99 ? (e99) ri8Var : null;
        if (e99Var != null) {
            return e99Var;
        }
        t08.checkNotNull(ri8Var, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        nxa nxaVar = (nxa) ri8Var;
        c99 lookaheadDelegate = nxaVar.getLookaheadDelegate();
        return (lookaheadDelegate == null || (lookaheadLayoutCoordinates = lookaheadDelegate.getLookaheadLayoutCoordinates()) == null) ? nxaVar : lookaheadLayoutCoordinates;
    }

    public l(@k1b dm6<? extends ri8> dm6Var) {
        this.a = dm6Var;
    }

    public /* synthetic */ l(dm6 dm6Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : dm6Var);
    }
}
