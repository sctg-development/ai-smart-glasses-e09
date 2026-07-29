package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class xbg {
    public static final xbg c = new a().build();
    public final long a;
    public final long b;

    public static final class a {
        public long a = 0;
        public long b = 0;

        public xbg build() {
            return new xbg(this.a, this.b);
        }

        public a setEndMs(long j) {
            this.b = j;
            return this;
        }

        public a setStartMs(long j) {
            this.a = j;
            return this;
        }
    }

    public xbg(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public static xbg getDefaultInstance() {
        return c;
    }

    public static a newBuilder() {
        return new a();
    }

    @czc(tag = 2)
    public long getEndMs() {
        return this.b;
    }

    @czc(tag = 1)
    public long getStartMs() {
        return this.a;
    }
}
