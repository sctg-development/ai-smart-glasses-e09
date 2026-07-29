package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class b4g {
    public static final int d = 0;
    public final float a;
    public final float b;

    @dza
    public static final a c = new a(null);

    @dza
    public static final b4g e = new b4g(1.0f, 0.0f);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        public static /* synthetic */ void getNone$ui_text_release$annotations() {
        }

        @dza
        public final b4g getNone$ui_text_release() {
            return b4g.e;
        }

        private a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b4g() {
        float f = 0.0f;
        this(f, f, 3, null);
    }

    public static /* synthetic */ b4g copy$default(b4g b4gVar, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = b4gVar.a;
        }
        if ((i & 2) != 0) {
            f2 = b4gVar.b;
        }
        return b4gVar.copy(f, f2);
    }

    @dza
    public final b4g copy(float f, float f2) {
        return new b4g(f, f2);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b4g)) {
            return false;
        }
        b4g b4gVar = (b4g) obj;
        return this.a == b4gVar.a && this.b == b4gVar.b;
    }

    public final float getScaleX() {
        return this.a;
    }

    public final float getSkewX() {
        return this.b;
    }

    public int hashCode() {
        return (Float.hashCode(this.a) * 31) + Float.hashCode(this.b);
    }

    @dza
    public String toString() {
        return "TextGeometricTransform(scaleX=" + this.a + ", skewX=" + this.b + ')';
    }

    public b4g(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public /* synthetic */ b4g(float f, float f2, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? 1.0f : f, (i & 2) != 0 ? 0.0f : f2);
    }
}
