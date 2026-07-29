package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class ni0 extends t33.f.d.a.b.AbstractC0673d {
    public final String a;
    public final String b;
    public final long c;

    public static final class b extends t33.f.d.a.b.AbstractC0673d.AbstractC0674a {
        public String a;
        public String b;
        public long c;
        public byte d;

        @Override // t33.f.d.a.b.AbstractC0673d.AbstractC0674a
        public t33.f.d.a.b.AbstractC0673d build() {
            String str;
            String str2;
            if (this.d == 1 && (str = this.a) != null && (str2 = this.b) != null) {
                return new ni0(str, str2, this.c);
            }
            StringBuilder sb = new StringBuilder();
            if (this.a == null) {
                sb.append(" name");
            }
            if (this.b == null) {
                sb.append(" code");
            }
            if ((1 & this.d) == 0) {
                sb.append(" address");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.f.d.a.b.AbstractC0673d.AbstractC0674a
        public t33.f.d.a.b.AbstractC0673d.AbstractC0674a setAddress(long j) {
            this.c = j;
            this.d = (byte) (this.d | 1);
            return this;
        }

        @Override // t33.f.d.a.b.AbstractC0673d.AbstractC0674a
        public t33.f.d.a.b.AbstractC0673d.AbstractC0674a setCode(String str) {
            if (str == null) {
                throw new NullPointerException("Null code");
            }
            this.b = str;
            return this;
        }

        @Override // t33.f.d.a.b.AbstractC0673d.AbstractC0674a
        public t33.f.d.a.b.AbstractC0673d.AbstractC0674a setName(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.a = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.f.d.a.b.AbstractC0673d)) {
            return false;
        }
        t33.f.d.a.b.AbstractC0673d abstractC0673d = (t33.f.d.a.b.AbstractC0673d) obj;
        return this.a.equals(abstractC0673d.getName()) && this.b.equals(abstractC0673d.getCode()) && this.c == abstractC0673d.getAddress();
    }

    @Override // t33.f.d.a.b.AbstractC0673d
    @kya
    public long getAddress() {
        return this.c;
    }

    @Override // t33.f.d.a.b.AbstractC0673d
    @kya
    public String getCode() {
        return this.b;
    }

    @Override // t33.f.d.a.b.AbstractC0673d
    @kya
    public String getName() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j = this.c;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "Signal{name=" + this.a + ", code=" + this.b + ", address=" + this.c + qqh.e;
    }

    private ni0(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }
}
