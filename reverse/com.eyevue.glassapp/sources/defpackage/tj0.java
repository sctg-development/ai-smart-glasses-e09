package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public final class tj0 extends nua {
    public final nua.c a;
    public final nua.b b;

    public static final class b extends nua.a {
        public nua.c a;
        public nua.b b;

        @Override // nua.a
        public nua build() {
            return new tj0(this.a, this.b);
        }

        @Override // nua.a
        public nua.a setMobileSubtype(@l1b nua.b bVar) {
            this.b = bVar;
            return this;
        }

        @Override // nua.a
        public nua.a setNetworkType(@l1b nua.c cVar) {
            this.a = cVar;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nua)) {
            return false;
        }
        nua nuaVar = (nua) obj;
        nua.c cVar = this.a;
        if (cVar != null ? cVar.equals(nuaVar.getNetworkType()) : nuaVar.getNetworkType() == null) {
            nua.b bVar = this.b;
            if (bVar == null) {
                if (nuaVar.getMobileSubtype() == null) {
                    return true;
                }
            } else if (bVar.equals(nuaVar.getMobileSubtype())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.nua
    @l1b
    public nua.b getMobileSubtype() {
        return this.b;
    }

    @Override // defpackage.nua
    @l1b
    public nua.c getNetworkType() {
        return this.a;
    }

    public int hashCode() {
        nua.c cVar = this.a;
        int iHashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        nua.b bVar = this.b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + qqh.e;
    }

    private tj0(@l1b nua.c cVar, @l1b nua.b bVar) {
        this.a = cVar;
        this.b = bVar;
    }
}
