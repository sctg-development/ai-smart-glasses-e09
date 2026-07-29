package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class ti0 extends t33.f.d.e {
    public final t33.f.d.e.b a;
    public final String b;
    public final String c;
    public final long d;

    public static final class b extends t33.f.d.e.a {
        public t33.f.d.e.b a;
        public String b;
        public String c;
        public long d;
        public byte e;

        @Override // t33.f.d.e.a
        public t33.f.d.e build() {
            t33.f.d.e.b bVar;
            String str;
            String str2;
            if (this.e == 1 && (bVar = this.a) != null && (str = this.b) != null && (str2 = this.c) != null) {
                return new ti0(bVar, str, str2, this.d);
            }
            StringBuilder sb = new StringBuilder();
            if (this.a == null) {
                sb.append(" rolloutVariant");
            }
            if (this.b == null) {
                sb.append(" parameterKey");
            }
            if (this.c == null) {
                sb.append(" parameterValue");
            }
            if ((1 & this.e) == 0) {
                sb.append(" templateVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.f.d.e.a
        public t33.f.d.e.a setParameterKey(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.b = str;
            return this;
        }

        @Override // t33.f.d.e.a
        public t33.f.d.e.a setParameterValue(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.c = str;
            return this;
        }

        @Override // t33.f.d.e.a
        public t33.f.d.e.a setRolloutVariant(t33.f.d.e.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null rolloutVariant");
            }
            this.a = bVar;
            return this;
        }

        @Override // t33.f.d.e.a
        public t33.f.d.e.a setTemplateVersion(long j) {
            this.d = j;
            this.e = (byte) (this.e | 1);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.f.d.e)) {
            return false;
        }
        t33.f.d.e eVar = (t33.f.d.e) obj;
        return this.a.equals(eVar.getRolloutVariant()) && this.b.equals(eVar.getParameterKey()) && this.c.equals(eVar.getParameterValue()) && this.d == eVar.getTemplateVersion();
    }

    @Override // t33.f.d.e
    @kya
    public String getParameterKey() {
        return this.b;
    }

    @Override // t33.f.d.e
    @kya
    public String getParameterValue() {
        return this.c;
    }

    @Override // t33.f.d.e
    @kya
    public t33.f.d.e.b getRolloutVariant() {
        return this.a;
    }

    @Override // t33.f.d.e
    @kya
    public long getTemplateVersion() {
        return this.d;
    }

    public int hashCode() {
        int iHashCode = (((((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j = this.d;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutVariant=" + this.a + ", parameterKey=" + this.b + ", parameterValue=" + this.c + ", templateVersion=" + this.d + qqh.e;
    }

    private ti0(t33.f.d.e.b bVar, String str, String str2, long j) {
        this.a = bVar;
        this.b = str;
        this.c = str2;
        this.d = j;
    }
}
