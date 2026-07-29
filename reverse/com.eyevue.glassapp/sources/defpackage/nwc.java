package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/ProgressBarRangeInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1617:1\n1#2:1618\n*E\n"})
public final class nwc {
    public static final int e = 0;
    public final float a;

    @dza
    public final l32<Float> b;
    public final int c;

    @dza
    public static final a d = new a(null);

    @dza
    public static final nwc f = new nwc(0.0f, x6d.rangeTo(0.0f, 0.0f), 0, 4, null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final nwc getIndeterminate() {
            return nwc.f;
        }

        private a() {
        }
    }

    public nwc(float f2, @dza l32<Float> l32Var, int i) {
        this.a = f2;
        this.b = l32Var;
        this.c = i;
        if (Float.isNaN(f2)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nwc)) {
            return false;
        }
        nwc nwcVar = (nwc) obj;
        return this.a == nwcVar.a && t08.areEqual(this.b, nwcVar.b) && this.c == nwcVar.c;
    }

    public final float getCurrent() {
        return this.a;
    }

    @dza
    public final l32<Float> getRange() {
        return this.b;
    }

    public final int getSteps() {
        return this.c;
    }

    public int hashCode() {
        return (((Float.hashCode(this.a) * 31) + this.b.hashCode()) * 31) + this.c;
    }

    @dza
    public String toString() {
        return "ProgressBarRangeInfo(current=" + this.a + ", range=" + this.b + ", steps=" + this.c + ')';
    }

    public /* synthetic */ nwc(float f2, l32 l32Var, int i, int i2, oo3 oo3Var) {
        this(f2, l32Var, (i2 & 4) != 0 ? 0 : i);
    }
}
