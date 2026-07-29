package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class rbh extends obh {
    public static final int Y = 0;
    public final float C;
    public final float F;
    public final int H;
    public final int L;
    public final float M;
    public final float N;
    public final float Q;
    public final float X;

    @dza
    public final String b;

    @dza
    public final List<r2c> c;
    public final int d;

    @k1b
    public final qc1 e;
    public final float f;

    @k1b
    public final qc1 m;

    public /* synthetic */ rbh(String str, List list, int i, qc1 qc1Var, float f, qc1 qc1Var2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7, oo3 oo3Var) {
        this(str, list, i, qc1Var, f, qc1Var2, f2, f3, i2, i3, f4, f5, f6, f7);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rbh.class == obj.getClass()) {
            rbh rbhVar = (rbh) obj;
            return t08.areEqual(this.b, rbhVar.b) && t08.areEqual(this.e, rbhVar.e) && this.f == rbhVar.f && t08.areEqual(this.m, rbhVar.m) && this.C == rbhVar.C && this.F == rbhVar.F && smf.m4401equalsimpl0(this.H, rbhVar.H) && umf.m4674equalsimpl0(this.L, rbhVar.L) && this.M == rbhVar.M && this.N == rbhVar.N && this.Q == rbhVar.Q && this.X == rbhVar.X && c2c.m976equalsimpl0(this.d, rbhVar.d) && t08.areEqual(this.c, rbhVar.c);
        }
        return false;
    }

    @k1b
    public final qc1 getFill() {
        return this.e;
    }

    public final float getFillAlpha() {
        return this.f;
    }

    @dza
    public final String getName() {
        return this.b;
    }

    @dza
    public final List<r2c> getPathData() {
        return this.c;
    }

    /* JADX INFO: renamed from: getPathFillType-Rg-k1Os, reason: not valid java name */
    public final int m4126getPathFillTypeRgk1Os() {
        return this.d;
    }

    @k1b
    public final qc1 getStroke() {
        return this.m;
    }

    public final float getStrokeAlpha() {
        return this.C;
    }

    /* JADX INFO: renamed from: getStrokeLineCap-KaPHkGw, reason: not valid java name */
    public final int m4127getStrokeLineCapKaPHkGw() {
        return this.H;
    }

    /* JADX INFO: renamed from: getStrokeLineJoin-LxFBmk8, reason: not valid java name */
    public final int m4128getStrokeLineJoinLxFBmk8() {
        return this.L;
    }

    public final float getStrokeLineMiter() {
        return this.M;
    }

    public final float getStrokeLineWidth() {
        return this.F;
    }

    public final float getTrimPathEnd() {
        return this.Q;
    }

    public final float getTrimPathOffset() {
        return this.X;
    }

    public final float getTrimPathStart() {
        return this.N;
    }

    public int hashCode() {
        int iHashCode = ((this.b.hashCode() * 31) + this.c.hashCode()) * 31;
        qc1 qc1Var = this.e;
        int iHashCode2 = (((iHashCode + (qc1Var != null ? qc1Var.hashCode() : 0)) * 31) + Float.hashCode(this.f)) * 31;
        qc1 qc1Var2 = this.m;
        return ((((((((((((((((((iHashCode2 + (qc1Var2 != null ? qc1Var2.hashCode() : 0)) * 31) + Float.hashCode(this.C)) * 31) + Float.hashCode(this.F)) * 31) + smf.m4402hashCodeimpl(this.H)) * 31) + umf.m4675hashCodeimpl(this.L)) * 31) + Float.hashCode(this.M)) * 31) + Float.hashCode(this.N)) * 31) + Float.hashCode(this.Q)) * 31) + Float.hashCode(this.X)) * 31) + c2c.m977hashCodeimpl(this.d);
    }

    public /* synthetic */ rbh(String str, List list, int i, qc1 qc1Var, float f, qc1 qc1Var2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7, int i4, oo3 oo3Var) {
        this((i4 & 1) != 0 ? "" : str, list, i, (i4 & 8) != 0 ? null : qc1Var, (i4 & 16) != 0 ? 1.0f : f, (i4 & 32) != 0 ? null : qc1Var2, (i4 & 64) != 0 ? 1.0f : f2, (i4 & 128) != 0 ? 0.0f : f3, (i4 & 256) != 0 ? nbh.getDefaultStrokeLineCap() : i2, (i4 & 512) != 0 ? nbh.getDefaultStrokeLineJoin() : i3, (i4 & 1024) != 0 ? 4.0f : f4, (i4 & 2048) != 0 ? 0.0f : f5, (i4 & 4096) != 0 ? 1.0f : f6, (i4 & 8192) != 0 ? 0.0f : f7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private rbh(String str, List<? extends r2c> list, int i, qc1 qc1Var, float f, qc1 qc1Var2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7) {
        super(null);
        this.b = str;
        this.c = list;
        this.d = i;
        this.e = qc1Var;
        this.f = f;
        this.m = qc1Var2;
        this.C = f2;
        this.F = f3;
        this.H = i2;
        this.L = i3;
        this.M = f4;
        this.N = f5;
        this.Q = f6;
        this.X = f7;
    }
}
