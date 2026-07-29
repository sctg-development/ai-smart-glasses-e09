package defpackage;

import android.database.Cursor;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class tzd implements kdd, jc9 {
    public static final int f = 100;
    public final n0e a;
    public jx8 b;
    public long c = -1;
    public final nc9 d;
    public odd e;

    public tzd(n0e n0eVar, nc9.b bVar) {
        this.a = n0eVar;
        this.d = new nc9(this, bVar);
    }

    private boolean isPinned(fb4 fb4Var) {
        if (this.e.containsKey(fb4Var)) {
            return true;
        }
        return mutationQueuesContainKey(fb4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$forEachOrphanedDocumentSequenceNumber$1(ru2 ru2Var, Cursor cursor) {
        ru2Var.accept(Long.valueOf(cursor.getLong(0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$getSequenceNumberCount$0(Cursor cursor) {
        return Long.valueOf(cursor.getLong(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeOrphanedDocuments$2(int[] iArr, List list, iod[] iodVarArr, Cursor cursor) {
        iod iodVarB = bt4.b(cursor.getString(0));
        fb4 fb4VarFromPath = fb4.fromPath(iodVarB);
        if (!isPinned(fb4VarFromPath)) {
            iArr[0] = iArr[0] + 1;
            list.add(fb4VarFromPath);
            removeSentinel(fb4VarFromPath);
        }
        iodVarArr[0] = iodVarB;
    }

    private boolean mutationQueuesContainKey(fb4 fb4Var) {
        return !this.a.t("SELECT 1 FROM document_mutations WHERE path = ?").b(bt4.c(fb4Var.getPath())).f();
    }

    private void removeSentinel(fb4 fb4Var) {
        this.a.p("DELETE FROM target_documents WHERE path = ? AND target_id = 0", bt4.c(fb4Var.getPath()));
    }

    private void writeSentinel(fb4 fb4Var) {
        this.a.p("INSERT OR REPLACE INTO target_documents (target_id, path, sequence_number) VALUES (0, ?, ?)", bt4.c(fb4Var.getPath()), Long.valueOf(getCurrentSequenceNumber()));
    }

    @Override // defpackage.kdd
    public void addReference(fb4 fb4Var) {
        writeSentinel(fb4Var);
    }

    public void d(long j) {
        this.b = new jx8(j);
    }

    @Override // defpackage.jc9
    public void forEachOrphanedDocumentSequenceNumber(final ru2<Long> ru2Var) {
        this.a.t("select sequence_number from target_documents group by path having COUNT(*) = 1 AND target_id = 0").e(new ru2() { // from class: qzd
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                tzd.lambda$forEachOrphanedDocumentSequenceNumber$1(ru2Var, (Cursor) obj);
            }
        });
    }

    @Override // defpackage.jc9
    public void forEachTarget(ru2<wxf> ru2Var) {
        this.a.h().forEachTarget(ru2Var);
    }

    @Override // defpackage.jc9
    public long getByteSize() {
        return this.a.q();
    }

    @Override // defpackage.kdd
    public long getCurrentSequenceNumber() {
        n80.hardAssert(this.c != -1, "Attempting to get a sequence number outside of a transaction", new Object[0]);
        return this.c;
    }

    @Override // defpackage.jc9
    public nc9 getGarbageCollector() {
        return this.d;
    }

    @Override // defpackage.jc9
    public long getSequenceNumberCount() {
        return this.a.h().getTargetCount() + ((Long) this.a.t("SELECT COUNT(*) FROM (SELECT sequence_number FROM target_documents GROUP BY path HAVING COUNT(*) = 1 AND target_id = 0)").d(new fn6() { // from class: szd
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return tzd.lambda$getSequenceNumberCount$0((Cursor) obj);
            }
        })).longValue();
    }

    @Override // defpackage.kdd
    public void onTransactionCommitted() {
        n80.hardAssert(this.c != -1, "Committing a transaction without having started one", new Object[0]);
        this.c = -1L;
    }

    @Override // defpackage.kdd
    public void onTransactionStarted() {
        n80.hardAssert(this.c == -1, "Starting a transaction without committing the previous one", new Object[0]);
        this.c = this.b.next();
    }

    @Override // defpackage.kdd
    public void removeMutationReference(fb4 fb4Var) {
        writeSentinel(fb4Var);
    }

    @Override // defpackage.jc9
    public int removeOrphanedDocuments(long j) {
        final int[] iArr = new int[1];
        final ArrayList arrayList = new ArrayList();
        final iod[] iodVarArr = {iod.b};
        while (this.a.t("select path from target_documents group by path having COUNT(*) = 1 AND target_id = 0 AND sequence_number <= ? AND path > ? LIMIT ?").b(Long.valueOf(j), bt4.c(iodVarArr[0]), 100).e(new ru2() { // from class: rzd
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                this.a.lambda$removeOrphanedDocuments$2(iArr, arrayList, iodVarArr, (Cursor) obj);
            }
        }) == 100) {
        }
        this.a.g().removeAll(arrayList);
        return iArr[0];
    }

    @Override // defpackage.kdd
    public void removeReference(fb4 fb4Var) {
        writeSentinel(fb4Var);
    }

    @Override // defpackage.kdd
    public void removeTarget(wxf wxfVar) {
        this.a.h().updateTargetData(wxfVar.withSequenceNumber(getCurrentSequenceNumber()));
    }

    @Override // defpackage.jc9
    public int removeTargets(long j, SparseArray<?> sparseArray) {
        return this.a.h().f(j, sparseArray);
    }

    @Override // defpackage.kdd
    public void setInMemoryPins(odd oddVar) {
        this.e = oddVar;
    }

    @Override // defpackage.kdd
    public void updateLimboDocument(fb4 fb4Var) {
        writeSentinel(fb4Var);
    }
}
