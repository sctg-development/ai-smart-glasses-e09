package androidx.compose.ui;

import defpackage.ddf;
import defpackage.dza;
import defpackage.wn2;
import defpackage.xw3;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class d extends e.d {
    public static final int Y = 8;

    @dza
    public wn2 X;

    public d(@dza wn2 wn2Var) {
        this.X = wn2Var;
    }

    @dza
    public final wn2 getMap() {
        return this.X;
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        xw3.requireLayoutNode(this).setCompositionLocalMap(this.X);
    }

    public final void setMap(@dza wn2 wn2Var) {
        this.X = wn2Var;
        xw3.requireLayoutNode(this).setCompositionLocalMap(wn2Var);
    }
}
