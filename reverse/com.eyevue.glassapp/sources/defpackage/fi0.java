package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class fi0 extends t33.f.a {
    public final String a;
    public final String b;
    public final String c;
    public final t33.f.a.b d;
    public final String e;
    public final String f;
    public final String g;

    public static final class b extends t33.f.a.AbstractC0666a {
        public String a;
        public String b;
        public String c;
        public t33.f.a.b d;
        public String e;
        public String f;
        public String g;

        @Override // t33.f.a.AbstractC0666a
        public t33.f.a build() {
            String str;
            String str2 = this.a;
            if (str2 != null && (str = this.b) != null) {
                return new fi0(str2, str, this.c, this.d, this.e, this.f, this.g);
            }
            StringBuilder sb = new StringBuilder();
            if (this.a == null) {
                sb.append(" identifier");
            }
            if (this.b == null) {
                sb.append(" version");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.f.a.AbstractC0666a
        public t33.f.a.AbstractC0666a setDevelopmentPlatform(@l1b String str) {
            this.f = str;
            return this;
        }

        @Override // t33.f.a.AbstractC0666a
        public t33.f.a.AbstractC0666a setDevelopmentPlatformVersion(@l1b String str) {
            this.g = str;
            return this;
        }

        @Override // t33.f.a.AbstractC0666a
        public t33.f.a.AbstractC0666a setDisplayVersion(String str) {
            this.c = str;
            return this;
        }

        @Override // t33.f.a.AbstractC0666a
        public t33.f.a.AbstractC0666a setIdentifier(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.a = str;
            return this;
        }

        @Override // t33.f.a.AbstractC0666a
        public t33.f.a.AbstractC0666a setInstallationUuid(String str) {
            this.e = str;
            return this;
        }

        @Override // t33.f.a.AbstractC0666a
        public t33.f.a.AbstractC0666a setOrganization(t33.f.a.b bVar) {
            this.d = bVar;
            return this;
        }

        @Override // t33.f.a.AbstractC0666a
        public t33.f.a.AbstractC0666a setVersion(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.b = str;
            return this;
        }

        public b() {
        }

        private b(t33.f.a aVar) {
            this.a = aVar.getIdentifier();
            this.b = aVar.getVersion();
            this.c = aVar.getDisplayVersion();
            this.d = aVar.getOrganization();
            this.e = aVar.getInstallationUuid();
            this.f = aVar.getDevelopmentPlatform();
            this.g = aVar.getDevelopmentPlatformVersion();
        }
    }

    @Override // t33.f.a
    public t33.f.a.AbstractC0666a a() {
        return new b(this);
    }

    public boolean equals(Object obj) {
        String str;
        t33.f.a.b bVar;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.f.a)) {
            return false;
        }
        t33.f.a aVar = (t33.f.a) obj;
        if (this.a.equals(aVar.getIdentifier()) && this.b.equals(aVar.getVersion()) && ((str = this.c) != null ? str.equals(aVar.getDisplayVersion()) : aVar.getDisplayVersion() == null) && ((bVar = this.d) != null ? bVar.equals(aVar.getOrganization()) : aVar.getOrganization() == null) && ((str2 = this.e) != null ? str2.equals(aVar.getInstallationUuid()) : aVar.getInstallationUuid() == null) && ((str3 = this.f) != null ? str3.equals(aVar.getDevelopmentPlatform()) : aVar.getDevelopmentPlatform() == null)) {
            String str4 = this.g;
            if (str4 == null) {
                if (aVar.getDevelopmentPlatformVersion() == null) {
                    return true;
                }
            } else if (str4.equals(aVar.getDevelopmentPlatformVersion())) {
                return true;
            }
        }
        return false;
    }

    @Override // t33.f.a
    @l1b
    public String getDevelopmentPlatform() {
        return this.f;
    }

    @Override // t33.f.a
    @l1b
    public String getDevelopmentPlatformVersion() {
        return this.g;
    }

    @Override // t33.f.a
    @l1b
    public String getDisplayVersion() {
        return this.c;
    }

    @Override // t33.f.a
    @kya
    public String getIdentifier() {
        return this.a;
    }

    @Override // t33.f.a
    @l1b
    public String getInstallationUuid() {
        return this.e;
    }

    @Override // t33.f.a
    @l1b
    public t33.f.a.b getOrganization() {
        return this.d;
    }

    @Override // t33.f.a
    @kya
    public String getVersion() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str = this.c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        t33.f.a.b bVar = this.d;
        int iHashCode3 = (iHashCode2 ^ (bVar == null ? 0 : bVar.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str2 = this.e;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str3 = this.f;
        int iHashCode5 = (iHashCode4 ^ (str3 == null ? 0 : str3.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str4 = this.g;
        return iHashCode5 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "Application{identifier=" + this.a + ", version=" + this.b + ", displayVersion=" + this.c + ", organization=" + this.d + ", installationUuid=" + this.e + ", developmentPlatform=" + this.f + ", developmentPlatformVersion=" + this.g + qqh.e;
    }

    private fi0(String str, String str2, @l1b String str3, @l1b t33.f.a.b bVar, @l1b String str4, @l1b String str5, @l1b String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = bVar;
        this.e = str4;
        this.f = str5;
        this.g = str6;
    }
}
