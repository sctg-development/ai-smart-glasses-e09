package defpackage;

import com.google.firebase.Timestamp;

/* JADX INFO: loaded from: classes5.dex */
public final class dy3 extends wqa {
    public dy3(fb4 fb4Var, tpc tpcVar) {
        super(fb4Var, tpcVar);
    }

    @Override // defpackage.wqa
    @l1b
    public qg5 applyToLocalView(doa doaVar, @l1b qg5 qg5Var, Timestamp timestamp) {
        f(doaVar);
        if (!getPrecondition().isValidFor(doaVar)) {
            return qg5Var;
        }
        doaVar.convertToNoDocument(doaVar.getVersion()).setHasLocalMutations();
        return null;
    }

    @Override // defpackage.wqa
    public void applyToRemoteDocument(doa doaVar, era eraVar) {
        f(doaVar);
        n80.hardAssert(eraVar.getTransformResults().isEmpty(), "Transform results received by DeleteMutation.", new Object[0]);
        doaVar.convertToNoDocument(eraVar.getVersion()).setHasCommittedMutations();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dy3.class != obj.getClass()) {
            return false;
        }
        return a((dy3) obj);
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
        return "DeleteMutation{" + c() + qqh.e;
    }
}
