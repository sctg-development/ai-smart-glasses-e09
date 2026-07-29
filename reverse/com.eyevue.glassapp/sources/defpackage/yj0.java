package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class yj0 extends esd {
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final long k;

    public static final class b extends esd.a {
        public String a;
        public String b;
        public String c;
        public String d;
        public long e;
        public byte f;

        @Override // esd.a
        public esd build() {
            if (this.f == 1 && this.a != null && this.b != null && this.c != null && this.d != null) {
                return new yj0(this.a, this.b, this.c, this.d, this.e);
            }
            StringBuilder sb = new StringBuilder();
            if (this.a == null) {
                sb.append(" rolloutId");
            }
            if (this.b == null) {
                sb.append(" variantId");
            }
            if (this.c == null) {
                sb.append(" parameterKey");
            }
            if (this.d == null) {
                sb.append(" parameterValue");
            }
            if ((1 & this.f) == 0) {
                sb.append(" templateVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // esd.a
        public esd.a setParameterKey(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.c = str;
            return this;
        }

        @Override // esd.a
        public esd.a setParameterValue(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.d = str;
            return this;
        }

        @Override // esd.a
        public esd.a setRolloutId(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.a = str;
            return this;
        }

        @Override // esd.a
        public esd.a setTemplateVersion(long j) {
            this.e = j;
            this.f = (byte) (this.f | 1);
            return this;
        }

        @Override // esd.a
        public esd.a setVariantId(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.b = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof esd)) {
            return false;
        }
        esd esdVar = (esd) obj;
        return this.g.equals(esdVar.getRolloutId()) && this.h.equals(esdVar.getVariantId()) && this.i.equals(esdVar.getParameterKey()) && this.j.equals(esdVar.getParameterValue()) && this.k == esdVar.getTemplateVersion();
    }

    @Override // defpackage.esd
    @kya
    public String getParameterKey() {
        return this.i;
    }

    @Override // defpackage.esd
    @kya
    public String getParameterValue() {
        return this.j;
    }

    @Override // defpackage.esd
    @kya
    public String getRolloutId() {
        return this.g;
    }

    @Override // defpackage.esd
    public long getTemplateVersion() {
        return this.k;
    }

    @Override // defpackage.esd
    @kya
    public String getVariantId() {
        return this.h;
    }

    public int hashCode() {
        int iHashCode = (((((((this.g.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.h.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.i.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.j.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j = this.k;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.g + ", variantId=" + this.h + ", parameterKey=" + this.i + ", parameterValue=" + this.j + ", templateVersion=" + this.k + qqh.e;
    }

    private yj0(String str, String str2, String str3, String str4, long j) {
        this.g = str;
        this.h = str2;
        this.i = str3;
        this.j = str4;
        this.k = j;
    }
}
