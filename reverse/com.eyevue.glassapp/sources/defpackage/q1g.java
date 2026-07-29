package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,349:1\n1#2:350\n*E\n"})
@edf
public final class q1g {

    @dza
    public static final a l = new a(null);
    public static final int m = 0;

    @dza
    public final iz a;

    @dza
    public final s6g b;
    public final int c;
    public final int d;
    public final boolean e;
    public final int f;

    @dza
    public final cz3 g;

    @dza
    public final lc6.b h;

    @dza
    public final List<iz.c<efc>> i;

    @k1b
    public fma j;

    @k1b
    public ti8 k;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        public final void paint(@dza cp1 cp1Var, @dza d5g d5gVar) {
            y5g.a.paint(cp1Var, d5gVar);
        }

        private a() {
        }
    }

    public /* synthetic */ q1g(iz izVar, s6g s6gVar, int i, int i2, boolean z, int i3, cz3 cz3Var, lc6.b bVar, List list, oo3 oo3Var) {
        this(izVar, s6gVar, i, i2, z, i3, cz3Var, bVar, list);
    }

    private final fma getNonNullIntrinsics() {
        fma fmaVar = this.j;
        if (fmaVar != null) {
            return fmaVar;
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }

    /* JADX INFO: renamed from: layout-NN6Ew-U$default, reason: not valid java name */
    public static /* synthetic */ d5g m3902layoutNN6EwU$default(q1g q1gVar, long j, ti8 ti8Var, d5g d5gVar, int i, Object obj) {
        if ((i & 4) != 0) {
            d5gVar = null;
        }
        return q1gVar.m3905layoutNN6EwU(j, ti8Var, d5gVar);
    }

    /* JADX INFO: renamed from: layoutText-K40F9xA, reason: not valid java name */
    private final ema m3903layoutTextK40F9xA(long j, ti8 ti8Var) {
        layoutIntrinsics(ti8Var);
        int iM2964getMinWidthimpl = ku2.m2964getMinWidthimpl(j);
        int iM2962getMaxWidthimpl = ((this.e || w5g.m5003equalsimpl0(this.f, w5g.b.m5011getEllipsisgIe3tQ8())) && ku2.m2958getHasBoundedWidthimpl(j)) ? ku2.m2962getMaxWidthimpl(j) : Integer.MAX_VALUE;
        int i = (this.e || !w5g.m5003equalsimpl0(this.f, w5g.b.m5011getEllipsisgIe3tQ8())) ? this.c : 1;
        if (iM2964getMinWidthimpl != iM2962getMaxWidthimpl) {
            iM2962getMaxWidthimpl = y6d.coerceIn(getMaxIntrinsicWidth(), iM2964getMinWidthimpl, iM2962getMaxWidthimpl);
        }
        return new ema(getNonNullIntrinsics(), ku2.b.m2971fitPrioritizingWidthZbe2FdA(0, iM2962getMaxWidthimpl, 0, ku2.m2961getMaxHeightimpl(j)), i, w5g.m5003equalsimpl0(this.f, w5g.b.m5011getEllipsisgIe3tQ8()), null);
    }

    @dza
    public final cz3 getDensity() {
        return this.g;
    }

    @dza
    public final lc6.b getFontFamilyResolver() {
        return this.h;
    }

    @k1b
    public final ti8 getIntrinsicsLayoutDirection$foundation_release() {
        return this.k;
    }

    public final int getMaxIntrinsicWidth() {
        return s1g.ceilToIntPx(getNonNullIntrinsics().getMaxIntrinsicWidth());
    }

    public final int getMaxLines() {
        return this.c;
    }

    public final int getMinIntrinsicWidth() {
        return s1g.ceilToIntPx(getNonNullIntrinsics().getMinIntrinsicWidth());
    }

    public final int getMinLines() {
        return this.d;
    }

    /* JADX INFO: renamed from: getOverflow-gIe3tQ8, reason: not valid java name */
    public final int m3904getOverflowgIe3tQ8() {
        return this.f;
    }

    @k1b
    public final fma getParagraphIntrinsics$foundation_release() {
        return this.j;
    }

    @dza
    public final List<iz.c<efc>> getPlaceholders() {
        return this.i;
    }

    public final boolean getSoftWrap() {
        return this.e;
    }

    @dza
    public final s6g getStyle() {
        return this.b;
    }

    @dza
    public final iz getText() {
        return this.a;
    }

    @dza
    /* JADX INFO: renamed from: layout-NN6Ew-U, reason: not valid java name */
    public final d5g m3905layoutNN6EwU(long j, @dza ti8 ti8Var, @k1b d5g d5gVar) {
        if (d5gVar != null && b5g.m872canReuse7_7YC6M(d5gVar, this.a, this.b, this.i, this.c, this.e, this.f, this.g, ti8Var, this.h, j)) {
            return d5gVar.m1242copyO0kMr_c(new c5g(d5gVar.getLayoutInput().getText(), this.b, d5gVar.getLayoutInput().getPlaceholders(), d5gVar.getLayoutInput().getMaxLines(), d5gVar.getLayoutInput().getSoftWrap(), d5gVar.getLayoutInput().m998getOverflowgIe3tQ8(), d5gVar.getLayoutInput().getDensity(), d5gVar.getLayoutInput().getLayoutDirection(), d5gVar.getLayoutInput().getFontFamilyResolver(), j, (oo3) null), nu2.m3480constrain4WqzIAM(j, yu7.IntSize(s1g.ceilToIntPx(d5gVar.getMultiParagraph().getWidth()), s1g.ceilToIntPx(d5gVar.getMultiParagraph().getHeight()))));
        }
        ema emaVarM3903layoutTextK40F9xA = m3903layoutTextK40F9xA(j, ti8Var);
        return new d5g(new c5g(this.a, this.b, this.i, this.c, this.e, this.f, this.g, ti8Var, this.h, j, (oo3) null), emaVarM3903layoutTextK40F9xA, nu2.m3480constrain4WqzIAM(j, yu7.IntSize(s1g.ceilToIntPx(emaVarM3903layoutTextK40F9xA.getWidth()), s1g.ceilToIntPx(emaVarM3903layoutTextK40F9xA.getHeight()))), null);
    }

    public final void layoutIntrinsics(@dza ti8 ti8Var) {
        fma fmaVar = this.j;
        if (fmaVar == null || ti8Var != this.k || fmaVar.getHasStaleResolvedFonts()) {
            this.k = ti8Var;
            fmaVar = new fma(this.a, t6g.resolveDefaults(this.b, ti8Var), this.i, this.g, this.h);
        }
        this.j = fmaVar;
    }

    public final void setIntrinsicsLayoutDirection$foundation_release(@k1b ti8 ti8Var) {
        this.k = ti8Var;
    }

    public final void setParagraphIntrinsics$foundation_release(@k1b fma fmaVar) {
        this.j = fmaVar;
    }

    private q1g(iz izVar, s6g s6gVar, int i, int i2, boolean z, int i3, cz3 cz3Var, lc6.b bVar, List<iz.c<efc>> list) {
        this.a = izVar;
        this.b = s6gVar;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = i3;
        this.g = cz3Var;
        this.h = bVar;
        this.i = list;
        if (i <= 0) {
            throw new IllegalArgumentException("no maxLines");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("no minLines");
        }
        if (i2 > i) {
            throw new IllegalArgumentException("minLines greater than maxLines");
        }
    }

    public /* synthetic */ q1g(iz izVar, s6g s6gVar, int i, int i2, boolean z, int i3, cz3 cz3Var, lc6.b bVar, List list, int i4, oo3 oo3Var) {
        this(izVar, s6gVar, (i4 & 4) != 0 ? Integer.MAX_VALUE : i, (i4 & 8) != 0 ? 1 : i2, (i4 & 16) != 0 ? true : z, (i4 & 32) != 0 ? w5g.b.m5010getClipgIe3tQ8() : i3, cz3Var, bVar, (i4 & 256) != 0 ? t82.emptyList() : list, null);
    }
}
