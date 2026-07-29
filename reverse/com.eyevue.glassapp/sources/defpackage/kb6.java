package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.focus.i;

/* JADX INFO: loaded from: classes.dex */
public final class kb6 extends e.d implements ib6 {

    @dza
    public lb6 X;

    public kb6(@dza lb6 lb6Var) {
        this.X = lb6Var;
    }

    @Override // defpackage.ib6
    public void applyFocusProperties(@dza i iVar) {
        this.X.apply(iVar);
    }

    @dza
    public final lb6 getFocusPropertiesScope() {
        return this.X;
    }

    public final void setFocusPropertiesScope(@dza lb6 lb6Var) {
        this.X = lb6Var;
    }
}
