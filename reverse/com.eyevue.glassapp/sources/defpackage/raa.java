package defpackage;

import com.google.firebase.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class raa implements cra {
    public final List<xqa> a = new ArrayList();
    public cm7<xb4> b = new cm7<>(Collections.emptyList(), xb4.c);
    public int c = 1;
    public ui1 d = ozh.w;
    public final taa e;
    public final oaa f;

    public raa(taa taaVar, c7h c7hVar) {
        this.e = taaVar;
        this.f = taaVar.d(c7hVar);
    }

    private int indexOfBatchId(int i) {
        if (this.a.isEmpty()) {
            return 0;
        }
        return i - this.a.get(0).getBatchId();
    }

    private int indexOfExistingBatchId(int i, String str) {
        int iIndexOfBatchId = indexOfBatchId(i);
        n80.hardAssert(iIndexOfBatchId >= 0 && iIndexOfBatchId < this.a.size(), "Batches must exist to be %s", str);
        return iIndexOfBatchId;
    }

    private List<xqa> lookupMutationBatches(cm7<Integer> cm7Var) {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = cm7Var.iterator();
        while (it.hasNext()) {
            xqa xqaVarLookupMutationBatch = lookupMutationBatch(it.next().intValue());
            if (xqaVarLookupMutationBatch != null) {
                arrayList.add(xqaVarLookupMutationBatch);
            }
        }
        return arrayList;
    }

    public boolean a(fb4 fb4Var) {
        Iterator<xb4> itIteratorFrom = this.b.iteratorFrom(new xb4(fb4Var, 0));
        if (itIteratorFrom.hasNext()) {
            return itIteratorFrom.next().d().equals(fb4Var);
        }
        return false;
    }

    @Override // defpackage.cra
    public void acknowledgeBatch(xqa xqaVar, ui1 ui1Var) {
        int batchId = xqaVar.getBatchId();
        int iIndexOfExistingBatchId = indexOfExistingBatchId(batchId, "acknowledged");
        n80.hardAssert(iIndexOfExistingBatchId == 0, "Can only acknowledge the first batch in the mutation queue", new Object[0]);
        xqa xqaVar2 = this.a.get(iIndexOfExistingBatchId);
        n80.hardAssert(batchId == xqaVar2.getBatchId(), "Queue ordering failure: expected batch %d, got batch %d", Integer.valueOf(batchId), Integer.valueOf(xqaVar2.getBatchId()));
        this.d = (ui1) dqc.checkNotNull(ui1Var);
    }

    @Override // defpackage.cra
    public xqa addMutationBatch(Timestamp timestamp, List<wqa> list, List<wqa> list2) {
        n80.hardAssert(!list2.isEmpty(), "Mutation batches should not be empty", new Object[0]);
        int i = this.c;
        this.c = i + 1;
        int size = this.a.size();
        if (size > 0) {
            n80.hardAssert(this.a.get(size - 1).getBatchId() < i, "Mutation batchIds must be monotonically increasing order", new Object[0]);
        }
        xqa xqaVar = new xqa(i, timestamp, list, list2);
        this.a.add(xqaVar);
        for (wqa wqaVar : list2) {
            this.b = this.b.insert(new xb4(wqaVar.getKey(), i));
            this.f.addToCollectionParentIndex(wqaVar.getKey().getCollectionPath());
        }
        return xqaVar;
    }

    public long b(n09 n09Var) {
        Iterator<xqa> it = this.a.iterator();
        long serializedSize = 0;
        while (it.hasNext()) {
            serializedSize += (long) n09Var.e(it.next()).getSerializedSize();
        }
        return serializedSize;
    }

    @Override // defpackage.cra
    public List<xqa> getAllMutationBatches() {
        return Collections.unmodifiableList(this.a);
    }

    @Override // defpackage.cra
    public List<xqa> getAllMutationBatchesAffectingDocumentKey(fb4 fb4Var) {
        xb4 xb4Var = new xb4(fb4Var, 0);
        ArrayList arrayList = new ArrayList();
        Iterator<xb4> itIteratorFrom = this.b.iteratorFrom(xb4Var);
        while (itIteratorFrom.hasNext()) {
            xb4 next = itIteratorFrom.next();
            if (!fb4Var.equals(next.d())) {
                break;
            }
            xqa xqaVarLookupMutationBatch = lookupMutationBatch(next.c());
            n80.hardAssert(xqaVarLookupMutationBatch != null, "Batches in the index must exist in the main table", new Object[0]);
            arrayList.add(xqaVarLookupMutationBatch);
        }
        return arrayList;
    }

    @Override // defpackage.cra
    public List<xqa> getAllMutationBatchesAffectingDocumentKeys(Iterable<fb4> iterable) {
        cm7<Integer> cm7Var = new cm7<>(Collections.emptyList(), v8h.comparator());
        for (fb4 fb4Var : iterable) {
            Iterator<xb4> itIteratorFrom = this.b.iteratorFrom(new xb4(fb4Var, 0));
            while (itIteratorFrom.hasNext()) {
                xb4 next = itIteratorFrom.next();
                if (!fb4Var.equals(next.d())) {
                    break;
                }
                cm7Var = cm7Var.insert(Integer.valueOf(next.c()));
            }
        }
        return lookupMutationBatches(cm7Var);
    }

    @Override // defpackage.cra
    public List<xqa> getAllMutationBatchesAffectingQuery(d3d d3dVar) {
        n80.hardAssert(!d3dVar.isCollectionGroupQuery(), "CollectionGroup queries should be handled in LocalDocumentsView", new Object[0]);
        iod path = d3dVar.getPath();
        int length = path.length() + 1;
        xb4 xb4Var = new xb4(fb4.fromPath(!fb4.isDocumentKey(path) ? path.append("") : path), 0);
        cm7<Integer> cm7Var = new cm7<>(Collections.emptyList(), v8h.comparator());
        Iterator<xb4> itIteratorFrom = this.b.iteratorFrom(xb4Var);
        while (itIteratorFrom.hasNext()) {
            xb4 next = itIteratorFrom.next();
            iod path2 = next.d().getPath();
            if (!path.isPrefixOf(path2)) {
                break;
            }
            if (path2.length() == length) {
                cm7Var = cm7Var.insert(Integer.valueOf(next.c()));
            }
        }
        return lookupMutationBatches(cm7Var);
    }

    @Override // defpackage.cra
    public int getHighestUnacknowledgedBatchId() {
        if (this.a.isEmpty()) {
            return -1;
        }
        return this.c - 1;
    }

    @Override // defpackage.cra
    public ui1 getLastStreamToken() {
        return this.d;
    }

    @Override // defpackage.cra
    @l1b
    public xqa getNextMutationBatchAfterBatchId(int i) {
        int iIndexOfBatchId = indexOfBatchId(i + 1);
        if (iIndexOfBatchId < 0) {
            iIndexOfBatchId = 0;
        }
        if (this.a.size() > iIndexOfBatchId) {
            return this.a.get(iIndexOfBatchId);
        }
        return null;
    }

    @Override // defpackage.cra
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // defpackage.cra
    @l1b
    public xqa lookupMutationBatch(int i) {
        int iIndexOfBatchId = indexOfBatchId(i);
        if (iIndexOfBatchId < 0 || iIndexOfBatchId >= this.a.size()) {
            return null;
        }
        xqa xqaVar = this.a.get(iIndexOfBatchId);
        n80.hardAssert(xqaVar.getBatchId() == i, "If found batch must match", new Object[0]);
        return xqaVar;
    }

    @Override // defpackage.cra
    public void performConsistencyCheck() {
        if (this.a.isEmpty()) {
            n80.hardAssert(this.b.isEmpty(), "Document leak -- detected dangling mutation references when queue is empty.", new Object[0]);
        }
    }

    @Override // defpackage.cra
    public void removeMutationBatch(xqa xqaVar) {
        n80.hardAssert(indexOfExistingBatchId(xqaVar.getBatchId(), "removed") == 0, "Can only remove the first entry of the mutation queue", new Object[0]);
        this.a.remove(0);
        cm7<xb4> cm7VarRemove = this.b;
        Iterator<wqa> it = xqaVar.getMutations().iterator();
        while (it.hasNext()) {
            fb4 key = it.next().getKey();
            this.e.getReferenceDelegate().removeMutationReference(key);
            cm7VarRemove = cm7VarRemove.remove(new xb4(key, xqaVar.getBatchId()));
        }
        this.b = cm7VarRemove;
    }

    @Override // defpackage.cra
    public void setLastStreamToken(ui1 ui1Var) {
        this.d = (ui1) dqc.checkNotNull(ui1Var);
    }

    @Override // defpackage.cra
    public void start() {
        if (isEmpty()) {
            this.c = 1;
        }
    }
}
