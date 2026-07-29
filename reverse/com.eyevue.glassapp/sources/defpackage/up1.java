package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nCanvasDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,791:1\n1#2:792\n*E\n"})
public final class up1 implements wh4 {

    @dza
    public final a a = new a(null, null, null, 0, 15, null);

    @dza
    public final ph4 b = new b();

    @k1b
    public pvb c;

    @k1b
    public pvb d;

    @o1d
    public static final class a {

        @dza
        public cz3 a;

        @dza
        public ti8 b;

        @dza
        public cp1 c;
        public long d;

        public /* synthetic */ a(cz3 cz3Var, ti8 ti8Var, cp1 cp1Var, long j, oo3 oo3Var) {
            this(cz3Var, ti8Var, cp1Var, j);
        }

        /* JADX INFO: renamed from: copy-Ug5Nnss$default, reason: not valid java name */
        public static /* synthetic */ a m4687copyUg5Nnss$default(a aVar, cz3 cz3Var, ti8 ti8Var, cp1 cp1Var, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                cz3Var = aVar.a;
            }
            if ((i & 2) != 0) {
                ti8Var = aVar.b;
            }
            ti8 ti8Var2 = ti8Var;
            if ((i & 4) != 0) {
                cp1Var = aVar.c;
            }
            cp1 cp1Var2 = cp1Var;
            if ((i & 8) != 0) {
                j = aVar.d;
            }
            return aVar.m4689copyUg5Nnss(cz3Var, ti8Var2, cp1Var2, j);
        }

        @dza
        public final cz3 component1() {
            return this.a;
        }

        @dza
        public final ti8 component2() {
            return this.b;
        }

        @dza
        public final cp1 component3() {
            return this.c;
        }

        /* JADX INFO: renamed from: component4-NH-jbRc, reason: not valid java name */
        public final long m4688component4NHjbRc() {
            return this.d;
        }

        @dza
        /* JADX INFO: renamed from: copy-Ug5Nnss, reason: not valid java name */
        public final a m4689copyUg5Nnss(@dza cz3 cz3Var, @dza ti8 ti8Var, @dza cp1 cp1Var, long j) {
            return new a(cz3Var, ti8Var, cp1Var, j, null);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return t08.areEqual(this.a, aVar.a) && this.b == aVar.b && t08.areEqual(this.c, aVar.c) && v3f.m4814equalsimpl0(this.d, aVar.d);
        }

        @dza
        public final cp1 getCanvas() {
            return this.c;
        }

        @dza
        public final cz3 getDensity() {
            return this.a;
        }

        @dza
        public final ti8 getLayoutDirection() {
            return this.b;
        }

        /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
        public final long m4690getSizeNHjbRc() {
            return this.d;
        }

        public int hashCode() {
            return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + v3f.m4819hashCodeimpl(this.d);
        }

        public final void setCanvas(@dza cp1 cp1Var) {
            this.c = cp1Var;
        }

        public final void setDensity(@dza cz3 cz3Var) {
            this.a = cz3Var;
        }

        public final void setLayoutDirection(@dza ti8 ti8Var) {
            this.b = ti8Var;
        }

        /* JADX INFO: renamed from: setSize-uvyYCjk, reason: not valid java name */
        public final void m4691setSizeuvyYCjk(long j) {
            this.d = j;
        }

        @dza
        public String toString() {
            return "DrawParams(density=" + this.a + ", layoutDirection=" + this.b + ", canvas=" + this.c + ", size=" + ((Object) v3f.m4822toStringimpl(this.d)) + ')';
        }

        private a(cz3 cz3Var, ti8 ti8Var, cp1 cp1Var, long j) {
            this.a = cz3Var;
            this.b = ti8Var;
            this.c = cp1Var;
            this.d = j;
        }

        public /* synthetic */ a(cz3 cz3Var, ti8 ti8Var, cp1 cp1Var, long j, int i, oo3 oo3Var) {
            this((i & 1) != 0 ? qh4.getDefaultDensity() : cz3Var, (i & 2) != 0 ? ti8.Ltr : ti8Var, (i & 4) != 0 ? new nr4() : cp1Var, (i & 8) != 0 ? v3f.b.m4827getZeroNHjbRc() : j, null);
        }
    }

    public static final class b implements ph4 {

        @dza
        public final hi4 a = vp1.asDrawTransform(this);

        @k1b
        public gx6 b;

        public b() {
        }

        @Override // defpackage.ph4
        @dza
        public cp1 getCanvas() {
            return up1.this.getDrawParams().getCanvas();
        }

        @Override // defpackage.ph4
        @dza
        public cz3 getDensity() {
            return up1.this.getDrawParams().getDensity();
        }

        @Override // defpackage.ph4
        @k1b
        public gx6 getGraphicsLayer() {
            return this.b;
        }

        @Override // defpackage.ph4
        @dza
        public ti8 getLayoutDirection() {
            return up1.this.getDrawParams().getLayoutDirection();
        }

        @Override // defpackage.ph4
        /* JADX INFO: renamed from: getSize-NH-jbRc */
        public long mo3854getSizeNHjbRc() {
            return up1.this.getDrawParams().m4690getSizeNHjbRc();
        }

        @Override // defpackage.ph4
        @dza
        public hi4 getTransform() {
            return this.a;
        }

        @Override // defpackage.ph4
        public void setCanvas(@dza cp1 cp1Var) {
            up1.this.getDrawParams().setCanvas(cp1Var);
        }

        @Override // defpackage.ph4
        public void setDensity(@dza cz3 cz3Var) {
            up1.this.getDrawParams().setDensity(cz3Var);
        }

        @Override // defpackage.ph4
        public void setGraphicsLayer(@k1b gx6 gx6Var) {
            this.b = gx6Var;
        }

        @Override // defpackage.ph4
        public void setLayoutDirection(@dza ti8 ti8Var) {
            up1.this.getDrawParams().setLayoutDirection(ti8Var);
        }

        @Override // defpackage.ph4
        /* JADX INFO: renamed from: setSize-uvyYCjk */
        public void mo3855setSizeuvyYCjk(long j) {
            up1.this.getDrawParams().m4691setSizeuvyYCjk(j);
        }
    }

    public static /* synthetic */ pvb a(up1 up1Var, long j, fi4 fi4Var, float f, j92 j92Var, int i, int i2, int i3, Object obj) {
        return up1Var.m4681configurePaint2qPWKa0(j, fi4Var, f, j92Var, i, (i3 & 32) != 0 ? wh4.v.m5076getDefaultFilterQualityfv9h1I() : i2);
    }

    public static /* synthetic */ pvb b(up1 up1Var, qc1 qc1Var, fi4 fi4Var, float f, j92 j92Var, int i, int i2, int i3, Object obj) {
        if ((i3 & 32) != 0) {
            i2 = wh4.v.m5076getDefaultFilterQualityfv9h1I();
        }
        return up1Var.m4682configurePaintswdJneE(qc1Var, fi4Var, f, j92Var, i, i2);
    }

    public static /* synthetic */ pvb c(up1 up1Var, long j, float f, float f2, int i, int i2, b2c b2cVar, float f3, j92 j92Var, int i3, int i4, int i5, Object obj) {
        return up1Var.m4683configureStrokePaintQ_0CZUI(j, f, f2, i, i2, b2cVar, f3, j92Var, i3, (i5 & 512) != 0 ? wh4.v.m5076getDefaultFilterQualityfv9h1I() : i4);
    }

    /* JADX INFO: renamed from: configurePaint-2qPWKa0, reason: not valid java name */
    private final pvb m4681configurePaint2qPWKa0(long j, fi4 fi4Var, @it5(from = 0.0d, to = 1.0d) float f, j92 j92Var, int i, int i2) {
        pvb pvbVarSelectPaint = selectPaint(fi4Var);
        long jM4685modulate5vOe2sY = m4685modulate5vOe2sY(j, f);
        if (!e92.m1585equalsimpl0(pvbVarSelectPaint.mo3882getColor0d7_KjU(), jM4685modulate5vOe2sY)) {
            pvbVarSelectPaint.mo3888setColor8_81llA(jM4685modulate5vOe2sY);
        }
        if (pvbVarSelectPaint.getShader() != null) {
            pvbVarSelectPaint.setShader(null);
        }
        if (!t08.areEqual(pvbVarSelectPaint.getColorFilter(), j92Var)) {
            pvbVarSelectPaint.setColorFilter(j92Var);
        }
        if (!u31.m4591equalsimpl0(pvbVarSelectPaint.mo3881getBlendMode0nO6VwU(), i)) {
            pvbVarSelectPaint.mo3887setBlendModes9anfk8(i);
        }
        if (!yj5.m5452equalsimpl0(pvbVarSelectPaint.mo3883getFilterQualityfv9h1I(), i2)) {
            pvbVarSelectPaint.mo3889setFilterQualityvDHp3xo(i2);
        }
        return pvbVarSelectPaint;
    }

    /* JADX INFO: renamed from: configurePaint-swdJneE, reason: not valid java name */
    private final pvb m4682configurePaintswdJneE(qc1 qc1Var, fi4 fi4Var, @it5(from = 0.0d, to = 1.0d) float f, j92 j92Var, int i, int i2) {
        pvb pvbVarSelectPaint = selectPaint(fi4Var);
        if (qc1Var != null) {
            qc1Var.mo3827applyToPq9zytI(mo4389getSizeNHjbRc(), pvbVarSelectPaint, f);
        } else {
            if (pvbVarSelectPaint.getShader() != null) {
                pvbVarSelectPaint.setShader(null);
            }
            long jMo3882getColor0d7_KjU = pvbVarSelectPaint.mo3882getColor0d7_KjU();
            e92.a aVar = e92.b;
            if (!e92.m1585equalsimpl0(jMo3882getColor0d7_KjU, aVar.m1610getBlack0d7_KjU())) {
                pvbVarSelectPaint.mo3888setColor8_81llA(aVar.m1610getBlack0d7_KjU());
            }
            if (pvbVarSelectPaint.getAlpha() != f) {
                pvbVarSelectPaint.setAlpha(f);
            }
        }
        if (!t08.areEqual(pvbVarSelectPaint.getColorFilter(), j92Var)) {
            pvbVarSelectPaint.setColorFilter(j92Var);
        }
        if (!u31.m4591equalsimpl0(pvbVarSelectPaint.mo3881getBlendMode0nO6VwU(), i)) {
            pvbVarSelectPaint.mo3887setBlendModes9anfk8(i);
        }
        if (!yj5.m5452equalsimpl0(pvbVarSelectPaint.mo3883getFilterQualityfv9h1I(), i2)) {
            pvbVarSelectPaint.mo3889setFilterQualityvDHp3xo(i2);
        }
        return pvbVarSelectPaint;
    }

    /* JADX INFO: renamed from: configureStrokePaint-Q_0CZUI, reason: not valid java name */
    private final pvb m4683configureStrokePaintQ_0CZUI(long j, float f, float f2, int i, int i2, b2c b2cVar, @it5(from = 0.0d, to = 1.0d) float f3, j92 j92Var, int i3, int i4) {
        pvb pvbVarObtainStrokePaint = obtainStrokePaint();
        long jM4685modulate5vOe2sY = m4685modulate5vOe2sY(j, f3);
        if (!e92.m1585equalsimpl0(pvbVarObtainStrokePaint.mo3882getColor0d7_KjU(), jM4685modulate5vOe2sY)) {
            pvbVarObtainStrokePaint.mo3888setColor8_81llA(jM4685modulate5vOe2sY);
        }
        if (pvbVarObtainStrokePaint.getShader() != null) {
            pvbVarObtainStrokePaint.setShader(null);
        }
        if (!t08.areEqual(pvbVarObtainStrokePaint.getColorFilter(), j92Var)) {
            pvbVarObtainStrokePaint.setColorFilter(j92Var);
        }
        if (!u31.m4591equalsimpl0(pvbVarObtainStrokePaint.mo3881getBlendMode0nO6VwU(), i3)) {
            pvbVarObtainStrokePaint.mo3887setBlendModes9anfk8(i3);
        }
        if (pvbVarObtainStrokePaint.getStrokeWidth() != f) {
            pvbVarObtainStrokePaint.setStrokeWidth(f);
        }
        if (pvbVarObtainStrokePaint.getStrokeMiterLimit() != f2) {
            pvbVarObtainStrokePaint.setStrokeMiterLimit(f2);
        }
        if (!smf.m4401equalsimpl0(pvbVarObtainStrokePaint.mo3884getStrokeCapKaPHkGw(), i)) {
            pvbVarObtainStrokePaint.mo3890setStrokeCapBeK7IIE(i);
        }
        if (!umf.m4674equalsimpl0(pvbVarObtainStrokePaint.mo3885getStrokeJoinLxFBmk8(), i2)) {
            pvbVarObtainStrokePaint.mo3891setStrokeJoinWw9F2mQ(i2);
        }
        if (!t08.areEqual(pvbVarObtainStrokePaint.getPathEffect(), b2cVar)) {
            pvbVarObtainStrokePaint.setPathEffect(b2cVar);
        }
        if (!yj5.m5452equalsimpl0(pvbVarObtainStrokePaint.mo3883getFilterQualityfv9h1I(), i4)) {
            pvbVarObtainStrokePaint.mo3889setFilterQualityvDHp3xo(i4);
        }
        return pvbVarObtainStrokePaint;
    }

    /* JADX INFO: renamed from: configureStrokePaint-ho4zsrM, reason: not valid java name */
    private final pvb m4684configureStrokePaintho4zsrM(qc1 qc1Var, float f, float f2, int i, int i2, b2c b2cVar, @it5(from = 0.0d, to = 1.0d) float f3, j92 j92Var, int i3, int i4) {
        pvb pvbVarObtainStrokePaint = obtainStrokePaint();
        if (qc1Var != null) {
            qc1Var.mo3827applyToPq9zytI(mo4389getSizeNHjbRc(), pvbVarObtainStrokePaint, f3);
        } else if (pvbVarObtainStrokePaint.getAlpha() != f3) {
            pvbVarObtainStrokePaint.setAlpha(f3);
        }
        if (!t08.areEqual(pvbVarObtainStrokePaint.getColorFilter(), j92Var)) {
            pvbVarObtainStrokePaint.setColorFilter(j92Var);
        }
        if (!u31.m4591equalsimpl0(pvbVarObtainStrokePaint.mo3881getBlendMode0nO6VwU(), i3)) {
            pvbVarObtainStrokePaint.mo3887setBlendModes9anfk8(i3);
        }
        if (pvbVarObtainStrokePaint.getStrokeWidth() != f) {
            pvbVarObtainStrokePaint.setStrokeWidth(f);
        }
        if (pvbVarObtainStrokePaint.getStrokeMiterLimit() != f2) {
            pvbVarObtainStrokePaint.setStrokeMiterLimit(f2);
        }
        if (!smf.m4401equalsimpl0(pvbVarObtainStrokePaint.mo3884getStrokeCapKaPHkGw(), i)) {
            pvbVarObtainStrokePaint.mo3890setStrokeCapBeK7IIE(i);
        }
        if (!umf.m4674equalsimpl0(pvbVarObtainStrokePaint.mo3885getStrokeJoinLxFBmk8(), i2)) {
            pvbVarObtainStrokePaint.mo3891setStrokeJoinWw9F2mQ(i2);
        }
        if (!t08.areEqual(pvbVarObtainStrokePaint.getPathEffect(), b2cVar)) {
            pvbVarObtainStrokePaint.setPathEffect(b2cVar);
        }
        if (!yj5.m5452equalsimpl0(pvbVarObtainStrokePaint.mo3883getFilterQualityfv9h1I(), i4)) {
            pvbVarObtainStrokePaint.mo3889setFilterQualityvDHp3xo(i4);
        }
        return pvbVarObtainStrokePaint;
    }

    public static /* synthetic */ pvb d(up1 up1Var, qc1 qc1Var, float f, float f2, int i, int i2, b2c b2cVar, float f3, j92 j92Var, int i3, int i4, int i5, Object obj) {
        return up1Var.m4684configureStrokePaintho4zsrM(qc1Var, f, f2, i, i2, b2cVar, f3, j92Var, i3, (i5 & 512) != 0 ? wh4.v.m5076getDefaultFilterQualityfv9h1I() : i4);
    }

    @o1d
    public static /* synthetic */ void getDrawParams$annotations() {
    }

    /* JADX INFO: renamed from: modulate-5vOe2sY, reason: not valid java name */
    private final long m4685modulate5vOe2sY(long j, float f) {
        return f == 1.0f ? j : e92.m1583copywmQWz5c$default(j, e92.m1586getAlphaimpl(j) * f, 0.0f, 0.0f, 0.0f, 14, null);
    }

    private final pvb obtainFillPaint() {
        pvb pvbVar = this.c;
        if (pvbVar != null) {
            return pvbVar;
        }
        pvb pvbVarPaint = tt.Paint();
        pvbVarPaint.mo3892setStylek9PVt8s(yvb.b.m5568getFillTiuSbCo());
        this.c = pvbVarPaint;
        return pvbVarPaint;
    }

    private final pvb obtainStrokePaint() {
        pvb pvbVar = this.d;
        if (pvbVar != null) {
            return pvbVar;
        }
        pvb pvbVarPaint = tt.Paint();
        pvbVarPaint.mo3892setStylek9PVt8s(yvb.b.m5569getStrokeTiuSbCo());
        this.d = pvbVarPaint;
        return pvbVarPaint;
    }

    private final pvb selectPaint(fi4 fi4Var) {
        if (t08.areEqual(fi4Var, oj5.a)) {
            return obtainFillPaint();
        }
        if (!(fi4Var instanceof rmf)) {
            throw new ixa();
        }
        pvb pvbVarObtainStrokePaint = obtainStrokePaint();
        rmf rmfVar = (rmf) fi4Var;
        if (pvbVarObtainStrokePaint.getStrokeWidth() != rmfVar.getWidth()) {
            pvbVarObtainStrokePaint.setStrokeWidth(rmfVar.getWidth());
        }
        if (!smf.m4401equalsimpl0(pvbVarObtainStrokePaint.mo3884getStrokeCapKaPHkGw(), rmfVar.m4183getCapKaPHkGw())) {
            pvbVarObtainStrokePaint.mo3890setStrokeCapBeK7IIE(rmfVar.m4183getCapKaPHkGw());
        }
        if (pvbVarObtainStrokePaint.getStrokeMiterLimit() != rmfVar.getMiter()) {
            pvbVarObtainStrokePaint.setStrokeMiterLimit(rmfVar.getMiter());
        }
        if (!umf.m4674equalsimpl0(pvbVarObtainStrokePaint.mo3885getStrokeJoinLxFBmk8(), rmfVar.m4184getJoinLxFBmk8())) {
            pvbVarObtainStrokePaint.mo3891setStrokeJoinWw9F2mQ(rmfVar.m4184getJoinLxFBmk8());
        }
        if (!t08.areEqual(pvbVarObtainStrokePaint.getPathEffect(), rmfVar.getPathEffect())) {
            pvbVarObtainStrokePaint.setPathEffect(rmfVar.getPathEffect());
        }
        return pvbVarObtainStrokePaint;
    }

    /* JADX INFO: renamed from: draw-yzxVdVo, reason: not valid java name */
    public final void m4686drawyzxVdVo(@dza cz3 cz3Var, @dza ti8 ti8Var, @dza cp1 cp1Var, long j, @dza gm6<? super wh4, u1h> gm6Var) {
        a drawParams = getDrawParams();
        cz3 cz3VarComponent1 = drawParams.component1();
        ti8 ti8VarComponent2 = drawParams.component2();
        cp1 cp1VarComponent3 = drawParams.component3();
        long jM4688component4NHjbRc = drawParams.m4688component4NHjbRc();
        a drawParams2 = getDrawParams();
        drawParams2.setDensity(cz3Var);
        drawParams2.setLayoutDirection(ti8Var);
        drawParams2.setCanvas(cp1Var);
        drawParams2.m4691setSizeuvyYCjk(j);
        cp1Var.save();
        gm6Var.invoke(this);
        cp1Var.restore();
        a drawParams3 = getDrawParams();
        drawParams3.setDensity(cz3VarComponent1);
        drawParams3.setLayoutDirection(ti8VarComponent2);
        drawParams3.setCanvas(cp1VarComponent3);
        drawParams3.m4691setSizeuvyYCjk(jM4688component4NHjbRc);
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawArc-illE91I */
    public void mo4368drawArcillE91I(@dza qc1 qc1Var, float f, float f2, boolean z, long j, long j2, @it5(from = 0.0d, to = 1.0d) float f3, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.getCanvas().drawArc(kib.m2899getXimpl(j), kib.m2900getYimpl(j), kib.m2899getXimpl(j) + v3f.m4818getWidthimpl(j2), kib.m2900getYimpl(j) + v3f.m4815getHeightimpl(j2), f, f2, z, b(this, qc1Var, fi4Var, f3, j92Var, i, 0, 32, null));
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawArc-yD3GUKo */
    public void mo4369drawArcyD3GUKo(long j, float f, float f2, boolean z, long j2, long j3, @it5(from = 0.0d, to = 1.0d) float f3, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.getCanvas().drawArc(kib.m2899getXimpl(j2), kib.m2900getYimpl(j2), kib.m2899getXimpl(j2) + v3f.m4818getWidthimpl(j3), kib.m2900getYimpl(j2) + v3f.m4815getHeightimpl(j3), f, f2, z, a(this, j, fi4Var, f3, j92Var, i, 0, 32, null));
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawCircle-V9BoPsw */
    public void mo4370drawCircleV9BoPsw(@dza qc1 qc1Var, float f, long j, @it5(from = 0.0d, to = 1.0d) float f2, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.getCanvas().mo754drawCircle9KIMszo(j, f, b(this, qc1Var, fi4Var, f2, j92Var, i, 0, 32, null));
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawCircle-VaOC9Bg */
    public void mo4371drawCircleVaOC9Bg(long j, float f, long j2, @it5(from = 0.0d, to = 1.0d) float f2, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.getCanvas().mo754drawCircle9KIMszo(j2, f, a(this, j, fi4Var, f2, j92Var, i, 0, 32, null));
    }

    @Override // defpackage.wh4
    @qz3(level = uz3.HIDDEN, message = "Prefer usage of drawImage that consumes an optional FilterQuality parameter", replaceWith = @bkd(expression = "drawImage(image, srcOffset, srcSize, dstOffset, dstSize, alpha, style, colorFilter, blendMode, FilterQuality.Low)", imports = {"androidx.compose.ui.graphics.drawscope", "androidx.compose.ui.graphics.FilterQuality"}))
    /* JADX INFO: renamed from: drawImage-9jGpkUE */
    public /* synthetic */ void mo4373drawImage9jGpkUE(uf7 uf7Var, long j, long j2, long j3, long j4, @it5(from = 0.0d, to = 1.0d) float f, fi4 fi4Var, j92 j92Var, int i) {
        this.a.getCanvas().mo756drawImageRectHPBpro0(uf7Var, j, j2, j3, j4, b(this, null, fi4Var, f, j92Var, i, 0, 32, null));
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawImage-AZ2fEMs */
    public void mo4374drawImageAZ2fEMs(@dza uf7 uf7Var, long j, long j2, long j3, long j4, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i, int i2) {
        this.a.getCanvas().mo756drawImageRectHPBpro0(uf7Var, j, j2, j3, j4, m4682configurePaintswdJneE(null, fi4Var, f, j92Var, i, i2));
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawImage-gbVJVH8 */
    public void mo4375drawImagegbVJVH8(@dza uf7 uf7Var, long j, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.getCanvas().mo755drawImaged4ec7I(uf7Var, j, b(this, null, fi4Var, f, j92Var, i, 0, 32, null));
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawLine-1RTmtNc */
    public void mo4376drawLine1RTmtNc(@dza qc1 qc1Var, long j, long j2, float f, int i, @k1b b2c b2cVar, @it5(from = 0.0d, to = 1.0d) float f2, @k1b j92 j92Var, int i2) {
        this.a.getCanvas().mo757drawLineWko1d7g(j, j2, d(this, qc1Var, f, 4.0f, i, umf.b.m4679getMiterLxFBmk8(), b2cVar, f2, j92Var, i2, 0, 512, null));
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawLine-NGM6Ib0 */
    public void mo4377drawLineNGM6Ib0(long j, long j2, long j3, float f, int i, @k1b b2c b2cVar, @it5(from = 0.0d, to = 1.0d) float f2, @k1b j92 j92Var, int i2) {
        this.a.getCanvas().mo757drawLineWko1d7g(j2, j3, c(this, j, f, 4.0f, i, umf.b.m4679getMiterLxFBmk8(), b2cVar, f2, j92Var, i2, 0, 512, null));
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawOval-AsUm42w */
    public void mo4378drawOvalAsUm42w(@dza qc1 qc1Var, long j, long j2, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.getCanvas().drawOval(kib.m2899getXimpl(j), kib.m2900getYimpl(j), kib.m2899getXimpl(j) + v3f.m4818getWidthimpl(j2), kib.m2900getYimpl(j) + v3f.m4815getHeightimpl(j2), b(this, qc1Var, fi4Var, f, j92Var, i, 0, 32, null));
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawOval-n-J9OG0 */
    public void mo4379drawOvalnJ9OG0(long j, long j2, long j3, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.getCanvas().drawOval(kib.m2899getXimpl(j2), kib.m2900getYimpl(j2), kib.m2899getXimpl(j2) + v3f.m4818getWidthimpl(j3), kib.m2900getYimpl(j2) + v3f.m4815getHeightimpl(j3), a(this, j, fi4Var, f, j92Var, i, 0, 32, null));
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawPath-GBMwjPU */
    public void mo4380drawPathGBMwjPU(@dza w1c w1cVar, @dza qc1 qc1Var, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.getCanvas().drawPath(w1cVar, b(this, qc1Var, fi4Var, f, j92Var, i, 0, 32, null));
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawPath-LG529CI */
    public void mo4381drawPathLG529CI(@dza w1c w1cVar, long j, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.getCanvas().drawPath(w1cVar, a(this, j, fi4Var, f, j92Var, i, 0, 32, null));
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawPoints-F8ZwMP8 */
    public void mo4382drawPointsF8ZwMP8(@dza List<kib> list, int i, long j, float f, int i2, @k1b b2c b2cVar, @it5(from = 0.0d, to = 1.0d) float f2, @k1b j92 j92Var, int i3) {
        this.a.getCanvas().mo758drawPointsO7TthRY(i, list, c(this, j, f, 4.0f, i2, umf.b.m4679getMiterLxFBmk8(), b2cVar, f2, j92Var, i3, 0, 512, null));
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawPoints-Gsft0Ws */
    public void mo4383drawPointsGsft0Ws(@dza List<kib> list, int i, @dza qc1 qc1Var, float f, int i2, @k1b b2c b2cVar, @it5(from = 0.0d, to = 1.0d) float f2, @k1b j92 j92Var, int i3) {
        this.a.getCanvas().mo758drawPointsO7TthRY(i, list, d(this, qc1Var, f, 4.0f, i2, umf.b.m4679getMiterLxFBmk8(), b2cVar, f2, j92Var, i3, 0, 512, null));
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawRect-AsUm42w */
    public void mo4384drawRectAsUm42w(@dza qc1 qc1Var, long j, long j2, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.getCanvas().drawRect(kib.m2899getXimpl(j), kib.m2900getYimpl(j), kib.m2899getXimpl(j) + v3f.m4818getWidthimpl(j2), kib.m2900getYimpl(j) + v3f.m4815getHeightimpl(j2), b(this, qc1Var, fi4Var, f, j92Var, i, 0, 32, null));
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawRect-n-J9OG0 */
    public void mo4385drawRectnJ9OG0(long j, long j2, long j3, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.getCanvas().drawRect(kib.m2899getXimpl(j2), kib.m2900getYimpl(j2), kib.m2899getXimpl(j2) + v3f.m4818getWidthimpl(j3), kib.m2900getYimpl(j2) + v3f.m4815getHeightimpl(j3), a(this, j, fi4Var, f, j92Var, i, 0, 32, null));
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawRoundRect-ZuiqVtQ */
    public void mo4386drawRoundRectZuiqVtQ(@dza qc1 qc1Var, long j, long j2, long j3, @it5(from = 0.0d, to = 1.0d) float f, @dza fi4 fi4Var, @k1b j92 j92Var, int i) {
        this.a.getCanvas().drawRoundRect(kib.m2899getXimpl(j), kib.m2900getYimpl(j), kib.m2899getXimpl(j) + v3f.m4818getWidthimpl(j2), kib.m2900getYimpl(j) + v3f.m4815getHeightimpl(j2), o03.m3534getXimpl(j3), o03.m3535getYimpl(j3), b(this, qc1Var, fi4Var, f, j92Var, i, 0, 32, null));
    }

    @Override // defpackage.wh4
    /* JADX INFO: renamed from: drawRoundRect-u-Aw5IA */
    public void mo4387drawRoundRectuAw5IA(long j, long j2, long j3, long j4, @dza fi4 fi4Var, @it5(from = 0.0d, to = 1.0d) float f, @k1b j92 j92Var, int i) {
        this.a.getCanvas().drawRoundRect(kib.m2899getXimpl(j2), kib.m2900getYimpl(j2), kib.m2899getXimpl(j2) + v3f.m4818getWidthimpl(j3), kib.m2900getYimpl(j2) + v3f.m4815getHeightimpl(j3), o03.m3534getXimpl(j4), o03.m3535getYimpl(j4), a(this, j, fi4Var, f, j92Var, i, 0, 32, null));
    }

    @Override // defpackage.cz3
    public float getDensity() {
        return this.a.getDensity().getDensity();
    }

    @Override // defpackage.wh4
    @dza
    public ph4 getDrawContext() {
        return this.b;
    }

    @dza
    public final a getDrawParams() {
        return this.a;
    }

    @Override // defpackage.ld6
    public float getFontScale() {
        return this.a.getDensity().getFontScale();
    }

    @Override // defpackage.wh4
    @dza
    public ti8 getLayoutDirection() {
        return this.a.getLayoutDirection();
    }
}
