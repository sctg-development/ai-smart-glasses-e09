package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.google.firebase.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class g0e implements cra {
    public static final int g = 1000000;
    public final n0e a;
    public final n09 b;
    public final qn7 c;
    public final String d;
    public int e;
    public ui1 f;

    public static class a implements ru2<Cursor> {
        public final ArrayList<ui1> a = new ArrayList<>();
        public boolean b = true;

        public a(byte[] bArr) {
            addChunk(bArr);
        }

        private void addChunk(byte[] bArr) {
            this.a.add(ui1.copyFrom(bArr));
        }

        public int b() {
            return this.a.size();
        }

        public ui1 c() {
            return ui1.copyFrom(this.a);
        }

        @Override // defpackage.ru2
        public void accept(Cursor cursor) {
            byte[] blob = cursor.getBlob(0);
            addChunk(blob);
            if (blob.length < 1000000) {
                this.b = false;
            }
        }
    }

    public g0e(n0e n0eVar, n09 n09Var, c7h c7hVar, qn7 qn7Var) {
        this.a = n0eVar;
        this.b = n09Var;
        this.d = c7hVar.isAuthenticated() ? c7hVar.getUid() : "";
        this.f = ozh.w;
        this.c = qn7Var;
    }

    private xqa decodeInlineMutationBatch(int i, byte[] bArr) {
        try {
            if (bArr.length < 1000000) {
                return this.b.b(bzh.parseFrom(bArr));
            }
            a aVar = new a(bArr);
            while (aVar.b) {
                this.a.t("SELECT SUBSTR(mutations, ?, ?) FROM mutations WHERE uid = ? AND batch_id = ?").b(Integer.valueOf((aVar.b() * 1000000) + 1), 1000000, this.d, Integer.valueOf(i)).c(aVar);
            }
            return this.b.b(bzh.parseFrom(aVar.c()));
        } catch (j18 e) {
            throw n80.fail("MutationBatch failed to parse: %s", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getAllMutationBatches$6(List list, Cursor cursor) {
        list.add(decodeInlineMutationBatch(cursor.getInt(0), cursor.getBlob(1)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getAllMutationBatchesAffectingDocumentKey$7(List list, Cursor cursor) {
        list.add(decodeInlineMutationBatch(cursor.getInt(0), cursor.getBlob(1)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getAllMutationBatchesAffectingDocumentKeys$8(Set set, List list, Cursor cursor) {
        int i = cursor.getInt(0);
        if (set.contains(Integer.valueOf(i))) {
            return;
        }
        set.add(Integer.valueOf(i));
        list.add(decodeInlineMutationBatch(i, cursor.getBlob(1)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getAllMutationBatchesAffectingDocumentKeys$9(xqa xqaVar, xqa xqaVar2) {
        return Integer.compare(xqaVar.getBatchId(), xqaVar2.getBatchId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getAllMutationBatchesAffectingQuery$10(List list, int i, Cursor cursor) {
        int i2 = cursor.getInt(0);
        int size = list.size();
        if ((size <= 0 || i2 != ((xqa) list.get(size - 1)).getBatchId()) && bt4.b(cursor.getString(1)).length() == i) {
            list.add(decodeInlineMutationBatch(i2, cursor.getBlob(2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$getHighestUnacknowledgedBatchId$5(Cursor cursor) {
        return Integer.valueOf(cursor.getInt(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ xqa lambda$getNextMutationBatchAfterBatchId$4(Cursor cursor) {
        return decodeInlineMutationBatch(cursor.getInt(0), cursor.getBlob(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$loadNextBatchIdAcrossAllUsers$1(List list, Cursor cursor) {
        list.add(cursor.getString(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadNextBatchIdAcrossAllUsers$2(Cursor cursor) {
        this.e = Math.max(this.e, cursor.getInt(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ xqa lambda$lookupMutationBatch$3(int i, Cursor cursor) {
        return decodeInlineMutationBatch(i, cursor.getBlob(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$performConsistencyCheck$11(List list, Cursor cursor) {
        list.add(bt4.b(cursor.getString(0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$0(Cursor cursor) {
        this.f = ui1.copyFrom(cursor.getBlob(0));
    }

    private void loadNextBatchIdAcrossAllUsers() {
        final ArrayList arrayList = new ArrayList();
        this.a.t("SELECT uid FROM mutation_queues").e(new ru2() { // from class: c0e
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                g0e.lambda$loadNextBatchIdAcrossAllUsers$1(arrayList, (Cursor) obj);
            }
        });
        this.e = 0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.a.t("SELECT MAX(batch_id) FROM mutations WHERE uid = ?").b((String) it.next()).e(new ru2() { // from class: d0e
                @Override // defpackage.ru2
                public final void accept(Object obj) {
                    this.a.lambda$loadNextBatchIdAcrossAllUsers$2((Cursor) obj);
                }
            });
        }
        this.e++;
    }

    private void writeMutationQueueMetadata() {
        this.a.p("INSERT OR REPLACE INTO mutation_queues (uid, last_acknowledged_batch_id, last_stream_token) VALUES (?, ?, ?)", this.d, -1, this.f.toByteArray());
    }

    @Override // defpackage.cra
    public void acknowledgeBatch(xqa xqaVar, ui1 ui1Var) {
        this.f = (ui1) dqc.checkNotNull(ui1Var);
        writeMutationQueueMetadata();
    }

    @Override // defpackage.cra
    public xqa addMutationBatch(Timestamp timestamp, List<wqa> list, List<wqa> list2) {
        int i = this.e;
        this.e = i + 1;
        xqa xqaVar = new xqa(i, timestamp, list, list2);
        this.a.p("INSERT INTO mutations (uid, batch_id, mutations) VALUES (?, ?, ?)", this.d, Integer.valueOf(i), this.b.e(xqaVar).toByteArray());
        HashSet hashSet = new HashSet();
        SQLiteStatement sQLiteStatementS = this.a.s("INSERT INTO document_mutations (uid, path, batch_id) VALUES (?, ?, ?)");
        Iterator<wqa> it = list2.iterator();
        while (it.hasNext()) {
            fb4 key = it.next().getKey();
            if (hashSet.add(key)) {
                this.a.o(sQLiteStatementS, this.d, bt4.c(key.getPath()), Integer.valueOf(i));
                this.c.addToCollectionParentIndex(key.getCollectionPath());
            }
        }
        return xqaVar;
    }

    @Override // defpackage.cra
    public List<xqa> getAllMutationBatches() {
        final ArrayList arrayList = new ArrayList();
        this.a.t("SELECT batch_id, SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? ORDER BY batch_id ASC").b(1000000, this.d).e(new ru2() { // from class: a0e
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                this.a.lambda$getAllMutationBatches$6(arrayList, (Cursor) obj);
            }
        });
        return arrayList;
    }

    @Override // defpackage.cra
    public List<xqa> getAllMutationBatchesAffectingDocumentKey(fb4 fb4Var) {
        String strC = bt4.c(fb4Var.getPath());
        final ArrayList arrayList = new ArrayList();
        this.a.t("SELECT m.batch_id, SUBSTR(m.mutations, 1, ?) FROM document_mutations dm, mutations m WHERE dm.uid = ? AND dm.path = ? AND dm.uid = m.uid AND dm.batch_id = m.batch_id ORDER BY dm.batch_id").b(1000000, this.d, strC).e(new ru2() { // from class: uzd
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                this.a.lambda$getAllMutationBatchesAffectingDocumentKey$7(arrayList, (Cursor) obj);
            }
        });
        return arrayList;
    }

    @Override // defpackage.cra
    public List<xqa> getAllMutationBatchesAffectingDocumentKeys(Iterable<fb4> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<fb4> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(bt4.c(it.next().getPath()));
        }
        n0e.b bVar = new n0e.b(this.a, "SELECT DISTINCT dm.batch_id, SUBSTR(m.mutations, 1, ?) FROM document_mutations dm, mutations m WHERE dm.uid = ? AND dm.path IN (", Arrays.asList(1000000, this.d), arrayList, ") AND dm.uid = m.uid AND dm.batch_id = m.batch_id ORDER BY dm.batch_id");
        final ArrayList arrayList2 = new ArrayList();
        final HashSet hashSet = new HashSet();
        while (bVar.c()) {
            bVar.d().e(new ru2() { // from class: f0e
                @Override // defpackage.ru2
                public final void accept(Object obj) {
                    this.a.lambda$getAllMutationBatchesAffectingDocumentKeys$8(hashSet, arrayList2, (Cursor) obj);
                }
            });
        }
        if (bVar.b() > 1) {
            Collections.sort(arrayList2, new Comparator() { // from class: vzd
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return g0e.lambda$getAllMutationBatchesAffectingDocumentKeys$9((xqa) obj, (xqa) obj2);
                }
            });
        }
        return arrayList2;
    }

    @Override // defpackage.cra
    public List<xqa> getAllMutationBatchesAffectingQuery(d3d d3dVar) {
        n80.hardAssert(!d3dVar.isCollectionGroupQuery(), "CollectionGroup queries should be handled in LocalDocumentsView", new Object[0]);
        iod path = d3dVar.getPath();
        final int length = path.length() + 1;
        String strC = bt4.c(path);
        String strD = bt4.d(strC);
        final ArrayList arrayList = new ArrayList();
        this.a.t("SELECT dm.batch_id, dm.path, SUBSTR(m.mutations, 1, ?) FROM document_mutations dm, mutations m WHERE dm.uid = ? AND dm.path >= ? AND dm.path < ? AND dm.uid = m.uid AND dm.batch_id = m.batch_id ORDER BY dm.batch_id").b(1000000, this.d, strC, strD).e(new ru2() { // from class: xzd
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                this.a.lambda$getAllMutationBatchesAffectingQuery$10(arrayList, length, (Cursor) obj);
            }
        });
        return arrayList;
    }

    @Override // defpackage.cra
    public int getHighestUnacknowledgedBatchId() {
        return ((Integer) this.a.t("SELECT IFNULL(MAX(batch_id), ?) FROM mutations WHERE uid = ?").b(-1, this.d).d(new fn6() { // from class: yzd
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return g0e.lambda$getHighestUnacknowledgedBatchId$5((Cursor) obj);
            }
        })).intValue();
    }

    @Override // defpackage.cra
    public ui1 getLastStreamToken() {
        return this.f;
    }

    @Override // defpackage.cra
    @l1b
    public xqa getNextMutationBatchAfterBatchId(int i) {
        return (xqa) this.a.t("SELECT batch_id, SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? AND batch_id >= ? ORDER BY batch_id ASC LIMIT 1").b(1000000, this.d, Integer.valueOf(i + 1)).d(new fn6() { // from class: e0e
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return this.a.lambda$getNextMutationBatchAfterBatchId$4((Cursor) obj);
            }
        });
    }

    @Override // defpackage.cra
    public boolean isEmpty() {
        return this.a.t("SELECT batch_id FROM mutations WHERE uid = ? LIMIT 1").b(this.d).f();
    }

    @Override // defpackage.cra
    @l1b
    public xqa lookupMutationBatch(final int i) {
        return (xqa) this.a.t("SELECT SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? AND batch_id = ?").b(1000000, this.d, Integer.valueOf(i)).d(new fn6() { // from class: wzd
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return this.a.lambda$lookupMutationBatch$3(i, (Cursor) obj);
            }
        });
    }

    @Override // defpackage.cra
    public void performConsistencyCheck() {
        if (isEmpty()) {
            final ArrayList arrayList = new ArrayList();
            this.a.t("SELECT path FROM document_mutations WHERE uid = ?").b(this.d).e(new ru2() { // from class: b0e
                @Override // defpackage.ru2
                public final void accept(Object obj) {
                    g0e.lambda$performConsistencyCheck$11(arrayList, (Cursor) obj);
                }
            });
            n80.hardAssert(arrayList.isEmpty(), "Document leak -- detected dangling mutation references when queue is empty. Dangling keys: %s", arrayList);
        }
    }

    @Override // defpackage.cra
    public void removeMutationBatch(xqa xqaVar) {
        SQLiteStatement sQLiteStatementS = this.a.s("DELETE FROM mutations WHERE uid = ? AND batch_id = ?");
        SQLiteStatement sQLiteStatementS2 = this.a.s("DELETE FROM document_mutations WHERE uid = ? AND path = ? AND batch_id = ?");
        int batchId = xqaVar.getBatchId();
        n80.hardAssert(this.a.o(sQLiteStatementS, this.d, Integer.valueOf(batchId)) != 0, "Mutation batch (%s, %d) did not exist", this.d, Integer.valueOf(xqaVar.getBatchId()));
        Iterator<wqa> it = xqaVar.getMutations().iterator();
        while (it.hasNext()) {
            fb4 key = it.next().getKey();
            this.a.o(sQLiteStatementS2, this.d, bt4.c(key.getPath()), Integer.valueOf(batchId));
            this.a.getReferenceDelegate().removeMutationReference(key);
        }
    }

    @Override // defpackage.cra
    public void setLastStreamToken(ui1 ui1Var) {
        this.f = (ui1) dqc.checkNotNull(ui1Var);
        writeMutationQueueMetadata();
    }

    @Override // defpackage.cra
    public void start() {
        loadNextBatchIdAcrossAllUsers();
        if (this.a.t("SELECT last_stream_token FROM mutation_queues WHERE uid = ?").b(this.d).c(new ru2() { // from class: zzd
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                this.a.lambda$start$0((Cursor) obj);
            }
        }) == 0) {
            writeMutationQueueMetadata();
        }
    }
}
