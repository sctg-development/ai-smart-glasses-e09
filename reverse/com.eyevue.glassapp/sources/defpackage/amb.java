package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class amb extends e.d implements cv6 {

    @dza
    public gm6<? super ri8, u1h> X;

    public amb(@dza gm6<? super ri8, u1h> gm6Var) {
        this.X = gm6Var;
    }

    @dza
    public final gm6<ri8, u1h> getCallback() {
        return this.X;
    }

    @Override // defpackage.cv6
    public void onGloballyPositioned(@dza ri8 ri8Var) {
        this.X.invoke(ri8Var);
    }

    public final void setCallback(@dza gm6<? super ri8, u1h> gm6Var) {
        this.X = gm6Var;
    }
}
