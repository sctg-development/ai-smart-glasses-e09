package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class ji4 extends e.d implements th4 {

    @dza
    public gm6<? super lv2, u1h> X;

    public ji4(@dza gm6<? super lv2, u1h> gm6Var) {
        this.X = gm6Var;
    }

    @Override // defpackage.th4
    public void draw(@dza lv2 lv2Var) {
        this.X.invoke(lv2Var);
    }

    @dza
    public final gm6<lv2, u1h> getOnDraw() {
        return this.X;
    }

    public final void setOnDraw(@dza gm6<? super lv2, u1h> gm6Var) {
        this.X = gm6Var;
    }
}
