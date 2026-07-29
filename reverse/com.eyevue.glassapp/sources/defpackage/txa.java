package defpackage;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class txa {

    @dza
    public static final txa a = new txa();
    public static final int b = 0;

    public interface a {
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        jy9 mo653measure3p2s80s(@dza p40 p40Var, @dza fy9 fy9Var, long j);
    }

    public static final class b implements fy9 {

        @dza
        public final l08 a;

        @dza
        public final d b;

        @dza
        public final e c;

        public b(@dza l08 l08Var, @dza d dVar, @dza e eVar) {
            this.a = l08Var;
            this.b = dVar;
            this.c = eVar;
        }

        @dza
        public final l08 getMeasurable() {
            return this.a;
        }

        @dza
        public final d getMinMax() {
            return this.b;
        }

        @Override // defpackage.l08
        @k1b
        public Object getParentData() {
            return this.a.getParentData();
        }

        @dza
        public final e getWidthHeight() {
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
            if (this.c == e.Width) {
                return new c(this.b == d.Max ? this.a.maxIntrinsicWidth(ku2.m2961getMaxHeightimpl(j)) : this.a.minIntrinsicWidth(ku2.m2961getMaxHeightimpl(j)), ku2.m2957getHasBoundedHeightimpl(j) ? ku2.m2961getMaxHeightimpl(j) : 32767);
            }
            return new c(ku2.m2958getHasBoundedWidthimpl(j) ? ku2.m2962getMaxWidthimpl(j) : 32767, this.b == d.Max ? this.a.maxIntrinsicHeight(ku2.m2962getMaxWidthimpl(j)) : this.a.minIntrinsicHeight(ku2.m2962getMaxWidthimpl(j)));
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

    public static final class c extends t {
        public c(int i, int i2) {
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

    public enum d {
        Min,
        Max
    }

    public enum e {
        Width,
        Height
    }

    public interface f {
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        jy9 mo2480measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j);
    }

    private txa() {
    }

    public final int maxHeight$ui_release(@dza a aVar, @dza o40 o40Var, @dza l08 l08Var, int i) {
        return aVar.mo653measure3p2s80s(new androidx.compose.ui.layout.a(o40Var, o40Var.getLayoutDirection()), new b(l08Var, d.Max, e.Height), nu2.Constraints$default(0, i, 0, 0, 13, null)).getHeight();
    }

    public final int maxWidth$ui_release(@dza a aVar, @dza o40 o40Var, @dza l08 l08Var, int i) {
        return aVar.mo653measure3p2s80s(new androidx.compose.ui.layout.a(o40Var, o40Var.getLayoutDirection()), new b(l08Var, d.Max, e.Width), nu2.Constraints$default(0, 0, 0, i, 7, null)).getWidth();
    }

    public final int minHeight$ui_release(@dza a aVar, @dza o40 o40Var, @dza l08 l08Var, int i) {
        return aVar.mo653measure3p2s80s(new androidx.compose.ui.layout.a(o40Var, o40Var.getLayoutDirection()), new b(l08Var, d.Min, e.Height), nu2.Constraints$default(0, i, 0, 0, 13, null)).getHeight();
    }

    public final int minWidth$ui_release(@dza a aVar, @dza o40 o40Var, @dza l08 l08Var, int i) {
        return aVar.mo653measure3p2s80s(new androidx.compose.ui.layout.a(o40Var, o40Var.getLayoutDirection()), new b(l08Var, d.Min, e.Width), nu2.Constraints$default(0, 0, 0, i, 7, null)).getWidth();
    }

    public final int maxHeight$ui_release(@dza f fVar, @dza n08 n08Var, @dza l08 l08Var, int i) {
        return fVar.mo2480measure3p2s80s(new androidx.compose.ui.layout.f(n08Var, n08Var.getLayoutDirection()), new b(l08Var, d.Max, e.Height), nu2.Constraints$default(0, i, 0, 0, 13, null)).getHeight();
    }

    public final int maxWidth$ui_release(@dza f fVar, @dza n08 n08Var, @dza l08 l08Var, int i) {
        return fVar.mo2480measure3p2s80s(new androidx.compose.ui.layout.f(n08Var, n08Var.getLayoutDirection()), new b(l08Var, d.Max, e.Width), nu2.Constraints$default(0, 0, 0, i, 7, null)).getWidth();
    }

    public final int minHeight$ui_release(@dza f fVar, @dza n08 n08Var, @dza l08 l08Var, int i) {
        return fVar.mo2480measure3p2s80s(new androidx.compose.ui.layout.f(n08Var, n08Var.getLayoutDirection()), new b(l08Var, d.Min, e.Height), nu2.Constraints$default(0, i, 0, 0, 13, null)).getHeight();
    }

    public final int minWidth$ui_release(@dza f fVar, @dza n08 n08Var, @dza l08 l08Var, int i) {
        return fVar.mo2480measure3p2s80s(new androidx.compose.ui.layout.f(n08Var, n08Var.getLayoutDirection()), new b(l08Var, d.Min, e.Width), nu2.Constraints$default(0, 0, 0, i, 7, null)).getWidth();
    }
}
