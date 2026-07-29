package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ec6 extends e.d implements crg {

    @dza
    public static final a Z = new a(null);
    public static final int g1 = 8;

    @dza
    public gm6<? super ri8, u1h> X;

    @dza
    public final Object Y = Z;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public ec6(@dza gm6<? super ri8, u1h> gm6Var) {
        this.X = gm6Var;
    }

    @dza
    public final gm6<ri8, u1h> getOnPositioned() {
        return this.X;
    }

    @Override // defpackage.crg
    @dza
    public Object getTraverseKey() {
        return this.Y;
    }

    public final void onFocusBoundsChanged(@k1b ri8 ri8Var) {
        this.X.invoke(ri8Var);
        ec6 ec6Var = (ec6) drg.findNearestAncestor(this);
        if (ec6Var != null) {
            ec6Var.onFocusBoundsChanged(ri8Var);
        }
    }

    public final void setOnPositioned(@dza gm6<? super ri8, u1h> gm6Var) {
        this.X = gm6Var;
    }
}
