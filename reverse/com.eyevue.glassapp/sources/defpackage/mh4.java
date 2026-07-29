package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class mh4 extends e.d implements th4 {
    public static final int Y = 8;

    @dza
    public gm6<? super wh4, u1h> X;

    public mh4(@dza gm6<? super wh4, u1h> gm6Var) {
        this.X = gm6Var;
    }

    @Override // defpackage.th4
    public void draw(@dza lv2 lv2Var) {
        this.X.invoke(lv2Var);
        lv2Var.drawContent();
    }

    @dza
    public final gm6<wh4, u1h> getOnDraw() {
        return this.X;
    }

    public final void setOnDraw(@dza gm6<? super wh4, u1h> gm6Var) {
        this.X = gm6Var;
    }
}
