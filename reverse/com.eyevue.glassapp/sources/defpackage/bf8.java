package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class bf8 {
    public static final int h = 0;

    @k1b
    public final gm6<af8, u1h> a;

    @k1b
    public final gm6<af8, u1h> b;

    @k1b
    public final gm6<af8, u1h> c;

    @k1b
    public final gm6<af8, u1h> d;

    @k1b
    public final gm6<af8, u1h> e;

    @k1b
    public final gm6<af8, u1h> f;

    @dza
    public static final a g = new a(null);

    @dza
    public static final bf8 i = new bf8(null, null, null, null, null, null, 63, null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        public static /* synthetic */ void getDefault$annotations() {
        }

        @dza
        public final bf8 getDefault() {
            return bf8.i;
        }

        private a() {
        }
    }

    public bf8() {
        this(null, null, null, null, null, null, 63, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bf8)) {
            return false;
        }
        bf8 bf8Var = (bf8) obj;
        return this.a == bf8Var.a && this.b == bf8Var.b && this.c == bf8Var.c && this.d == bf8Var.d && this.e == bf8Var.e && this.f == bf8Var.f;
    }

    @k1b
    public final gm6<af8, u1h> getOnDone() {
        return this.a;
    }

    @k1b
    public final gm6<af8, u1h> getOnGo() {
        return this.b;
    }

    @k1b
    public final gm6<af8, u1h> getOnNext() {
        return this.c;
    }

    @k1b
    public final gm6<af8, u1h> getOnPrevious() {
        return this.d;
    }

    @k1b
    public final gm6<af8, u1h> getOnSearch() {
        return this.e;
    }

    @k1b
    public final gm6<af8, u1h> getOnSend() {
        return this.f;
    }

    public int hashCode() {
        gm6<af8, u1h> gm6Var = this.a;
        int iHashCode = (gm6Var != null ? gm6Var.hashCode() : 0) * 31;
        gm6<af8, u1h> gm6Var2 = this.b;
        int iHashCode2 = (iHashCode + (gm6Var2 != null ? gm6Var2.hashCode() : 0)) * 31;
        gm6<af8, u1h> gm6Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (gm6Var3 != null ? gm6Var3.hashCode() : 0)) * 31;
        gm6<af8, u1h> gm6Var4 = this.d;
        int iHashCode4 = (iHashCode3 + (gm6Var4 != null ? gm6Var4.hashCode() : 0)) * 31;
        gm6<af8, u1h> gm6Var5 = this.e;
        int iHashCode5 = (iHashCode4 + (gm6Var5 != null ? gm6Var5.hashCode() : 0)) * 31;
        gm6<af8, u1h> gm6Var6 = this.f;
        return iHashCode5 + (gm6Var6 != null ? gm6Var6.hashCode() : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public bf8(@k1b gm6<? super af8, u1h> gm6Var, @k1b gm6<? super af8, u1h> gm6Var2, @k1b gm6<? super af8, u1h> gm6Var3, @k1b gm6<? super af8, u1h> gm6Var4, @k1b gm6<? super af8, u1h> gm6Var5, @k1b gm6<? super af8, u1h> gm6Var6) {
        this.a = gm6Var;
        this.b = gm6Var2;
        this.c = gm6Var3;
        this.d = gm6Var4;
        this.e = gm6Var5;
        this.f = gm6Var6;
    }

    public /* synthetic */ bf8(gm6 gm6Var, gm6 gm6Var2, gm6 gm6Var3, gm6 gm6Var4, gm6 gm6Var5, gm6 gm6Var6, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? null : gm6Var, (i2 & 2) != 0 ? null : gm6Var2, (i2 & 4) != 0 ? null : gm6Var3, (i2 & 8) != 0 ? null : gm6Var4, (i2 & 16) != 0 ? null : gm6Var5, (i2 & 32) != 0 ? null : gm6Var6);
    }
}
