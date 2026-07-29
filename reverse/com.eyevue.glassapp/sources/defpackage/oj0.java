package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class oj0 extends rs7 {
    public final String a;
    public final long b;
    public final long c;

    public static final class b extends rs7.a {
        public String a;
        public Long b;
        public Long c;

        @Override // rs7.a
        public rs7 build() {
            String str = "";
            if (this.a == null) {
                str = " token";
            }
            if (this.b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new oj0(this.a, this.b.longValue(), this.c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // rs7.a
        public rs7.a setToken(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.a = str;
            return this;
        }

        @Override // rs7.a
        public rs7.a setTokenCreationTimestamp(long j) {
            this.c = Long.valueOf(j);
            return this;
        }

        @Override // rs7.a
        public rs7.a setTokenExpirationTimestamp(long j) {
            this.b = Long.valueOf(j);
            return this;
        }

        public b() {
        }

        private b(rs7 rs7Var) {
            this.a = rs7Var.getToken();
            this.b = Long.valueOf(rs7Var.getTokenExpirationTimestamp());
            this.c = Long.valueOf(rs7Var.getTokenCreationTimestamp());
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rs7)) {
            return false;
        }
        rs7 rs7Var = (rs7) obj;
        return this.a.equals(rs7Var.getToken()) && this.b == rs7Var.getTokenExpirationTimestamp() && this.c == rs7Var.getTokenCreationTimestamp();
    }

    @Override // defpackage.rs7
    @kya
    public String getToken() {
        return this.a;
    }

    @Override // defpackage.rs7
    @kya
    public long getTokenCreationTimestamp() {
        return this.c;
    }

    @Override // defpackage.rs7
    @kya
    public long getTokenExpirationTimestamp() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j = this.b;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j2 = this.c;
        return i ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    @Override // defpackage.rs7
    public rs7.a toBuilder() {
        return new b(this);
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.a + ", tokenExpirationTimestamp=" + this.b + ", tokenCreationTimestamp=" + this.c + qqh.e;
    }

    private oj0(String str, long j, long j2) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }
}
