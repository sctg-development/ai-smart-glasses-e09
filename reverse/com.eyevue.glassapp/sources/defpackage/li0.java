package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class li0 extends t33.f.d.a.b.AbstractC0669a {
    public final long a;
    public final long b;
    public final String c;
    public final String d;

    public static final class b extends t33.f.d.a.b.AbstractC0669a.AbstractC0670a {
        public long a;
        public long b;
        public String c;
        public String d;
        public byte e;

        @Override // t33.f.d.a.b.AbstractC0669a.AbstractC0670a
        public t33.f.d.a.b.AbstractC0669a build() {
            String str;
            if (this.e == 3 && (str = this.c) != null) {
                return new li0(this.a, this.b, str, this.d);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.e & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((this.e & 2) == 0) {
                sb.append(" size");
            }
            if (this.c == null) {
                sb.append(" name");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.f.d.a.b.AbstractC0669a.AbstractC0670a
        public t33.f.d.a.b.AbstractC0669a.AbstractC0670a setBaseAddress(long j) {
            this.a = j;
            this.e = (byte) (this.e | 1);
            return this;
        }

        @Override // t33.f.d.a.b.AbstractC0669a.AbstractC0670a
        public t33.f.d.a.b.AbstractC0669a.AbstractC0670a setName(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.c = str;
            return this;
        }

        @Override // t33.f.d.a.b.AbstractC0669a.AbstractC0670a
        public t33.f.d.a.b.AbstractC0669a.AbstractC0670a setSize(long j) {
            this.b = j;
            this.e = (byte) (this.e | 2);
            return this;
        }

        @Override // t33.f.d.a.b.AbstractC0669a.AbstractC0670a
        public t33.f.d.a.b.AbstractC0669a.AbstractC0670a setUuid(@l1b String str) {
            this.d = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.f.d.a.b.AbstractC0669a)) {
            return false;
        }
        t33.f.d.a.b.AbstractC0669a abstractC0669a = (t33.f.d.a.b.AbstractC0669a) obj;
        if (this.a == abstractC0669a.getBaseAddress() && this.b == abstractC0669a.getSize() && this.c.equals(abstractC0669a.getName())) {
            String str = this.d;
            if (str == null) {
                if (abstractC0669a.getUuid() == null) {
                    return true;
                }
            } else if (str.equals(abstractC0669a.getUuid())) {
                return true;
            }
        }
        return false;
    }

    @Override // t33.f.d.a.b.AbstractC0669a
    @kya
    public long getBaseAddress() {
        return this.a;
    }

    @Override // t33.f.d.a.b.AbstractC0669a
    @kya
    public String getName() {
        return this.c;
    }

    @Override // t33.f.d.a.b.AbstractC0669a
    public long getSize() {
        return this.b;
    }

    @Override // t33.f.d.a.b.AbstractC0669a
    @l1b
    @us4.b
    public String getUuid() {
        return this.d;
    }

    public int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j2 = this.b;
        int iHashCode = (((i ^ ((int) ((j2 >>> 32) ^ j2))) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str = this.d;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.a + ", size=" + this.b + ", name=" + this.c + ", uuid=" + this.d + qqh.e;
    }

    private li0(long j, long j2, String str, @l1b String str2) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
    }
}
