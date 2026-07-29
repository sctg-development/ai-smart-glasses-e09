package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class gi0 extends t33.f.a.b {
    public final String a;

    public static final class b extends t33.f.a.b.AbstractC0667a {
        public String a;

        @Override // t33.f.a.b.AbstractC0667a
        public t33.f.a.b build() {
            String str = this.a;
            if (str != null) {
                return new gi0(str);
            }
            throw new IllegalStateException("Missing required properties: clsId");
        }

        @Override // t33.f.a.b.AbstractC0667a
        public t33.f.a.b.AbstractC0667a setClsId(String str) {
            if (str == null) {
                throw new NullPointerException("Null clsId");
            }
            this.a = str;
            return this;
        }

        public b() {
        }

        private b(t33.f.a.b bVar) {
            this.a = bVar.getClsId();
        }
    }

    @Override // t33.f.a.b
    public t33.f.a.b.AbstractC0667a a() {
        return new b(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t33.f.a.b) {
            return this.a.equals(((t33.f.a.b) obj).getClsId());
        }
        return false;
    }

    @Override // t33.f.a.b
    @kya
    public String getClsId() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted;
    }

    public String toString() {
        return "Organization{clsId=" + this.a + qqh.e;
    }

    private gi0(String str) {
        this.a = str;
    }
}
