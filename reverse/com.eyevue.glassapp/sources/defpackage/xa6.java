package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class xa6 extends e.d implements va6 {

    @dza
    public gm6<? super qb6, u1h> X;

    public xa6(@dza gm6<? super qb6, u1h> gm6Var) {
        this.X = gm6Var;
    }

    @dza
    public final gm6<qb6, u1h> getOnFocusEvent() {
        return this.X;
    }

    @Override // defpackage.va6
    public void onFocusEvent(@dza qb6 qb6Var) {
        this.X.invoke(qb6Var);
    }

    public final void setOnFocusEvent(@dza gm6<? super qb6, u1h> gm6Var) {
        this.X = gm6Var;
    }
}
