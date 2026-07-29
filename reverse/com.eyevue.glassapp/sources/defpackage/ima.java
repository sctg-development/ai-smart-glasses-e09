package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nMultiParagraphLayoutCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraphLayoutCache.kt\nandroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,358:1\n1#2:359\n*E\n"})
public final class ima {
    public static final int q = 8;

    @dza
    public iz a;

    @dza
    public s6g b;

    @dza
    public lc6.b c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    @k1b
    public List<iz.c<efc>> h;

    @k1b
    public kfa i;
    public long j;

    @k1b
    public cz3 k;

    @k1b
    public fma l;

    @k1b
    public ti8 m;

    @k1b
    public d5g n;
    public int o;
    public int p;

    public /* synthetic */ ima(iz izVar, s6g s6gVar, lc6.b bVar, int i, boolean z, int i2, int i3, List list, oo3 oo3Var) {
        this(izVar, s6gVar, bVar, i, z, i2, i3, list);
    }

    /* JADX INFO: renamed from: layoutText-K40F9xA, reason: not valid java name */
    private final ema m2288layoutTextK40F9xA(long j, ti8 ti8Var) {
        fma layoutDirection = setLayoutDirection(ti8Var);
        return new ema(layoutDirection, dk8.m1351finalConstraintstfFHcEY(j, this.e, this.d, layoutDirection.getMaxIntrinsicWidth()), dk8.m1352finalMaxLinesxdlQI24(this.e, this.d, this.f), w5g.m5003equalsimpl0(this.d, w5g.b.m5011getEllipsisgIe3tQ8()), null);
    }

    private final void markDirty() {
        this.l = null;
        this.n = null;
        this.p = -1;
        this.o = -1;
    }

    /* JADX INFO: renamed from: maxWidth-BRTryo0, reason: not valid java name */
    private final int m2289maxWidthBRTryo0(long j) {
        boolean z = this.e;
        int i = this.d;
        fma fmaVar = this.l;
        t08.checkNotNull(fmaVar);
        return dk8.m1353finalMaxWidthtfFHcEY(j, z, i, fmaVar.getMaxIntrinsicWidth());
    }

    /* JADX INFO: renamed from: newLayoutWillBeDifferent-VKLhPVY, reason: not valid java name */
    private final boolean m2290newLayoutWillBeDifferentVKLhPVY(d5g d5gVar, long j, ti8 ti8Var) {
        if (d5gVar == null || d5gVar.getMultiParagraph().getIntrinsics().getHasStaleResolvedFonts() || ti8Var != d5gVar.getLayoutInput().getLayoutDirection()) {
            return true;
        }
        if (ku2.m2955equalsimpl0(j, d5gVar.getLayoutInput().m997getConstraintsmsEJaDk())) {
            return false;
        }
        return ku2.m2962getMaxWidthimpl(j) != ku2.m2962getMaxWidthimpl(d5gVar.getLayoutInput().m997getConstraintsmsEJaDk()) || ((float) ku2.m2961getMaxHeightimpl(j)) < d5gVar.getMultiParagraph().getHeight() || d5gVar.getMultiParagraph().getDidExceedMaxLines();
    }

    private final fma setLayoutDirection(ti8 ti8Var) {
        fma fmaVar = this.l;
        if (fmaVar == null || ti8Var != this.m || fmaVar.getHasStaleResolvedFonts()) {
            this.m = ti8Var;
            iz izVar = this.a;
            s6g s6gVarResolveDefaults = t6g.resolveDefaults(this.b, ti8Var);
            cz3 cz3Var = this.k;
            t08.checkNotNull(cz3Var);
            lc6.b bVar = this.c;
            List<iz.c<efc>> listEmptyList = this.h;
            if (listEmptyList == null) {
                listEmptyList = t82.emptyList();
            }
            fmaVar = new fma(izVar, s6gVarResolveDefaults, listEmptyList, cz3Var, bVar);
        }
        this.l = fmaVar;
        return fmaVar;
    }

    /* JADX INFO: renamed from: textLayoutResult-VKLhPVY, reason: not valid java name */
    private final d5g m2291textLayoutResultVKLhPVY(ti8 ti8Var, long j, ema emaVar) {
        float fMin = Math.min(emaVar.getIntrinsics().getMaxIntrinsicWidth(), emaVar.getWidth());
        iz izVar = this.a;
        s6g s6gVar = this.b;
        List<iz.c<efc>> listEmptyList = this.h;
        if (listEmptyList == null) {
            listEmptyList = t82.emptyList();
        }
        List<iz.c<efc>> list = listEmptyList;
        int i = this.f;
        boolean z = this.e;
        int i2 = this.d;
        cz3 cz3Var = this.k;
        t08.checkNotNull(cz3Var);
        return new d5g(new c5g(izVar, s6gVar, list, i, z, i2, cz3Var, ti8Var, this.c, j, (oo3) null), emaVar, nu2.m3480constrain4WqzIAM(j, yu7.IntSize(s1g.ceilToIntPx(fMin), s1g.ceilToIntPx(emaVar.getHeight()))), null);
    }

    @k1b
    public final cz3 getDensity$foundation_release() {
        return this.k;
    }

    @k1b
    public final d5g getLayoutOrNull() {
        return this.n;
    }

    @dza
    public final d5g getTextLayoutResult() {
        d5g d5gVar = this.n;
        if (d5gVar != null) {
            return d5gVar;
        }
        throw new IllegalStateException("You must call layoutWithConstraints first");
    }

    public final int intrinsicHeight(int i, @dza ti8 ti8Var) {
        int i2 = this.o;
        int i3 = this.p;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        int iCeilToIntPx = s1g.ceilToIntPx(m2288layoutTextK40F9xA(nu2.Constraints(0, i, 0, Integer.MAX_VALUE), ti8Var).getHeight());
        this.o = i;
        this.p = iCeilToIntPx;
        return iCeilToIntPx;
    }

    /* JADX INFO: renamed from: layoutWithConstraints-K40F9xA, reason: not valid java name */
    public final boolean m2292layoutWithConstraintsK40F9xA(long j, @dza ti8 ti8Var) {
        if (this.g > 1) {
            kfa.a aVar = kfa.h;
            kfa kfaVar = this.i;
            s6g s6gVar = this.b;
            cz3 cz3Var = this.k;
            t08.checkNotNull(cz3Var);
            kfa kfaVarFrom = aVar.from(kfaVar, ti8Var, s6gVar, cz3Var, this.c);
            this.i = kfaVarFrom;
            j = kfaVarFrom.m2886coerceMinLinesOh53vG4$foundation_release(j, this.g);
        }
        if (m2290newLayoutWillBeDifferentVKLhPVY(this.n, j, ti8Var)) {
            this.n = m2291textLayoutResultVKLhPVY(ti8Var, j, m2288layoutTextK40F9xA(j, ti8Var));
            return true;
        }
        d5g d5gVar = this.n;
        t08.checkNotNull(d5gVar);
        if (ku2.m2955equalsimpl0(j, d5gVar.getLayoutInput().m997getConstraintsmsEJaDk())) {
            return false;
        }
        d5g d5gVar2 = this.n;
        t08.checkNotNull(d5gVar2);
        this.n = m2291textLayoutResultVKLhPVY(ti8Var, j, d5gVar2.getMultiParagraph());
        return true;
    }

    public final int maxIntrinsicWidth(@dza ti8 ti8Var) {
        return s1g.ceilToIntPx(setLayoutDirection(ti8Var).getMaxIntrinsicWidth());
    }

    public final int minIntrinsicWidth(@dza ti8 ti8Var) {
        return s1g.ceilToIntPx(setLayoutDirection(ti8Var).getMinIntrinsicWidth());
    }

    public final void setDensity$foundation_release(@k1b cz3 cz3Var) {
        cz3 cz3Var2 = this.k;
        long jM4695constructorimpl = cz3Var != null ? up7.m4695constructorimpl(cz3Var) : up7.b.m4703getUnspecifiedL26CHvs();
        if (cz3Var2 == null) {
            this.k = cz3Var;
            this.j = jM4695constructorimpl;
        } else if (cz3Var == null || !up7.m4697equalsimpl0(this.j, jM4695constructorimpl)) {
            this.k = cz3Var;
            this.j = jM4695constructorimpl;
            markDirty();
        }
    }

    /* JADX INFO: renamed from: update-ZNqEYIc, reason: not valid java name */
    public final void m2293updateZNqEYIc(@dza iz izVar, @dza s6g s6gVar, @dza lc6.b bVar, int i, boolean z, int i2, int i3, @k1b List<iz.c<efc>> list) {
        this.a = izVar;
        this.b = s6gVar;
        this.c = bVar;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
        this.h = list;
        markDirty();
    }

    private ima(iz izVar, s6g s6gVar, lc6.b bVar, int i, boolean z, int i2, int i3, List<iz.c<efc>> list) {
        this.a = izVar;
        this.b = s6gVar;
        this.c = bVar;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
        this.h = list;
        this.j = up7.b.m4703getUnspecifiedL26CHvs();
        this.o = -1;
        this.p = -1;
    }

    public /* synthetic */ ima(iz izVar, s6g s6gVar, lc6.b bVar, int i, boolean z, int i2, int i3, List list, int i4, oo3 oo3Var) {
        this(izVar, s6gVar, bVar, (i4 & 8) != 0 ? w5g.b.m5010getClipgIe3tQ8() : i, (i4 & 16) != 0 ? true : z, (i4 & 32) != 0 ? Integer.MAX_VALUE : i2, (i4 & 64) != 0 ? 1 : i3, (i4 & 128) != 0 ? null : list, null);
    }
}
