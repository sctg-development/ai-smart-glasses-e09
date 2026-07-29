package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public final class wh0 extends gj2 {
    public final e85 a;
    public final gj2.b b;

    public static final class b extends gj2.a {
        public e85 a;
        public gj2.b b;

        @Override // gj2.a
        public gj2 build() {
            return new wh0(this.a, this.b);
        }

        @Override // gj2.a
        public gj2.a setPrivacyContext(@l1b e85 e85Var) {
            this.a = e85Var;
            return this;
        }

        @Override // gj2.a
        public gj2.a setProductIdOrigin(@l1b gj2.b bVar) {
            this.b = bVar;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gj2)) {
            return false;
        }
        gj2 gj2Var = (gj2) obj;
        e85 e85Var = this.a;
        if (e85Var != null ? e85Var.equals(gj2Var.getPrivacyContext()) : gj2Var.getPrivacyContext() == null) {
            gj2.b bVar = this.b;
            if (bVar == null) {
                if (gj2Var.getProductIdOrigin() == null) {
                    return true;
                }
            } else if (bVar.equals(gj2Var.getProductIdOrigin())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.gj2
    @l1b
    public e85 getPrivacyContext() {
        return this.a;
    }

    @Override // defpackage.gj2
    @l1b
    public gj2.b getProductIdOrigin() {
        return this.b;
    }

    public int hashCode() {
        e85 e85Var = this.a;
        int iHashCode = ((e85Var == null ? 0 : e85Var.hashCode()) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        gj2.b bVar = this.b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + this.b + qqh.e;
    }

    private wh0(@l1b e85 e85Var, @l1b gj2.b bVar) {
        this.a = e85Var;
        this.b = bVar;
    }
}
