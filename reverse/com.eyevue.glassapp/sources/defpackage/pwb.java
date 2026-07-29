package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nParagraphLayoutCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParagraphLayoutCache.kt\nandroidx/compose/foundation/text/modifiers/ParagraphLayoutCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,398:1\n1#2:399\n*E\n"})
public final class pwb {
    public static final int s = 8;

    @dza
    public String a;

    @dza
    public s6g b;

    @dza
    public lc6.b c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public long h;

    @k1b
    public cz3 i;

    @k1b
    public iwb j;
    public boolean k;
    public long l;

    @k1b
    public kfa m;

    @k1b
    public mwb n;

    @k1b
    public ti8 o;
    public long p;
    public int q;
    public int r;

    public /* synthetic */ pwb(String str, s6g s6gVar, lc6.b bVar, int i, boolean z, int i2, int i3, oo3 oo3Var) {
        this(str, s6gVar, bVar, i, z, i2, i3);
    }

    /* JADX INFO: renamed from: layoutText-K40F9xA, reason: not valid java name */
    private final iwb m3893layoutTextK40F9xA(long j, ti8 ti8Var) {
        mwb layoutDirection = setLayoutDirection(ti8Var);
        return owb.m3815Paragraph_EkL_Y(layoutDirection, dk8.m1351finalConstraintstfFHcEY(j, this.e, this.d, layoutDirection.getMaxIntrinsicWidth()), dk8.m1352finalMaxLinesxdlQI24(this.e, this.d, this.f), w5g.m5003equalsimpl0(this.d, w5g.b.m5011getEllipsisgIe3tQ8()));
    }

    private final void markDirty() {
        this.j = null;
        this.n = null;
        this.o = null;
        this.q = -1;
        this.r = -1;
        this.p = ku2.b.m2972fixedJhjzzOo(0, 0);
        this.l = yu7.IntSize(0, 0);
        this.k = false;
    }

    /* JADX INFO: renamed from: newLayoutWillBeDifferent-K40F9xA, reason: not valid java name */
    private final boolean m3894newLayoutWillBeDifferentK40F9xA(long j, ti8 ti8Var) {
        mwb mwbVar;
        iwb iwbVar = this.j;
        if (iwbVar == null || (mwbVar = this.n) == null || mwbVar.getHasStaleResolvedFonts() || ti8Var != this.o) {
            return true;
        }
        if (ku2.m2955equalsimpl0(j, this.p)) {
            return false;
        }
        return ku2.m2962getMaxWidthimpl(j) != ku2.m2962getMaxWidthimpl(this.p) || ((float) ku2.m2961getMaxHeightimpl(j)) < iwbVar.getHeight() || iwbVar.getDidExceedMaxLines();
    }

    private final mwb setLayoutDirection(ti8 ti8Var) {
        mwb mwbVarParagraphIntrinsics$default = this.n;
        if (mwbVarParagraphIntrinsics$default == null || ti8Var != this.o || mwbVarParagraphIntrinsics$default.getHasStaleResolvedFonts()) {
            this.o = ti8Var;
            String str = this.a;
            s6g s6gVarResolveDefaults = t6g.resolveDefaults(this.b, ti8Var);
            cz3 cz3Var = this.i;
            t08.checkNotNull(cz3Var);
            mwbVarParagraphIntrinsics$default = nwb.ParagraphIntrinsics$default(str, s6gVarResolveDefaults, (List) null, (List) null, cz3Var, this.c, 12, (Object) null);
        }
        this.n = mwbVarParagraphIntrinsics$default;
        return mwbVarParagraphIntrinsics$default;
    }

    @k1b
    public final cz3 getDensity$foundation_release() {
        return this.i;
    }

    public final boolean getDidOverflow$foundation_release() {
        return this.k;
    }

    /* JADX INFO: renamed from: getLayoutSize-YbymL2g$foundation_release, reason: not valid java name */
    public final long m3895getLayoutSizeYbymL2g$foundation_release() {
        return this.l;
    }

    @dza
    public final u1h getObserveFontChanges$foundation_release() {
        mwb mwbVar = this.n;
        if (mwbVar != null) {
            mwbVar.getHasStaleResolvedFonts();
        }
        return u1h.a;
    }

    @k1b
    public final iwb getParagraph$foundation_release() {
        return this.j;
    }

    public final int intrinsicHeight(int i, @dza ti8 ti8Var) {
        int i2 = this.q;
        int i3 = this.r;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        int iCeilToIntPx = s1g.ceilToIntPx(m3893layoutTextK40F9xA(nu2.Constraints(0, i, 0, Integer.MAX_VALUE), ti8Var).getHeight());
        this.q = i;
        this.r = iCeilToIntPx;
        return iCeilToIntPx;
    }

    /* JADX INFO: renamed from: layoutWithConstraints-K40F9xA, reason: not valid java name */
    public final boolean m3896layoutWithConstraintsK40F9xA(long j, @dza ti8 ti8Var) {
        boolean z = true;
        if (this.g > 1) {
            kfa.a aVar = kfa.h;
            kfa kfaVar = this.m;
            s6g s6gVar = this.b;
            cz3 cz3Var = this.i;
            t08.checkNotNull(cz3Var);
            kfa kfaVarFrom = aVar.from(kfaVar, ti8Var, s6gVar, cz3Var, this.c);
            this.m = kfaVarFrom;
            j = kfaVarFrom.m2886coerceMinLinesOh53vG4$foundation_release(j, this.g);
        }
        boolean z2 = false;
        if (m3894newLayoutWillBeDifferentK40F9xA(j, ti8Var)) {
            iwb iwbVarM3893layoutTextK40F9xA = m3893layoutTextK40F9xA(j, ti8Var);
            this.p = j;
            long jM3480constrain4WqzIAM = nu2.m3480constrain4WqzIAM(j, yu7.IntSize(s1g.ceilToIntPx(iwbVarM3893layoutTextK40F9xA.getWidth()), s1g.ceilToIntPx(iwbVarM3893layoutTextK40F9xA.getHeight())));
            this.l = jM3480constrain4WqzIAM;
            if (!w5g.m5003equalsimpl0(this.d, w5g.b.m5012getVisiblegIe3tQ8()) && (xu7.m5248getWidthimpl(jM3480constrain4WqzIAM) < iwbVarM3893layoutTextK40F9xA.getWidth() || xu7.m5247getHeightimpl(jM3480constrain4WqzIAM) < iwbVarM3893layoutTextK40F9xA.getHeight())) {
                z2 = true;
            }
            this.k = z2;
            this.j = iwbVarM3893layoutTextK40F9xA;
            return true;
        }
        if (!ku2.m2955equalsimpl0(j, this.p)) {
            iwb iwbVar = this.j;
            t08.checkNotNull(iwbVar);
            long jM3480constrain4WqzIAM2 = nu2.m3480constrain4WqzIAM(j, yu7.IntSize(s1g.ceilToIntPx(Math.min(iwbVar.getMaxIntrinsicWidth(), iwbVar.getWidth())), s1g.ceilToIntPx(iwbVar.getHeight())));
            this.l = jM3480constrain4WqzIAM2;
            if (w5g.m5003equalsimpl0(this.d, w5g.b.m5012getVisiblegIe3tQ8()) || (xu7.m5248getWidthimpl(jM3480constrain4WqzIAM2) >= iwbVar.getWidth() && xu7.m5247getHeightimpl(jM3480constrain4WqzIAM2) >= iwbVar.getHeight())) {
                z = false;
            }
            this.k = z;
            this.p = j;
        }
        return false;
    }

    public final int maxIntrinsicWidth(@dza ti8 ti8Var) {
        return s1g.ceilToIntPx(setLayoutDirection(ti8Var).getMaxIntrinsicWidth());
    }

    public final int minIntrinsicWidth(@dza ti8 ti8Var) {
        return s1g.ceilToIntPx(setLayoutDirection(ti8Var).getMinIntrinsicWidth());
    }

    public final void setDensity$foundation_release(@k1b cz3 cz3Var) {
        cz3 cz3Var2 = this.i;
        long jM4695constructorimpl = cz3Var != null ? up7.m4695constructorimpl(cz3Var) : up7.b.m4703getUnspecifiedL26CHvs();
        if (cz3Var2 == null) {
            this.i = cz3Var;
            this.h = jM4695constructorimpl;
        } else if (cz3Var == null || !up7.m4697equalsimpl0(this.h, jM4695constructorimpl)) {
            this.i = cz3Var;
            this.h = jM4695constructorimpl;
            markDirty();
        }
    }

    public final void setDidOverflow$foundation_release(boolean z) {
        this.k = z;
    }

    /* JADX INFO: renamed from: setLayoutSize-ozmzZPI$foundation_release, reason: not valid java name */
    public final void m3897setLayoutSizeozmzZPI$foundation_release(long j) {
        this.l = j;
    }

    public final void setParagraph$foundation_release(@k1b iwb iwbVar) {
        this.j = iwbVar;
    }

    @k1b
    public final d5g slowCreateTextLayoutResultOrNull(@dza s6g s6gVar) {
        cz3 cz3Var;
        ti8 ti8Var = this.o;
        if (ti8Var == null || (cz3Var = this.i) == null) {
            return null;
        }
        iz izVar = new iz(this.a, null, null, 6, null);
        if (this.j == null || this.n == null) {
            return null;
        }
        long jM2953copyZbe2FdA$default = ku2.m2953copyZbe2FdA$default(this.p, 0, 0, 0, 0, 10, null);
        return new d5g(new c5g(izVar, s6gVar, t82.emptyList(), this.f, this.e, this.d, cz3Var, ti8Var, this.c, jM2953copyZbe2FdA$default, (oo3) null), new ema(new fma(izVar, s6gVar, (List<iz.c<efc>>) t82.emptyList(), cz3Var, this.c), jM2953copyZbe2FdA$default, this.f, w5g.m5003equalsimpl0(this.d, w5g.b.m5011getEllipsisgIe3tQ8()), null), this.l, null);
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ParagraphLayoutCache(paragraph=");
        sb.append(this.j != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) up7.m4701toStringimpl(this.h));
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: update-L6sJoHM, reason: not valid java name */
    public final void m3898updateL6sJoHM(@dza String str, @dza s6g s6gVar, @dza lc6.b bVar, int i, boolean z, int i2, int i3) {
        this.a = str;
        this.b = s6gVar;
        this.c = bVar;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
        markDirty();
    }

    private pwb(String str, s6g s6gVar, lc6.b bVar, int i, boolean z, int i2, int i3) {
        this.a = str;
        this.b = s6gVar;
        this.c = bVar;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
        this.h = up7.b.m4703getUnspecifiedL26CHvs();
        this.l = yu7.IntSize(0, 0);
        this.p = ku2.b.m2972fixedJhjzzOo(0, 0);
        this.q = -1;
        this.r = -1;
    }

    public /* synthetic */ pwb(String str, s6g s6gVar, lc6.b bVar, int i, boolean z, int i2, int i3, int i4, oo3 oo3Var) {
        this(str, s6gVar, bVar, (i4 & 8) != 0 ? w5g.b.m5010getClipgIe3tQ8() : i, (i4 & 16) != 0 ? true : z, (i4 & 32) != 0 ? Integer.MAX_VALUE : i2, (i4 & 64) != 0 ? 1 : i3, null);
    }
}
