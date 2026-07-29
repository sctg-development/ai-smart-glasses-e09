package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.util.SparseArray;
import com.google.firebase.Timestamp;

/* JADX INFO: loaded from: classes5.dex */
public final class t1e implements sxf {
    public final n0e a;
    public final n09 b;
    public int c;
    public long d;
    public v7f e = v7f.b;
    public long f;

    public static class b {
        public cm7<fb4> a;

        private b() {
            this.a = fb4.emptyKeySet();
        }
    }

    public static class c {
        public wxf a;

        private c() {
        }
    }

    public t1e(n0e n0eVar, n09 n09Var) {
        this.a = n0eVar;
        this.b = n09Var;
    }

    private wxf decodeTargetData(byte[] bArr) {
        try {
            return this.b.c(mxf.parseFrom(bArr));
        } catch (j18 e) {
            throw n80.fail("TargetData failed to parse: %s", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$forEachTarget$1(ru2 ru2Var, Cursor cursor) {
        ru2Var.accept(decodeTargetData(cursor.getBlob(0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getMatchingKeysForTargetId$4(b bVar, Cursor cursor) {
        bVar.a = bVar.a.insert(fb4.fromPath(bt4.b(cursor.getString(0))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getTargetData$3(lxf lxfVar, c cVar, Cursor cursor) {
        wxf wxfVarDecodeTargetData = decodeTargetData(cursor.getBlob(0));
        if (lxfVar.equals(wxfVarDecodeTargetData.getTarget())) {
            cVar.a = wxfVarDecodeTargetData;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeQueries$2(SparseArray sparseArray, int[] iArr, Cursor cursor) {
        int i = cursor.getInt(0);
        if (sparseArray.get(i) == null) {
            removeTarget(i);
            iArr[0] = iArr[0] + 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$0(Cursor cursor) {
        this.c = cursor.getInt(0);
        this.d = cursor.getInt(1);
        this.e = new v7f(new Timestamp(cursor.getLong(2), cursor.getInt(3)));
        this.f = cursor.getLong(4);
    }

    private void removeTarget(int i) {
        removeMatchingKeysForTargetId(i);
        this.a.p("DELETE FROM targets WHERE target_id = ?", Integer.valueOf(i));
        this.f--;
    }

    private void saveTargetData(wxf wxfVar) {
        int targetId = wxfVar.getTargetId();
        String canonicalId = wxfVar.getTarget().getCanonicalId();
        Timestamp timestamp = wxfVar.getSnapshotVersion().getTimestamp();
        this.a.p("INSERT OR REPLACE INTO targets (target_id, canonical_id, snapshot_version_seconds, snapshot_version_nanos, resume_token, last_listen_sequence_number, target_proto) VALUES (?, ?, ?, ?, ?, ?, ?)", Integer.valueOf(targetId), canonicalId, Long.valueOf(timestamp.getSeconds()), Integer.valueOf(timestamp.getNanoseconds()), wxfVar.getResumeToken().toByteArray(), Long.valueOf(wxfVar.getSequenceNumber()), this.b.f(wxfVar).toByteArray());
    }

    private boolean updateMetadata(wxf wxfVar) {
        boolean z;
        if (wxfVar.getTargetId() > this.c) {
            this.c = wxfVar.getTargetId();
            z = true;
        } else {
            z = false;
        }
        if (wxfVar.getSequenceNumber() <= this.d) {
            return z;
        }
        this.d = wxfVar.getSequenceNumber();
        return true;
    }

    private void writeMetadata() {
        this.a.p("UPDATE target_globals SET highest_target_id = ?, highest_listen_sequence_number = ?, last_remote_snapshot_version_seconds = ?, last_remote_snapshot_version_nanos = ?, target_count = ?", Integer.valueOf(this.c), Long.valueOf(this.d), Long.valueOf(this.e.getTimestamp().getSeconds()), Integer.valueOf(this.e.getTimestamp().getNanoseconds()), Long.valueOf(this.f));
    }

    @Override // defpackage.sxf
    public void addMatchingKeys(cm7<fb4> cm7Var, int i) {
        SQLiteStatement sQLiteStatementS = this.a.s("INSERT OR IGNORE INTO target_documents (target_id, path) VALUES (?, ?)");
        tzd referenceDelegate = this.a.getReferenceDelegate();
        for (fb4 fb4Var : cm7Var) {
            this.a.o(sQLiteStatementS, Integer.valueOf(i), bt4.c(fb4Var.getPath()));
            referenceDelegate.addReference(fb4Var);
        }
    }

    @Override // defpackage.sxf
    public void addTargetData(wxf wxfVar) {
        saveTargetData(wxfVar);
        updateMetadata(wxfVar);
        this.f++;
        writeMetadata();
    }

    @Override // defpackage.sxf
    public boolean containsKey(fb4 fb4Var) {
        return !this.a.t("SELECT target_id FROM target_documents WHERE path = ? AND target_id != 0 LIMIT 1").b(bt4.c(fb4Var.getPath())).f();
    }

    public int f(long j, final SparseArray<?> sparseArray) {
        final int[] iArr = new int[1];
        this.a.t("SELECT target_id FROM targets WHERE last_listen_sequence_number <= ?").b(Long.valueOf(j)).e(new ru2() { // from class: o1e
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                this.a.lambda$removeQueries$2(sparseArray, iArr, (Cursor) obj);
            }
        });
        writeMetadata();
        return iArr[0];
    }

    @Override // defpackage.sxf
    public void forEachTarget(final ru2<wxf> ru2Var) {
        this.a.t("SELECT target_proto FROM targets").e(new ru2() { // from class: p1e
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                this.a.lambda$forEachTarget$1(ru2Var, (Cursor) obj);
            }
        });
    }

    public void g() {
        n80.hardAssert(this.a.t("SELECT highest_target_id, highest_listen_sequence_number, last_remote_snapshot_version_seconds, last_remote_snapshot_version_nanos, target_count FROM target_globals LIMIT 1").c(new ru2() { // from class: r1e
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                this.a.lambda$start$0((Cursor) obj);
            }
        }) == 1, "Missing target_globals entry", new Object[0]);
    }

    @Override // defpackage.sxf
    public long getHighestListenSequenceNumber() {
        return this.d;
    }

    @Override // defpackage.sxf
    public int getHighestTargetId() {
        return this.c;
    }

    @Override // defpackage.sxf
    public v7f getLastRemoteSnapshotVersion() {
        return this.e;
    }

    @Override // defpackage.sxf
    public cm7<fb4> getMatchingKeysForTargetId(int i) {
        final b bVar = new b();
        this.a.t("SELECT path FROM target_documents WHERE target_id = ?").b(Integer.valueOf(i)).e(new ru2() { // from class: q1e
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                t1e.lambda$getMatchingKeysForTargetId$4(bVar, (Cursor) obj);
            }
        });
        return bVar.a;
    }

    @Override // defpackage.sxf
    public long getTargetCount() {
        return this.f;
    }

    @Override // defpackage.sxf
    @l1b
    public wxf getTargetData(final lxf lxfVar) {
        String canonicalId = lxfVar.getCanonicalId();
        final c cVar = new c();
        this.a.t("SELECT target_proto FROM targets WHERE canonical_id = ?").b(canonicalId).e(new ru2() { // from class: s1e
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                this.a.lambda$getTargetData$3(lxfVar, cVar, (Cursor) obj);
            }
        });
        return cVar.a;
    }

    @Override // defpackage.sxf
    public void removeMatchingKeys(cm7<fb4> cm7Var, int i) {
        SQLiteStatement sQLiteStatementS = this.a.s("DELETE FROM target_documents WHERE target_id = ? AND path = ?");
        tzd referenceDelegate = this.a.getReferenceDelegate();
        for (fb4 fb4Var : cm7Var) {
            this.a.o(sQLiteStatementS, Integer.valueOf(i), bt4.c(fb4Var.getPath()));
            referenceDelegate.removeReference(fb4Var);
        }
    }

    @Override // defpackage.sxf
    public void removeMatchingKeysForTargetId(int i) {
        this.a.p("DELETE FROM target_documents WHERE target_id = ?", Integer.valueOf(i));
    }

    @Override // defpackage.sxf
    public void removeTargetData(wxf wxfVar) {
        removeTarget(wxfVar.getTargetId());
        writeMetadata();
    }

    @Override // defpackage.sxf
    public void setLastRemoteSnapshotVersion(v7f v7fVar) {
        this.e = v7fVar;
        writeMetadata();
    }

    @Override // defpackage.sxf
    public void updateTargetData(wxf wxfVar) {
        saveTargetData(wxfVar);
        if (updateMetadata(wxfVar)) {
            writeMetadata();
        }
    }
}
