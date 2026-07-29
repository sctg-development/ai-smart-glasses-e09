package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nBorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderModifierNode\n+ 2 Border.kt\nandroidx/compose/foundation/BorderCache\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,516:1\n386#2,26:517\n412#2,4:544\n421#2,6:557\n427#2:589\n428#2,2:598\n1#3:543\n546#4,9:548\n555#4,8:590\n128#5,3:563\n184#5,6:566\n272#5,14:572\n132#5,3:586\n*S KotlinDebug\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderModifierNode\n*L\n263#1:517,26\n263#1:544,4\n263#1:557,6\n263#1:589\n263#1:598,2\n263#1:543\n263#1:548,9\n263#1:590,8\n269#1:563,3\n281#1:566,6\n281#1:572,14\n269#1:586,3\n*E\n"})
public final class t91 extends ex3 {
    public static final int l1 = 8;

    @k1b
    public p91 g1;
    public float h1;

    @dza
    public qc1 i1;

    @dza
    public lpe j1;

    @dza
    public final lk1 k1;

    public static final class a extends ah8 implements gm6<lv2, u1h> {
        public final /* synthetic */ vrb.a a;
        public final /* synthetic */ qc1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(vrb.a aVar, qc1 qc1Var) {
            super(1);
            this.a = aVar;
            this.b = qc1Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(lv2 lv2Var) {
            invoke2(lv2Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza lv2 lv2Var) {
            lv2Var.drawContent();
            wh4.m5065drawPathGBMwjPU$default(lv2Var, this.a.getPath(), this.b, 0.0f, null, null, 0, 60, null);
        }
    }

    @p9f({"SMAP\nBorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderModifierNode$drawGenericBorder$3\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,516:1\n128#2,7:517\n*S KotlinDebug\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderModifierNode$drawGenericBorder$3\n*L\n294#1:517,7\n*E\n"})
    public static final class b extends ah8 implements gm6<lv2, u1h> {
        public final /* synthetic */ ocd a;
        public final /* synthetic */ gdd.h<uf7> b;
        public final /* synthetic */ long c;
        public final /* synthetic */ j92 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ocd ocdVar, gdd.h<uf7> hVar, long j, j92 j92Var) {
            super(1);
            this.a = ocdVar;
            this.b = hVar;
            this.c = j;
            this.d = j92Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(lv2 lv2Var) {
            invoke2(lv2Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza lv2 lv2Var) {
            lv2Var.drawContent();
            float left = this.a.getLeft();
            float top = this.a.getTop();
            gdd.h<uf7> hVar = this.b;
            long j = this.c;
            j92 j92Var = this.d;
            lv2Var.getDrawContext().getTransform().translate(left, top);
            try {
                wh4.m5059drawImageAZ2fEMs$default(lv2Var, hVar.a, 0L, j, 0L, 0L, 0.0f, null, j92Var, 0, 0, 890, null);
            } finally {
                lv2Var.getDrawContext().getTransform().translate(-left, -top);
            }
        }
    }

    @p9f({"SMAP\nBorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderModifierNode$drawRoundRectBorder$1\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,516:1\n232#2:517\n272#2,14:518\n*S KotlinDebug\n*F\n+ 1 Border.kt\nandroidx/compose/foundation/BorderModifierNode$drawRoundRectBorder$1\n*L\n329#1:517\n329#1:518,14\n*E\n"})
    public static final class c extends ah8 implements gm6<lv2, u1h> {
        public final /* synthetic */ rmf C;
        public final /* synthetic */ boolean a;
        public final /* synthetic */ qc1 b;
        public final /* synthetic */ long c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;
        public final /* synthetic */ long f;
        public final /* synthetic */ long m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, qc1 qc1Var, long j, float f, float f2, long j2, long j3, rmf rmfVar) {
            super(1);
            this.a = z;
            this.b = qc1Var;
            this.c = j;
            this.d = f;
            this.e = f2;
            this.f = j2;
            this.m = j3;
            this.C = rmfVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(lv2 lv2Var) throws Throwable {
            invoke2(lv2Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza lv2 lv2Var) throws Throwable {
            long j;
            lv2Var.drawContent();
            if (this.a) {
                wh4.m5071drawRoundRectZuiqVtQ$default(lv2Var, this.b, 0L, 0L, this.c, 0.0f, null, null, 0, 246, null);
                return;
            }
            float fM3534getXimpl = o03.m3534getXimpl(this.c);
            float f = this.d;
            if (fM3534getXimpl >= f) {
                wh4.m5071drawRoundRectZuiqVtQ$default(lv2Var, this.b, this.f, this.m, s91.m4313shrinkKibmq7A(this.c, f), 0.0f, this.C, null, 0, 208, null);
                return;
            }
            float f2 = this.e;
            float fM4818getWidthimpl = v3f.m4818getWidthimpl(lv2Var.mo4389getSizeNHjbRc()) - this.e;
            float fM4815getHeightimpl = v3f.m4815getHeightimpl(lv2Var.mo4389getSizeNHjbRc()) - this.e;
            int iM3210getDifferencertfAjoo = m22.b.m3210getDifferencertfAjoo();
            qc1 qc1Var = this.b;
            long j2 = this.c;
            ph4 drawContext = lv2Var.getDrawContext();
            long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
            drawContext.getCanvas().save();
            try {
                drawContext.getTransform().mo2189clipRectN_I0leg(f2, f2, fM4818getWidthimpl, fM4815getHeightimpl, iM3210getDifferencertfAjoo);
                j = jMo3854getSizeNHjbRc;
                try {
                    wh4.m5071drawRoundRectZuiqVtQ$default(lv2Var, qc1Var, 0L, 0L, j2, 0.0f, null, null, 0, 246, null);
                    drawContext.getCanvas().restore();
                    drawContext.mo3855setSizeuvyYCjk(j);
                } catch (Throwable th) {
                    th = th;
                    drawContext.getCanvas().restore();
                    drawContext.mo3855setSizeuvyYCjk(j);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                j = jMo3854getSizeNHjbRc;
            }
        }
    }

    public static final class d extends ah8 implements gm6<lv2, u1h> {
        public final /* synthetic */ w1c a;
        public final /* synthetic */ qc1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(w1c w1cVar, qc1 qc1Var) {
            super(1);
            this.a = w1cVar;
            this.b = qc1Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(lv2 lv2Var) {
            invoke2(lv2Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza lv2 lv2Var) {
            lv2Var.drawContent();
            wh4.m5065drawPathGBMwjPU$default(lv2Var, this.a, this.b, 0.0f, null, null, 0, 60, null);
        }
    }

    public static final class e extends ah8 implements gm6<nk1, vh4> {
        public e() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final vh4 invoke(@dza nk1 nk1Var) {
            if (nk1Var.mo648toPx0680j_4(t91.this.m4484getWidthD9Ej5fM()) < 0.0f || v3f.m4817getMinDimensionimpl(nk1Var.m3422getSizeNHjbRc()) <= 0.0f) {
                return s91.drawContentWithoutBorder(nk1Var);
            }
            float f = 2;
            float fMin = Math.min(yf4.m5431equalsimpl0(t91.this.m4484getWidthD9Ej5fM(), yf4.b.m5444getHairlineD9Ej5fM()) ? 1.0f : (float) Math.ceil(nk1Var.mo648toPx0680j_4(t91.this.m4484getWidthD9Ej5fM())), (float) Math.ceil(v3f.m4817getMinDimensionimpl(nk1Var.m3422getSizeNHjbRc()) / f));
            float f2 = fMin / f;
            long jOffset = oib.Offset(f2, f2);
            long jSize = c4f.Size(v3f.m4818getWidthimpl(nk1Var.m3422getSizeNHjbRc()) - fMin, v3f.m4815getHeightimpl(nk1Var.m3422getSizeNHjbRc()) - fMin);
            boolean z = f * fMin > v3f.m4817getMinDimensionimpl(nk1Var.m3422getSizeNHjbRc());
            vrb vrbVarMo3047createOutlinePq9zytI = t91.this.getShape().mo3047createOutlinePq9zytI(nk1Var.m3422getSizeNHjbRc(), nk1Var.getLayoutDirection(), nk1Var);
            if (vrbVarMo3047createOutlinePq9zytI instanceof vrb.a) {
                t91 t91Var = t91.this;
                return t91Var.drawGenericBorder(nk1Var, t91Var.getBrush(), (vrb.a) vrbVarMo3047createOutlinePq9zytI, z, fMin);
            }
            if (vrbVarMo3047createOutlinePq9zytI instanceof vrb.c) {
                t91 t91Var2 = t91.this;
                return t91Var2.m4483drawRoundRectBorderJqoCqck(nk1Var, t91Var2.getBrush(), (vrb.c) vrbVarMo3047createOutlinePq9zytI, jOffset, jSize, z, fMin);
            }
            if (vrbVarMo3047createOutlinePq9zytI instanceof vrb.b) {
                return s91.m4312drawRectBorderNsqcLGU(nk1Var, t91.this.getBrush(), jOffset, jSize, z, fMin);
            }
            throw new ixa();
        }
    }

    public /* synthetic */ t91(float f, qc1 qc1Var, lpe lpeVar, oo3 oo3Var) {
        this(f, qc1Var, lpeVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x00db  */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [T, uf7] */
    public final vh4 drawGenericBorder(nk1 nk1Var, qc1 qc1Var, vrb.a aVar, boolean z, float f) throws Throwable {
        int iM4855getArgb8888_sVssgQ;
        j92 j92VarM2432tintxETnrds$default;
        boolean z2;
        cp1 cp1Var;
        ?? r12;
        float f2;
        long j;
        ph4 ph4Var;
        if (z) {
            return nk1Var.onDrawWithContent(new a(aVar, qc1Var));
        }
        if (qc1Var instanceof p8f) {
            iM4855getArgb8888_sVssgQ = vf7.b.m4854getAlpha8_sVssgQ();
            j92VarM2432tintxETnrds$default = j92.a.m2432tintxETnrds$default(j92.b, ((p8f) qc1Var).m3828getValue0d7_KjU(), 0, 2, null);
        } else {
            iM4855getArgb8888_sVssgQ = vf7.b.m4855getArgb8888_sVssgQ();
            j92VarM2432tintxETnrds$default = null;
        }
        ocd bounds = aVar.getPath().getBounds();
        if (this.g1 == null) {
            this.g1 = new p91(null, null, null, null, 15, null);
        }
        p91 p91Var = this.g1;
        t08.checkNotNull(p91Var);
        w1c w1cVarObtainPath = p91Var.obtainPath();
        w1cVarObtainPath.reset();
        w1c.addRect$default(w1cVarObtainPath, bounds, null, 2, null);
        w1cVarObtainPath.mo782opN5in7k0(w1cVarObtainPath, aVar.getPath(), u2c.b.m4583getDifferenceb3I0S0c());
        gdd.h hVar = new gdd.h();
        long jIntSize = yu7.IntSize((int) Math.ceil(bounds.getWidth()), (int) Math.ceil(bounds.getHeight()));
        p91 p91Var2 = this.g1;
        t08.checkNotNull(p91Var2);
        uf7 uf7Var = p91Var2.a;
        cp1 cp1Var2 = p91Var2.b;
        vf7 vf7VarM4847boximpl = uf7Var != null ? vf7.m4847boximpl(uf7Var.mo778getConfig_sVssgQ()) : null;
        if (!(vf7VarM4847boximpl == null ? false : vf7.m4850equalsimpl0(vf7VarM4847boximpl.m4853unboximpl(), vf7.b.m4855getArgb8888_sVssgQ()))) {
            z2 = vf7.m4849equalsimpl(iM4855getArgb8888_sVssgQ, uf7Var != null ? vf7.m4847boximpl(uf7Var.mo778getConfig_sVssgQ()) : null);
        }
        if (uf7Var == null || cp1Var2 == null || v3f.m4818getWidthimpl(nk1Var.m3422getSizeNHjbRc()) > uf7Var.getWidth() || v3f.m4815getHeightimpl(nk1Var.m3422getSizeNHjbRc()) > uf7Var.getHeight() || !z2) {
            uf7 uf7VarM5033ImageBitmapx__hDU$default = wf7.m5033ImageBitmapx__hDU$default(xu7.m5248getWidthimpl(jIntSize), xu7.m5247getHeightimpl(jIntSize), iM4855getArgb8888_sVssgQ, false, null, 24, null);
            p91Var2.a = uf7VarM5033ImageBitmapx__hDU$default;
            cp1 cp1VarCanvas = yp1.Canvas(uf7VarM5033ImageBitmapx__hDU$default);
            p91Var2.b = cp1VarCanvas;
            cp1Var = cp1VarCanvas;
            r12 = uf7VarM5033ImageBitmapx__hDU$default;
        } else {
            r12 = uf7Var;
            cp1Var = cp1Var2;
        }
        up1 up1Var = p91Var2.c;
        if (up1Var == null) {
            up1Var = new up1();
            p91Var2.c = up1Var;
        }
        up1 up1Var2 = up1Var;
        long jM5556toSizeozmzZPI = yu7.m5556toSizeozmzZPI(jIntSize);
        ti8 layoutDirection = nk1Var.getLayoutDirection();
        up1.a drawParams = up1Var2.getDrawParams();
        cz3 cz3VarComponent1 = drawParams.component1();
        ti8 ti8VarComponent2 = drawParams.component2();
        cp1 cp1VarComponent3 = drawParams.component3();
        long jM4688component4NHjbRc = drawParams.m4688component4NHjbRc();
        up1.a drawParams2 = up1Var2.getDrawParams();
        drawParams2.setDensity(nk1Var);
        drawParams2.setLayoutDirection(layoutDirection);
        drawParams2.setCanvas(cp1Var);
        drawParams2.m4691setSizeuvyYCjk(jM5556toSizeozmzZPI);
        cp1Var.save();
        long jM1610getBlack0d7_KjU = e92.b.m1610getBlack0d7_KjU();
        u31.a aVar2 = u31.b;
        wh4.m5070drawRectnJ9OG0$default(up1Var2, jM1610getBlack0d7_KjU, 0L, jM5556toSizeozmzZPI, 0.0f, null, null, aVar2.m4595getClear0nO6VwU(), 58, null);
        float f3 = -bounds.getLeft();
        float f4 = -bounds.getTop();
        up1Var2.getDrawContext().getTransform().translate(f3, f4);
        try {
            f4 = f4;
            f2 = f3;
            try {
                wh4.m5065drawPathGBMwjPU$default(up1Var2, aVar.getPath(), qc1Var, 0.0f, new rmf(f * 2, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
                float f5 = 1;
                float fM4818getWidthimpl = (v3f.m4818getWidthimpl(up1Var2.mo4389getSizeNHjbRc()) + f5) / v3f.m4818getWidthimpl(up1Var2.mo4389getSizeNHjbRc());
                float fM4815getHeightimpl = (v3f.m4815getHeightimpl(up1Var2.mo4389getSizeNHjbRc()) + f5) / v3f.m4815getHeightimpl(up1Var2.mo4389getSizeNHjbRc());
                long jMo4388getCenterF1C5BW0 = up1Var2.mo4388getCenterF1C5BW0();
                ph4 drawContext = up1Var2.getDrawContext();
                long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
                drawContext.getCanvas().save();
                try {
                    drawContext.getTransform().mo2193scale0AR0LA0(fM4818getWidthimpl, fM4815getHeightimpl, jMo4388getCenterF1C5BW0);
                    ph4Var = drawContext;
                    try {
                        wh4.m5065drawPathGBMwjPU$default(up1Var2, w1cVarObtainPath, qc1Var, 0.0f, null, null, aVar2.m4595getClear0nO6VwU(), 28, null);
                        ph4Var.getCanvas().restore();
                        ph4Var.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
                        up1Var2.getDrawContext().getTransform().translate(-f2, -f4);
                        cp1Var.restore();
                        up1.a drawParams3 = up1Var2.getDrawParams();
                        drawParams3.setDensity(cz3VarComponent1);
                        drawParams3.setLayoutDirection(ti8VarComponent2);
                        drawParams3.setCanvas(cp1VarComponent3);
                        drawParams3.m4691setSizeuvyYCjk(jM4688component4NHjbRc);
                        r12.prepareToDraw();
                        hVar.a = r12;
                        return nk1Var.onDrawWithContent(new b(bounds, hVar, jIntSize, j92VarM2432tintxETnrds$default));
                    } catch (Throwable th) {
                        th = th;
                        j = jMo3854getSizeNHjbRc;
                        try {
                            ph4Var.getCanvas().restore();
                            ph4Var.mo3855setSizeuvyYCjk(j);
                            throw th;
                        } catch (Throwable th2) {
                            th = th2;
                            up1Var2.getDrawContext().getTransform().translate(-f2, -f4);
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    j = jMo3854getSizeNHjbRc;
                    ph4Var = drawContext;
                }
            } catch (Throwable th4) {
                th = th4;
                f4 = f4;
                f2 = f2;
            }
        } catch (Throwable th5) {
            th = th5;
            f2 = f3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawRoundRectBorder-JqoCqck, reason: not valid java name */
    public final vh4 m4483drawRoundRectBorderJqoCqck(nk1 nk1Var, qc1 qc1Var, vrb.c cVar, long j, long j2, boolean z, float f) {
        if (gtd.isSimple(cVar.getRoundRect())) {
            return nk1Var.onDrawWithContent(new c(z, qc1Var, cVar.getRoundRect().m1496getTopLeftCornerRadiuskKHJgLs(), f / 2, f, j, j2, new rmf(f, 0.0f, 0, 0, null, 30, null)));
        }
        if (this.g1 == null) {
            this.g1 = new p91(null, null, null, null, 15, null);
        }
        p91 p91Var = this.g1;
        t08.checkNotNull(p91Var);
        return nk1Var.onDrawWithContent(new d(s91.createRoundRectPath(p91Var.obtainPath(), cVar.getRoundRect(), f, z), qc1Var));
    }

    @dza
    public final qc1 getBrush() {
        return this.i1;
    }

    @dza
    public final lpe getShape() {
        return this.j1;
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public final float m4484getWidthD9Ej5fM() {
        return this.h1;
    }

    public final void setBrush(@dza qc1 qc1Var) {
        if (t08.areEqual(this.i1, qc1Var)) {
            return;
        }
        this.i1 = qc1Var;
        this.k1.invalidateDrawCache();
    }

    public final void setShape(@dza lpe lpeVar) {
        if (t08.areEqual(this.j1, lpeVar)) {
            return;
        }
        this.j1 = lpeVar;
        this.k1.invalidateDrawCache();
    }

    /* JADX INFO: renamed from: setWidth-0680j_4, reason: not valid java name */
    public final void m4485setWidth0680j_4(float f) {
        if (yf4.m5431equalsimpl0(this.h1, f)) {
            return;
        }
        this.h1 = f;
        this.k1.invalidateDrawCache();
    }

    private t91(float f, qc1 qc1Var, lpe lpeVar) {
        this.h1 = f;
        this.i1 = qc1Var;
        this.j1 = lpeVar;
        this.k1 = (lk1) a(androidx.compose.ui.draw.a.CacheDrawModifierNode(new e()));
    }
}
