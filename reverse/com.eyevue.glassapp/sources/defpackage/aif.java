package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class aif {
    public static final aif c = new a().build();
    public final long a;
    public final long b;

    public static final class a {
        public long a = 0;
        public long b = 0;

        public aif build() {
            return new aif(this.a, this.b);
        }

        public a setCurrentCacheSizeBytes(long j) {
            this.a = j;
            return this;
        }

        public a setMaxCacheSizeBytes(long j) {
            this.b = j;
            return this;
        }
    }

    public aif(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public static aif getDefaultInstance() {
        return c;
    }

    public static a newBuilder() {
        return new a();
    }

    @czc(tag = 1)
    public long getCurrentCacheSizeBytes() {
        return this.a;
    }

    @czc(tag = 2)
    public long getMaxCacheSizeBytes() {
        return this.b;
    }
}
