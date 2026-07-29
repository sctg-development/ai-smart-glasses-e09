package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class wi0 extends t33.f.e {
    public final int a;
    public final String b;
    public final String c;
    public final boolean d;

    public static final class b extends t33.f.e.a {
        public int a;
        public String b;
        public String c;
        public boolean d;
        public byte e;

        @Override // t33.f.e.a
        public t33.f.e build() {
            String str;
            String str2;
            if (this.e == 3 && (str = this.b) != null && (str2 = this.c) != null) {
                return new wi0(this.a, str, str2, this.d);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.e & 1) == 0) {
                sb.append(" platform");
            }
            if (this.b == null) {
                sb.append(" version");
            }
            if (this.c == null) {
                sb.append(" buildVersion");
            }
            if ((this.e & 2) == 0) {
                sb.append(" jailbroken");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.f.e.a
        public t33.f.e.a setBuildVersion(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.c = str;
            return this;
        }

        @Override // t33.f.e.a
        public t33.f.e.a setJailbroken(boolean z) {
            this.d = z;
            this.e = (byte) (this.e | 2);
            return this;
        }

        @Override // t33.f.e.a
        public t33.f.e.a setPlatform(int i) {
            this.a = i;
            this.e = (byte) (this.e | 1);
            return this;
        }

        @Override // t33.f.e.a
        public t33.f.e.a setVersion(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.b = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.f.e)) {
            return false;
        }
        t33.f.e eVar = (t33.f.e) obj;
        return this.a == eVar.getPlatform() && this.b.equals(eVar.getVersion()) && this.c.equals(eVar.getBuildVersion()) && this.d == eVar.isJailbroken();
    }

    @Override // t33.f.e
    @kya
    public String getBuildVersion() {
        return this.c;
    }

    @Override // t33.f.e
    public int getPlatform() {
        return this.a;
    }

    @Override // t33.f.e
    @kya
    public String getVersion() {
        return this.b;
    }

    public int hashCode() {
        return ((((((this.a ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ (this.d ? 1231 : 1237);
    }

    @Override // t33.f.e
    public boolean isJailbroken() {
        return this.d;
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.a + ", version=" + this.b + ", buildVersion=" + this.c + ", jailbroken=" + this.d + qqh.e;
    }

    private wi0(int i, String str, String str2, boolean z) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = z;
    }
}
