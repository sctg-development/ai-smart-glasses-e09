package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class bi0 extends t33.d {
    public final String a;
    public final String b;

    public static final class b extends t33.d.a {
        public String a;
        public String b;

        @Override // t33.d.a
        public t33.d build() {
            String str;
            String str2 = this.a;
            if (str2 != null && (str = this.b) != null) {
                return new bi0(str2, str);
            }
            StringBuilder sb = new StringBuilder();
            if (this.a == null) {
                sb.append(" key");
            }
            if (this.b == null) {
                sb.append(" value");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.d.a
        public t33.d.a setKey(String str) {
            if (str == null) {
                throw new NullPointerException("Null key");
            }
            this.a = str;
            return this;
        }

        @Override // t33.d.a
        public t33.d.a setValue(String str) {
            if (str == null) {
                throw new NullPointerException("Null value");
            }
            this.b = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.d)) {
            return false;
        }
        t33.d dVar = (t33.d) obj;
        return this.a.equals(dVar.getKey()) && this.b.equals(dVar.getValue());
    }

    @Override // t33.d
    @kya
    public String getKey() {
        return this.a;
    }

    @Override // t33.d
    @kya
    public String getValue() {
        return this.b;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode();
    }

    public String toString() {
        return "CustomAttribute{key=" + this.a + ", value=" + this.b + qqh.e;
    }

    private bi0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
