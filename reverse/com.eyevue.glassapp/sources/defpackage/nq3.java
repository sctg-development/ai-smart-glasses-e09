package defpackage;

import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class nq3 implements fy9 {
    public static final int d = 8;

    @dza
    public final l08 a;

    @dza
    public final o08 b;

    @dza
    public final r08 c;

    public nq3(@dza l08 l08Var, @dza o08 o08Var, @dza r08 r08Var) {
        this.a = l08Var;
        this.b = o08Var;
        this.c = r08Var;
    }

    @dza
    public final l08 getMeasurable() {
        return this.a;
    }

    @Override // defpackage.l08
    @k1b
    public Object getParentData() {
        return this.a.getParentData();
    }

    @Override // defpackage.l08
    public int maxIntrinsicHeight(int i) {
        return this.a.maxIntrinsicHeight(i);
    }

    @Override // defpackage.l08
    public int maxIntrinsicWidth(int i) {
        return this.a.maxIntrinsicWidth(i);
    }

    @Override // defpackage.fy9
    @dza
    /* JADX INFO: renamed from: measure-BRTryo0 */
    public t mo1911measureBRTryo0(long j) {
        if (this.c == r08.Width) {
            return new er5(this.b == o08.Max ? this.a.maxIntrinsicWidth(ku2.m2961getMaxHeightimpl(j)) : this.a.minIntrinsicWidth(ku2.m2961getMaxHeightimpl(j)), ku2.m2957getHasBoundedHeightimpl(j) ? ku2.m2961getMaxHeightimpl(j) : 32767);
        }
        return new er5(ku2.m2958getHasBoundedWidthimpl(j) ? ku2.m2962getMaxWidthimpl(j) : 32767, this.b == o08.Max ? this.a.maxIntrinsicHeight(ku2.m2962getMaxWidthimpl(j)) : this.a.minIntrinsicHeight(ku2.m2962getMaxWidthimpl(j)));
    }

    @Override // defpackage.l08
    public int minIntrinsicHeight(int i) {
        return this.a.minIntrinsicHeight(i);
    }

    @Override // defpackage.l08
    public int minIntrinsicWidth(int i) {
        return this.a.minIntrinsicWidth(i);
    }
}
