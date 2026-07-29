package defpackage;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nTextStringSimpleNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextStringSimpleNode.kt\nandroidx/compose/foundation/text/modifiers/TextStringSimpleNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 5 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,470:1\n1#2:471\n26#3:472\n26#3:473\n256#4:474\n696#5:475\n696#5:476\n*S KotlinDebug\n*F\n+ 1 TextStringSimpleNode.kt\nandroidx/compose/foundation/text/modifiers/TextStringSimpleNode\n*L\n362#1:472\n363#1:473\n422#1:474\n447#1:475\n449#1:476\n*E\n"})
public final class r6g extends androidx.compose.ui.e.d implements jj8, th4, qee {
    public static final int p1 = 8;

    @dza
    public String X;

    @dza
    public s6g Y;

    @dza
    public lc6.b Z;
    public int g1;
    public boolean h1;
    public int i1;
    public int j1;

    @k1b
    public z92 k1;

    @k1b
    public Map<pm, Integer> l1;

    @k1b
    public pwb m1;

    @k1b
    public gm6<? super List<d5g>, Boolean> n1;

    @k1b
    public a o1;

    public static final class b extends ah8 implements gm6<List<d5g>, Boolean> {
        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza List<d5g> list) {
            pwb layoutCache = r6g.this.getLayoutCache();
            s6g s6gVar = r6g.this.Y;
            z92 z92Var = r6g.this.k1;
            d5g d5gVarSlowCreateTextLayoutResultOrNull = layoutCache.slowCreateTextLayoutResultOrNull(s6gVar.m4306mergedA7vx0o((16777214 & 1) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : z92Var != null ? z92Var.m5608invoke0d7_KjU() : e92.b.m1620getUnspecified0d7_KjU(), (16777214 & 2) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : 0L, (16777214 & 4) != 0 ? null : null, (16777214 & 8) != 0 ? null : null, (16777214 & 16) != 0 ? null : null, (16777214 & 32) != 0 ? null : null, (16777214 & 64) != 0 ? null : null, (16777214 & 128) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : 0L, (16777214 & 256) != 0 ? null : null, (16777214 & 512) != 0 ? null : null, (16777214 & 1024) != 0 ? null : null, (16777214 & 2048) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : 0L, (16777214 & 4096) != 0 ? null : null, (16777214 & 8192) != 0 ? null : null, (16777214 & 16384) != 0 ? null : null, (16777214 & 32768) != 0 ? a1g.b.m13getUnspecifiede0LSkKk() : 0, (16777214 & 65536) != 0 ? u1g.b.m4575getUnspecifieds_7Xco() : 0, (16777214 & 131072) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : 0L, (16777214 & 262144) != 0 ? null : null, (16777214 & 524288) != 0 ? null : null, (16777214 & 1048576) != 0 ? gt8.b.m2031getUnspecifiedrAG3T2k() : 0, (16777214 & 2097152) != 0 ? gc7.b.m1938getUnspecifiedvmbZdU8() : 0, (16777214 & 4194304) != 0 ? null : null, (16777214 & 8388608) != 0 ? null : null));
            if (d5gVarSlowCreateTextLayoutResultOrNull != null) {
                list.add(d5gVarSlowCreateTextLayoutResultOrNull);
            } else {
                d5gVarSlowCreateTextLayoutResultOrNull = null;
            }
            return Boolean.valueOf(d5gVarSlowCreateTextLayoutResultOrNull != null);
        }
    }

    public static final class c extends ah8 implements gm6<iz, Boolean> {
        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza iz izVar) {
            r6g.this.setSubstitution(izVar.getText());
            r6g.this.invalidateForTranslate();
            return Boolean.TRUE;
        }
    }

    public static final class d extends ah8 implements gm6<Boolean, Boolean> {
        public d() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
            return invoke(bool.booleanValue());
        }

        @dza
        public final Boolean invoke(boolean z) {
            if (r6g.this.o1 == null) {
                return Boolean.FALSE;
            }
            a aVar = r6g.this.o1;
            if (aVar != null) {
                aVar.setShowingSubstitution(z);
            }
            r6g.this.invalidateForTranslate();
            return Boolean.TRUE;
        }
    }

    public static final class e extends ah8 implements dm6<Boolean> {
        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            r6g.this.clearSubstitution();
            r6g.this.invalidateForTranslate();
            return Boolean.TRUE;
        }
    }

    public static final class f extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(t tVar) {
            super(1);
            this.a = tVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            t.a.place$default(aVar, this.a, 0, 0, 0.0f, 4, null);
        }
    }

    public /* synthetic */ r6g(String str, s6g s6gVar, lc6.b bVar, int i, boolean z, int i2, int i3, z92 z92Var, oo3 oo3Var) {
        this(str, s6gVar, bVar, i, z, i2, i3, z92Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearSubstitution() {
        this.o1 = null;
    }

    private static /* synthetic */ void getBaselineCache$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final pwb getLayoutCache() {
        if (this.m1 == null) {
            this.m1 = new pwb(this.X, this.Y, this.Z, this.g1, this.h1, this.i1, this.j1, null);
        }
        pwb pwbVar = this.m1;
        t08.checkNotNull(pwbVar);
        return pwbVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidateForTranslate() {
        ree.invalidateSemantics(this);
        mj8.invalidateMeasurement(this);
        uh4.invalidateDraw(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean setSubstitution(String str) {
        u1h u1hVar;
        a aVar = this.o1;
        if (aVar == null) {
            a aVar2 = new a(this.X, str, false, null, 12, null);
            pwb pwbVar = new pwb(str, this.Y, this.Z, this.g1, this.h1, this.i1, this.j1, null);
            pwbVar.setDensity$foundation_release(getLayoutCache().getDensity$foundation_release());
            aVar2.setLayoutCache(pwbVar);
            this.o1 = aVar2;
            return true;
        }
        if (t08.areEqual(str, aVar.getSubstitution())) {
            return false;
        }
        aVar.setSubstitution(str);
        pwb layoutCache = aVar.getLayoutCache();
        if (layoutCache != null) {
            layoutCache.m3898updateL6sJoHM(str, this.Y, this.Z, this.g1, this.h1, this.i1, this.j1);
            u1hVar = u1h.a;
        } else {
            u1hVar = null;
        }
        return u1hVar != null;
    }

    @Override // defpackage.qee
    public void applySemantics(@dza dfe dfeVar) {
        gm6 bVar = this.n1;
        if (bVar == null) {
            bVar = new b();
            this.n1 = bVar;
        }
        afe.setText(dfeVar, new iz(this.X, null, null, 6, null));
        a aVar = this.o1;
        if (aVar != null) {
            afe.setShowingTextSubstitution(dfeVar, aVar.isShowingSubstitution());
            afe.setTextSubstitution(dfeVar, new iz(aVar.getSubstitution(), null, null, 6, null));
        }
        afe.setTextSubstitution$default(dfeVar, null, new c(), 1, null);
        afe.showTextSubstitution$default(dfeVar, null, new d(), 1, null);
        afe.clearTextSubstitution$default(dfeVar, null, new e(), 1, null);
        afe.getTextLayoutResult$default(dfeVar, null, bVar, 1, null);
    }

    public final void doInvalidations(boolean z, boolean z2, boolean z3) {
        if (z2 || z3) {
            getLayoutCache().m3898updateL6sJoHM(this.X, this.Y, this.Z, this.g1, this.h1, this.i1, this.j1);
        }
        if (isAttached()) {
            if (z2 || (z && this.n1 != null)) {
                ree.invalidateSemantics(this);
            }
            if (z2 || z3) {
                mj8.invalidateMeasurement(this);
                uh4.invalidateDraw(this);
            }
            if (z) {
                uh4.invalidateDraw(this);
            }
        }
    }

    @Override // defpackage.th4
    public void draw(@dza lv2 lv2Var) {
        if (isAttached()) {
            pwb layoutCache = getLayoutCache(lv2Var);
            iwb paragraph$foundation_release = layoutCache.getParagraph$foundation_release();
            if (paragraph$foundation_release == null) {
                throw new IllegalArgumentException(("no paragraph (layoutCache=" + this.m1 + ", textSubstitution=" + this.o1 + ')').toString());
            }
            cp1 canvas = lv2Var.getDrawContext().getCanvas();
            boolean didOverflow$foundation_release = layoutCache.getDidOverflow$foundation_release();
            if (didOverflow$foundation_release) {
                float fM5248getWidthimpl = xu7.m5248getWidthimpl(layoutCache.m3895getLayoutSizeYbymL2g$foundation_release());
                float fM5247getHeightimpl = xu7.m5247getHeightimpl(layoutCache.m3895getLayoutSizeYbymL2g$foundation_release());
                canvas.save();
                cp1.m1065clipRectN_I0leg$default(canvas, 0.0f, 0.0f, fM5248getWidthimpl, fM5247getHeightimpl, 0, 16, null);
            }
            try {
                o1g textDecoration = this.Y.getTextDecoration();
                if (textDecoration == null) {
                    textDecoration = o1g.b.getNone();
                }
                o1g o1gVar = textDecoration;
                dpe shadow = this.Y.getShadow();
                if (shadow == null) {
                    shadow = dpe.d.getNone();
                }
                dpe dpeVar = shadow;
                fi4 drawStyle = this.Y.getDrawStyle();
                if (drawStyle == null) {
                    drawStyle = oj5.a;
                }
                fi4 fi4Var = drawStyle;
                qc1 brush = this.Y.getBrush();
                if (brush != null) {
                    iwb.m2323painthn5TExg$default(paragraph$foundation_release, canvas, brush, this.Y.getAlpha(), dpeVar, o1gVar, fi4Var, 0, 64, null);
                } else {
                    z92 z92Var = this.k1;
                    long jM5608invoke0d7_KjU = z92Var != null ? z92Var.m5608invoke0d7_KjU() : e92.b.m1620getUnspecified0d7_KjU();
                    if (jM5608invoke0d7_KjU == 16) {
                        jM5608invoke0d7_KjU = this.Y.m4291getColor0d7_KjU() != 16 ? this.Y.m4291getColor0d7_KjU() : e92.b.m1610getBlack0d7_KjU();
                    }
                    iwb.m2321paintLG529CI$default(paragraph$foundation_release, canvas, jM5608invoke0d7_KjU, dpeVar, o1gVar, fi4Var, 0, 32, null);
                }
            } finally {
                if (didOverflow$foundation_release) {
                    canvas.restore();
                }
            }
        }
    }

    @Override // defpackage.jj8
    public int maxIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return getLayoutCache(n08Var).intrinsicHeight(i, n08Var.getLayoutDirection());
    }

    @Override // defpackage.jj8
    public int maxIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return getLayoutCache(n08Var).maxIntrinsicWidth(n08Var.getLayoutDirection());
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        pwb layoutCache = getLayoutCache(nVar);
        boolean zM3896layoutWithConstraintsK40F9xA = layoutCache.m3896layoutWithConstraintsK40F9xA(j, nVar.getLayoutDirection());
        layoutCache.getObserveFontChanges$foundation_release();
        iwb paragraph$foundation_release = layoutCache.getParagraph$foundation_release();
        t08.checkNotNull(paragraph$foundation_release);
        long jM3895getLayoutSizeYbymL2g$foundation_release = layoutCache.m3895getLayoutSizeYbymL2g$foundation_release();
        if (zM3896layoutWithConstraintsK40F9xA) {
            mj8.invalidateLayer(this);
            Map<pm, Integer> linkedHashMap = this.l1;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>(2);
            }
            linkedHashMap.put(qm.getFirstBaseline(), Integer.valueOf(Math.round(paragraph$foundation_release.getFirstBaseline())));
            linkedHashMap.put(qm.getLastBaseline(), Integer.valueOf(Math.round(paragraph$foundation_release.getLastBaseline())));
            this.l1 = linkedHashMap;
        }
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(ku2.b.m2971fitPrioritizingWidthZbe2FdA(xu7.m5248getWidthimpl(jM3895getLayoutSizeYbymL2g$foundation_release), xu7.m5248getWidthimpl(jM3895getLayoutSizeYbymL2g$foundation_release), xu7.m5247getHeightimpl(jM3895getLayoutSizeYbymL2g$foundation_release), xu7.m5247getHeightimpl(jM3895getLayoutSizeYbymL2g$foundation_release)));
        int iM5248getWidthimpl = xu7.m5248getWidthimpl(jM3895getLayoutSizeYbymL2g$foundation_release);
        int iM5247getHeightimpl = xu7.m5247getHeightimpl(jM3895getLayoutSizeYbymL2g$foundation_release);
        Map<pm, Integer> map = this.l1;
        t08.checkNotNull(map);
        return nVar.layout(iM5248getWidthimpl, iM5247getHeightimpl, map, new f(tVarMo1911measureBRTryo0));
    }

    @Override // defpackage.jj8
    public int minIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return getLayoutCache(n08Var).intrinsicHeight(i, n08Var.getLayoutDirection());
    }

    @Override // defpackage.jj8
    public int minIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return getLayoutCache(n08Var).minIntrinsicWidth(n08Var.getLayoutDirection());
    }

    public final boolean updateDraw(@k1b z92 z92Var, @dza s6g s6gVar) {
        boolean zAreEqual = t08.areEqual(z92Var, this.k1);
        this.k1 = z92Var;
        return (zAreEqual && s6gVar.hasSameDrawAffectingAttributes(this.Y)) ? false : true;
    }

    /* JADX INFO: renamed from: updateLayoutRelatedArgs-HuAbxIM, reason: not valid java name */
    public final boolean m4102updateLayoutRelatedArgsHuAbxIM(@dza s6g s6gVar, int i, int i2, boolean z, @dza lc6.b bVar, int i3) {
        boolean z2 = !this.Y.hasSameLayoutAffectingAttributes(s6gVar);
        this.Y = s6gVar;
        if (this.j1 != i) {
            this.j1 = i;
            z2 = true;
        }
        if (this.i1 != i2) {
            this.i1 = i2;
            z2 = true;
        }
        if (this.h1 != z) {
            this.h1 = z;
            z2 = true;
        }
        if (!t08.areEqual(this.Z, bVar)) {
            this.Z = bVar;
            z2 = true;
        }
        if (w5g.m5003equalsimpl0(this.g1, i3)) {
            return z2;
        }
        this.g1 = i3;
        return true;
    }

    public final boolean updateText(@dza String str) {
        if (t08.areEqual(this.X, str)) {
            return false;
        }
        this.X = str;
        clearSubstitution();
        return true;
    }

    public /* synthetic */ r6g(String str, s6g s6gVar, lc6.b bVar, int i, boolean z, int i2, int i3, z92 z92Var, int i4, oo3 oo3Var) {
        this(str, s6gVar, bVar, (i4 & 8) != 0 ? w5g.b.m5010getClipgIe3tQ8() : i, (i4 & 16) != 0 ? true : z, (i4 & 32) != 0 ? Integer.MAX_VALUE : i2, (i4 & 64) != 0 ? 1 : i3, (i4 & 128) != 0 ? null : z92Var, null);
    }

    private r6g(String str, s6g s6gVar, lc6.b bVar, int i, boolean z, int i2, int i3, z92 z92Var) {
        this.X = str;
        this.Y = s6gVar;
        this.Z = bVar;
        this.g1 = i;
        this.h1 = z;
        this.i1 = i2;
        this.j1 = i3;
        this.k1 = z92Var;
    }

    @ddf(parameters = 0)
    public static final class a {
        public static final int e = 8;

        @dza
        public final String a;

        @dza
        public String b;
        public boolean c;

        @k1b
        public pwb d;

        public a(@dza String str, @dza String str2, boolean z, @k1b pwb pwbVar) {
            this.a = str;
            this.b = str2;
            this.c = z;
            this.d = pwbVar;
        }

        public static /* synthetic */ a copy$default(a aVar, String str, String str2, boolean z, pwb pwbVar, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.a;
            }
            if ((i & 2) != 0) {
                str2 = aVar.b;
            }
            if ((i & 4) != 0) {
                z = aVar.c;
            }
            if ((i & 8) != 0) {
                pwbVar = aVar.d;
            }
            return aVar.copy(str, str2, z, pwbVar);
        }

        @dza
        public final String component1() {
            return this.a;
        }

        @dza
        public final String component2() {
            return this.b;
        }

        public final boolean component3() {
            return this.c;
        }

        @k1b
        public final pwb component4() {
            return this.d;
        }

        @dza
        public final a copy(@dza String str, @dza String str2, boolean z, @k1b pwb pwbVar) {
            return new a(str, str2, z, pwbVar);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return t08.areEqual(this.a, aVar.a) && t08.areEqual(this.b, aVar.b) && this.c == aVar.c && t08.areEqual(this.d, aVar.d);
        }

        @k1b
        public final pwb getLayoutCache() {
            return this.d;
        }

        @dza
        public final String getOriginal() {
            return this.a;
        }

        @dza
        public final String getSubstitution() {
            return this.b;
        }

        public int hashCode() {
            int iHashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Boolean.hashCode(this.c)) * 31;
            pwb pwbVar = this.d;
            return iHashCode + (pwbVar == null ? 0 : pwbVar.hashCode());
        }

        public final boolean isShowingSubstitution() {
            return this.c;
        }

        public final void setLayoutCache(@k1b pwb pwbVar) {
            this.d = pwbVar;
        }

        public final void setShowingSubstitution(boolean z) {
            this.c = z;
        }

        public final void setSubstitution(@dza String str) {
            this.b = str;
        }

        @dza
        public String toString() {
            return "TextSubstitution(layoutCache=" + this.d + ", isShowingSubstitution=" + this.c + ')';
        }

        public /* synthetic */ a(String str, String str2, boolean z, pwb pwbVar, int i, oo3 oo3Var) {
            this(str, str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : pwbVar);
        }
    }

    private final pwb getLayoutCache(cz3 cz3Var) {
        pwb layoutCache;
        a aVar = this.o1;
        if (aVar != null && aVar.isShowingSubstitution() && (layoutCache = aVar.getLayoutCache()) != null) {
            layoutCache.setDensity$foundation_release(cz3Var);
            return layoutCache;
        }
        pwb layoutCache2 = getLayoutCache();
        layoutCache2.setDensity$foundation_release(cz3Var);
        return layoutCache2;
    }
}
