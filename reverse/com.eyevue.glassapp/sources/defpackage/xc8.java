package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.1")
public final class xc8 {

    @dza
    public static final a c = new a(null);

    @dza
    @cb8
    public static final xc8 d = new xc8(null, null);

    @k1b
    public final zc8 a;

    @k1b
    public final uc8 b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @o1d
        public static /* synthetic */ void getStar$annotations() {
        }

        @lb8
        @dza
        public final xc8 contravariant(@dza uc8 uc8Var) {
            t08.checkNotNullParameter(uc8Var, "type");
            return new xc8(zc8.IN, uc8Var);
        }

        @lb8
        @dza
        public final xc8 covariant(@dza uc8 uc8Var) {
            t08.checkNotNullParameter(uc8Var, "type");
            return new xc8(zc8.OUT, uc8Var);
        }

        @dza
        public final xc8 getSTAR() {
            return xc8.d;
        }

        @lb8
        @dza
        public final xc8 invariant(@dza uc8 uc8Var) {
            t08.checkNotNullParameter(uc8Var, "type");
            return new xc8(zc8.INVARIANT, uc8Var);
        }

        private a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[zc8.values().length];
            try {
                iArr[zc8.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[zc8.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[zc8.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public xc8(@k1b zc8 zc8Var, @k1b uc8 uc8Var) {
        String str;
        this.a = zc8Var;
        this.b = uc8Var;
        if ((zc8Var == null) == (uc8Var == null)) {
            return;
        }
        if (zc8Var == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + zc8Var + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    @lb8
    @dza
    public static final xc8 contravariant(@dza uc8 uc8Var) {
        return c.contravariant(uc8Var);
    }

    public static /* synthetic */ xc8 copy$default(xc8 xc8Var, zc8 zc8Var, uc8 uc8Var, int i, Object obj) {
        if ((i & 1) != 0) {
            zc8Var = xc8Var.a;
        }
        if ((i & 2) != 0) {
            uc8Var = xc8Var.b;
        }
        return xc8Var.copy(zc8Var, uc8Var);
    }

    @lb8
    @dza
    public static final xc8 covariant(@dza uc8 uc8Var) {
        return c.covariant(uc8Var);
    }

    @lb8
    @dza
    public static final xc8 invariant(@dza uc8 uc8Var) {
        return c.invariant(uc8Var);
    }

    @k1b
    public final zc8 component1() {
        return this.a;
    }

    @k1b
    public final uc8 component2() {
        return this.b;
    }

    @dza
    public final xc8 copy(@k1b zc8 zc8Var, @k1b uc8 uc8Var) {
        return new xc8(zc8Var, uc8Var);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xc8)) {
            return false;
        }
        xc8 xc8Var = (xc8) obj;
        return this.a == xc8Var.a && t08.areEqual(this.b, xc8Var.b);
    }

    @k1b
    public final uc8 getType() {
        return this.b;
    }

    @k1b
    public final zc8 getVariance() {
        return this.a;
    }

    public int hashCode() {
        zc8 zc8Var = this.a;
        int iHashCode = (zc8Var == null ? 0 : zc8Var.hashCode()) * 31;
        uc8 uc8Var = this.b;
        return iHashCode + (uc8Var != null ? uc8Var.hashCode() : 0);
    }

    @dza
    public String toString() {
        zc8 zc8Var = this.a;
        int i = zc8Var == null ? -1 : b.a[zc8Var.ordinal()];
        if (i == -1) {
            return "*";
        }
        if (i == 1) {
            return String.valueOf(this.b);
        }
        if (i == 2) {
            return "in " + this.b;
        }
        if (i != 3) {
            throw new ixa();
        }
        return "out " + this.b;
    }
}
