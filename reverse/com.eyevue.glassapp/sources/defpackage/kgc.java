package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class kgc {
    public static final int d = 0;
    public final boolean a;
    public final int b;

    @dza
    public static final a c = new a(null);

    @dza
    public static final kgc e = new kgc();

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final kgc getDefault() {
            return kgc.e;
        }

        private a() {
        }
    }

    public /* synthetic */ kgc(int i, oo3 oo3Var) {
        this(i);
    }

    public static /* synthetic */ void getIncludeFontPadding$annotations() {
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kgc)) {
            return false;
        }
        kgc kgcVar = (kgc) obj;
        return this.a == kgcVar.a && zq4.m5662equalsimpl0(this.b, kgcVar.b);
    }

    /* JADX INFO: renamed from: getEmojiSupportMatch-_3YsG6Y, reason: not valid java name */
    public final int m2887getEmojiSupportMatch_3YsG6Y() {
        return this.b;
    }

    public final boolean getIncludeFontPadding() {
        return this.a;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.a) * 31) + zq4.m5663hashCodeimpl(this.b);
    }

    @dza
    public final kgc merge(@k1b kgc kgcVar) {
        return kgcVar == null ? this : kgcVar;
    }

    @dza
    public String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.a + ", emojiSupportMatch=" + ((Object) zq4.m5664toStringimpl(this.b)) + ')';
    }

    public /* synthetic */ kgc(int i, boolean z, oo3 oo3Var) {
        this(i, z);
    }

    public kgc(boolean z) {
        this.a = z;
        this.b = zq4.b.m5667getDefault_3YsG6Y();
    }

    public /* synthetic */ kgc(boolean z, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? false : z);
    }

    public /* synthetic */ kgc(int i, boolean z, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? zq4.b.m5667getDefault_3YsG6Y() : i, (i2 & 2) != 0 ? false : z, (oo3) null);
    }

    private kgc(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    private kgc(int i) {
        this.a = false;
        this.b = i;
    }

    public /* synthetic */ kgc(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? zq4.b.m5667getDefault_3YsG6Y() : i, (oo3) null);
    }

    public kgc() {
        this(zq4.b.m5667getDefault_3YsG6Y(), false, (oo3) null);
    }
}
