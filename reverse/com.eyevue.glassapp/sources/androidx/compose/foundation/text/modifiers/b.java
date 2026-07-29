package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import defpackage.a1g;
import defpackage.afe;
import defpackage.ah8;
import defpackage.c4f;
import defpackage.c5g;
import defpackage.cp1;
import defpackage.cz3;
import defpackage.d1g;
import defpackage.d5g;
import defpackage.d7g;
import defpackage.ddf;
import defpackage.dfe;
import defpackage.dm6;
import defpackage.dpe;
import defpackage.dza;
import defpackage.e92;
import defpackage.efc;
import defpackage.ema;
import defpackage.fi4;
import defpackage.fy9;
import defpackage.gc7;
import defpackage.gm6;
import defpackage.gt8;
import defpackage.ima;
import defpackage.iz;
import defpackage.jj8;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.kib;
import defpackage.ku2;
import defpackage.l08;
import defpackage.lc6;
import defpackage.lv2;
import defpackage.mj8;
import defpackage.n08;
import defpackage.o1g;
import defpackage.ocd;
import defpackage.ode;
import defpackage.oj5;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.pm;
import defpackage.qc1;
import defpackage.qee;
import defpackage.qm;
import defpackage.ree;
import defpackage.s6g;
import defpackage.t08;
import defpackage.th4;
import defpackage.u1g;
import defpackage.u1h;
import defpackage.ucd;
import defpackage.uh4;
import defpackage.w5g;
import defpackage.wh4;
import defpackage.xu7;
import defpackage.z92;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nTextAnnotatedStringNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextAnnotatedStringNode.kt\nandroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 5 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,589:1\n1#2:590\n26#3:591\n26#3:592\n256#4:593\n696#5:594\n696#5:595\n*S KotlinDebug\n*F\n+ 1 TextAnnotatedStringNode.kt\nandroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode\n*L\n436#1:591\n437#1:592\n525#1:593\n554#1:594\n556#1:595\n*E\n"})
public final class b extends androidx.compose.ui.e.d implements jj8, th4, qee {
    public static final int u1 = 8;

    @dza
    public iz X;

    @dza
    public s6g Y;

    @dza
    public lc6.b Z;

    @k1b
    public gm6<? super d5g, u1h> g1;
    public int h1;
    public boolean i1;
    public int j1;
    public int k1;

    @k1b
    public List<iz.c<efc>> l1;

    @k1b
    public gm6<? super List<ocd>, u1h> m1;

    @k1b
    public ode n1;

    @k1b
    public z92 o1;

    @k1b
    public gm6<? super a, u1h> p1;

    @k1b
    public Map<pm, Integer> q1;

    @k1b
    public ima r1;

    @k1b
    public gm6<? super List<d5g>, Boolean> s1;

    @k1b
    public a t1;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.modifiers.b$b, reason: collision with other inner class name */
    public static final class C0094b extends ah8 implements gm6<List<d5g>, Boolean> {
        public C0094b() {
            super(1);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x00b8  */
        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza List<d5g> list) {
            d5g d5gVarM1241copyO0kMr_c$default;
            d5g layoutOrNull = b.this.getLayoutCache().getLayoutOrNull();
            if (layoutOrNull != null) {
                iz text = layoutOrNull.getLayoutInput().getText();
                s6g s6gVar = b.this.Y;
                z92 z92Var = b.this.o1;
                d5gVarM1241copyO0kMr_c$default = d5g.m1241copyO0kMr_c$default(layoutOrNull, new c5g(text, s6gVar.m4306mergedA7vx0o((16777214 & 1) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : z92Var != null ? z92Var.m5608invoke0d7_KjU() : e92.b.m1620getUnspecified0d7_KjU(), (16777214 & 2) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : 0L, (16777214 & 4) != 0 ? null : null, (16777214 & 8) != 0 ? null : null, (16777214 & 16) != 0 ? null : null, (16777214 & 32) != 0 ? null : null, (16777214 & 64) != 0 ? null : null, (16777214 & 128) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : 0L, (16777214 & 256) != 0 ? null : null, (16777214 & 512) != 0 ? null : null, (16777214 & 1024) != 0 ? null : null, (16777214 & 2048) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : 0L, (16777214 & 4096) != 0 ? null : null, (16777214 & 8192) != 0 ? null : null, (16777214 & 16384) != 0 ? null : null, (16777214 & 32768) != 0 ? a1g.b.m13getUnspecifiede0LSkKk() : 0, (16777214 & 65536) != 0 ? u1g.b.m4575getUnspecifieds_7Xco() : 0, (16777214 & 131072) != 0 ? d7g.b.m1267getUnspecifiedXSAIIZE() : 0L, (16777214 & 262144) != 0 ? null : null, (16777214 & 524288) != 0 ? null : null, (16777214 & 1048576) != 0 ? gt8.b.m2031getUnspecifiedrAG3T2k() : 0, (16777214 & 2097152) != 0 ? gc7.b.m1938getUnspecifiedvmbZdU8() : 0, (16777214 & 4194304) != 0 ? null : null, (16777214 & 8388608) != 0 ? null : null), layoutOrNull.getLayoutInput().getPlaceholders(), layoutOrNull.getLayoutInput().getMaxLines(), layoutOrNull.getLayoutInput().getSoftWrap(), layoutOrNull.getLayoutInput().m998getOverflowgIe3tQ8(), layoutOrNull.getLayoutInput().getDensity(), layoutOrNull.getLayoutInput().getLayoutDirection(), layoutOrNull.getLayoutInput().getFontFamilyResolver(), layoutOrNull.getLayoutInput().m997getConstraintsmsEJaDk(), (oo3) null), 0L, 2, null);
                if (d5gVarM1241copyO0kMr_c$default != null) {
                    list.add(d5gVarM1241copyO0kMr_c$default);
                } else {
                    d5gVarM1241copyO0kMr_c$default = null;
                }
            } else {
                d5gVarM1241copyO0kMr_c$default = null;
            }
            return Boolean.valueOf(d5gVarM1241copyO0kMr_c$default != null);
        }
    }

    public static final class c extends ah8 implements gm6<iz, Boolean> {
        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza iz izVar) {
            b.this.setSubstitution(izVar);
            b.this.invalidateForTranslate();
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
            if (b.this.getTextSubstitution$foundation_release() == null) {
                return Boolean.FALSE;
            }
            gm6 gm6Var = b.this.p1;
            if (gm6Var != null) {
                a textSubstitution$foundation_release = b.this.getTextSubstitution$foundation_release();
                t08.checkNotNull(textSubstitution$foundation_release);
                gm6Var.invoke(textSubstitution$foundation_release);
            }
            a textSubstitution$foundation_release2 = b.this.getTextSubstitution$foundation_release();
            if (textSubstitution$foundation_release2 != null) {
                textSubstitution$foundation_release2.setShowingSubstitution(z);
            }
            b.this.invalidateForTranslate();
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
            b.this.clearSubstitution$foundation_release();
            b.this.invalidateForTranslate();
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

    public /* synthetic */ b(iz izVar, s6g s6gVar, lc6.b bVar, gm6 gm6Var, int i, boolean z, int i2, int i3, List list, gm6 gm6Var2, ode odeVar, z92 z92Var, gm6 gm6Var3, oo3 oo3Var) {
        this(izVar, s6gVar, bVar, gm6Var, i, z, i2, i3, list, gm6Var2, odeVar, z92Var, gm6Var3);
    }

    private static /* synthetic */ void getBaselineCache$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ima getLayoutCache() {
        if (this.r1 == null) {
            this.r1 = new ima(this.X, this.Y, this.Z, this.h1, this.i1, this.j1, this.k1, this.l1, null);
        }
        ima imaVar = this.r1;
        t08.checkNotNull(imaVar);
        return imaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidateForTranslate() {
        ree.invalidateSemantics(this);
        mj8.invalidateMeasurement(this);
        uh4.invalidateDraw(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean setSubstitution(iz izVar) {
        u1h u1hVar;
        a aVar = this.t1;
        if (aVar == null) {
            a aVar2 = new a(this.X, izVar, false, null, 12, null);
            ima imaVar = new ima(izVar, this.Y, this.Z, this.h1, this.i1, this.j1, this.k1, this.l1, null);
            imaVar.setDensity$foundation_release(getLayoutCache().getDensity$foundation_release());
            aVar2.setLayoutCache(imaVar);
            this.t1 = aVar2;
            return true;
        }
        if (t08.areEqual(izVar, aVar.getSubstitution())) {
            return false;
        }
        aVar.setSubstitution(izVar);
        ima layoutCache = aVar.getLayoutCache();
        if (layoutCache != null) {
            layoutCache.m2293updateZNqEYIc(izVar, this.Y, this.Z, this.h1, this.i1, this.j1, this.k1, this.l1);
            u1hVar = u1h.a;
        } else {
            u1hVar = null;
        }
        return u1hVar != null;
    }

    @Override // defpackage.qee
    public void applySemantics(@dza dfe dfeVar) {
        gm6 c0094b = this.s1;
        if (c0094b == null) {
            c0094b = new C0094b();
            this.s1 = c0094b;
        }
        afe.setText(dfeVar, this.X);
        a aVar = this.t1;
        if (aVar != null) {
            afe.setTextSubstitution(dfeVar, aVar.getSubstitution());
            afe.setShowingTextSubstitution(dfeVar, aVar.isShowingSubstitution());
        }
        afe.setTextSubstitution$default(dfeVar, null, new c(), 1, null);
        afe.showTextSubstitution$default(dfeVar, null, new d(), 1, null);
        afe.clearTextSubstitution$default(dfeVar, null, new e(), 1, null);
        afe.getTextLayoutResult$default(dfeVar, null, c0094b, 1, null);
    }

    public final void clearSubstitution$foundation_release() {
        this.t1 = null;
    }

    public final void doInvalidations(boolean z, boolean z2, boolean z3, boolean z4) {
        if (z2 || z3 || z4) {
            getLayoutCache().m2293updateZNqEYIc(this.X, this.Y, this.Z, this.h1, this.i1, this.j1, this.k1, this.l1);
        }
        if (isAttached()) {
            if (z2 || (z && this.s1 != null)) {
                ree.invalidateSemantics(this);
            }
            if (z2 || z3 || z4) {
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
            ode odeVar = this.n1;
            if (odeVar != null) {
                odeVar.draw(lv2Var);
            }
            cp1 canvas = lv2Var.getDrawContext().getCanvas();
            d5g textLayoutResult = getLayoutCache(lv2Var).getTextLayoutResult();
            ema multiParagraph = textLayoutResult.getMultiParagraph();
            boolean z = true;
            boolean z2 = textLayoutResult.getHasVisualOverflow() && !w5g.m5003equalsimpl0(this.h1, w5g.b.m5012getVisiblegIe3tQ8());
            if (z2) {
                ocd ocdVarM4651Recttz77jQw = ucd.m4651Recttz77jQw(kib.b.m2915getZeroF1C5BW0(), c4f.Size(xu7.m5248getWidthimpl(textLayoutResult.m1244getSizeYbymL2g()), xu7.m5247getHeightimpl(textLayoutResult.m1244getSizeYbymL2g())));
                canvas.save();
                cp1.m1066clipRectmtrdDE$default(canvas, ocdVarM4651Recttz77jQw, 0, 2, null);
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
                    multiParagraph.m1714painthn5TExg(canvas, brush, (64 & 4) != 0 ? Float.NaN : this.Y.getAlpha(), (64 & 8) != 0 ? null : dpeVar, (64 & 16) != 0 ? null : o1gVar, (64 & 32) != 0 ? null : fi4Var, (64 & 64) != 0 ? wh4.v.m5075getDefaultBlendMode0nO6VwU() : 0);
                } else {
                    z92 z92Var = this.o1;
                    long jM5608invoke0d7_KjU = z92Var != null ? z92Var.m5608invoke0d7_KjU() : e92.b.m1620getUnspecified0d7_KjU();
                    if (jM5608invoke0d7_KjU == 16) {
                        jM5608invoke0d7_KjU = this.Y.m4291getColor0d7_KjU() != 16 ? this.Y.m4291getColor0d7_KjU() : e92.b.m1610getBlack0d7_KjU();
                    }
                    multiParagraph.m1712paintLG529CI(canvas, (32 & 2) != 0 ? e92.b.m1620getUnspecified0d7_KjU() : jM5608invoke0d7_KjU, (32 & 4) != 0 ? null : dpeVar, (32 & 8) != 0 ? null : o1gVar, (32 & 16) == 0 ? fi4Var : null, (32 & 32) != 0 ? wh4.v.m5075getDefaultBlendMode0nO6VwU() : 0);
                }
                if (z2) {
                    canvas.restore();
                }
                a aVar = this.t1;
                if (!((aVar == null || !aVar.isShowingSubstitution()) ? d1g.hasLinks(this.X) : false)) {
                    List<iz.c<efc>> list = this.l1;
                    if (list != null && !list.isEmpty()) {
                        z = false;
                    }
                    if (z) {
                        return;
                    }
                }
                lv2Var.drawContent();
            } catch (Throwable th) {
                if (z2) {
                    canvas.restore();
                }
                throw th;
            }
        }
    }

    public final void drawNonExtension(@dza lv2 lv2Var) {
        draw(lv2Var);
    }

    @Override // defpackage.qee
    public boolean getShouldClearDescendantSemantics() {
        return true;
    }

    @k1b
    public final a getTextSubstitution$foundation_release() {
        return this.t1;
    }

    @Override // defpackage.jj8
    public int maxIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return getLayoutCache(n08Var).intrinsicHeight(i, n08Var.getLayoutDirection());
    }

    public final int maxIntrinsicHeightNonExtension(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return maxIntrinsicHeight(n08Var, l08Var, i);
    }

    @Override // defpackage.jj8
    public int maxIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return getLayoutCache(n08Var).maxIntrinsicWidth(n08Var.getLayoutDirection());
    }

    public final int maxIntrinsicWidthNonExtension(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return maxIntrinsicWidth(n08Var, l08Var, i);
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        ima layoutCache = getLayoutCache(nVar);
        boolean zM2292layoutWithConstraintsK40F9xA = layoutCache.m2292layoutWithConstraintsK40F9xA(j, nVar.getLayoutDirection());
        d5g textLayoutResult = layoutCache.getTextLayoutResult();
        textLayoutResult.getMultiParagraph().getIntrinsics().getHasStaleResolvedFonts();
        if (zM2292layoutWithConstraintsK40F9xA) {
            mj8.invalidateLayer(this);
            gm6<? super d5g, u1h> gm6Var = this.g1;
            if (gm6Var != null) {
                gm6Var.invoke(textLayoutResult);
            }
            ode odeVar = this.n1;
            if (odeVar != null) {
                odeVar.updateTextLayout(textLayoutResult);
            }
            Map<pm, Integer> linkedHashMap = this.q1;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>(2);
            }
            linkedHashMap.put(qm.getFirstBaseline(), Integer.valueOf(Math.round(textLayoutResult.getFirstBaseline())));
            linkedHashMap.put(qm.getLastBaseline(), Integer.valueOf(Math.round(textLayoutResult.getLastBaseline())));
            this.q1 = linkedHashMap;
        }
        gm6<? super List<ocd>, u1h> gm6Var2 = this.m1;
        if (gm6Var2 != null) {
            gm6Var2.invoke(textLayoutResult.getPlaceholderRects());
        }
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(ku2.b.m2971fitPrioritizingWidthZbe2FdA(xu7.m5248getWidthimpl(textLayoutResult.m1244getSizeYbymL2g()), xu7.m5248getWidthimpl(textLayoutResult.m1244getSizeYbymL2g()), xu7.m5247getHeightimpl(textLayoutResult.m1244getSizeYbymL2g()), xu7.m5247getHeightimpl(textLayoutResult.m1244getSizeYbymL2g())));
        int iM5248getWidthimpl = xu7.m5248getWidthimpl(textLayoutResult.m1244getSizeYbymL2g());
        int iM5247getHeightimpl = xu7.m5247getHeightimpl(textLayoutResult.m1244getSizeYbymL2g());
        Map<pm, Integer> map = this.q1;
        t08.checkNotNull(map);
        return nVar.layout(iM5248getWidthimpl, iM5247getHeightimpl, map, new f(tVarMo1911measureBRTryo0));
    }

    @dza
    /* JADX INFO: renamed from: measureNonExtension-3p2s80s, reason: not valid java name */
    public final jy9 m462measureNonExtension3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        return mo236measure3p2s80s(nVar, fy9Var, j);
    }

    @Override // defpackage.jj8
    public int minIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return getLayoutCache(n08Var).intrinsicHeight(i, n08Var.getLayoutDirection());
    }

    public final int minIntrinsicHeightNonExtension(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return minIntrinsicHeight(n08Var, l08Var, i);
    }

    @Override // defpackage.jj8
    public int minIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return getLayoutCache(n08Var).minIntrinsicWidth(n08Var.getLayoutDirection());
    }

    public final int minIntrinsicWidthNonExtension(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return minIntrinsicWidth(n08Var, l08Var, i);
    }

    public final void setTextSubstitution$foundation_release(@k1b a aVar) {
        this.t1 = aVar;
    }

    public final boolean updateCallbacks(@k1b gm6<? super d5g, u1h> gm6Var, @k1b gm6<? super List<ocd>, u1h> gm6Var2, @k1b ode odeVar, @k1b gm6<? super a, u1h> gm6Var3) {
        boolean z;
        if (this.g1 != gm6Var) {
            this.g1 = gm6Var;
            z = true;
        } else {
            z = false;
        }
        if (this.m1 != gm6Var2) {
            this.m1 = gm6Var2;
            z = true;
        }
        if (!t08.areEqual(this.n1, odeVar)) {
            this.n1 = odeVar;
            z = true;
        }
        if (this.p1 == gm6Var3) {
            return z;
        }
        this.p1 = gm6Var3;
        return true;
    }

    public final boolean updateDraw(@k1b z92 z92Var, @dza s6g s6gVar) {
        boolean zAreEqual = t08.areEqual(z92Var, this.o1);
        this.o1 = z92Var;
        return (zAreEqual && s6gVar.hasSameDrawAffectingAttributes(this.Y)) ? false : true;
    }

    /* JADX INFO: renamed from: updateLayoutRelatedArgs-MPT68mk, reason: not valid java name */
    public final boolean m463updateLayoutRelatedArgsMPT68mk(@dza s6g s6gVar, @k1b List<iz.c<efc>> list, int i, int i2, boolean z, @dza lc6.b bVar, int i3) {
        boolean z2 = !this.Y.hasSameLayoutAffectingAttributes(s6gVar);
        this.Y = s6gVar;
        if (!t08.areEqual(this.l1, list)) {
            this.l1 = list;
            z2 = true;
        }
        if (this.k1 != i) {
            this.k1 = i;
            z2 = true;
        }
        if (this.j1 != i2) {
            this.j1 = i2;
            z2 = true;
        }
        if (this.i1 != z) {
            this.i1 = z;
            z2 = true;
        }
        if (!t08.areEqual(this.Z, bVar)) {
            this.Z = bVar;
            z2 = true;
        }
        if (w5g.m5003equalsimpl0(this.h1, i3)) {
            return z2;
        }
        this.h1 = i3;
        return true;
    }

    public final boolean updateText$foundation_release(@dza iz izVar) {
        boolean zAreEqual = t08.areEqual(this.X.getText(), izVar.getText());
        boolean z = (zAreEqual && t08.areEqual(this.X.getSpanStyles(), izVar.getSpanStyles()) && t08.areEqual(this.X.getParagraphStyles(), izVar.getParagraphStyles()) && this.X.hasEqualAnnotations(izVar)) ? false : true;
        if (z) {
            this.X = izVar;
        }
        if (!zAreEqual) {
            clearSubstitution$foundation_release();
        }
        return z;
    }

    public /* synthetic */ b(iz izVar, s6g s6gVar, lc6.b bVar, gm6 gm6Var, int i, boolean z, int i2, int i3, List list, gm6 gm6Var2, ode odeVar, z92 z92Var, gm6 gm6Var3, int i4, oo3 oo3Var) {
        this(izVar, s6gVar, bVar, (i4 & 8) != 0 ? null : gm6Var, (i4 & 16) != 0 ? w5g.b.m5010getClipgIe3tQ8() : i, (i4 & 32) != 0 ? true : z, (i4 & 64) != 0 ? Integer.MAX_VALUE : i2, (i4 & 128) != 0 ? 1 : i3, (i4 & 256) != 0 ? null : list, (i4 & 512) != 0 ? null : gm6Var2, (i4 & 1024) != 0 ? null : odeVar, (i4 & 2048) != 0 ? null : z92Var, (i4 & 4096) != 0 ? null : gm6Var3, null);
    }

    private b(iz izVar, s6g s6gVar, lc6.b bVar, gm6<? super d5g, u1h> gm6Var, int i, boolean z, int i2, int i3, List<iz.c<efc>> list, gm6<? super List<ocd>, u1h> gm6Var2, ode odeVar, z92 z92Var, gm6<? super a, u1h> gm6Var3) {
        this.X = izVar;
        this.Y = s6gVar;
        this.Z = bVar;
        this.g1 = gm6Var;
        this.h1 = i;
        this.i1 = z;
        this.j1 = i2;
        this.k1 = i3;
        this.l1 = list;
        this.m1 = gm6Var2;
        this.n1 = odeVar;
        this.o1 = z92Var;
        this.p1 = gm6Var3;
    }

    @ddf(parameters = 0)
    public static final class a {
        public static final int e = 8;

        @dza
        public final iz a;

        @dza
        public iz b;
        public boolean c;

        @k1b
        public ima d;

        public a(@dza iz izVar, @dza iz izVar2, boolean z, @k1b ima imaVar) {
            this.a = izVar;
            this.b = izVar2;
            this.c = z;
            this.d = imaVar;
        }

        public static /* synthetic */ a copy$default(a aVar, iz izVar, iz izVar2, boolean z, ima imaVar, int i, Object obj) {
            if ((i & 1) != 0) {
                izVar = aVar.a;
            }
            if ((i & 2) != 0) {
                izVar2 = aVar.b;
            }
            if ((i & 4) != 0) {
                z = aVar.c;
            }
            if ((i & 8) != 0) {
                imaVar = aVar.d;
            }
            return aVar.copy(izVar, izVar2, z, imaVar);
        }

        @dza
        public final iz component1() {
            return this.a;
        }

        @dza
        public final iz component2() {
            return this.b;
        }

        public final boolean component3() {
            return this.c;
        }

        @k1b
        public final ima component4() {
            return this.d;
        }

        @dza
        public final a copy(@dza iz izVar, @dza iz izVar2, boolean z, @k1b ima imaVar) {
            return new a(izVar, izVar2, z, imaVar);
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
        public final ima getLayoutCache() {
            return this.d;
        }

        @dza
        public final iz getOriginal() {
            return this.a;
        }

        @dza
        public final iz getSubstitution() {
            return this.b;
        }

        public int hashCode() {
            int iHashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Boolean.hashCode(this.c)) * 31;
            ima imaVar = this.d;
            return iHashCode + (imaVar == null ? 0 : imaVar.hashCode());
        }

        public final boolean isShowingSubstitution() {
            return this.c;
        }

        public final void setLayoutCache(@k1b ima imaVar) {
            this.d = imaVar;
        }

        public final void setShowingSubstitution(boolean z) {
            this.c = z;
        }

        public final void setSubstitution(@dza iz izVar) {
            this.b = izVar;
        }

        @dza
        public String toString() {
            return "TextSubstitutionValue(original=" + ((Object) this.a) + ", substitution=" + ((Object) this.b) + ", isShowingSubstitution=" + this.c + ", layoutCache=" + this.d + ')';
        }

        public /* synthetic */ a(iz izVar, iz izVar2, boolean z, ima imaVar, int i, oo3 oo3Var) {
            this(izVar, izVar2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : imaVar);
        }
    }

    private final ima getLayoutCache(cz3 cz3Var) {
        ima layoutCache;
        a aVar = this.t1;
        if (aVar != null && aVar.isShowingSubstitution() && (layoutCache = aVar.getLayoutCache()) != null) {
            layoutCache.setDensity$foundation_release(cz3Var);
            return layoutCache;
        }
        ima layoutCache2 = getLayoutCache();
        layoutCache2.setDensity$foundation_release(cz3Var);
        return layoutCache2;
    }
}
