package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class xh0 extends t33 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final t33.f k;
    public final t33.e l;
    public final t33.a m;

    public static final class b extends t33.c {
        public String a;
        public String b;
        public int c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;
        public t33.f j;
        public t33.e k;
        public t33.a l;
        public byte m;

        @Override // t33.c
        public t33 build() {
            if (this.m == 1 && this.a != null && this.b != null && this.d != null && this.h != null && this.i != null) {
                return new xh0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
            }
            StringBuilder sb = new StringBuilder();
            if (this.a == null) {
                sb.append(" sdkVersion");
            }
            if (this.b == null) {
                sb.append(" gmpAppId");
            }
            if ((1 & this.m) == 0) {
                sb.append(" platform");
            }
            if (this.d == null) {
                sb.append(" installationUuid");
            }
            if (this.h == null) {
                sb.append(" buildVersion");
            }
            if (this.i == null) {
                sb.append(" displayVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.c
        public t33.c setAppExitInfo(t33.a aVar) {
            this.l = aVar;
            return this;
        }

        @Override // t33.c
        public t33.c setAppQualitySessionId(@l1b String str) {
            this.g = str;
            return this;
        }

        @Override // t33.c
        public t33.c setBuildVersion(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.h = str;
            return this;
        }

        @Override // t33.c
        public t33.c setDisplayVersion(String str) {
            if (str == null) {
                throw new NullPointerException("Null displayVersion");
            }
            this.i = str;
            return this;
        }

        @Override // t33.c
        public t33.c setFirebaseAuthenticationToken(@l1b String str) {
            this.f = str;
            return this;
        }

        @Override // t33.c
        public t33.c setFirebaseInstallationId(@l1b String str) {
            this.e = str;
            return this;
        }

        @Override // t33.c
        public t33.c setGmpAppId(String str) {
            if (str == null) {
                throw new NullPointerException("Null gmpAppId");
            }
            this.b = str;
            return this;
        }

        @Override // t33.c
        public t33.c setInstallationUuid(String str) {
            if (str == null) {
                throw new NullPointerException("Null installationUuid");
            }
            this.d = str;
            return this;
        }

        @Override // t33.c
        public t33.c setNdkPayload(t33.e eVar) {
            this.k = eVar;
            return this;
        }

        @Override // t33.c
        public t33.c setPlatform(int i) {
            this.c = i;
            this.m = (byte) (this.m | 1);
            return this;
        }

        @Override // t33.c
        public t33.c setSdkVersion(String str) {
            if (str == null) {
                throw new NullPointerException("Null sdkVersion");
            }
            this.a = str;
            return this;
        }

        @Override // t33.c
        public t33.c setSession(t33.f fVar) {
            this.j = fVar;
            return this;
        }

        public b() {
        }

        private b(t33 t33Var) {
            this.a = t33Var.getSdkVersion();
            this.b = t33Var.getGmpAppId();
            this.c = t33Var.getPlatform();
            this.d = t33Var.getInstallationUuid();
            this.e = t33Var.getFirebaseInstallationId();
            this.f = t33Var.getFirebaseAuthenticationToken();
            this.g = t33Var.getAppQualitySessionId();
            this.h = t33Var.getBuildVersion();
            this.i = t33Var.getDisplayVersion();
            this.j = t33Var.getSession();
            this.k = t33Var.getNdkPayload();
            this.l = t33Var.getAppExitInfo();
            this.m = (byte) 1;
        }
    }

    @Override // defpackage.t33
    public t33.c b() {
        return new b(this);
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        t33.f fVar;
        t33.e eVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33)) {
            return false;
        }
        t33 t33Var = (t33) obj;
        if (this.b.equals(t33Var.getSdkVersion()) && this.c.equals(t33Var.getGmpAppId()) && this.d == t33Var.getPlatform() && this.e.equals(t33Var.getInstallationUuid()) && ((str = this.f) != null ? str.equals(t33Var.getFirebaseInstallationId()) : t33Var.getFirebaseInstallationId() == null) && ((str2 = this.g) != null ? str2.equals(t33Var.getFirebaseAuthenticationToken()) : t33Var.getFirebaseAuthenticationToken() == null) && ((str3 = this.h) != null ? str3.equals(t33Var.getAppQualitySessionId()) : t33Var.getAppQualitySessionId() == null) && this.i.equals(t33Var.getBuildVersion()) && this.j.equals(t33Var.getDisplayVersion()) && ((fVar = this.k) != null ? fVar.equals(t33Var.getSession()) : t33Var.getSession() == null) && ((eVar = this.l) != null ? eVar.equals(t33Var.getNdkPayload()) : t33Var.getNdkPayload() == null)) {
            t33.a aVar = this.m;
            if (aVar == null) {
                if (t33Var.getAppExitInfo() == null) {
                    return true;
                }
            } else if (aVar.equals(t33Var.getAppExitInfo())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.t33
    @l1b
    public t33.a getAppExitInfo() {
        return this.m;
    }

    @Override // defpackage.t33
    @l1b
    public String getAppQualitySessionId() {
        return this.h;
    }

    @Override // defpackage.t33
    @kya
    public String getBuildVersion() {
        return this.i;
    }

    @Override // defpackage.t33
    @kya
    public String getDisplayVersion() {
        return this.j;
    }

    @Override // defpackage.t33
    @l1b
    public String getFirebaseAuthenticationToken() {
        return this.g;
    }

    @Override // defpackage.t33
    @l1b
    public String getFirebaseInstallationId() {
        return this.f;
    }

    @Override // defpackage.t33
    @kya
    public String getGmpAppId() {
        return this.c;
    }

    @Override // defpackage.t33
    @kya
    public String getInstallationUuid() {
        return this.e;
    }

    @Override // defpackage.t33
    @l1b
    public t33.e getNdkPayload() {
        return this.l;
    }

    @Override // defpackage.t33
    public int getPlatform() {
        return this.d;
    }

    @Override // defpackage.t33
    @kya
    public String getSdkVersion() {
        return this.b;
    }

    @Override // defpackage.t33
    @l1b
    public t33.f getSession() {
        return this.k;
    }

    public int hashCode() {
        int iHashCode = (((((((this.b.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.d) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.e.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str = this.f;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str3 = this.h;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.i.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.j.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted;
        t33.f fVar = this.k;
        int iHashCode5 = (iHashCode4 ^ (fVar == null ? 0 : fVar.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        t33.e eVar = this.l;
        int iHashCode6 = (iHashCode5 ^ (eVar == null ? 0 : eVar.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        t33.a aVar = this.m;
        return iHashCode6 ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + qqh.e;
    }

    private xh0(String str, String str2, int i, String str3, @l1b String str4, @l1b String str5, @l1b String str6, String str7, String str8, @l1b t33.f fVar, @l1b t33.e eVar, @l1b t33.a aVar) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = fVar;
        this.l = eVar;
        this.m = aVar;
    }
}
