package defpackage;

import com.google.firebase.Timestamp;

/* JADX INFO: loaded from: classes5.dex */
public final class wch extends wqa {
    public wch(fb4 fb4Var, tpc tpcVar) {
        super(fb4Var, tpcVar);
    }

    @Override // defpackage.wqa
    public qg5 applyToLocalView(doa doaVar, @l1b qg5 qg5Var, Timestamp timestamp) {
        throw n80.fail("VerifyMutation should only be used in Transactions.", new Object[0]);
    }

    @Override // defpackage.wqa
    public void applyToRemoteDocument(doa doaVar, era eraVar) {
        throw n80.fail("VerifyMutation should only be used in Transactions.", new Object[0]);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wch.class != obj.getClass()) {
            return false;
        }
        return a((wch) obj);
    }

    @Override // defpackage.wqa
    @l1b
    public qg5 getFieldMask() {
        return null;
    }

    public int hashCode() {
        return b();
    }

    public String toString() {
        return "VerifyMutation{" + c() + qqh.e;
    }
}
