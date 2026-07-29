package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class xi0 extends t33.f.AbstractC0681f {
    public final String a;

    public static final class b extends t33.f.AbstractC0681f.a {
        public String a;

        @Override // t33.f.AbstractC0681f.a
        public t33.f.AbstractC0681f build() {
            String str = this.a;
            if (str != null) {
                return new xi0(str);
            }
            throw new IllegalStateException("Missing required properties: identifier");
        }

        @Override // t33.f.AbstractC0681f.a
        public t33.f.AbstractC0681f.a setIdentifier(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.a = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t33.f.AbstractC0681f) {
            return this.a.equals(((t33.f.AbstractC0681f) obj).getIdentifier());
        }
        return false;
    }

    @Override // t33.f.AbstractC0681f
    @kya
    public String getIdentifier() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted;
    }

    public String toString() {
        return "User{identifier=" + this.a + qqh.e;
    }

    private xi0(String str) {
        this.a = str;
    }
}
