package defpackage;

import androidx.compose.ui.layout.n;

/* JADX INFO: loaded from: classes.dex */
public final class k08 extends q08 {

    @dza
    public p08 X;
    public boolean Y;

    public k08(@dza p08 p08Var, boolean z) {
        this.X = p08Var;
        this.Y = z;
    }

    @Override // defpackage.q08
    /* JADX INFO: renamed from: calculateContentConstraints-l58MMJ0, reason: not valid java name */
    public long mo2531calculateContentConstraintsl58MMJ0(@dza n nVar, @dza fy9 fy9Var, long j) {
        int iMinIntrinsicHeight = this.X == p08.Min ? fy9Var.minIntrinsicHeight(ku2.m2962getMaxWidthimpl(j)) : fy9Var.maxIntrinsicHeight(ku2.m2962getMaxWidthimpl(j));
        if (iMinIntrinsicHeight < 0) {
            iMinIntrinsicHeight = 0;
        }
        return ku2.b.m2973fixedHeightOenEA2s(iMinIntrinsicHeight);
    }

    @Override // defpackage.q08
    public boolean getEnforceIncoming() {
        return this.Y;
    }

    @dza
    public final p08 getHeight() {
        return this.X;
    }

    @Override // defpackage.q08, defpackage.jj8
    public int maxIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return this.X == p08.Min ? l08Var.minIntrinsicHeight(i) : l08Var.maxIntrinsicHeight(i);
    }

    @Override // defpackage.q08, defpackage.jj8
    public int minIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return this.X == p08.Min ? l08Var.minIntrinsicHeight(i) : l08Var.maxIntrinsicHeight(i);
    }

    public void setEnforceIncoming(boolean z) {
        this.Y = z;
    }

    public final void setHeight(@dza p08 p08Var) {
        this.X = p08Var;
    }
}
