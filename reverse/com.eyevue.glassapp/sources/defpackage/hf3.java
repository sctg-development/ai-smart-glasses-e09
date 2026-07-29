package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class hf3 {

    @dza
    public final gf3 a;

    @dza
    public final gf3 b;
    public final double c;

    public hf3() {
        this(null, null, 0.0d, 7, null);
    }

    public static /* synthetic */ hf3 copy$default(hf3 hf3Var, gf3 gf3Var, gf3 gf3Var2, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            gf3Var = hf3Var.a;
        }
        if ((i & 2) != 0) {
            gf3Var2 = hf3Var.b;
        }
        if ((i & 4) != 0) {
            d = hf3Var.c;
        }
        return hf3Var.copy(gf3Var, gf3Var2, d);
    }

    @dza
    public final gf3 component1() {
        return this.a;
    }

    @dza
    public final gf3 component2() {
        return this.b;
    }

    public final double component3() {
        return this.c;
    }

    @dza
    public final hf3 copy(@dza gf3 gf3Var, @dza gf3 gf3Var2, double d) {
        t08.checkNotNullParameter(gf3Var, "performance");
        t08.checkNotNullParameter(gf3Var2, "crashlytics");
        return new hf3(gf3Var, gf3Var2, d);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hf3)) {
            return false;
        }
        hf3 hf3Var = (hf3) obj;
        return this.a == hf3Var.a && this.b == hf3Var.b && Double.compare(this.c, hf3Var.c) == 0;
    }

    @dza
    public final gf3 getCrashlytics() {
        return this.b;
    }

    @dza
    public final gf3 getPerformance() {
        return this.a;
    }

    public final double getSessionSamplingRate() {
        return this.c;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Double.hashCode(this.c);
    }

    @dza
    public String toString() {
        return "DataCollectionStatus(performance=" + this.a + ", crashlytics=" + this.b + ", sessionSamplingRate=" + this.c + ')';
    }

    public hf3(@dza gf3 gf3Var, @dza gf3 gf3Var2, double d) {
        t08.checkNotNullParameter(gf3Var, "performance");
        t08.checkNotNullParameter(gf3Var2, "crashlytics");
        this.a = gf3Var;
        this.b = gf3Var2;
        this.c = d;
    }

    public /* synthetic */ hf3(gf3 gf3Var, gf3 gf3Var2, double d, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? gf3.COLLECTION_SDK_NOT_INSTALLED : gf3Var, (i & 2) != 0 ? gf3.COLLECTION_SDK_NOT_INSTALLED : gf3Var2, (i & 4) != 0 ? 1.0d : d);
    }
}
