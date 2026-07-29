package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ys6 {

    @dza
    public final String a;
    public final boolean b;

    @p9f({"SMAP\nGetTopicsRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetTopicsRequest.kt\nandroidx/privacysandbox/ads/adservices/topics/GetTopicsRequest$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,88:1\n1#2:89\n*E\n"})
    public static final class a {

        @dza
        public String a = "";
        public boolean b = true;

        @dza
        public final ys6 build() {
            return new ys6(this.a, this.b);
        }

        @dza
        public final a setAdsSdkName(@dza String str) {
            t08.checkNotNullParameter(str, "adsSdkName");
            if (str.length() <= 0) {
                throw new IllegalStateException("adsSdkName must be set");
            }
            this.a = str;
            return this;
        }

        @dza
        public final a setShouldRecordObservation(boolean z) {
            this.b = z;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ys6() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ys6)) {
            return false;
        }
        ys6 ys6Var = (ys6) obj;
        return t08.areEqual(this.a, ys6Var.a) && this.b == ys6Var.b;
    }

    @dza
    public final String getAdsSdkName() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + Boolean.hashCode(this.b);
    }

    @fb8(name = "shouldRecordObservation")
    public final boolean shouldRecordObservation() {
        return this.b;
    }

    @dza
    public String toString() {
        return "GetTopicsRequest: adsSdkName=" + this.a + ", shouldRecordObservation=" + this.b;
    }

    public ys6(@dza String str, boolean z) {
        t08.checkNotNullParameter(str, "adsSdkName");
        this.a = str;
        this.b = z;
    }

    public /* synthetic */ ys6(String str, boolean z, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z);
    }
}
