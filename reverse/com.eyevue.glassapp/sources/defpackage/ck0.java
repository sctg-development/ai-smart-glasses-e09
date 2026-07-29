package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ck0 extends g6e.b {
    public final long a;
    public final long b;
    public final Set<g6e.c> c;

    public static final class b extends g6e.b.a {
        public Long a;
        public Long b;
        public Set<g6e.c> c;

        @Override // g6e.b.a
        public g6e.b build() {
            String str = "";
            if (this.a == null) {
                str = " delta";
            }
            if (this.b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new ck0(this.a.longValue(), this.b.longValue(), this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // g6e.b.a
        public g6e.b.a setDelta(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // g6e.b.a
        public g6e.b.a setFlags(Set<g6e.c> set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.c = set;
            return this;
        }

        @Override // g6e.b.a
        public g6e.b.a setMaxAllowedDelay(long j) {
            this.b = Long.valueOf(j);
            return this;
        }
    }

    @Override // g6e.b
    public long a() {
        return this.a;
    }

    @Override // g6e.b
    public Set<g6e.c> b() {
        return this.c;
    }

    @Override // g6e.b
    public long c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g6e.b)) {
            return false;
        }
        g6e.b bVar = (g6e.b) obj;
        return this.a == bVar.a() && this.b == bVar.c() && this.c.equals(bVar.b());
    }

    public int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j2 = this.b;
        return ((i ^ ((int) ((j2 >>> 32) ^ j2))) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c.hashCode();
    }

    public String toString() {
        return "ConfigValue{delta=" + this.a + ", maxAllowedDelay=" + this.b + ", flags=" + this.c + qqh.e;
    }

    private ck0(long j, long j2, Set<g6e.c> set) {
        this.a = j;
        this.b = j2;
        this.c = set;
    }
}
