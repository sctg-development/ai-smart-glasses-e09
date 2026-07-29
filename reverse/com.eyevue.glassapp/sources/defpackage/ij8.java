package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ij8 extends e.d implements jj8 {
    public static final int Y = 8;

    @dza
    public an6<? super n, ? super fy9, ? super ku2, ? extends jy9> X;

    public ij8(@dza an6<? super n, ? super fy9, ? super ku2, ? extends jy9> an6Var) {
        this.X = an6Var;
    }

    @dza
    public final an6<n, fy9, ku2, jy9> getMeasureBlock() {
        return this.X;
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        return this.X.invoke(nVar, fy9Var, ku2.m2950boximpl(j));
    }

    public final void setMeasureBlock(@dza an6<? super n, ? super fy9, ? super ku2, ? extends jy9> an6Var) {
        this.X = an6Var;
    }

    @dza
    public String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.X + ')';
    }
}
