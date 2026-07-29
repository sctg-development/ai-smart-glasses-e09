package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class q5g {

    @dza
    public static final a f = new a(null);
    public static final int g = 0;

    @dza
    public final lc6.b a;

    @dza
    public final cz3 b;

    @dza
    public final ti8 c;
    public final int d;

    @k1b
    public final z4g e;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final d5g layout(c5g c5gVar) {
            fma fmaVar = new fma(c5gVar.getText(), t6g.resolveDefaults(c5gVar.getStyle(), c5gVar.getLayoutDirection()), c5gVar.getPlaceholders(), c5gVar.getDensity(), c5gVar.getFontFamilyResolver());
            int iM2964getMinWidthimpl = ku2.m2964getMinWidthimpl(c5gVar.m997getConstraintsmsEJaDk());
            int iM2962getMaxWidthimpl = ((c5gVar.getSoftWrap() || w5g.m5003equalsimpl0(c5gVar.m998getOverflowgIe3tQ8(), w5g.b.m5011getEllipsisgIe3tQ8())) && ku2.m2958getHasBoundedWidthimpl(c5gVar.m997getConstraintsmsEJaDk())) ? ku2.m2962getMaxWidthimpl(c5gVar.m997getConstraintsmsEJaDk()) : Integer.MAX_VALUE;
            int maxLines = (c5gVar.getSoftWrap() || !w5g.m5003equalsimpl0(c5gVar.m998getOverflowgIe3tQ8(), w5g.b.m5011getEllipsisgIe3tQ8())) ? c5gVar.getMaxLines() : 1;
            if (iM2964getMinWidthimpl != iM2962getMaxWidthimpl) {
                iM2962getMaxWidthimpl = y6d.coerceIn(owb.ceilToInt(fmaVar.getMaxIntrinsicWidth()), iM2964getMinWidthimpl, iM2962getMaxWidthimpl);
            }
            ema emaVar = new ema(fmaVar, ku2.b.m2971fitPrioritizingWidthZbe2FdA(0, iM2962getMaxWidthimpl, 0, ku2.m2961getMaxHeightimpl(c5gVar.m997getConstraintsmsEJaDk())), maxLines, w5g.m5003equalsimpl0(c5gVar.m998getOverflowgIe3tQ8(), w5g.b.m5011getEllipsisgIe3tQ8()), null);
            return new d5g(c5gVar, emaVar, nu2.m3480constrain4WqzIAM(c5gVar.m997getConstraintsmsEJaDk(), yu7.IntSize((int) Math.ceil(emaVar.getWidth()), (int) Math.ceil(emaVar.getHeight()))), null);
        }

        private a() {
        }
    }

    public q5g(@dza lc6.b bVar, @dza cz3 cz3Var, @dza ti8 ti8Var, int i) {
        this.a = bVar;
        this.b = cz3Var;
        this.c = ti8Var;
        this.d = i;
        this.e = i > 0 ? new z4g(i) : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: measure-xDpz5zY$default, reason: not valid java name */
    public static /* synthetic */ d5g m3913measurexDpz5zY$default(q5g q5gVar, iz izVar, s6g s6gVar, int i, boolean z, int i2, List list, long j, ti8 ti8Var, cz3 cz3Var, lc6.b bVar, boolean z2, int i3, Object obj) {
        return q5gVar.m3915measurexDpz5zY(izVar, (i3 & 2) != 0 ? s6g.d.getDefault() : s6gVar, (i3 & 4) != 0 ? w5g.b.m5010getClipgIe3tQ8() : i, (i3 & 8) != 0 ? true : z, (i3 & 16) != 0 ? Integer.MAX_VALUE : i2, (i3 & 32) != 0 ? t82.emptyList() : list, (i3 & 64) != 0 ? nu2.Constraints$default(0, 0, 0, 0, 15, null) : j, (i3 & 128) != 0 ? q5gVar.c : ti8Var, (i3 & 256) != 0 ? q5gVar.b : cz3Var, (i3 & 512) != 0 ? q5gVar.a : bVar, (i3 & 1024) != 0 ? false : z2);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: measure-wNUYSr0, reason: not valid java name */
    public final d5g m3914measurewNUYSr0(@dza String str, @dza s6g s6gVar, int i, boolean z, int i2, long j, @dza ti8 ti8Var, @dza cz3 cz3Var, @dza lc6.b bVar, boolean z2) {
        return m3913measurexDpz5zY$default(this, new iz(str, null, null, 6, null), s6gVar, i, z, i2, null, j, ti8Var, cz3Var, bVar, z2, 32, null);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: measure-xDpz5zY, reason: not valid java name */
    public final d5g m3915measurexDpz5zY(@dza iz izVar, @dza s6g s6gVar, int i, boolean z, int i2, @dza List<iz.c<efc>> list, long j, @dza ti8 ti8Var, @dza cz3 cz3Var, @dza lc6.b bVar, boolean z2) {
        z4g z4gVar;
        c5g c5gVar = new c5g(izVar, s6gVar, list, i2, z, i, cz3Var, ti8Var, bVar, j, (oo3) null);
        d5g d5gVar = (z2 || (z4gVar = this.e) == null) ? null : z4gVar.get(c5gVar);
        if (d5gVar != null) {
            return d5gVar.m1242copyO0kMr_c(c5gVar, nu2.m3480constrain4WqzIAM(j, yu7.IntSize(owb.ceilToInt(d5gVar.getMultiParagraph().getWidth()), owb.ceilToInt(d5gVar.getMultiParagraph().getHeight()))));
        }
        d5g d5gVarLayout = f.layout(c5gVar);
        z4g z4gVar2 = this.e;
        if (z4gVar2 == null) {
            return d5gVarLayout;
        }
        z4gVar2.put(c5gVar, d5gVarLayout);
        return d5gVarLayout;
    }

    public /* synthetic */ q5g(lc6.b bVar, cz3 cz3Var, ti8 ti8Var, int i, int i2, oo3 oo3Var) {
        this(bVar, cz3Var, ti8Var, (i2 & 8) != 0 ? s5g.a : i);
    }
}
