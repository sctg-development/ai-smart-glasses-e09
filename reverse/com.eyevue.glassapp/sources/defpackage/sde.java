package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class sde {
    public static final int e = 0;

    @dza
    public final s17 a;
    public final long b;

    @dza
    public final rde c;
    public final boolean d;

    public /* synthetic */ sde(s17 s17Var, long j, rde rdeVar, boolean z, oo3 oo3Var) {
        this(s17Var, j, rdeVar, z);
    }

    /* JADX INFO: renamed from: copy-ubNVwUQ$default, reason: not valid java name */
    public static /* synthetic */ sde m4331copyubNVwUQ$default(sde sdeVar, s17 s17Var, long j, rde rdeVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            s17Var = sdeVar.a;
        }
        if ((i & 2) != 0) {
            j = sdeVar.b;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            rdeVar = sdeVar.c;
        }
        rde rdeVar2 = rdeVar;
        if ((i & 8) != 0) {
            z = sdeVar.d;
        }
        return sdeVar.m4333copyubNVwUQ(s17Var, j2, rdeVar2, z);
    }

    @dza
    public final s17 component1() {
        return this.a;
    }

    /* JADX INFO: renamed from: component2-F1C5BW0, reason: not valid java name */
    public final long m4332component2F1C5BW0() {
        return this.b;
    }

    @dza
    public final rde component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    @dza
    /* JADX INFO: renamed from: copy-ubNVwUQ, reason: not valid java name */
    public final sde m4333copyubNVwUQ(@dza s17 s17Var, long j, @dza rde rdeVar, boolean z) {
        return new sde(s17Var, j, rdeVar, z, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sde)) {
            return false;
        }
        sde sdeVar = (sde) obj;
        return this.a == sdeVar.a && kib.m2896equalsimpl0(this.b, sdeVar.b) && this.c == sdeVar.c && this.d == sdeVar.d;
    }

    @dza
    public final rde getAnchor() {
        return this.c;
    }

    @dza
    public final s17 getHandle() {
        return this.a;
    }

    /* JADX INFO: renamed from: getPosition-F1C5BW0, reason: not valid java name */
    public final long m4334getPositionF1C5BW0() {
        return this.b;
    }

    public final boolean getVisible() {
        return this.d;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + kib.m2901hashCodeimpl(this.b)) * 31) + this.c.hashCode()) * 31) + Boolean.hashCode(this.d);
    }

    @dza
    public String toString() {
        return "SelectionHandleInfo(handle=" + this.a + ", position=" + ((Object) kib.m2907toStringimpl(this.b)) + ", anchor=" + this.c + ", visible=" + this.d + ')';
    }

    private sde(s17 s17Var, long j, rde rdeVar, boolean z) {
        this.a = s17Var;
        this.b = j;
        this.c = rdeVar;
        this.d = z;
    }
}
