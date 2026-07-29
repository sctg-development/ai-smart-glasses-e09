package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class ru7 {
    public static final int f = 0;
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    @dza
    public static final a e = new a(null);

    @dza
    public static final ru7 g = new ru7(0, 0, 0, 0);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        public static /* synthetic */ void getZero$annotations() {
        }

        @dza
        public final ru7 getZero() {
            return ru7.g;
        }

        private a() {
        }
    }

    public ru7(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static /* synthetic */ ru7 copy$default(ru7 ru7Var, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = ru7Var.a;
        }
        if ((i5 & 2) != 0) {
            i2 = ru7Var.b;
        }
        if ((i5 & 4) != 0) {
            i3 = ru7Var.c;
        }
        if ((i5 & 8) != 0) {
            i4 = ru7Var.d;
        }
        return ru7Var.copy(i, i2, i3, i4);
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
    /* JADX INFO: renamed from: getSize-YbymL2g$annotations, reason: not valid java name */
    public static /* synthetic */ void m4198getSizeYbymL2g$annotations() {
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

    public final int component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final int component4() {
        return this.d;
    }

    /* JADX INFO: renamed from: contains--gyyYBs, reason: not valid java name */
    public final boolean m4199containsgyyYBs(long j) {
        return gu7.m2079getXimpl(j) >= this.a && gu7.m2079getXimpl(j) < this.c && gu7.m2080getYimpl(j) >= this.b && gu7.m2080getYimpl(j) < this.d;
    }

    @dza
    public final ru7 copy(int i, int i2, int i3, int i4) {
        return new ru7(i, i2, i3, i4);
    }

    @dza
    @edf
    public final ru7 deflate(int i) {
        return inflate(-i);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ru7)) {
            return false;
        }
        ru7 ru7Var = (ru7) obj;
        return this.a == ru7Var.a && this.b == ru7Var.b && this.c == ru7Var.c && this.d == ru7Var.d;
    }

    public final int getBottom() {
        return this.d;
    }

    /* JADX INFO: renamed from: getBottomCenter-nOcc-ac, reason: not valid java name */
    public final long m4200getBottomCenternOccac() {
        return hu7.IntOffset(this.a + (getWidth() / 2), this.d);
    }

    /* JADX INFO: renamed from: getBottomLeft-nOcc-ac, reason: not valid java name */
    public final long m4201getBottomLeftnOccac() {
        return hu7.IntOffset(this.a, this.d);
    }

    /* JADX INFO: renamed from: getBottomRight-nOcc-ac, reason: not valid java name */
    public final long m4202getBottomRightnOccac() {
        return hu7.IntOffset(this.c, this.d);
    }

    /* JADX INFO: renamed from: getCenter-nOcc-ac, reason: not valid java name */
    public final long m4203getCenternOccac() {
        return hu7.IntOffset(this.a + (getWidth() / 2), this.b + (getHeight() / 2));
    }

    /* JADX INFO: renamed from: getCenterLeft-nOcc-ac, reason: not valid java name */
    public final long m4204getCenterLeftnOccac() {
        return hu7.IntOffset(this.a, this.b + (getHeight() / 2));
    }

    /* JADX INFO: renamed from: getCenterRight-nOcc-ac, reason: not valid java name */
    public final long m4205getCenterRightnOccac() {
        return hu7.IntOffset(this.c, this.b + (getHeight() / 2));
    }

    public final int getHeight() {
        return this.d - this.b;
    }

    public final int getLeft() {
        return this.a;
    }

    public final int getMaxDimension() {
        return Math.max(Math.abs(getWidth()), Math.abs(getHeight()));
    }

    public final int getMinDimension() {
        return Math.min(Math.abs(getWidth()), Math.abs(getHeight()));
    }

    public final int getRight() {
        return this.c;
    }

    /* JADX INFO: renamed from: getSize-YbymL2g, reason: not valid java name */
    public final long m4206getSizeYbymL2g() {
        return yu7.IntSize(getWidth(), getHeight());
    }

    public final int getTop() {
        return this.b;
    }

    /* JADX INFO: renamed from: getTopCenter-nOcc-ac, reason: not valid java name */
    public final long m4207getTopCenternOccac() {
        return hu7.IntOffset(this.a + (getWidth() / 2), this.b);
    }

    /* JADX INFO: renamed from: getTopLeft-nOcc-ac, reason: not valid java name */
    public final long m4208getTopLeftnOccac() {
        return hu7.IntOffset(this.a, this.b);
    }

    /* JADX INFO: renamed from: getTopRight-nOcc-ac, reason: not valid java name */
    public final long m4209getTopRightnOccac() {
        return hu7.IntOffset(this.c, this.b);
    }

    public final int getWidth() {
        return this.c - this.a;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.a) * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c)) * 31) + Integer.hashCode(this.d);
    }

    @dza
    @edf
    public final ru7 inflate(int i) {
        return new ru7(this.a - i, this.b - i, this.c + i, this.d + i);
    }

    @dza
    @edf
    public final ru7 intersect(@dza ru7 ru7Var) {
        return new ru7(Math.max(this.a, ru7Var.a), Math.max(this.b, ru7Var.b), Math.min(this.c, ru7Var.c), Math.min(this.d, ru7Var.d));
    }

    public final boolean isEmpty() {
        return this.a >= this.c || this.b >= this.d;
    }

    public final boolean overlaps(@dza ru7 ru7Var) {
        return this.c > ru7Var.a && ru7Var.c > this.a && this.d > ru7Var.b && ru7Var.d > this.b;
    }

    @dza
    public String toString() {
        return "IntRect.fromLTRB(" + this.a + ", " + this.b + ", " + this.c + ", " + this.d + ')';
    }

    @dza
    @edf
    public final ru7 translate(int i, int i2) {
        return new ru7(this.a + i, this.b + i2, this.c + i, this.d + i2);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: translate--gyyYBs, reason: not valid java name */
    public final ru7 m4210translategyyYBs(long j) {
        return new ru7(this.a + gu7.m2079getXimpl(j), this.b + gu7.m2080getYimpl(j), this.c + gu7.m2079getXimpl(j), this.d + gu7.m2080getYimpl(j));
    }
}
