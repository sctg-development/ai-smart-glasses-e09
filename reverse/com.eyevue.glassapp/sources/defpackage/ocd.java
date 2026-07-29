package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class ocd {
    public static final int f = 0;
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    @dza
    public static final a e = new a(null);

    @dza
    public static final ocd g = new ocd(0.0f, 0.0f, 0.0f, 0.0f);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        public static /* synthetic */ void getZero$annotations() {
        }

        @dza
        public final ocd getZero() {
            return ocd.g;
        }

        private a() {
        }
    }

    public ocd(float f2, float f3, float f4, float f5) {
        this.a = f2;
        this.b = f3;
        this.c = f4;
        this.d = f5;
    }

    public static /* synthetic */ ocd copy$default(ocd ocdVar, float f2, float f3, float f4, float f5, int i, Object obj) {
        if ((i & 1) != 0) {
            f2 = ocdVar.a;
        }
        if ((i & 2) != 0) {
            f3 = ocdVar.b;
        }
        if ((i & 4) != 0) {
            f4 = ocdVar.c;
        }
        if ((i & 8) != 0) {
            f5 = ocdVar.d;
        }
        return ocdVar.copy(f2, f3, f4, f5);
    }

    @edf
    public static /* synthetic */ void getBottom$annotations() {
    }

    @edf
    public static /* synthetic */ void getHeight$annotations() {
    }

    @edf
    public static /* synthetic */ void getLeft$annotations() {
    }

    @edf
    public static /* synthetic */ void getRight$annotations() {
    }

    @edf
    /* JADX INFO: renamed from: getSize-NH-jbRc$annotations, reason: not valid java name */
    public static /* synthetic */ void m3552getSizeNHjbRc$annotations() {
    }

    @edf
    public static /* synthetic */ void getTop$annotations() {
    }

    @edf
    public static /* synthetic */ void getWidth$annotations() {
    }

    @edf
    public static /* synthetic */ void isEmpty$annotations() {
    }

    @edf
    public static /* synthetic */ void isFinite$annotations() {
    }

    @edf
    public static /* synthetic */ void isInfinite$annotations() {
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

    /* JADX INFO: renamed from: contains-k-4lQ0M, reason: not valid java name */
    public final boolean m3553containsk4lQ0M(long j) {
        return kib.m2899getXimpl(j) >= this.a && kib.m2899getXimpl(j) < this.c && kib.m2900getYimpl(j) >= this.b && kib.m2900getYimpl(j) < this.d;
    }

    @dza
    public final ocd copy(float f2, float f3, float f4, float f5) {
        return new ocd(f2, f3, f4, f5);
    }

    @dza
    @edf
    public final ocd deflate(float f2) {
        return inflate(-f2);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ocd)) {
            return false;
        }
        ocd ocdVar = (ocd) obj;
        return Float.compare(this.a, ocdVar.a) == 0 && Float.compare(this.b, ocdVar.b) == 0 && Float.compare(this.c, ocdVar.c) == 0 && Float.compare(this.d, ocdVar.d) == 0;
    }

    public final float getBottom() {
        return this.d;
    }

    /* JADX INFO: renamed from: getBottomCenter-F1C5BW0, reason: not valid java name */
    public final long m3554getBottomCenterF1C5BW0() {
        return oib.Offset(this.a + (getWidth() / 2.0f), this.d);
    }

    /* JADX INFO: renamed from: getBottomLeft-F1C5BW0, reason: not valid java name */
    public final long m3555getBottomLeftF1C5BW0() {
        return oib.Offset(this.a, this.d);
    }

    /* JADX INFO: renamed from: getBottomRight-F1C5BW0, reason: not valid java name */
    public final long m3556getBottomRightF1C5BW0() {
        return oib.Offset(this.c, this.d);
    }

    /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name */
    public final long m3557getCenterF1C5BW0() {
        return oib.Offset(this.a + (getWidth() / 2.0f), this.b + (getHeight() / 2.0f));
    }

    /* JADX INFO: renamed from: getCenterLeft-F1C5BW0, reason: not valid java name */
    public final long m3558getCenterLeftF1C5BW0() {
        return oib.Offset(this.a, this.b + (getHeight() / 2.0f));
    }

    /* JADX INFO: renamed from: getCenterRight-F1C5BW0, reason: not valid java name */
    public final long m3559getCenterRightF1C5BW0() {
        return oib.Offset(this.c, this.b + (getHeight() / 2.0f));
    }

    public final float getHeight() {
        return this.d - this.b;
    }

    public final float getLeft() {
        return this.a;
    }

    public final float getMaxDimension() {
        return Math.max(Math.abs(getWidth()), Math.abs(getHeight()));
    }

    public final float getMinDimension() {
        return Math.min(Math.abs(getWidth()), Math.abs(getHeight()));
    }

    public final float getRight() {
        return this.c;
    }

    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    public final long m3560getSizeNHjbRc() {
        return c4f.Size(getWidth(), getHeight());
    }

    public final float getTop() {
        return this.b;
    }

    /* JADX INFO: renamed from: getTopCenter-F1C5BW0, reason: not valid java name */
    public final long m3561getTopCenterF1C5BW0() {
        return oib.Offset(this.a + (getWidth() / 2.0f), this.b);
    }

    /* JADX INFO: renamed from: getTopLeft-F1C5BW0, reason: not valid java name */
    public final long m3562getTopLeftF1C5BW0() {
        return oib.Offset(this.a, this.b);
    }

    /* JADX INFO: renamed from: getTopRight-F1C5BW0, reason: not valid java name */
    public final long m3563getTopRightF1C5BW0() {
        return oib.Offset(this.c, this.b);
    }

    public final float getWidth() {
        return this.c - this.a;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.a) * 31) + Float.hashCode(this.b)) * 31) + Float.hashCode(this.c)) * 31) + Float.hashCode(this.d);
    }

    @dza
    @edf
    public final ocd inflate(float f2) {
        return new ocd(this.a - f2, this.b - f2, this.c + f2, this.d + f2);
    }

    @dza
    @edf
    public final ocd intersect(@dza ocd ocdVar) {
        return new ocd(Math.max(this.a, ocdVar.a), Math.max(this.b, ocdVar.b), Math.min(this.c, ocdVar.c), Math.min(this.d, ocdVar.d));
    }

    public final boolean isEmpty() {
        return this.a >= this.c || this.b >= this.d;
    }

    public final boolean isFinite() {
        float f2 = this.a;
        if (!Float.isInfinite(f2) && !Float.isNaN(f2)) {
            float f3 = this.b;
            if (!Float.isInfinite(f3) && !Float.isNaN(f3)) {
                float f4 = this.c;
                if (!Float.isInfinite(f4) && !Float.isNaN(f4)) {
                    float f5 = this.d;
                    if (!Float.isInfinite(f5) && !Float.isNaN(f5)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean isInfinite() {
        return this.a >= Float.POSITIVE_INFINITY || this.b >= Float.POSITIVE_INFINITY || this.c >= Float.POSITIVE_INFINITY || this.d >= Float.POSITIVE_INFINITY;
    }

    public final boolean overlaps(@dza ocd ocdVar) {
        return this.c > ocdVar.a && ocdVar.c > this.a && this.d > ocdVar.b && ocdVar.d > this.b;
    }

    @dza
    public String toString() {
        return "Rect.fromLTRB(" + xq6.toStringAsFixed(this.a, 1) + ", " + xq6.toStringAsFixed(this.b, 1) + ", " + xq6.toStringAsFixed(this.c, 1) + ", " + xq6.toStringAsFixed(this.d, 1) + ')';
    }

    @dza
    @edf
    public final ocd translate(float f2, float f3) {
        return new ocd(this.a + f2, this.b + f3, this.c + f2, this.d + f3);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: translate-k-4lQ0M, reason: not valid java name */
    public final ocd m3564translatek4lQ0M(long j) {
        return new ocd(this.a + kib.m2899getXimpl(j), this.b + kib.m2900getYimpl(j), this.c + kib.m2899getXimpl(j), this.d + kib.m2900getYimpl(j));
    }

    @dza
    @edf
    public final ocd intersect(float f2, float f3, float f4, float f5) {
        return new ocd(Math.max(this.a, f2), Math.max(this.b, f3), Math.min(this.c, f4), Math.min(this.d, f5));
    }
}
