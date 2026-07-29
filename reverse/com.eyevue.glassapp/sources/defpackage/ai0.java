package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class ai0 extends t33.a.AbstractC0664a {
    public final String a;
    public final String b;
    public final String c;

    public static final class b extends t33.a.AbstractC0664a.AbstractC0665a {
        public String a;
        public String b;
        public String c;

        @Override // t33.a.AbstractC0664a.AbstractC0665a
        public t33.a.AbstractC0664a build() {
            String str;
            String str2;
            String str3 = this.a;
            if (str3 != null && (str = this.b) != null && (str2 = this.c) != null) {
                return new ai0(str3, str, str2);
            }
            StringBuilder sb = new StringBuilder();
            if (this.a == null) {
                sb.append(" arch");
            }
            if (this.b == null) {
                sb.append(" libraryName");
            }
            if (this.c == null) {
                sb.append(" buildId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.a.AbstractC0664a.AbstractC0665a
        public t33.a.AbstractC0664a.AbstractC0665a setArch(String str) {
            if (str == null) {
                throw new NullPointerException("Null arch");
            }
            this.a = str;
            return this;
        }

        @Override // t33.a.AbstractC0664a.AbstractC0665a
        public t33.a.AbstractC0664a.AbstractC0665a setBuildId(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildId");
            }
            this.c = str;
            return this;
        }

        @Override // t33.a.AbstractC0664a.AbstractC0665a
        public t33.a.AbstractC0664a.AbstractC0665a setLibraryName(String str) {
            if (str == null) {
                throw new NullPointerException("Null libraryName");
            }
            this.b = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.a.AbstractC0664a)) {
            return false;
        }
        t33.a.AbstractC0664a abstractC0664a = (t33.a.AbstractC0664a) obj;
        return this.a.equals(abstractC0664a.getArch()) && this.b.equals(abstractC0664a.getLibraryName()) && this.c.equals(abstractC0664a.getBuildId());
    }

    @Override // t33.a.AbstractC0664a
    @kya
    public String getArch() {
        return this.a;
    }

    @Override // t33.a.AbstractC0664a
    @kya
    public String getBuildId() {
        return this.c;
    }

    @Override // t33.a.AbstractC0664a
    @kya
    public String getLibraryName() {
        return this.b;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c.hashCode();
    }

    public String toString() {
        return "BuildIdMappingForArch{arch=" + this.a + ", libraryName=" + this.b + ", buildId=" + this.c + qqh.e;
    }

    private ai0(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
