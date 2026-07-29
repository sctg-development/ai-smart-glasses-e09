package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class t2g {
    public static final int f = 0;
    public final boolean a;
    public final long b;

    @dza
    public final hnd c;
    public final boolean d;

    @dza
    public static final a e = new a(null);

    @dza
    public static final t2g g = new t2g(false, kib.b.m2914getUnspecifiedF1C5BW0(), hnd.Ltr, false, null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final t2g getHidden() {
            return t2g.g;
        }

        private a() {
        }
    }

    public /* synthetic */ t2g(boolean z, long j, hnd hndVar, boolean z2, oo3 oo3Var) {
        this(z, j, hndVar, z2);
    }

    /* JADX INFO: renamed from: copy-ubNVwUQ$default, reason: not valid java name */
    public static /* synthetic */ t2g m4462copyubNVwUQ$default(t2g t2gVar, boolean z, long j, hnd hndVar, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = t2gVar.a;
        }
        if ((i & 2) != 0) {
            j = t2gVar.b;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            hndVar = t2gVar.c;
        }
        hnd hndVar2 = hndVar;
        if ((i & 8) != 0) {
            z2 = t2gVar.d;
        }
        return t2gVar.m4464copyubNVwUQ(z, j2, hndVar2, z2);
    }

    public final boolean component1() {
        return this.a;
    }

    /* JADX INFO: renamed from: component2-F1C5BW0, reason: not valid java name */
    public final long m4463component2F1C5BW0() {
        return this.b;
    }

    @dza
    public final hnd component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    @dza
    /* JADX INFO: renamed from: copy-ubNVwUQ, reason: not valid java name */
    public final t2g m4464copyubNVwUQ(boolean z, long j, @dza hnd hndVar, boolean z2) {
        return new t2g(z, j, hndVar, z2, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t2g)) {
            return false;
        }
        t2g t2gVar = (t2g) obj;
        return this.a == t2gVar.a && kib.m2896equalsimpl0(this.b, t2gVar.b) && this.c == t2gVar.c && this.d == t2gVar.d;
    }

    @dza
    public final hnd getDirection() {
        return this.c;
    }

    public final boolean getHandlesCrossed() {
        return this.d;
    }

    /* JADX INFO: renamed from: getPosition-F1C5BW0, reason: not valid java name */
    public final long m4465getPositionF1C5BW0() {
        return this.b;
    }

    public final boolean getVisible() {
        return this.a;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.a) * 31) + kib.m2901hashCodeimpl(this.b)) * 31) + this.c.hashCode()) * 31) + Boolean.hashCode(this.d);
    }

    @dza
    public String toString() {
        return "TextFieldHandleState(visible=" + this.a + ", position=" + ((Object) kib.m2907toStringimpl(this.b)) + ", direction=" + this.c + ", handlesCrossed=" + this.d + ')';
    }

    private t2g(boolean z, long j, hnd hndVar, boolean z2) {
        this.a = z;
        this.b = j;
        this.c = hndVar;
        this.d = z2;
    }
}
