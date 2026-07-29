package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class ui0 extends t33.f.d.e.b {
    public final String a;
    public final String b;

    public static final class b extends t33.f.d.e.b.a {
        public String a;
        public String b;

        @Override // t33.f.d.e.b.a
        public t33.f.d.e.b build() {
            String str;
            String str2 = this.a;
            if (str2 != null && (str = this.b) != null) {
                return new ui0(str2, str);
            }
            StringBuilder sb = new StringBuilder();
            if (this.a == null) {
                sb.append(" rolloutId");
            }
            if (this.b == null) {
                sb.append(" variantId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.f.d.e.b.a
        public t33.f.d.e.b.a setRolloutId(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.a = str;
            return this;
        }

        @Override // t33.f.d.e.b.a
        public t33.f.d.e.b.a setVariantId(String str) {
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
        if (!(obj instanceof t33.f.d.e.b)) {
            return false;
        }
        t33.f.d.e.b bVar = (t33.f.d.e.b) obj;
        return this.a.equals(bVar.getRolloutId()) && this.b.equals(bVar.getVariantId());
    }

    @Override // t33.f.d.e.b
    @kya
    public String getRolloutId() {
        return this.a;
    }

    @Override // t33.f.d.e.b
    @kya
    public String getVariantId() {
        return this.b;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode();
    }

    public String toString() {
        return "RolloutVariant{rolloutId=" + this.a + ", variantId=" + this.b + qqh.e;
    }

    private ui0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
