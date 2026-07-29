package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class si0 extends t33.f.d.AbstractC0679d {
    public final String a;

    public static final class b extends t33.f.d.AbstractC0679d.a {
        public String a;

        @Override // t33.f.d.AbstractC0679d.a
        public t33.f.d.AbstractC0679d build() {
            String str = this.a;
            if (str != null) {
                return new si0(str);
            }
            throw new IllegalStateException("Missing required properties: content");
        }

        @Override // t33.f.d.AbstractC0679d.a
        public t33.f.d.AbstractC0679d.a setContent(String str) {
            if (str == null) {
                throw new NullPointerException("Null content");
            }
            this.a = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t33.f.d.AbstractC0679d) {
            return this.a.equals(((t33.f.d.AbstractC0679d) obj).getContent());
        }
        return false;
    }

    @Override // t33.f.d.AbstractC0679d
    @kya
    public String getContent() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted;
    }

    public String toString() {
        return "Log{content=" + this.a + qqh.e;
    }

    private si0(String str) {
        this.a = str;
    }
}
