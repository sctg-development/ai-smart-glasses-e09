package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class dpe {

    @dza
    public static final a d = new a(null);

    @dza
    public static final dpe e = new dpe(0, 0, 0.0f, 7, null);
    public final long a;
    public final long b;
    public final float c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        public static /* synthetic */ void getNone$annotations() {
        }

        @dza
        public final dpe getNone() {
            return dpe.e;
        }

        private a() {
        }
    }

    public /* synthetic */ dpe(long j, long j2, float f, oo3 oo3Var) {
        this(j, j2, f);
    }

    /* JADX INFO: renamed from: copy-qcb84PM$default, reason: not valid java name */
    public static /* synthetic */ dpe m1462copyqcb84PM$default(dpe dpeVar, long j, long j2, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            j = dpeVar.a;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = dpeVar.b;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            f = dpeVar.c;
        }
        return dpeVar.m1465copyqcb84PM(j3, j4, f);
    }

    @edf
    public static /* synthetic */ void getBlurRadius$annotations() {
    }

    @edf
    /* JADX INFO: renamed from: getColor-0d7_KjU$annotations, reason: not valid java name */
    public static /* synthetic */ void m1463getColor0d7_KjU$annotations() {
    }

    @edf
    /* JADX INFO: renamed from: getOffset-F1C5BW0$annotations, reason: not valid java name */
    public static /* synthetic */ void m1464getOffsetF1C5BW0$annotations() {
    }

    @dza
    /* JADX INFO: renamed from: copy-qcb84PM, reason: not valid java name */
    public final dpe m1465copyqcb84PM(long j, long j2, float f) {
        return new dpe(j, j2, f, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dpe)) {
            return false;
        }
        dpe dpeVar = (dpe) obj;
        return e92.m1585equalsimpl0(this.a, dpeVar.a) && kib.m2896equalsimpl0(this.b, dpeVar.b) && this.c == dpeVar.c;
    }

    public final float getBlurRadius() {
        return this.c;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m1466getColor0d7_KjU() {
        return this.a;
    }

    /* JADX INFO: renamed from: getOffset-F1C5BW0, reason: not valid java name */
    public final long m1467getOffsetF1C5BW0() {
        return this.b;
    }

    public int hashCode() {
        return (((e92.m1591hashCodeimpl(this.a) * 31) + kib.m2901hashCodeimpl(this.b)) * 31) + Float.hashCode(this.c);
    }

    @dza
    public String toString() {
        return "Shadow(color=" + ((Object) e92.m1592toStringimpl(this.a)) + ", offset=" + ((Object) kib.m2907toStringimpl(this.b)) + ", blurRadius=" + this.c + ')';
    }

    private dpe(long j, long j2, float f) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }

    public /* synthetic */ dpe(long j, long j2, float f, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? p92.Color(4278190080L) : j, (i & 2) != 0 ? kib.b.m2915getZeroF1C5BW0() : j2, (i & 4) != 0 ? 0.0f : f, null);
    }
}
