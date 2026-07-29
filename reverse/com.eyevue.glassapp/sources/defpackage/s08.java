package defpackage;

import androidx.compose.ui.layout.n;

/* JADX INFO: loaded from: classes.dex */
public final class s08 extends q08 {

    @dza
    public p08 X;
    public boolean Y;

    public s08(@dza p08 p08Var, boolean z) {
        this.X = p08Var;
        this.Y = z;
    }

    @Override // defpackage.q08
    /* JADX INFO: renamed from: calculateContentConstraints-l58MMJ0 */
    public long mo2531calculateContentConstraintsl58MMJ0(@dza n nVar, @dza fy9 fy9Var, long j) {
        int iMinIntrinsicWidth = this.X == p08.Min ? fy9Var.minIntrinsicWidth(ku2.m2961getMaxHeightimpl(j)) : fy9Var.maxIntrinsicWidth(ku2.m2961getMaxHeightimpl(j));
        if (iMinIntrinsicWidth < 0) {
            iMinIntrinsicWidth = 0;
        }
        return ku2.b.m2974fixedWidthOenEA2s(iMinIntrinsicWidth);
    }

    @Override // defpackage.q08
    public boolean getEnforceIncoming() {
        return this.Y;
    }

    @dza
    public final p08 getWidth() {
        return this.X;
    }

    @Override // defpackage.q08, defpackage.jj8
    public int maxIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return this.X == p08.Min ? l08Var.minIntrinsicWidth(i) : l08Var.maxIntrinsicWidth(i);
    }

    @Override // defpackage.q08, defpackage.jj8
    public int minIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return this.X == p08.Min ? l08Var.minIntrinsicWidth(i) : l08Var.maxIntrinsicWidth(i);
    }

    public void setEnforceIncoming(boolean z) {
        this.Y = z;
    }

    public final void setWidth(@dza p08 p08Var) {
        this.X = p08Var;
    }
}
