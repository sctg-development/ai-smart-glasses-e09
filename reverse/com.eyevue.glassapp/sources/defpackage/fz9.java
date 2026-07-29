package defpackage;

import androidx.compose.ui.layout.f;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
public final class fz9 {

    @dza
    public static final fz9 a = new fz9();

    public static final class a implements fy9 {

        @dza
        public final l08 a;

        @dza
        public final c b;

        @dza
        public final d c;

        public a(@dza l08 l08Var, @dza c cVar, @dza d dVar) {
            this.a = l08Var;
            this.b = cVar;
            this.c = dVar;
        }

        @dza
        public final l08 getMeasurable() {
            return this.a;
        }

        @dza
        public final c getMinMax() {
            return this.b;
        }

        @Override // defpackage.l08
        @k1b
        public Object getParentData() {
            return this.a.getParentData();
        }

        @dza
        public final d getWidthHeight() {
            return this.c;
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
            if (this.c == d.Width) {
                return new b(this.b == c.Max ? this.a.maxIntrinsicWidth(ku2.m2961getMaxHeightimpl(j)) : this.a.minIntrinsicWidth(ku2.m2961getMaxHeightimpl(j)), ku2.m2957getHasBoundedHeightimpl(j) ? ku2.m2961getMaxHeightimpl(j) : 32767);
            }
            return new b(ku2.m2958getHasBoundedWidthimpl(j) ? ku2.m2962getMaxWidthimpl(j) : 32767, this.b == c.Max ? this.a.maxIntrinsicHeight(ku2.m2962getMaxWidthimpl(j)) : this.a.minIntrinsicHeight(ku2.m2962getMaxWidthimpl(j)));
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

    public static final class b extends t {
        public b(int i, int i2) {
            f(yu7.IntSize(i, i2));
        }

        @Override // androidx.compose.ui.layout.t
        public void d(long j, float f, @k1b gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var) {
        }

        @Override // defpackage.oy9
        public int get(@dza pm pmVar) {
            return Integer.MIN_VALUE;
        }
    }

    public enum c {
        Min,
        Max
    }

    public enum d {
        Width,
        Height
    }

    private fz9() {
    }

    public final int maxHeight(@dza hj8 hj8Var, @dza n08 n08Var, @dza l08 l08Var, int i) {
        return hj8Var.mo214measure3p2s80s(new f(n08Var, n08Var.getLayoutDirection()), new a(l08Var, c.Max, d.Height), nu2.Constraints$default(0, i, 0, 0, 13, null)).getHeight();
    }

    public final int maxWidth(@dza hj8 hj8Var, @dza n08 n08Var, @dza l08 l08Var, int i) {
        return hj8Var.mo214measure3p2s80s(new f(n08Var, n08Var.getLayoutDirection()), new a(l08Var, c.Max, d.Width), nu2.Constraints$default(0, 0, 0, i, 7, null)).getWidth();
    }

    public final int minHeight(@dza hj8 hj8Var, @dza n08 n08Var, @dza l08 l08Var, int i) {
        return hj8Var.mo214measure3p2s80s(new f(n08Var, n08Var.getLayoutDirection()), new a(l08Var, c.Min, d.Height), nu2.Constraints$default(0, i, 0, 0, 13, null)).getHeight();
    }

    public final int minWidth(@dza hj8 hj8Var, @dza n08 n08Var, @dza l08 l08Var, int i) {
        return hj8Var.mo214measure3p2s80s(new f(n08Var, n08Var.getLayoutDirection()), new a(l08Var, c.Min, d.Width), nu2.Constraints$default(0, 0, 0, i, 7, null)).getWidth();
    }
}
