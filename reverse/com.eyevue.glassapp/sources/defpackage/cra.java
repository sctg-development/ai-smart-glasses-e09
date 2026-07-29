package defpackage;

import com.google.firebase.Timestamp;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface cra {
    void acknowledgeBatch(xqa xqaVar, ui1 ui1Var);

    xqa addMutationBatch(Timestamp timestamp, List<wqa> list, List<wqa> list2);

    List<xqa> getAllMutationBatches();

    List<xqa> getAllMutationBatchesAffectingDocumentKey(fb4 fb4Var);

    List<xqa> getAllMutationBatchesAffectingDocumentKeys(Iterable<fb4> iterable);

    List<xqa> getAllMutationBatchesAffectingQuery(d3d d3dVar);

    int getHighestUnacknowledgedBatchId();

    ui1 getLastStreamToken();

    @l1b
    xqa getNextMutationBatchAfterBatchId(int i);

    boolean isEmpty();

    @l1b
    xqa lookupMutationBatch(int i);

    void performConsistencyCheck();

    void removeMutationBatch(xqa xqaVar);

    void setLastStreamToken(ui1 ui1Var);

    void start();
}
