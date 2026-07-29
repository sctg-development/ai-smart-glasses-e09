package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class mk0 extends feg {
    public final String a;
    public final long b;
    public final feg.b c;

    public static final class b extends feg.a {
        public String a;
        public long b;
        public feg.b c;
        public byte d;

        @Override // feg.a
        public feg build() {
            if (this.d == 1) {
                return new mk0(this.a, this.b, this.c);
            }
            throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
        }

        @Override // feg.a
        public feg.a setResponseCode(feg.b bVar) {
            this.c = bVar;
            return this;
        }

        @Override // feg.a
        public feg.a setToken(String str) {
            this.a = str;
            return this;
        }

        @Override // feg.a
        public feg.a setTokenExpirationTimestamp(long j) {
            this.b = j;
            this.d = (byte) (this.d | 1);
            return this;
        }

        public b() {
        }

        private b(feg fegVar) {
            this.a = fegVar.getToken();
            this.b = fegVar.getTokenExpirationTimestamp();
            this.c = fegVar.getResponseCode();
            this.d = (byte) 1;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof feg)) {
            return false;
        }
        feg fegVar = (feg) obj;
        String str = this.a;
        if (str != null ? str.equals(fegVar.getToken()) : fegVar.getToken() == null) {
            if (this.b == fegVar.getTokenExpirationTimestamp()) {
                feg.b bVar = this.c;
                if (bVar == null) {
                    if (fegVar.getResponseCode() == null) {
                        return true;
                    }
                } else if (bVar.equals(fegVar.getResponseCode())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.feg
    @l1b
    public feg.b getResponseCode() {
        return this.c;
    }

    @Override // defpackage.feg
    @l1b
    public String getToken() {
        return this.a;
    }

    @Override // defpackage.feg
    @kya
    public long getTokenExpirationTimestamp() {
        return this.b;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j = this.b;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * ZegoExpressErrorCode.CommonEngineNotStarted;
        feg.b bVar = this.c;
        return i ^ (bVar != null ? bVar.hashCode() : 0);
    }

    @Override // defpackage.feg
    public feg.a toBuilder() {
        return new b(this);
    }

    public String toString() {
        return "TokenResult{token=" + this.a + ", tokenExpirationTimestamp=" + this.b + ", responseCode=" + this.c + qqh.e;
    }

    private mk0(@l1b String str, long j, @l1b feg.b bVar) {
        this.a = str;
        this.b = j;
        this.c = bVar;
    }
}
