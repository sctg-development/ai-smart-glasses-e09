package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class dtd {
    public static final int k = 0;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    @k1b
    public dtd i;

    @dza
    public static final a j = new a(null);

    @dza
    public static final dtd l = gtd.m2067RoundRectgG7oq9Y(0.0f, 0.0f, 0.0f, 0.0f, o03.b.m3544getZerokKHJgLs());

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        public static /* synthetic */ void getZero$annotations() {
        }

        @dza
        public final dtd getZero() {
            return dtd.l;
        }

        private a() {
        }
    }

    public /* synthetic */ dtd(float f, float f2, float f3, float f4, long j2, long j3, long j4, long j5, oo3 oo3Var) {
        this(f, f2, f3, f4, j2, j3, j4, j5);
    }

    @dza
    public static final dtd getZero() {
        return j.getZero();
    }

    private final float minRadius(float f, float f2, float f3, float f4) {
        float f5 = f2 + f3;
        return (f5 <= f4 || f5 == 0.0f) ? f : Math.min(f, f4 / f5);
    }

    private final dtd scaledRadiiRect() {
        dtd dtdVar = this.i;
        if (dtdVar != null) {
            return dtdVar;
        }
        float fMinRadius = minRadius(minRadius(minRadius(minRadius(1.0f, o03.m3535getYimpl(this.h), o03.m3535getYimpl(this.e), getHeight()), o03.m3534getXimpl(this.e), o03.m3534getXimpl(this.f), getWidth()), o03.m3535getYimpl(this.f), o03.m3535getYimpl(this.g), getHeight()), o03.m3534getXimpl(this.g), o03.m3534getXimpl(this.h), getWidth());
        dtd dtdVar2 = new dtd(this.a * fMinRadius, this.b * fMinRadius, this.c * fMinRadius, this.d * fMinRadius, p03.CornerRadius(o03.m3534getXimpl(this.e) * fMinRadius, o03.m3535getYimpl(this.e) * fMinRadius), p03.CornerRadius(o03.m3534getXimpl(this.f) * fMinRadius, o03.m3535getYimpl(this.f) * fMinRadius), p03.CornerRadius(o03.m3534getXimpl(this.g) * fMinRadius, o03.m3535getYimpl(this.g) * fMinRadius), p03.CornerRadius(o03.m3534getXimpl(this.h) * fMinRadius, o03.m3535getYimpl(this.h) * fMinRadius), null);
        this.i = dtdVar2;
        return dtdVar2;
    }

    public final float component1() {
        return this.a;
    }

    public final float component2() {
        return this.b;
    }

    public final float component3() {
        return this.c;
    }

    public final float component4() {
        return this.d;
    }

    /* JADX INFO: renamed from: component5-kKHJgLs, reason: not valid java name */
    public final long m1488component5kKHJgLs() {
        return this.e;
    }

    /* JADX INFO: renamed from: component6-kKHJgLs, reason: not valid java name */
    public final long m1489component6kKHJgLs() {
        return this.f;
    }

    /* JADX INFO: renamed from: component7-kKHJgLs, reason: not valid java name */
    public final long m1490component7kKHJgLs() {
        return this.g;
    }

    /* JADX INFO: renamed from: component8-kKHJgLs, reason: not valid java name */
    public final long m1491component8kKHJgLs() {
        return this.h;
    }

    /* JADX INFO: renamed from: contains-k-4lQ0M, reason: not valid java name */
    public final boolean m1492containsk4lQ0M(long j2) {
        float fM2899getXimpl;
        float fM2900getYimpl;
        float fM3534getXimpl;
        float fM3535getYimpl;
        if (kib.m2899getXimpl(j2) < this.a || kib.m2899getXimpl(j2) >= this.c || kib.m2900getYimpl(j2) < this.b || kib.m2900getYimpl(j2) >= this.d) {
            return false;
        }
        dtd dtdVarScaledRadiiRect = scaledRadiiRect();
        if (kib.m2899getXimpl(j2) < this.a + o03.m3534getXimpl(dtdVarScaledRadiiRect.e) && kib.m2900getYimpl(j2) < this.b + o03.m3535getYimpl(dtdVarScaledRadiiRect.e)) {
            fM2899getXimpl = (kib.m2899getXimpl(j2) - this.a) - o03.m3534getXimpl(dtdVarScaledRadiiRect.e);
            fM2900getYimpl = (kib.m2900getYimpl(j2) - this.b) - o03.m3535getYimpl(dtdVarScaledRadiiRect.e);
            fM3534getXimpl = o03.m3534getXimpl(dtdVarScaledRadiiRect.e);
            fM3535getYimpl = o03.m3535getYimpl(dtdVarScaledRadiiRect.e);
        } else if (kib.m2899getXimpl(j2) > this.c - o03.m3534getXimpl(dtdVarScaledRadiiRect.f) && kib.m2900getYimpl(j2) < this.b + o03.m3535getYimpl(dtdVarScaledRadiiRect.f)) {
            fM2899getXimpl = (kib.m2899getXimpl(j2) - this.c) + o03.m3534getXimpl(dtdVarScaledRadiiRect.f);
            fM2900getYimpl = (kib.m2900getYimpl(j2) - this.b) - o03.m3535getYimpl(dtdVarScaledRadiiRect.f);
            fM3534getXimpl = o03.m3534getXimpl(dtdVarScaledRadiiRect.f);
            fM3535getYimpl = o03.m3535getYimpl(dtdVarScaledRadiiRect.f);
        } else if (kib.m2899getXimpl(j2) > this.c - o03.m3534getXimpl(dtdVarScaledRadiiRect.g) && kib.m2900getYimpl(j2) > this.d - o03.m3535getYimpl(dtdVarScaledRadiiRect.g)) {
            fM2899getXimpl = (kib.m2899getXimpl(j2) - this.c) + o03.m3534getXimpl(dtdVarScaledRadiiRect.g);
            fM2900getYimpl = (kib.m2900getYimpl(j2) - this.d) + o03.m3535getYimpl(dtdVarScaledRadiiRect.g);
            fM3534getXimpl = o03.m3534getXimpl(dtdVarScaledRadiiRect.g);
            fM3535getYimpl = o03.m3535getYimpl(dtdVarScaledRadiiRect.g);
        } else {
            if (kib.m2899getXimpl(j2) >= this.a + o03.m3534getXimpl(dtdVarScaledRadiiRect.h) || kib.m2900getYimpl(j2) <= this.d - o03.m3535getYimpl(dtdVarScaledRadiiRect.h)) {
                return true;
            }
            fM2899getXimpl = (kib.m2899getXimpl(j2) - this.a) - o03.m3534getXimpl(dtdVarScaledRadiiRect.h);
            fM2900getYimpl = (kib.m2900getYimpl(j2) - this.d) + o03.m3535getYimpl(dtdVarScaledRadiiRect.h);
            fM3534getXimpl = o03.m3534getXimpl(dtdVarScaledRadiiRect.h);
            fM3535getYimpl = o03.m3535getYimpl(dtdVarScaledRadiiRect.h);
        }
        float f = fM2899getXimpl / fM3534getXimpl;
        float f2 = fM2900getYimpl / fM3535getYimpl;
        return (f * f) + (f2 * f2) <= 1.0f;
    }

    @dza
    /* JADX INFO: renamed from: copy-MDFrsts, reason: not valid java name */
    public final dtd m1493copyMDFrsts(float f, float f2, float f3, float f4, long j2, long j3, long j4, long j5) {
        return new dtd(f, f2, f3, f4, j2, j3, j4, j5, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dtd)) {
            return false;
        }
        dtd dtdVar = (dtd) obj;
        return Float.compare(this.a, dtdVar.a) == 0 && Float.compare(this.b, dtdVar.b) == 0 && Float.compare(this.c, dtdVar.c) == 0 && Float.compare(this.d, dtdVar.d) == 0 && o03.m3533equalsimpl0(this.e, dtdVar.e) && o03.m3533equalsimpl0(this.f, dtdVar.f) && o03.m3533equalsimpl0(this.g, dtdVar.g) && o03.m3533equalsimpl0(this.h, dtdVar.h);
    }

    public final float getBottom() {
        return this.d;
    }

    /* JADX INFO: renamed from: getBottomLeftCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m1494getBottomLeftCornerRadiuskKHJgLs() {
        return this.h;
    }

    /* JADX INFO: renamed from: getBottomRightCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m1495getBottomRightCornerRadiuskKHJgLs() {
        return this.g;
    }

    public final float getHeight() {
        return this.d - this.b;
    }

    public final float getLeft() {
        return this.a;
    }

    public final float getRight() {
        return this.c;
    }

    public final float getTop() {
        return this.b;
    }

    /* JADX INFO: renamed from: getTopLeftCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m1496getTopLeftCornerRadiuskKHJgLs() {
        return this.e;
    }

    /* JADX INFO: renamed from: getTopRightCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m1497getTopRightCornerRadiuskKHJgLs() {
        return this.f;
    }

    public final float getWidth() {
        return this.c - this.a;
    }

    public int hashCode() {
        return (((((((((((((Float.hashCode(this.a) * 31) + Float.hashCode(this.b)) * 31) + Float.hashCode(this.c)) * 31) + Float.hashCode(this.d)) * 31) + o03.m3536hashCodeimpl(this.e)) * 31) + o03.m3536hashCodeimpl(this.f)) * 31) + o03.m3536hashCodeimpl(this.g)) * 31) + o03.m3536hashCodeimpl(this.h);
    }

    @dza
    public String toString() {
        long j2 = this.e;
        long j3 = this.f;
        long j4 = this.g;
        long j5 = this.h;
        String str = xq6.toStringAsFixed(this.a, 1) + ", " + xq6.toStringAsFixed(this.b, 1) + ", " + xq6.toStringAsFixed(this.c, 1) + ", " + xq6.toStringAsFixed(this.d, 1);
        if (!o03.m3533equalsimpl0(j2, j3) || !o03.m3533equalsimpl0(j3, j4) || !o03.m3533equalsimpl0(j4, j5)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) o03.m3540toStringimpl(j2)) + ", topRight=" + ((Object) o03.m3540toStringimpl(j3)) + ", bottomRight=" + ((Object) o03.m3540toStringimpl(j4)) + ", bottomLeft=" + ((Object) o03.m3540toStringimpl(j5)) + ')';
        }
        if (o03.m3534getXimpl(j2) == o03.m3535getYimpl(j2)) {
            return "RoundRect(rect=" + str + ", radius=" + xq6.toStringAsFixed(o03.m3534getXimpl(j2), 1) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + xq6.toStringAsFixed(o03.m3534getXimpl(j2), 1) + ", y=" + xq6.toStringAsFixed(o03.m3535getYimpl(j2), 1) + ')';
    }

    private dtd(float f, float f2, float f3, float f4, long j2, long j3, long j4, long j5) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = j5;
    }

    public /* synthetic */ dtd(float f, float f2, float f3, float f4, long j2, long j3, long j4, long j5, int i, oo3 oo3Var) {
        this(f, f2, f3, f4, (i & 16) != 0 ? o03.b.m3544getZerokKHJgLs() : j2, (i & 32) != 0 ? o03.b.m3544getZerokKHJgLs() : j3, (i & 64) != 0 ? o03.b.m3544getZerokKHJgLs() : j4, (i & 128) != 0 ? o03.b.m3544getZerokKHJgLs() : j5, null);
    }
}
