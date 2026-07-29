package defpackage;

import java.io.Closeable;

/* JADX INFO: loaded from: classes4.dex */
@ayh
public interface ky4 extends Closeable {
    int cleanUp();

    long getNextCallTime(mqg mqgVar);

    boolean hasPendingEventsFor(mqg mqgVar);

    Iterable<mqg> loadActiveContexts();

    Iterable<h9c> loadBatch(mqg mqgVar);

    @l1b
    h9c persist(mqg mqgVar, ux4 ux4Var);

    void recordFailure(Iterable<h9c> iterable);

    void recordNextCallTime(mqg mqgVar, long j);

    void recordSuccess(Iterable<h9c> iterable);
}
