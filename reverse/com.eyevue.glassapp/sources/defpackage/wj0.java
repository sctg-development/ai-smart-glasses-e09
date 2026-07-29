package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class wj0 extends j9c {
    public final String b;
    public final i9c.a c;
    public final String d;
    public final String e;
    public final long f;
    public final long g;
    public final String h;

    public static final class b extends j9c.a {
        public String a;
        public i9c.a b;
        public String c;
        public String d;
        public long e;
        public long f;
        public String g;
        public byte h;

        @Override // j9c.a
        public j9c build() {
            if (this.h == 3 && this.b != null) {
                return new wj0(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
            }
            StringBuilder sb = new StringBuilder();
            if (this.b == null) {
                sb.append(" registrationStatus");
            }
            if ((this.h & 1) == 0) {
                sb.append(" expiresInSecs");
            }
            if ((this.h & 2) == 0) {
                sb.append(" tokenCreationEpochInSecs");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // j9c.a
        public j9c.a setAuthToken(@l1b String str) {
            this.c = str;
            return this;
        }

        @Override // j9c.a
        public j9c.a setExpiresInSecs(long j) {
            this.e = j;
            this.h = (byte) (this.h | 1);
            return this;
        }

        @Override // j9c.a
        public j9c.a setFirebaseInstallationId(String str) {
            this.a = str;
            return this;
        }

        @Override // j9c.a
        public j9c.a setFisError(@l1b String str) {
            this.g = str;
            return this;
        }

        @Override // j9c.a
        public j9c.a setRefreshToken(@l1b String str) {
            this.d = str;
            return this;
        }

        @Override // j9c.a
        public j9c.a setRegistrationStatus(i9c.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.b = aVar;
            return this;
        }

        @Override // j9c.a
        public j9c.a setTokenCreationEpochInSecs(long j) {
            this.f = j;
            this.h = (byte) (this.h | 2);
            return this;
        }

        public b() {
        }

        private b(j9c j9cVar) {
            this.a = j9cVar.getFirebaseInstallationId();
            this.b = j9cVar.getRegistrationStatus();
            this.c = j9cVar.getAuthToken();
            this.d = j9cVar.getRefreshToken();
            this.e = j9cVar.getExpiresInSecs();
            this.f = j9cVar.getTokenCreationEpochInSecs();
            this.g = j9cVar.getFisError();
            this.h = (byte) 3;
        }
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j9c)) {
            return false;
        }
        j9c j9cVar = (j9c) obj;
        String str3 = this.b;
        if (str3 != null ? str3.equals(j9cVar.getFirebaseInstallationId()) : j9cVar.getFirebaseInstallationId() == null) {
            if (this.c.equals(j9cVar.getRegistrationStatus()) && ((str = this.d) != null ? str.equals(j9cVar.getAuthToken()) : j9cVar.getAuthToken() == null) && ((str2 = this.e) != null ? str2.equals(j9cVar.getRefreshToken()) : j9cVar.getRefreshToken() == null) && this.f == j9cVar.getExpiresInSecs() && this.g == j9cVar.getTokenCreationEpochInSecs()) {
                String str4 = this.h;
                if (str4 == null) {
                    if (j9cVar.getFisError() == null) {
                        return true;
                    }
                } else if (str4.equals(j9cVar.getFisError())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.j9c
    @l1b
    public String getAuthToken() {
        return this.d;
    }

    @Override // defpackage.j9c
    public long getExpiresInSecs() {
        return this.f;
    }

    @Override // defpackage.j9c
    @l1b
    public String getFirebaseInstallationId() {
        return this.b;
    }

    @Override // defpackage.j9c
    @l1b
    public String getFisError() {
        return this.h;
    }

    @Override // defpackage.j9c
    @l1b
    public String getRefreshToken() {
        return this.e;
    }

    @Override // defpackage.j9c
    @kya
    public i9c.a getRegistrationStatus() {
        return this.c;
    }

    @Override // defpackage.j9c
    public long getTokenCreationEpochInSecs() {
        return this.g;
    }

    public int hashCode() {
        String str = this.b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str2 = this.d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j = this.f;
        int i = (iHashCode3 ^ ((int) (j ^ (j >>> 32)))) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j2 = this.g;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str4 = this.h;
        return i2 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // defpackage.j9c
    public j9c.a toBuilder() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.b + ", registrationStatus=" + this.c + ", authToken=" + this.d + ", refreshToken=" + this.e + ", expiresInSecs=" + this.f + ", tokenCreationEpochInSecs=" + this.g + ", fisError=" + this.h + qqh.e;
    }

    private wj0(@l1b String str, i9c.a aVar, @l1b String str2, @l1b String str3, long j, long j2, @l1b String str4) {
        this.b = str;
        this.c = aVar;
        this.d = str2;
        this.e = str3;
        this.f = j;
        this.g = j2;
        this.h = str4;
    }
}
