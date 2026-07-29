package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public final class fj0 extends e85 {
    public final c85 a;

    public static final class b extends e85.a {
        public c85 a;

        @Override // e85.a
        public e85 build() {
            return new fj0(this.a);
        }

        @Override // e85.a
        public e85.a setPrequest(@l1b c85 c85Var) {
            this.a = c85Var;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e85)) {
            return false;
        }
        c85 c85Var = this.a;
        c85 prequest = ((e85) obj).getPrequest();
        if (c85Var == null) {
            return prequest == null;
        }
        return c85Var.equals(prequest);
    }

    @Override // defpackage.e85
    @l1b
    public c85 getPrequest() {
        return this.a;
    }

    public int hashCode() {
        c85 c85Var = this.a;
        return (c85Var == null ? 0 : c85Var.hashCode()) ^ ZegoExpressErrorCode.CommonEngineNotStarted;
    }

    public String toString() {
        return "ExternalPrivacyContext{prequest=" + this.a + qqh.e;
    }

    private fj0(@l1b c85 c85Var) {
        this.a = c85Var;
    }
}
