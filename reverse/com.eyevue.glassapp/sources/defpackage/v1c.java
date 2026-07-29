package defpackage;

import com.google.firebase.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class v1c extends wqa {
    public final t3b d;
    public final qg5 e;

    public v1c(fb4 fb4Var, t3b t3bVar, qg5 qg5Var, tpc tpcVar) {
        this(fb4Var, t3bVar, qg5Var, tpcVar, new ArrayList());
    }

    private List<yg5> getFieldTransformPaths() {
        ArrayList arrayList = new ArrayList();
        Iterator<dh5> it = getFieldTransforms().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getFieldPath());
        }
        return arrayList;
    }

    private Map<yg5, fah> getPatch() {
        HashMap map = new HashMap();
        for (yg5 yg5Var : this.e.getMask()) {
            if (!yg5Var.isEmpty()) {
                map.put(yg5Var, this.d.get(yg5Var));
            }
        }
        return map;
    }

    @Override // defpackage.wqa
    @l1b
    public qg5 applyToLocalView(doa doaVar, @l1b qg5 qg5Var, Timestamp timestamp) {
        f(doaVar);
        if (!getPrecondition().isValidFor(doaVar)) {
            return qg5Var;
        }
        Map<yg5, fah> mapD = d(timestamp, doaVar);
        Map<yg5, fah> patch = getPatch();
        t3b data = doaVar.getData();
        data.setAll(patch);
        data.setAll(mapD);
        doaVar.convertToFoundDocument(doaVar.getVersion(), doaVar.getData()).setHasLocalMutations();
        if (qg5Var == null) {
            return null;
        }
        HashSet hashSet = new HashSet(qg5Var.getMask());
        hashSet.addAll(this.e.getMask());
        hashSet.addAll(getFieldTransformPaths());
        return qg5.fromSet(hashSet);
    }

    @Override // defpackage.wqa
    public void applyToRemoteDocument(doa doaVar, era eraVar) {
        f(doaVar);
        if (!getPrecondition().isValidFor(doaVar)) {
            doaVar.convertToUnknownDocument(eraVar.getVersion());
            return;
        }
        Map<yg5, fah> mapE = e(doaVar, eraVar.getTransformResults());
        t3b data = doaVar.getData();
        data.setAll(getPatch());
        data.setAll(mapE);
        doaVar.convertToFoundDocument(eraVar.getVersion(), doaVar.getData()).setHasCommittedMutations();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v1c.class != obj.getClass()) {
            return false;
        }
        v1c v1cVar = (v1c) obj;
        return a(v1cVar) && this.d.equals(v1cVar.d) && getFieldTransforms().equals(v1cVar.getFieldTransforms());
    }

    @Override // defpackage.wqa
    public qg5 getFieldMask() {
        return this.e;
    }

    public t3b getValue() {
        return this.d;
    }

    public int hashCode() {
        return (b() * 31) + this.d.hashCode();
    }

    public String toString() {
        return "PatchMutation{" + c() + ", mask=" + this.e + ", value=" + this.d + qqh.e;
    }

    public v1c(fb4 fb4Var, t3b t3bVar, qg5 qg5Var, tpc tpcVar, List<dh5> list) {
        super(fb4Var, tpcVar, list);
        this.d = t3bVar;
        this.e = qg5Var;
    }
}
