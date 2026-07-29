package defpackage;

import com.google.firebase.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class pne extends wqa {
    public final t3b d;

    public pne(fb4 fb4Var, t3b t3bVar, tpc tpcVar) {
        this(fb4Var, t3bVar, tpcVar, new ArrayList());
    }

    @Override // defpackage.wqa
    public qg5 applyToLocalView(doa doaVar, @l1b qg5 qg5Var, Timestamp timestamp) {
        f(doaVar);
        if (!getPrecondition().isValidFor(doaVar)) {
            return qg5Var;
        }
        Map<yg5, fah> mapD = d(timestamp, doaVar);
        t3b t3bVarClone = this.d.clone();
        t3bVarClone.setAll(mapD);
        doaVar.convertToFoundDocument(doaVar.getVersion(), t3bVarClone).setHasLocalMutations();
        return null;
    }

    @Override // defpackage.wqa
    public void applyToRemoteDocument(doa doaVar, era eraVar) {
        f(doaVar);
        t3b t3bVarClone = this.d.clone();
        t3bVarClone.setAll(e(doaVar, eraVar.getTransformResults()));
        doaVar.convertToFoundDocument(eraVar.getVersion(), t3bVarClone).setHasCommittedMutations();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pne.class != obj.getClass()) {
            return false;
        }
        pne pneVar = (pne) obj;
        return a(pneVar) && this.d.equals(pneVar.d) && getFieldTransforms().equals(pneVar.getFieldTransforms());
    }

    @Override // defpackage.wqa
    @l1b
    public qg5 getFieldMask() {
        return null;
    }

    public t3b getValue() {
        return this.d;
    }

    public int hashCode() {
        return (b() * 31) + this.d.hashCode();
    }

    public String toString() {
        return "SetMutation{" + c() + ", value=" + this.d + qqh.e;
    }

    public pne(fb4 fb4Var, t3b t3bVar, tpc tpcVar, List<dh5> list) {
        super(fb4Var, tpcVar, list);
        this.d = t3bVar;
    }
}
