package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public final class vh0 extends r12 {
    public final r12.b a;
    public final dq b;

    public static final class b extends r12.a {
        public r12.b a;
        public dq b;

        @Override // r12.a
        public r12 build() {
            return new vh0(this.a, this.b);
        }

        @Override // r12.a
        public r12.a setAndroidClientInfo(@l1b dq dqVar) {
            this.b = dqVar;
            return this;
        }

        @Override // r12.a
        public r12.a setClientType(@l1b r12.b bVar) {
            this.a = bVar;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r12)) {
            return false;
        }
        r12 r12Var = (r12) obj;
        r12.b bVar = this.a;
        if (bVar != null ? bVar.equals(r12Var.getClientType()) : r12Var.getClientType() == null) {
            dq dqVar = this.b;
            if (dqVar == null) {
                if (r12Var.getAndroidClientInfo() == null) {
                    return true;
                }
            } else if (dqVar.equals(r12Var.getAndroidClientInfo())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.r12
    @l1b
    public dq getAndroidClientInfo() {
        return this.b;
    }

    @Override // defpackage.r12
    @l1b
    public r12.b getClientType() {
        return this.a;
    }

    public int hashCode() {
        r12.b bVar = this.a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        dq dqVar = this.b;
        return iHashCode ^ (dqVar != null ? dqVar.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.a + ", androidClientInfo=" + this.b + qqh.e;
    }

    private vh0(@l1b r12.b bVar, @l1b dq dqVar) {
        this.a = bVar;
        this.b = dqVar;
    }
}
