package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class pi0 extends t33.f.d.a.b.e.AbstractC0676b {
    public final long a;
    public final String b;
    public final String c;
    public final long d;
    public final int e;

    public static final class b extends t33.f.d.a.b.e.AbstractC0676b.AbstractC0677a {
        public long a;
        public String b;
        public String c;
        public long d;
        public int e;
        public byte f;

        @Override // t33.f.d.a.b.e.AbstractC0676b.AbstractC0677a
        public t33.f.d.a.b.e.AbstractC0676b build() {
            String str;
            if (this.f == 7 && (str = this.b) != null) {
                return new pi0(this.a, str, this.c, this.d, this.e);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f & 1) == 0) {
                sb.append(" pc");
            }
            if (this.b == null) {
                sb.append(" symbol");
            }
            if ((this.f & 2) == 0) {
                sb.append(" offset");
            }
            if ((this.f & 4) == 0) {
                sb.append(" importance");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.f.d.a.b.e.AbstractC0676b.AbstractC0677a
        public t33.f.d.a.b.e.AbstractC0676b.AbstractC0677a setFile(String str) {
            this.c = str;
            return this;
        }

        @Override // t33.f.d.a.b.e.AbstractC0676b.AbstractC0677a
        public t33.f.d.a.b.e.AbstractC0676b.AbstractC0677a setImportance(int i) {
            this.e = i;
            this.f = (byte) (this.f | 4);
            return this;
        }

        @Override // t33.f.d.a.b.e.AbstractC0676b.AbstractC0677a
        public t33.f.d.a.b.e.AbstractC0676b.AbstractC0677a setOffset(long j) {
            this.d = j;
            this.f = (byte) (this.f | 2);
            return this;
        }

        @Override // t33.f.d.a.b.e.AbstractC0676b.AbstractC0677a
        public t33.f.d.a.b.e.AbstractC0676b.AbstractC0677a setPc(long j) {
            this.a = j;
            this.f = (byte) (this.f | 1);
            return this;
        }

        @Override // t33.f.d.a.b.e.AbstractC0676b.AbstractC0677a
        public t33.f.d.a.b.e.AbstractC0676b.AbstractC0677a setSymbol(String str) {
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            this.b = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.f.d.a.b.e.AbstractC0676b)) {
            return false;
        }
        t33.f.d.a.b.e.AbstractC0676b abstractC0676b = (t33.f.d.a.b.e.AbstractC0676b) obj;
        return this.a == abstractC0676b.getPc() && this.b.equals(abstractC0676b.getSymbol()) && ((str = this.c) != null ? str.equals(abstractC0676b.getFile()) : abstractC0676b.getFile() == null) && this.d == abstractC0676b.getOffset() && this.e == abstractC0676b.getImportance();
    }

    @Override // t33.f.d.a.b.e.AbstractC0676b
    @l1b
    public String getFile() {
        return this.c;
    }

    @Override // t33.f.d.a.b.e.AbstractC0676b
    public int getImportance() {
        return this.e;
    }

    @Override // t33.f.d.a.b.e.AbstractC0676b
    public long getOffset() {
        return this.d;
    }

    @Override // t33.f.d.a.b.e.AbstractC0676b
    public long getPc() {
        return this.a;
    }

    @Override // t33.f.d.a.b.e.AbstractC0676b
    @kya
    public String getSymbol() {
        return this.b;
    }

    public int hashCode() {
        long j = this.a;
        int iHashCode = (((((int) (j ^ (j >>> 32))) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str = this.c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j2 = this.d;
        return ((iHashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.e;
    }

    public String toString() {
        return "Frame{pc=" + this.a + ", symbol=" + this.b + ", file=" + this.c + ", offset=" + this.d + ", importance=" + this.e + qqh.e;
    }

    private pi0(long j, String str, @l1b String str2, long j2, int i) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = j2;
        this.e = i;
    }
}
