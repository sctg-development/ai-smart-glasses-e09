package defpackage;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class wsf implements ugd.c {
    public static final String o = "wsf";
    public final j19 a;
    public final ugd b;
    public final int e;
    public c7h m;
    public c n;
    public final Map<d3d, h4d> c = new HashMap();
    public final Map<Integer, List<d3d>> d = new HashMap();
    public final LinkedHashSet<fb4> f = new LinkedHashSet<>();
    public final Map<fb4, Integer> g = new HashMap();
    public final Map<Integer, b> h = new HashMap();
    public final odd i = new odd();
    public final Map<c7h, Map<Integer, TaskCompletionSource<Void>>> j = new HashMap();
    public final ayf l = ayf.forSyncEngine();
    public final Map<Integer, List<TaskCompletionSource<Void>>> k = new HashMap();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[vs8.a.values().length];
            a = iArr;
            try {
                iArr[vs8.a.ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[vs8.a.REMOVED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class b {
        public final fb4 a;
        public boolean b;

        public b(fb4 fb4Var) {
            this.a = fb4Var;
        }
    }

    public interface c {
        void handleOnlineStateChange(job jobVar);

        void onError(d3d d3dVar, fhf fhfVar);

        void onViewSnapshots(List<sih> list);
    }

    public wsf(j19 j19Var, ugd ugdVar, c7h c7hVar, int i) {
        this.a = j19Var;
        this.b = ugdVar;
        this.e = i;
        this.m = c7hVar;
    }

    private void addUserCallback(int i, TaskCompletionSource<Void> taskCompletionSource) {
        Map<Integer, TaskCompletionSource<Void>> map = this.j.get(this.m);
        if (map == null) {
            map = new HashMap<>();
            this.j.put(this.m, map);
        }
        map.put(Integer.valueOf(i), taskCompletionSource);
    }

    private void assertCallback(String str) {
        n80.hardAssert(this.n != null, "Trying to call %s before setting callback", str);
    }

    private void emitNewSnapsAndNotifyLocalStore(tl7<fb4, sa4> tl7Var, @l1b kgd kgdVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<Map.Entry<d3d, h4d>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            h4d value = it.next().getValue();
            nfh view = value.getView();
            nfh.b bVarComputeDocChanges = view.computeDocChanges(tl7Var);
            boolean z = false;
            if (bVarComputeDocChanges.needsRefill()) {
                bVarComputeDocChanges = view.computeDocChanges(this.a.executeQuery(value.getQuery(), false).getDocuments(), bVarComputeDocChanges);
            }
            uxf uxfVar = kgdVar == null ? null : kgdVar.getTargetChanges().get(Integer.valueOf(value.getTargetId()));
            if (kgdVar != null && kgdVar.getTargetMismatches().get(Integer.valueOf(value.getTargetId())) != null) {
                z = true;
            }
            tfh tfhVarApplyChanges = value.getView().applyChanges(bVarComputeDocChanges, uxfVar, z);
            updateTrackedLimboDocuments(tfhVarApplyChanges.getLimboChanges(), value.getTargetId());
            if (tfhVarApplyChanges.getSnapshot() != null) {
                arrayList.add(tfhVarApplyChanges.getSnapshot());
                arrayList2.add(o19.fromViewSnapshot(value.getTargetId(), tfhVarApplyChanges.getSnapshot()));
            }
        }
        this.n.onViewSnapshots(arrayList);
        this.a.notifyLocalViewChanges(arrayList2);
    }

    private boolean errorIsInteresting(fhf fhfVar) {
        fhf.b code = fhfVar.getCode();
        return (code == fhf.b.FAILED_PRECONDITION && (fhfVar.getDescription() != null ? fhfVar.getDescription() : "").contains("requires an index")) || code == fhf.b.PERMISSION_DENIED;
    }

    private void failOutstandingPendingWritesAwaitingTasks() {
        Iterator<Map.Entry<Integer, List<TaskCompletionSource<Void>>>> it = this.k.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<TaskCompletionSource<Void>> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                it2.next().setException(new f("'waitForPendingWrites' task is cancelled due to User change.", f.a.CANCELLED));
            }
        }
        this.k.clear();
    }

    private sih initializeViewAndComputeSnapshot(d3d d3dVar, int i, ui1 ui1Var) {
        g4d g4dVarExecuteQuery = this.a.executeQuery(d3dVar, true);
        sih.a syncState = sih.a.NONE;
        if (this.d.get(Integer.valueOf(i)) != null) {
            syncState = this.c.get(this.d.get(Integer.valueOf(i)).get(0)).getView().getSyncState();
        }
        uxf uxfVarCreateSynthesizedTargetChangeForCurrentChange = uxf.createSynthesizedTargetChangeForCurrentChange(syncState == sih.a.SYNCED, ui1Var);
        nfh nfhVar = new nfh(d3dVar, g4dVarExecuteQuery.getRemoteKeys());
        tfh tfhVarApplyChanges = nfhVar.applyChanges(nfhVar.computeDocChanges(g4dVarExecuteQuery.getDocuments()), uxfVarCreateSynthesizedTargetChangeForCurrentChange);
        updateTrackedLimboDocuments(tfhVarApplyChanges.getLimboChanges(), i);
        this.c.put(d3dVar, new h4d(d3dVar, i, nfhVar));
        if (!this.d.containsKey(Integer.valueOf(i))) {
            this.d.put(Integer.valueOf(i), new ArrayList(1));
        }
        this.d.get(Integer.valueOf(i)).add(d3dVar);
        return tfhVarApplyChanges.getSnapshot();
    }

    private void logErrorIfInteresting(fhf fhfVar, String str, Object... objArr) {
        if (errorIsInteresting(fhfVar)) {
            x59.warn("Firestore", "%s: %s", String.format(str, objArr), fhfVar);
        }
    }

    private void notifyUser(int i, @l1b fhf fhfVar) {
        Integer numValueOf;
        TaskCompletionSource<Void> taskCompletionSource;
        Map<Integer, TaskCompletionSource<Void>> map = this.j.get(this.m);
        if (map == null || (taskCompletionSource = map.get((numValueOf = Integer.valueOf(i)))) == null) {
            return;
        }
        if (fhfVar != null) {
            taskCompletionSource.setException(v8h.exceptionFromStatus(fhfVar));
        } else {
            taskCompletionSource.setResult(null);
        }
        map.remove(numValueOf);
    }

    private void pumpEnqueuedLimboResolutions() {
        while (!this.f.isEmpty() && this.g.size() < this.e) {
            Iterator<fb4> it = this.f.iterator();
            fb4 next = it.next();
            it.remove();
            int iNextId = this.l.nextId();
            this.h.put(Integer.valueOf(iNextId), new b(next));
            this.g.put(next, Integer.valueOf(iNextId));
            this.b.listen(new wxf(d3d.atPath(next.getPath()).toTarget(), iNextId, -1L, f4d.LIMBO_RESOLUTION));
        }
    }

    private void removeAndCleanupTarget(int i, fhf fhfVar) {
        for (d3d d3dVar : this.d.get(Integer.valueOf(i))) {
            this.c.remove(d3dVar);
            if (!fhfVar.isOk()) {
                this.n.onError(d3dVar, fhfVar);
                logErrorIfInteresting(fhfVar, "Listen for %s failed", d3dVar);
            }
        }
        this.d.remove(Integer.valueOf(i));
        cm7<fb4> cm7VarReferencesForId = this.i.referencesForId(i);
        this.i.removeReferencesForId(i);
        for (fb4 fb4Var : cm7VarReferencesForId) {
            if (!this.i.containsKey(fb4Var)) {
                removeLimboTarget(fb4Var);
            }
        }
    }

    private void removeLimboTarget(fb4 fb4Var) {
        this.f.remove(fb4Var);
        Integer num = this.g.get(fb4Var);
        if (num != null) {
            this.b.stopListening(num.intValue());
            this.g.remove(fb4Var);
            this.h.remove(num);
            pumpEnqueuedLimboResolutions();
        }
    }

    private void resolvePendingWriteTasks(int i) {
        if (this.k.containsKey(Integer.valueOf(i))) {
            Iterator<TaskCompletionSource<Void>> it = this.k.get(Integer.valueOf(i)).iterator();
            while (it.hasNext()) {
                it.next().setResult(null);
            }
            this.k.remove(Integer.valueOf(i));
        }
    }

    private void trackLimboChange(vs8 vs8Var) {
        fb4 key = vs8Var.getKey();
        if (this.g.containsKey(key) || this.f.contains(key)) {
            return;
        }
        x59.debug(o, "New document in limbo: %s", key);
        this.f.add(key);
        pumpEnqueuedLimboResolutions();
    }

    private void updateTrackedLimboDocuments(List<vs8> list, int i) {
        for (vs8 vs8Var : list) {
            int i2 = a.a[vs8Var.getType().ordinal()];
            if (i2 == 1) {
                this.i.addReference(vs8Var.getKey(), i);
                trackLimboChange(vs8Var);
            } else {
                if (i2 != 2) {
                    throw n80.fail("Unknown limbo change type: %s", vs8Var.getType());
                }
                x59.debug(o, "Document no longer in limbo: %s", vs8Var.getKey());
                fb4 key = vs8Var.getKey();
                this.i.removeReference(key, i);
                if (!this.i.containsKey(key)) {
                    removeLimboTarget(key);
                }
            }
        }
    }

    public void a(d3d d3dVar, boolean z) {
        assertCallback("stopListening");
        h4d h4dVar = this.c.get(d3dVar);
        n80.hardAssert(h4dVar != null, "Trying to stop listening to a query not found", new Object[0]);
        this.c.remove(d3dVar);
        int targetId = h4dVar.getTargetId();
        List<d3d> list = this.d.get(Integer.valueOf(targetId));
        list.remove(d3dVar);
        if (list.isEmpty()) {
            this.a.releaseTarget(targetId);
            if (z) {
                this.b.stopListening(targetId);
            }
            removeAndCleanupTarget(targetId, fhf.e);
        }
    }

    public void b(d3d d3dVar) {
        assertCallback("stopListeningToRemoteStore");
        h4d h4dVar = this.c.get(d3dVar);
        n80.hardAssert(h4dVar != null, "Trying to stop listening to a query not found", new Object[0]);
        int targetId = h4dVar.getTargetId();
        List<d3d> list = this.d.get(Integer.valueOf(targetId));
        list.remove(d3dVar);
        if (list.isEmpty()) {
            this.b.stopListening(targetId);
        }
    }

    @mkh
    public Map<fb4, Integer> getActiveLimboDocumentResolutions() {
        return new HashMap(this.g);
    }

    @mkh
    public List<fb4> getEnqueuedLimboDocumentResolutions() {
        return new ArrayList(this.f);
    }

    @Override // ugd.c
    public cm7<fb4> getRemoteKeysForTarget(int i) {
        b bVar = this.h.get(Integer.valueOf(i));
        if (bVar != null && bVar.b) {
            return fb4.emptyKeySet().insert(bVar.a);
        }
        cm7<fb4> cm7VarEmptyKeySet = fb4.emptyKeySet();
        if (this.d.containsKey(Integer.valueOf(i))) {
            for (d3d d3dVar : this.d.get(Integer.valueOf(i))) {
                if (this.c.containsKey(d3dVar)) {
                    cm7VarEmptyKeySet = cm7VarEmptyKeySet.unionWith(this.c.get(d3dVar).getView().c());
                }
            }
        }
        return cm7VarEmptyKeySet;
    }

    public void handleCredentialChange(c7h c7hVar) {
        boolean zEquals = this.m.equals(c7hVar);
        this.m = c7hVar;
        if (!zEquals) {
            failOutstandingPendingWritesAwaitingTasks();
            emitNewSnapsAndNotifyLocalStore(this.a.handleUserChange(c7hVar), null);
        }
        this.b.handleCredentialChange();
    }

    @Override // ugd.c
    public void handleOnlineStateChange(job jobVar) {
        assertCallback("handleOnlineStateChange");
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<d3d, h4d>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            tfh tfhVarApplyOnlineStateChange = it.next().getValue().getView().applyOnlineStateChange(jobVar);
            n80.hardAssert(tfhVarApplyOnlineStateChange.getLimboChanges().isEmpty(), "OnlineState should not affect limbo documents.", new Object[0]);
            if (tfhVarApplyOnlineStateChange.getSnapshot() != null) {
                arrayList.add(tfhVarApplyOnlineStateChange.getSnapshot());
            }
        }
        this.n.onViewSnapshots(arrayList);
        this.n.handleOnlineStateChange(jobVar);
    }

    @Override // ugd.c
    public void handleRejectedListen(int i, fhf fhfVar) {
        assertCallback("handleRejectedListen");
        b bVar = this.h.get(Integer.valueOf(i));
        fb4 fb4Var = bVar != null ? bVar.a : null;
        if (fb4Var == null) {
            this.a.releaseTarget(i);
            removeAndCleanupTarget(i, fhfVar);
            return;
        }
        this.g.remove(fb4Var);
        this.h.remove(Integer.valueOf(i));
        pumpEnqueuedLimboResolutions();
        v7f v7fVar = v7f.b;
        handleRemoteEvent(new kgd(v7fVar, Collections.emptyMap(), Collections.emptyMap(), Collections.singletonMap(fb4Var, doa.newNoDocument(fb4Var, v7fVar)), Collections.singleton(fb4Var)));
    }

    @Override // ugd.c
    public void handleRejectedWrite(int i, fhf fhfVar) {
        assertCallback("handleRejectedWrite");
        tl7<fb4, sa4> tl7VarRejectBatch = this.a.rejectBatch(i);
        if (!tl7VarRejectBatch.isEmpty()) {
            logErrorIfInteresting(fhfVar, "Write failed at %s", tl7VarRejectBatch.getMinKey().getPath());
        }
        notifyUser(i, fhfVar);
        resolvePendingWriteTasks(i);
        emitNewSnapsAndNotifyLocalStore(tl7VarRejectBatch, null);
    }

    @Override // ugd.c
    public void handleRemoteEvent(kgd kgdVar) {
        assertCallback("handleRemoteEvent");
        for (Map.Entry<Integer, uxf> entry : kgdVar.getTargetChanges().entrySet()) {
            Integer key = entry.getKey();
            uxf value = entry.getValue();
            b bVar = this.h.get(key);
            if (bVar != null) {
                n80.hardAssert((value.getAddedDocuments().size() + value.getModifiedDocuments().size()) + value.getRemovedDocuments().size() <= 1, "Limbo resolution for single document contains multiple changes.", new Object[0]);
                if (value.getAddedDocuments().size() > 0) {
                    bVar.b = true;
                } else if (value.getModifiedDocuments().size() > 0) {
                    n80.hardAssert(bVar.b, "Received change for limbo target document without add.", new Object[0]);
                } else if (value.getRemovedDocuments().size() > 0) {
                    n80.hardAssert(bVar.b, "Received remove for limbo target document without add.", new Object[0]);
                    bVar.b = false;
                }
            }
        }
        emitNewSnapsAndNotifyLocalStore(this.a.applyRemoteEvent(kgdVar), kgdVar);
    }

    @Override // ugd.c
    public void handleSuccessfulWrite(yqa yqaVar) {
        assertCallback("handleSuccessfulWrite");
        notifyUser(yqaVar.getBatch().getBatchId(), null);
        resolvePendingWriteTasks(yqaVar.getBatch().getBatchId());
        emitNewSnapsAndNotifyLocalStore(this.a.acknowledgeBatch(yqaVar), null);
    }

    public int listen(d3d d3dVar, boolean z) {
        assertCallback("listen");
        n80.hardAssert(!this.c.containsKey(d3dVar), "We already listen to query: %s", d3dVar);
        wxf wxfVarAllocateTarget = this.a.allocateTarget(d3dVar.toTarget());
        this.n.onViewSnapshots(Collections.singletonList(initializeViewAndComputeSnapshot(d3dVar, wxfVarAllocateTarget.getTargetId(), wxfVarAllocateTarget.getResumeToken())));
        if (z) {
            this.b.listen(wxfVarAllocateTarget);
        }
        return wxfVarAllocateTarget.getTargetId();
    }

    public void listenToRemoteStore(d3d d3dVar) {
        assertCallback("listenToRemoteStore");
        n80.hardAssert(this.c.containsKey(d3dVar), "This is the first listen to query: %s", d3dVar);
        this.b.listen(this.a.allocateTarget(d3dVar.toTarget()));
    }

    public void loadBundle(lg1 lg1Var, cz8 cz8Var) {
        try {
            try {
                ig1 bundleMetadata = lg1Var.getBundleMetadata();
                if (this.a.hasNewerBundle(bundleMetadata)) {
                    cz8Var.setResult(dz8.forSuccess(bundleMetadata));
                    try {
                        lg1Var.close();
                        return;
                    } catch (IOException e) {
                        x59.warn("SyncEngine", "Exception while closing bundle", e);
                        return;
                    }
                }
                cz8Var.updateProgress(dz8.forInitial(bundleMetadata));
                gg1 gg1Var = new gg1(this.a, bundleMetadata);
                long j = 0;
                while (true) {
                    bg1 nextElement = lg1Var.getNextElement();
                    if (nextElement == null) {
                        emitNewSnapsAndNotifyLocalStore(gg1Var.applyChanges(), null);
                        this.a.saveBundle(bundleMetadata);
                        cz8Var.setResult(dz8.forSuccess(bundleMetadata));
                        try {
                            lg1Var.close();
                            return;
                        } catch (IOException e2) {
                            x59.warn("SyncEngine", "Exception while closing bundle", e2);
                            return;
                        }
                    }
                    long bytesRead = lg1Var.getBytesRead();
                    dz8 dz8VarAddElement = gg1Var.addElement(nextElement, bytesRead - j);
                    if (dz8VarAddElement != null) {
                        cz8Var.updateProgress(dz8VarAddElement);
                    }
                    j = bytesRead;
                }
            } catch (Exception e3) {
                x59.warn("Firestore", "Loading bundle failed : %s", e3);
                cz8Var.setException(new f("Bundle failed to load", f.a.INVALID_ARGUMENT, e3));
                try {
                    lg1Var.close();
                } catch (IOException e4) {
                    x59.warn("SyncEngine", "Exception while closing bundle", e4);
                }
            }
        } catch (Throwable th) {
            try {
                lg1Var.close();
            } catch (IOException e5) {
                x59.warn("SyncEngine", "Exception while closing bundle", e5);
            }
            throw th;
        }
    }

    public void registerPendingWritesTask(TaskCompletionSource<Void> taskCompletionSource) {
        if (!this.b.canUseNetwork()) {
            x59.debug(o, "The network is disabled. The task returned by 'awaitPendingWrites()' will not complete until the network is enabled.", new Object[0]);
        }
        int highestUnacknowledgedBatchId = this.a.getHighestUnacknowledgedBatchId();
        if (highestUnacknowledgedBatchId == -1) {
            taskCompletionSource.setResult(null);
            return;
        }
        if (!this.k.containsKey(Integer.valueOf(highestUnacknowledgedBatchId))) {
            this.k.put(Integer.valueOf(highestUnacknowledgedBatchId), new ArrayList());
        }
        this.k.get(Integer.valueOf(highestUnacknowledgedBatchId)).add(taskCompletionSource);
    }

    public Task<Map<String, fah>> runAggregateQuery(d3d d3dVar, List<com.google.firebase.firestore.a> list) {
        return this.b.runAggregateQuery(d3dVar, list);
    }

    public void setCallback(c cVar) {
        this.n = cVar;
    }

    public <TResult> Task<TResult> transaction(ba0 ba0Var, rmg rmgVar, fn6<mmg, Task<TResult>> fn6Var) {
        return new xmg(ba0Var, this.b, rmgVar, fn6Var).run();
    }

    public void writeMutations(List<wqa> list, TaskCompletionSource<Void> taskCompletionSource) {
        assertCallback("writeMutations");
        d09 d09VarWriteLocally = this.a.writeLocally(list);
        addUserCallback(d09VarWriteLocally.getBatchId(), taskCompletionSource);
        emitNewSnapsAndNotifyLocalStore(d09VarWriteLocally.getDocuments(), null);
        this.b.fillWritePipeline();
    }
}
