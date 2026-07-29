package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/PathComponent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,651:1\n1#2:652\n*E\n"})
public final class y1c extends y9h {
    public static final int x = 8;

    @dza
    public String c;

    @k1b
    public qc1 d;
    public float e;

    @dza
    public List<? extends r2c> f;
    public int g;
    public float h;
    public float i;

    @k1b
    public qc1 j;
    public int k;
    public int l;
    public float m;
    public float n;
    public float o;
    public float p;
    public boolean q;
    public boolean r;
    public boolean s;

    @k1b
    public rmf t;

    @dza
    public final w1c u;

    @dza
    public w1c v;

    @dza
    public final kk8 w;

    public static final class a extends ah8 implements dm6<p2c> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final p2c invoke() {
            return gu.PathMeasure();
        }
    }

    public y1c() {
        super(null);
        this.c = "";
        this.e = 1.0f;
        this.f = nbh.getEmptyPath();
        this.g = nbh.getDefaultFillType();
        this.h = 1.0f;
        this.k = nbh.getDefaultStrokeLineCap();
        this.l = nbh.getDefaultStrokeLineJoin();
        this.m = 4.0f;
        this.o = 1.0f;
        this.q = true;
        this.r = true;
        w1c w1cVarPath = hu.Path();
        this.u = w1cVarPath;
        this.v = w1cVarPath;
        this.w = mm8.lazy(mq8.NONE, (dm6) a.a);
    }

    private final p2c getPathMeasure() {
        return (p2c) this.w.getValue();
    }

    private final void updatePath() {
        z2c.toPath(this.f, this.u);
        updateRenderPath();
    }

    private final void updateRenderPath() {
        if (this.n == 0.0f && this.o == 1.0f) {
            this.v = this.u;
            return;
        }
        if (t08.areEqual(this.v, this.u)) {
            this.v = hu.Path();
        } else {
            int iMo781getFillTypeRgk1Os = this.v.mo781getFillTypeRgk1Os();
            this.v.rewind();
            this.v.mo783setFillTypeoQ8Xj4U(iMo781getFillTypeRgk1Os);
        }
        getPathMeasure().setPath(this.u, false);
        float length = getPathMeasure().getLength();
        float f = this.n;
        float f2 = this.p;
        float f3 = ((f + f2) % 1.0f) * length;
        float f4 = ((this.o + f2) % 1.0f) * length;
        if (f3 <= f4) {
            getPathMeasure().getSegment(f3, f4, this.v, true);
        } else {
            getPathMeasure().getSegment(f3, length, this.v, true);
            getPathMeasure().getSegment(0.0f, f4, this.v, true);
        }
    }

    @Override // defpackage.y9h
    public void draw(@dza wh4 wh4Var) {
        if (this.q) {
            updatePath();
        } else if (this.s) {
            updateRenderPath();
        }
        this.q = false;
        this.s = false;
        qc1 qc1Var = this.d;
        if (qc1Var != null) {
            wh4.m5065drawPathGBMwjPU$default(wh4Var, this.v, qc1Var, this.e, null, null, 0, 56, null);
        }
        qc1 qc1Var2 = this.j;
        if (qc1Var2 != null) {
            rmf rmfVar = this.t;
            if (this.r || rmfVar == null) {
                rmfVar = new rmf(this.i, this.m, this.k, this.l, null, 16, null);
                this.t = rmfVar;
                this.r = false;
            }
            wh4.m5065drawPathGBMwjPU$default(wh4Var, this.v, qc1Var2, this.h, rmfVar, null, 0, 48, null);
        }
    }

    @k1b
    public final qc1 getFill() {
        return this.d;
    }

    public final float getFillAlpha() {
        return this.e;
    }

    @dza
    public final String getName() {
        return this.c;
    }

    @dza
    public final List<r2c> getPathData() {
        return this.f;
    }

    /* JADX INFO: renamed from: getPathFillType-Rg-k1Os, reason: not valid java name */
    public final int m5349getPathFillTypeRgk1Os() {
        return this.g;
    }

    @k1b
    public final qc1 getStroke() {
        return this.j;
    }

    public final float getStrokeAlpha() {
        return this.h;
    }

    /* JADX INFO: renamed from: getStrokeLineCap-KaPHkGw, reason: not valid java name */
    public final int m5350getStrokeLineCapKaPHkGw() {
        return this.k;
    }

    /* JADX INFO: renamed from: getStrokeLineJoin-LxFBmk8, reason: not valid java name */
    public final int m5351getStrokeLineJoinLxFBmk8() {
        return this.l;
    }

    public final float getStrokeLineMiter() {
        return this.m;
    }

    public final float getStrokeLineWidth() {
        return this.i;
    }

    public final float getTrimPathEnd() {
        return this.o;
    }

    public final float getTrimPathOffset() {
        return this.p;
    }

    public final float getTrimPathStart() {
        return this.n;
    }

    public final void setFill(@k1b qc1 qc1Var) {
        this.d = qc1Var;
        invalidate();
    }

    public final void setFillAlpha(float f) {
        this.e = f;
        invalidate();
    }

    public final void setName(@dza String str) {
        this.c = str;
        invalidate();
    }

    public final void setPathData(@dza List<? extends r2c> list) {
        this.f = list;
        this.q = true;
        invalidate();
    }

    /* JADX INFO: renamed from: setPathFillType-oQ8Xj4U, reason: not valid java name */
    public final void m5352setPathFillTypeoQ8Xj4U(int i) {
        this.g = i;
        this.v.mo783setFillTypeoQ8Xj4U(i);
        invalidate();
    }

    public final void setStroke(@k1b qc1 qc1Var) {
        this.j = qc1Var;
        invalidate();
    }

    public final void setStrokeAlpha(float f) {
        this.h = f;
        invalidate();
    }

    /* JADX INFO: renamed from: setStrokeLineCap-BeK7IIE, reason: not valid java name */
    public final void m5353setStrokeLineCapBeK7IIE(int i) {
        this.k = i;
        this.r = true;
        invalidate();
    }

    /* JADX INFO: renamed from: setStrokeLineJoin-Ww9F2mQ, reason: not valid java name */
    public final void m5354setStrokeLineJoinWw9F2mQ(int i) {
        this.l = i;
        this.r = true;
        invalidate();
    }

    public final void setStrokeLineMiter(float f) {
        this.m = f;
        this.r = true;
        invalidate();
    }

    public final void setStrokeLineWidth(float f) {
        this.i = f;
        this.r = true;
        invalidate();
    }

    public final void setTrimPathEnd(float f) {
        this.o = f;
        this.s = true;
        invalidate();
    }

    public final void setTrimPathOffset(float f) {
        this.p = f;
        this.s = true;
        invalidate();
    }

    public final void setTrimPathStart(float f) {
        this.n = f;
        this.s = true;
        invalidate();
    }

    @dza
    public String toString() {
        return this.u.toString();
    }
}
