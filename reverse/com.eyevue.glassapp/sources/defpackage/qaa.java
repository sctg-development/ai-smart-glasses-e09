package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class qaa implements kdd, jc9 {
    public final taa a;
    public final n09 b;
    public odd d;
    public final nc9 e;
    public final jx8 f;
    public final Map<fb4, Long> c = new HashMap();
    public long g = -1;

    public qaa(taa taaVar, nc9.b bVar, n09 n09Var) {
        this.a = taaVar;
        this.b = n09Var;
        this.f = new jx8(taaVar.h().getHighestListenSequenceNumber());
        this.e = new nc9(this, bVar);
    }

    private boolean isPinned(fb4 fb4Var, long j) {
        if (mutationQueuesContainsKey(fb4Var) || this.d.containsKey(fb4Var) || this.a.h().containsKey(fb4Var)) {
            return true;
        }
        Long l = this.c.get(fb4Var);
        return l != null && l.longValue() > j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getSequenceNumberCount$0(long[] jArr, Long l) {
        jArr[0] = jArr[0] + 1;
    }

    private boolean mutationQueuesContainsKey(fb4 fb4Var) {
        Iterator<raa> it = this.a.l().iterator();
        while (it.hasNext()) {
            if (it.next().a(fb4Var)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.kdd
    public void addReference(fb4 fb4Var) {
        this.c.put(fb4Var, Long.valueOf(getCurrentSequenceNumber()));
    }

    @Override // defpackage.jc9
    public void forEachOrphanedDocumentSequenceNumber(ru2<Long> ru2Var) {
        for (Map.Entry<fb4, Long> entry : this.c.entrySet()) {
            if (!isPinned(entry.getKey(), entry.getValue().longValue())) {
                ru2Var.accept(entry.getValue());
            }
        }
    }

    @Override // defpackage.jc9
    public void forEachTarget(ru2<wxf> ru2Var) {
        this.a.h().forEachTarget(ru2Var);
    }

    @Override // defpackage.jc9
    public long getByteSize() {
        long jA = this.a.h().a(this.b) + this.a.g().b(this.b);
        Iterator<raa> it = this.a.l().iterator();
        while (it.hasNext()) {
            jA += it.next().b(this.b);
        }
        return jA;
    }

    @Override // defpackage.kdd
    public long getCurrentSequenceNumber() {
        n80.hardAssert(this.g != -1, "Attempting to get a sequence number outside of a transaction", new Object[0]);
        return this.g;
    }

    @Override // defpackage.jc9
    public nc9 getGarbageCollector() {
        return this.e;
    }

    @Override // defpackage.jc9
    public long getSequenceNumberCount() {
        long targetCount = this.a.h().getTargetCount();
        final long[] jArr = new long[1];
        forEachOrphanedDocumentSequenceNumber(new ru2() { // from class: paa
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                qaa.lambda$getSequenceNumberCount$0(jArr, (Long) obj);
            }
        });
        return targetCount + jArr[0];
    }

    @Override // defpackage.kdd
    public void onTransactionCommitted() {
        n80.hardAssert(this.g != -1, "Committing a transaction without having started one", new Object[0]);
        this.g = -1L;
    }

    @Override // defpackage.kdd
    public void onTransactionStarted() {
        n80.hardAssert(this.g == -1, "Starting a transaction without committing the previous one", new Object[0]);
        this.g = this.f.next();
    }

    @Override // defpackage.kdd
    public void removeMutationReference(fb4 fb4Var) {
        this.c.put(fb4Var, Long.valueOf(getCurrentSequenceNumber()));
    }

    @Override // defpackage.jc9
    public int removeOrphanedDocuments(long j) {
        uaa uaaVarG = this.a.g();
        ArrayList arrayList = new ArrayList();
        Iterator<sa4> it = uaaVarG.c().iterator();
        while (it.hasNext()) {
            fb4 key = it.next().getKey();
            if (!isPinned(key, j)) {
                arrayList.add(key);
                this.c.remove(key);
            }
        }
        uaaVarG.removeAll(arrayList);
        return arrayList.size();
    }

    @Override // defpackage.kdd
    public void removeReference(fb4 fb4Var) {
        this.c.put(fb4Var, Long.valueOf(getCurrentSequenceNumber()));
    }

    @Override // defpackage.kdd
    public void removeTarget(wxf wxfVar) {
        this.a.h().updateTargetData(wxfVar.withSequenceNumber(getCurrentSequenceNumber()));
    }

    @Override // defpackage.jc9
    public int removeTargets(long j, SparseArray<?> sparseArray) {
        return this.a.h().b(j, sparseArray);
    }

    @Override // defpackage.kdd
    public void setInMemoryPins(odd oddVar) {
        this.d = oddVar;
    }

    @Override // defpackage.kdd
    public void updateLimboDocument(fb4 fb4Var) {
        this.c.put(fb4Var, Long.valueOf(getCurrentSequenceNumber()));
    }
}
