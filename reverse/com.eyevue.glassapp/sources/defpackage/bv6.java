package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class bv6 {
    public static final bv6 b = new a().build();
    public final aif a;

    public static final class a {
        public aif a = null;

        public bv6 build() {
            return new bv6(this.a);
        }

        public a setStorageMetrics(aif aifVar) {
            this.a = aifVar;
            return this;
        }
    }

    public bv6(aif aifVar) {
        this.a = aifVar;
    }

    public static bv6 getDefaultInstance() {
        return b;
    }

    public static a newBuilder() {
        return new a();
    }

    @us4.b
    public aif getStorageMetrics() {
        aif aifVar = this.a;
        return aifVar == null ? aif.getDefaultInstance() : aifVar;
    }

    @us4.a(name = "storageMetrics")
    @czc(tag = 1)
    public aif getStorageMetricsInternal() {
        return this.a;
    }
}
