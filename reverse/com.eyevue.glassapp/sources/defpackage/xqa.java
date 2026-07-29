package defpackage;

import com.google.firebase.Timestamp;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class xqa {
    public static final int e = -1;
    public final int a;
    public final Timestamp b;
    public final List<wqa> c;
    public final List<wqa> d;

    public xqa(int i, Timestamp timestamp, List<wqa> list, List<wqa> list2) {
        n80.hardAssert(!list2.isEmpty(), "Cannot create an empty mutation batch", new Object[0]);
        this.a = i;
        this.b = timestamp;
        this.c = list;
        this.d = list2;
    }

    public Map<fb4, wqa> applyToLocalDocumentSet(Map<fb4, xsb> map, Set<fb4> set) {
        HashMap map2 = new HashMap();
        for (fb4 fb4Var : getKeys()) {
            doa doaVar = (doa) map.get(fb4Var).getDocument();
            qg5 qg5VarApplyToLocalView = applyToLocalView(doaVar, map.get(fb4Var).getMutatedFields());
            if (set.contains(fb4Var)) {
                qg5VarApplyToLocalView = null;
            }
            wqa wqaVarCalculateOverlayMutation = wqa.calculateOverlayMutation(doaVar, qg5VarApplyToLocalView);
            if (wqaVarCalculateOverlayMutation != null) {
                map2.put(fb4Var, wqaVarCalculateOverlayMutation);
            }
            if (!doaVar.isValidDocument()) {
                doaVar.convertToNoDocument(v7f.b);
            }
        }
        return map2;
    }

    public qg5 applyToLocalView(doa doaVar, @l1b qg5 qg5Var) {
        for (int i = 0; i < this.c.size(); i++) {
            wqa wqaVar = this.c.get(i);
            if (wqaVar.getKey().equals(doaVar.getKey())) {
                qg5Var = wqaVar.applyToLocalView(doaVar, qg5Var, this.b);
            }
        }
        for (int i2 = 0; i2 < this.d.size(); i2++) {
            wqa wqaVar2 = this.d.get(i2);
            if (wqaVar2.getKey().equals(doaVar.getKey())) {
                qg5Var = wqaVar2.applyToLocalView(doaVar, qg5Var, this.b);
            }
        }
        return qg5Var;
    }

    public void applyToRemoteDocument(doa doaVar, yqa yqaVar) {
        int size = this.d.size();
        List<era> mutationResults = yqaVar.getMutationResults();
        n80.hardAssert(mutationResults.size() == size, "Mismatch between mutations length (%d) and results length (%d)", Integer.valueOf(size), Integer.valueOf(mutationResults.size()));
        for (int i = 0; i < size; i++) {
            wqa wqaVar = this.d.get(i);
            if (wqaVar.getKey().equals(doaVar.getKey())) {
                wqaVar.applyToRemoteDocument(doaVar, mutationResults.get(i));
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xqa.class != obj.getClass()) {
            return false;
        }
        xqa xqaVar = (xqa) obj;
        return this.a == xqaVar.a && this.b.equals(xqaVar.b) && this.c.equals(xqaVar.c) && this.d.equals(xqaVar.d);
    }

    public List<wqa> getBaseMutations() {
        return this.c;
    }

    public int getBatchId() {
        return this.a;
    }

    public Set<fb4> getKeys() {
        HashSet hashSet = new HashSet();
        Iterator<wqa> it = this.d.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getKey());
        }
        return hashSet;
    }

    public Timestamp getLocalWriteTime() {
        return this.b;
    }

    public List<wqa> getMutations() {
        return this.d;
    }

    public int hashCode() {
        return (((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public String toString() {
        return "MutationBatch(batchId=" + this.a + ", localWriteTime=" + this.b + ", baseMutations=" + this.c + ", mutations=" + this.d + ')';
    }
}
