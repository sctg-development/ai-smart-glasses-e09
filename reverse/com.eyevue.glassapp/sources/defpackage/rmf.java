package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rmf extends fi4 {
    public static final float g = 0.0f;
    public static final float h = 4.0f;
    public final float a;
    public final float b;
    public final int c;
    public final int d;

    @k1b
    public final b2c e;

    @dza
    public static final a f = new a(null);
    public static final int i = smf.b.m4405getButtKaPHkGw();
    public static final int j = umf.b.m4679getMiterLxFBmk8();

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getDefaultCap-KaPHkGw, reason: not valid java name */
        public final int m4185getDefaultCapKaPHkGw() {
            return rmf.i;
        }

        /* JADX INFO: renamed from: getDefaultJoin-LxFBmk8, reason: not valid java name */
        public final int m4186getDefaultJoinLxFBmk8() {
            return rmf.j;
        }

        private a() {
        }
    }

    public /* synthetic */ rmf(float f2, float f3, int i2, int i3, b2c b2cVar, oo3 oo3Var) {
        this(f2, f3, i2, i3, b2cVar);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rmf)) {
            return false;
        }
        rmf rmfVar = (rmf) obj;
        return this.a == rmfVar.a && this.b == rmfVar.b && smf.m4401equalsimpl0(this.c, rmfVar.c) && umf.m4674equalsimpl0(this.d, rmfVar.d) && t08.areEqual(this.e, rmfVar.e);
    }

    /* JADX INFO: renamed from: getCap-KaPHkGw, reason: not valid java name */
    public final int m4183getCapKaPHkGw() {
        return this.c;
    }

    /* JADX INFO: renamed from: getJoin-LxFBmk8, reason: not valid java name */
    public final int m4184getJoinLxFBmk8() {
        return this.d;
    }

    public final float getMiter() {
        return this.b;
    }

    @k1b
    public final b2c getPathEffect() {
        return this.e;
    }

    public final float getWidth() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = ((((((Float.hashCode(this.a) * 31) + Float.hashCode(this.b)) * 31) + smf.m4402hashCodeimpl(this.c)) * 31) + umf.m4675hashCodeimpl(this.d)) * 31;
        b2c b2cVar = this.e;
        return iHashCode + (b2cVar != null ? b2cVar.hashCode() : 0);
    }

    @dza
    public String toString() {
        return "Stroke(width=" + this.a + ", miter=" + this.b + ", cap=" + ((Object) smf.m4403toStringimpl(this.c)) + ", join=" + ((Object) umf.m4676toStringimpl(this.d)) + ", pathEffect=" + this.e + ')';
    }

    public /* synthetic */ rmf(float f2, float f3, int i2, int i3, b2c b2cVar, int i4, oo3 oo3Var) {
        this((i4 & 1) != 0 ? 0.0f : f2, (i4 & 2) != 0 ? 4.0f : f3, (i4 & 4) != 0 ? i : i2, (i4 & 8) != 0 ? j : i3, (i4 & 16) != 0 ? null : b2cVar, null);
    }

    private rmf(float f2, float f3, int i2, int i3, b2c b2cVar) {
        super(null);
        this.a = f2;
        this.b = f3;
        this.c = i2;
        this.d = i3;
        this.e = b2cVar;
    }
}
