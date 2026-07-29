package defpackage;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes5.dex */
public interface jc9 {
    void forEachOrphanedDocumentSequenceNumber(ru2<Long> ru2Var);

    void forEachTarget(ru2<wxf> ru2Var);

    long getByteSize();

    nc9 getGarbageCollector();

    long getSequenceNumberCount();

    int removeOrphanedDocuments(long j);

    int removeTargets(long j, SparseArray<?> sparseArray);
}
