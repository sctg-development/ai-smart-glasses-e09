package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class nj0 extends qs7 {
    public final String a;
    public final String b;
    public final String c;
    public final feg d;
    public final qs7.b e;

    public static final class b extends qs7.a {
        public String a;
        public String b;
        public String c;
        public feg d;
        public qs7.b e;

        @Override // qs7.a
        public qs7 build() {
            return new nj0(this.a, this.b, this.c, this.d, this.e);
        }

        @Override // qs7.a
        public qs7.a setAuthToken(feg fegVar) {
            this.d = fegVar;
            return this;
        }

        @Override // qs7.a
        public qs7.a setFid(String str) {
            this.b = str;
            return this;
        }

        @Override // qs7.a
        public qs7.a setRefreshToken(String str) {
            this.c = str;
            return this;
        }

        @Override // qs7.a
        public qs7.a setResponseCode(qs7.b bVar) {
            this.e = bVar;
            return this;
        }

        @Override // qs7.a
        public qs7.a setUri(String str) {
            this.a = str;
            return this;
        }

        public b() {
        }

        private b(qs7 qs7Var) {
            this.a = qs7Var.getUri();
            this.b = qs7Var.getFid();
            this.c = qs7Var.getRefreshToken();
            this.d = qs7Var.getAuthToken();
            this.e = qs7Var.getResponseCode();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qs7)) {
            return false;
        }
        qs7 qs7Var = (qs7) obj;
        String str = this.a;
        if (str != null ? str.equals(qs7Var.getUri()) : qs7Var.getUri() == null) {
            String str2 = this.b;
            if (str2 != null ? str2.equals(qs7Var.getFid()) : qs7Var.getFid() == null) {
                String str3 = this.c;
                if (str3 != null ? str3.equals(qs7Var.getRefreshToken()) : qs7Var.getRefreshToken() == null) {
                    feg fegVar = this.d;
                    if (fegVar != null ? fegVar.equals(qs7Var.getAuthToken()) : qs7Var.getAuthToken() == null) {
                        qs7.b bVar = this.e;
                        if (bVar == null) {
                            if (qs7Var.getResponseCode() == null) {
                                return true;
                            }
                        } else if (bVar.equals(qs7Var.getResponseCode())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.qs7
    @l1b
    public feg getAuthToken() {
        return this.d;
    }

    @Override // defpackage.qs7
    @l1b
    public String getFid() {
        return this.b;
    }

    @Override // defpackage.qs7
    @l1b
    public String getRefreshToken() {
        return this.c;
    }

    @Override // defpackage.qs7
    @l1b
    public qs7.b getResponseCode() {
        return this.e;
    }

    @Override // defpackage.qs7
    @l1b
    public String getUri() {
        return this.a;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str2 = this.b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        feg fegVar = this.d;
        int iHashCode4 = (iHashCode3 ^ (fegVar == null ? 0 : fegVar.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        qs7.b bVar = this.e;
        return iHashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    @Override // defpackage.qs7
    public qs7.a toBuilder() {
        return new b(this);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.a + ", fid=" + this.b + ", refreshToken=" + this.c + ", authToken=" + this.d + ", responseCode=" + this.e + qqh.e;
    }

    private nj0(@l1b String str, @l1b String str2, @l1b String str3, @l1b feg fegVar, @l1b qs7.b bVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = fegVar;
        this.e = bVar;
    }
}
