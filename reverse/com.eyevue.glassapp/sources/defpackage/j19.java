package defpackage;

import android.util.SparseArray;
import com.google.firebase.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class j19 implements wf1 {
    public static final long o = TimeUnit.MINUTES.toSeconds(5);
    public final k9c a;
    public jv6 b;
    public qn7 c;
    public cra d;
    public jb4 e;
    public final igd f;
    public e09 g;
    public final g3d h;
    public final odd i;
    public final sxf j;
    public final vf1 k;
    public final SparseArray<wxf> l;
    public final Map<lxf, Integer> m;
    public final ayf n;

    public static class b {
        public wxf a;
        public int b;

        private b() {
        }
    }

    public static class c {
        public final Map<fb4, doa> a;
        public final Set<fb4> b;

        private c(Map<fb4, doa> map, Set<fb4> set) {
            this.a = map;
            this.b = set;
        }
    }

    public j19(k9c k9cVar, g3d g3dVar, c7h c7hVar) {
        n80.hardAssert(k9cVar.isStarted(), "LocalStore was passed an unstarted persistence implementation", new Object[0]);
        this.a = k9cVar;
        this.h = g3dVar;
        this.b = k9cVar.c();
        sxf sxfVarH = k9cVar.h();
        this.j = sxfVarH;
        this.k = k9cVar.a();
        this.n = ayf.forTargetCache(sxfVarH.getHighestTargetId());
        this.f = k9cVar.g();
        odd oddVar = new odd();
        this.i = oddVar;
        this.l = new SparseArray<>();
        this.m = new HashMap();
        k9cVar.getReferenceDelegate().setInMemoryPins(oddVar);
        initializeUserComponents(c7hVar);
    }

    private void applyWriteToRemoteDocuments(yqa yqaVar) {
        xqa batch = yqaVar.getBatch();
        for (fb4 fb4Var : batch.getKeys()) {
            doa doaVar = this.f.get(fb4Var);
            v7f v7fVar = yqaVar.getDocVersions().get(fb4Var);
            n80.hardAssert(v7fVar != null, "docVersions should contain every doc in the write.", new Object[0]);
            if (doaVar.getVersion().compareTo(v7fVar) < 0) {
                batch.applyToRemoteDocument(doaVar, yqaVar);
                if (doaVar.isValidDocument()) {
                    this.f.add(doaVar, yqaVar.getCommitVersion());
                }
            }
        }
        this.d.removeMutationBatch(batch);
    }

    @kya
    private Set<fb4> getKeysWithTransformResults(yqa yqaVar) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < yqaVar.getMutationResults().size(); i++) {
            if (!yqaVar.getMutationResults().get(i).getTransformResults().isEmpty()) {
                hashSet.add(yqaVar.getBatch().getMutations().get(i).getKey());
            }
        }
        return hashSet;
    }

    private void initializeUserComponents(c7h c7hVar) {
        qn7 qn7VarD = this.a.d(c7hVar);
        this.c = qn7VarD;
        this.d = this.a.e(c7hVar, qn7VarD);
        jb4 jb4VarB = this.a.b(c7hVar);
        this.e = jb4VarB;
        this.g = new e09(this.f, this.d, jb4VarB, this.c);
        this.f.setIndexManager(this.c);
        this.h.initialize(this.g, this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ tl7 lambda$acknowledgeBatch$3(yqa yqaVar) {
        xqa batch = yqaVar.getBatch();
        this.d.acknowledgeBatch(batch, yqaVar.getStreamToken());
        applyWriteToRemoteDocuments(yqaVar);
        this.d.performConsistencyCheck();
        this.e.removeOverlaysForBatchId(yqaVar.getBatch().getBatchId());
        this.g.k(getKeysWithTransformResults(yqaVar));
        return this.g.c(batch.getKeys());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$allocateTarget$8(b bVar, lxf lxfVar) {
        int iNextId = this.n.nextId();
        bVar.b = iNextId;
        wxf wxfVar = new wxf(lxfVar, iNextId, this.a.getReferenceDelegate().getCurrentSequenceNumber(), f4d.LISTEN);
        bVar.a = wxfVar;
        this.j.addTargetData(wxfVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ tl7 lambda$applyBundledDocuments$11(tl7 tl7Var, wxf wxfVar) {
        cm7<fb4> cm7VarEmptyKeySet = fb4.emptyKeySet();
        HashMap map = new HashMap();
        Iterator it = tl7Var.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            fb4 fb4Var = (fb4) entry.getKey();
            doa doaVar = (doa) entry.getValue();
            if (doaVar.isFoundDocument()) {
                cm7VarEmptyKeySet = cm7VarEmptyKeySet.insert(fb4Var);
            }
            map.put(fb4Var, doaVar);
        }
        this.j.removeMatchingKeysForTargetId(wxfVar.getTargetId());
        this.j.addMatchingKeys(cm7VarEmptyKeySet, wxfVar.getTargetId());
        c cVarPopulateDocumentChanges = populateDocumentChanges(map);
        return this.g.f(cVarPopulateDocumentChanges.a, cVarPopulateDocumentChanges.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ tl7 lambda$applyRemoteEvent$6(kgd kgdVar, v7f v7fVar) {
        Map<Integer, uxf> targetChanges = kgdVar.getTargetChanges();
        long currentSequenceNumber = this.a.getReferenceDelegate().getCurrentSequenceNumber();
        for (Map.Entry<Integer, uxf> entry : targetChanges.entrySet()) {
            Integer key = entry.getKey();
            int iIntValue = key.intValue();
            uxf value = entry.getValue();
            wxf wxfVar = this.l.get(iIntValue);
            if (wxfVar != null) {
                this.j.removeMatchingKeys(value.getRemovedDocuments(), iIntValue);
                this.j.addMatchingKeys(value.getAddedDocuments(), iIntValue);
                wxf wxfVarWithSequenceNumber = wxfVar.withSequenceNumber(currentSequenceNumber);
                if (kgdVar.getTargetMismatches().containsKey(key)) {
                    ui1 ui1Var = ui1.e;
                    v7f v7fVar2 = v7f.b;
                    wxfVarWithSequenceNumber = wxfVarWithSequenceNumber.withResumeToken(ui1Var, v7fVar2).withLastLimboFreeSnapshotVersion(v7fVar2);
                } else if (!value.getResumeToken().isEmpty()) {
                    wxfVarWithSequenceNumber = wxfVarWithSequenceNumber.withResumeToken(value.getResumeToken(), kgdVar.getSnapshotVersion());
                }
                this.l.put(iIntValue, wxfVarWithSequenceNumber);
                if (shouldPersistTargetData(wxfVar, wxfVarWithSequenceNumber, value)) {
                    this.j.updateTargetData(wxfVarWithSequenceNumber);
                }
            }
        }
        Map<fb4, doa> documentUpdates = kgdVar.getDocumentUpdates();
        Set<fb4> resolvedLimboDocuments = kgdVar.getResolvedLimboDocuments();
        for (fb4 fb4Var : documentUpdates.keySet()) {
            if (resolvedLimboDocuments.contains(fb4Var)) {
                this.a.getReferenceDelegate().updateLimboDocument(fb4Var);
            }
        }
        c cVarPopulateDocumentChanges = populateDocumentChanges(documentUpdates);
        Map<fb4, doa> map = cVarPopulateDocumentChanges.a;
        v7f lastRemoteSnapshotVersion = this.j.getLastRemoteSnapshotVersion();
        if (!v7fVar.equals(v7f.b)) {
            n80.hardAssert(v7fVar.compareTo(lastRemoteSnapshotVersion) >= 0, "Watch stream reverted to previous snapshot?? (%s < %s)", v7fVar, lastRemoteSnapshotVersion);
            this.j.setLastRemoteSnapshotVersion(v7fVar);
        }
        return this.g.f(map, cVarPopulateDocumentChanges.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ nc9.c lambda$collectGarbage$18(nc9 nc9Var) {
        return nc9Var.f(this.l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$configureFieldIndexes$15(List list) {
        Collection<kg5> fieldIndexes = this.c.getFieldIndexes();
        Comparator<kg5> comparator = kg5.e;
        final qn7 qn7Var = this.c;
        Objects.requireNonNull(qn7Var);
        ru2 ru2Var = new ru2() { // from class: o09
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                qn7Var.addFieldIndex((kg5) obj);
            }
        };
        final qn7 qn7Var2 = this.c;
        Objects.requireNonNull(qn7Var2);
        v8h.diffCollections(fieldIndexes, list, comparator, ru2Var, new ru2() { // from class: z09
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                qn7Var2.deleteFieldIndex((kg5) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteAllFieldIndexes$16() {
        this.c.deleteAllFieldIndexes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Collection lambda$getFieldIndexes$14() {
        return this.c.getFieldIndexes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ksa lambda$getNamedQuery$13(String str) {
        return this.k.getNamedQuery(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$hasNewerBundle$9(ig1 ig1Var) {
        ig1 bundleMetadata = this.k.getBundleMetadata(ig1Var.getBundleId());
        return Boolean.valueOf(bundleMetadata != null && bundleMetadata.getCreateTime().compareTo(ig1Var.getCreateTime()) >= 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyLocalViewChanges$7(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            o19 o19Var = (o19) it.next();
            int targetId = o19Var.getTargetId();
            this.i.addReferences(o19Var.getAdded(), targetId);
            cm7<fb4> removed = o19Var.getRemoved();
            Iterator<fb4> it2 = removed.iterator();
            while (it2.hasNext()) {
                this.a.getReferenceDelegate().removeReference(it2.next());
            }
            this.i.removeReferences(removed, targetId);
            if (!o19Var.isFromCache()) {
                wxf wxfVar = this.l.get(targetId);
                n80.hardAssert(wxfVar != null, "Can't set limbo-free snapshot version for unknown target: %s", Integer.valueOf(targetId));
                wxf wxfVarWithLastLimboFreeSnapshotVersion = wxfVar.withLastLimboFreeSnapshotVersion(wxfVar.getSnapshotVersion());
                this.l.put(targetId, wxfVarWithLastLimboFreeSnapshotVersion);
                if (shouldPersistTargetData(wxfVar, wxfVarWithLastLimboFreeSnapshotVersion, null)) {
                    this.j.updateTargetData(wxfVarWithLastLimboFreeSnapshotVersion);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ tl7 lambda$rejectBatch$4(int i) {
        xqa xqaVarLookupMutationBatch = this.d.lookupMutationBatch(i);
        n80.hardAssert(xqaVarLookupMutationBatch != null, "Attempt to reject nonexistent batch!", new Object[0]);
        this.d.removeMutationBatch(xqaVarLookupMutationBatch);
        this.d.performConsistencyCheck();
        this.e.removeOverlaysForBatchId(i);
        this.g.k(xqaVarLookupMutationBatch.getKeys());
        return this.g.c(xqaVarLookupMutationBatch.getKeys());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseTarget$17(int i) {
        wxf wxfVar = this.l.get(i);
        n80.hardAssert(wxfVar != null, "Tried to release nonexistent target: %s", Integer.valueOf(i));
        Iterator<fb4> it = this.i.removeReferencesForId(i).iterator();
        while (it.hasNext()) {
            this.a.getReferenceDelegate().removeReference(it.next());
        }
        this.a.getReferenceDelegate().removeTarget(wxfVar);
        this.l.remove(i);
        this.m.remove(wxfVar.getTarget());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveBundle$10(ig1 ig1Var) {
        this.k.saveBundleMetadata(ig1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveNamedQuery$12(ksa ksaVar, wxf wxfVar, int i, cm7 cm7Var) {
        if (ksaVar.getReadTime().compareTo(wxfVar.getSnapshotVersion()) > 0) {
            wxf wxfVarWithResumeToken = wxfVar.withResumeToken(ui1.e, ksaVar.getReadTime());
            this.l.append(i, wxfVarWithResumeToken);
            this.j.updateTargetData(wxfVarWithResumeToken);
            this.j.removeMatchingKeysForTargetId(i);
            this.j.addMatchingKeys(cm7Var, i);
        }
        this.k.saveNamedQuery(ksaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setLastStreamToken$5(ui1 ui1Var) {
        this.d.setLastStreamToken(ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startIndexManager$0() {
        this.c.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startMutationQueue$1() {
        this.d.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ d09 lambda$writeLocally$2(Set set, List list, Timestamp timestamp) {
        Map<fb4, doa> all = this.f.getAll(set);
        HashSet hashSet = new HashSet();
        for (Map.Entry<fb4, doa> entry : all.entrySet()) {
            if (!entry.getValue().isValidDocument()) {
                hashSet.add(entry.getKey());
            }
        }
        Map<fb4, xsb> mapI = this.g.i(all);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wqa wqaVar = (wqa) it.next();
            t3b t3bVarExtractTransformBaseValue = wqaVar.extractTransformBaseValue(mapI.get(wqaVar.getKey()).getDocument());
            if (t3bVarExtractTransformBaseValue != null) {
                arrayList.add(new v1c(wqaVar.getKey(), t3bVarExtractTransformBaseValue, t3bVarExtractTransformBaseValue.getFieldMask(), tpc.exists(true)));
            }
        }
        xqa xqaVarAddMutationBatch = this.d.addMutationBatch(timestamp, arrayList, list);
        this.e.saveOverlays(xqaVarAddMutationBatch.getBatchId(), xqaVarAddMutationBatch.applyToLocalDocumentSet(mapI, hashSet));
        return d09.fromOverlayedDocuments(xqaVarAddMutationBatch.getBatchId(), mapI);
    }

    private static lxf newUmbrellaTarget(String str) {
        return d3d.atPath(iod.fromString("__bundle__/docs/" + str)).toTarget();
    }

    private c populateDocumentChanges(Map<fb4, doa> map) {
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Map<fb4, doa> all = this.f.getAll(map.keySet());
        for (Map.Entry<fb4, doa> entry : map.entrySet()) {
            fb4 key = entry.getKey();
            doa value = entry.getValue();
            doa doaVar = all.get(key);
            if (value.isFoundDocument() != doaVar.isFoundDocument()) {
                hashSet.add(key);
            }
            if (value.isNoDocument() && value.getVersion().equals(v7f.b)) {
                arrayList.add(value.getKey());
                map2.put(key, value);
            } else if (!doaVar.isValidDocument() || value.getVersion().compareTo(doaVar.getVersion()) > 0 || (value.getVersion().compareTo(doaVar.getVersion()) == 0 && doaVar.hasPendingWrites())) {
                n80.hardAssert(!v7f.b.equals(value.getReadTime()), "Cannot add a document when the remote version is zero", new Object[0]);
                this.f.add(value, value.getReadTime());
                map2.put(key, value);
            } else {
                x59.debug("LocalStore", "Ignoring outdated watch update for %s.Current version: %s  Watch version: %s", key, doaVar.getVersion(), value.getVersion());
            }
        }
        this.f.removeAll(arrayList);
        return new c(map2, hashSet);
    }

    private static boolean shouldPersistTargetData(wxf wxfVar, wxf wxfVar2, @l1b uxf uxfVar) {
        if (wxfVar.getResumeToken().isEmpty()) {
            return true;
        }
        long seconds = wxfVar2.getSnapshotVersion().getTimestamp().getSeconds() - wxfVar.getSnapshotVersion().getTimestamp().getSeconds();
        long j = o;
        if (seconds < j && wxfVar2.getLastLimboFreeSnapshotVersion().getTimestamp().getSeconds() - wxfVar.getLastLimboFreeSnapshotVersion().getTimestamp().getSeconds() < j) {
            return uxfVar != null && (uxfVar.getAddedDocuments().size() + uxfVar.getModifiedDocuments().size()) + uxfVar.getRemovedDocuments().size() > 0;
        }
        return true;
    }

    private void startIndexManager() {
        this.a.j("Start IndexManager", new Runnable() { // from class: q09
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$startIndexManager$0();
            }
        });
    }

    private void startMutationQueue() {
        this.a.j("Start MutationQueue", new Runnable() { // from class: u09
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$startMutationQueue$1();
            }
        });
    }

    public tl7<fb4, sa4> acknowledgeBatch(final yqa yqaVar) {
        return (tl7) this.a.i("Acknowledge batch", new rqf() { // from class: t09
            @Override // defpackage.rqf
            public final Object get() {
                return this.a.lambda$acknowledgeBatch$3(yqaVar);
            }
        });
    }

    public wxf allocateTarget(final lxf lxfVar) {
        int targetId;
        wxf targetData = this.j.getTargetData(lxfVar);
        if (targetData != null) {
            targetId = targetData.getTargetId();
        } else {
            final b bVar = new b();
            this.a.j("Allocate target", new Runnable() { // from class: v09
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$allocateTarget$8(bVar, lxfVar);
                }
            });
            targetId = bVar.b;
            targetData = bVar.a;
        }
        if (this.l.get(targetId) == null) {
            this.l.put(targetId, targetData);
            this.m.put(lxfVar, Integer.valueOf(targetId));
        }
        return targetData;
    }

    @Override // defpackage.wf1
    public tl7<fb4, sa4> applyBundledDocuments(final tl7<fb4, doa> tl7Var, String str) {
        final wxf wxfVarAllocateTarget = allocateTarget(newUmbrellaTarget(str));
        return (tl7) this.a.i("Apply bundle documents", new rqf() { // from class: d19
            @Override // defpackage.rqf
            public final Object get() {
                return this.a.lambda$applyBundledDocuments$11(tl7Var, wxfVarAllocateTarget);
            }
        });
    }

    public tl7<fb4, sa4> applyRemoteEvent(final kgd kgdVar) {
        final v7f snapshotVersion = kgdVar.getSnapshotVersion();
        return (tl7) this.a.i("Apply remote event", new rqf() { // from class: c19
            @Override // defpackage.rqf
            public final Object get() {
                return this.a.lambda$applyRemoteEvent$6(kgdVar, snapshotVersion);
            }
        });
    }

    public nc9.c collectGarbage(final nc9 nc9Var) {
        return (nc9.c) this.a.i("Collect garbage", new rqf() { // from class: b19
            @Override // defpackage.rqf
            public final Object get() {
                return this.a.lambda$collectGarbage$18(nc9Var);
            }
        });
    }

    public void configureFieldIndexes(final List<kg5> list) {
        this.a.j("Configure indexes", new Runnable() { // from class: g19
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$configureFieldIndexes$15(list);
            }
        });
    }

    public void deleteAllFieldIndexes() {
        this.a.j("Delete All Indexes", new Runnable() { // from class: e19
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$deleteAllFieldIndexes$16();
            }
        });
    }

    public g4d executeQuery(d3d d3dVar, boolean z) {
        cm7<fb4> matchingKeysForTargetId;
        v7f lastLimboFreeSnapshotVersion;
        wxf wxfVarU = u(d3dVar.toTarget());
        v7f v7fVar = v7f.b;
        cm7<fb4> cm7VarEmptyKeySet = fb4.emptyKeySet();
        if (wxfVarU != null) {
            lastLimboFreeSnapshotVersion = wxfVarU.getLastLimboFreeSnapshotVersion();
            matchingKeysForTargetId = this.j.getMatchingKeysForTargetId(wxfVarU.getTargetId());
        } else {
            matchingKeysForTargetId = cm7VarEmptyKeySet;
            lastLimboFreeSnapshotVersion = v7fVar;
        }
        g3d g3dVar = this.h;
        if (z) {
            v7fVar = lastLimboFreeSnapshotVersion;
        }
        return new g4d(g3dVar.getDocumentsMatchingQuery(d3dVar, v7fVar, matchingKeysForTargetId), matchingKeysForTargetId);
    }

    public int getHighestUnacknowledgedBatchId() {
        return this.d.getHighestUnacknowledgedBatchId();
    }

    public qn7 getIndexManagerForCurrentUser() {
        return this.c;
    }

    public v7f getLastRemoteSnapshotVersion() {
        return this.j.getLastRemoteSnapshotVersion();
    }

    public ui1 getLastStreamToken() {
        return this.d.getLastStreamToken();
    }

    public e09 getLocalDocumentsForCurrentUser() {
        return this.g;
    }

    @l1b
    public ksa getNamedQuery(final String str) {
        return (ksa) this.a.i("Get named query", new rqf() { // from class: p09
            @Override // defpackage.rqf
            public final Object get() {
                return this.a.lambda$getNamedQuery$13(str);
            }
        });
    }

    @l1b
    public xqa getNextMutationBatch(int i) {
        return this.d.getNextMutationBatchAfterBatchId(i);
    }

    public cm7<fb4> getRemoteDocumentKeys(int i) {
        return this.j.getMatchingKeysForTargetId(i);
    }

    public ui1 getSessionToken() {
        return this.b.getSessionsToken();
    }

    public tl7<fb4, sa4> handleUserChange(c7h c7hVar) {
        List<xqa> allMutationBatches = this.d.getAllMutationBatches();
        initializeUserComponents(c7hVar);
        startIndexManager();
        startMutationQueue();
        List<xqa> allMutationBatches2 = this.d.getAllMutationBatches();
        cm7<fb4> cm7VarEmptyKeySet = fb4.emptyKeySet();
        Iterator it = Arrays.asList(allMutationBatches, allMutationBatches2).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                Iterator<wqa> it3 = ((xqa) it2.next()).getMutations().iterator();
                while (it3.hasNext()) {
                    cm7VarEmptyKeySet = cm7VarEmptyKeySet.insert(it3.next().getKey());
                }
            }
        }
        return this.g.c(cm7VarEmptyKeySet);
    }

    public boolean hasNewerBundle(final ig1 ig1Var) {
        return ((Boolean) this.a.i("Has newer bundle", new rqf() { // from class: f19
            @Override // defpackage.rqf
            public final Object get() {
                return this.a.lambda$hasNewerBundle$9(ig1Var);
            }
        })).booleanValue();
    }

    public void notifyLocalViewChanges(final List<o19> list) {
        this.a.j("notifyLocalViewChanges", new Runnable() { // from class: y09
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$notifyLocalViewChanges$7(list);
            }
        });
    }

    public sa4 readDocument(fb4 fb4Var) {
        return this.g.a(fb4Var);
    }

    public tl7<fb4, sa4> rejectBatch(final int i) {
        return (tl7) this.a.i("Reject batch", new rqf() { // from class: x09
            @Override // defpackage.rqf
            public final Object get() {
                return this.a.lambda$rejectBatch$4(i);
            }
        });
    }

    public void releaseTarget(final int i) {
        this.a.j("Release target", new Runnable() { // from class: r09
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$releaseTarget$17(i);
            }
        });
    }

    @Override // defpackage.wf1
    public void saveBundle(final ig1 ig1Var) {
        this.a.j("Save bundle", new Runnable() { // from class: w09
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$saveBundle$10(ig1Var);
            }
        });
    }

    @Override // defpackage.wf1
    public void saveNamedQuery(final ksa ksaVar, final cm7<fb4> cm7Var) {
        final wxf wxfVarAllocateTarget = allocateTarget(ksaVar.getBundledQuery().getTarget());
        final int targetId = wxfVarAllocateTarget.getTargetId();
        this.a.j("Saved named query", new Runnable() { // from class: s09
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$saveNamedQuery$12(ksaVar, wxfVarAllocateTarget, targetId, cm7Var);
            }
        });
    }

    public void setIndexAutoCreationEnabled(boolean z) {
        this.h.setIndexAutoCreationEnabled(z);
    }

    public void setLastStreamToken(final ui1 ui1Var) {
        this.a.j("Set stream token", new Runnable() { // from class: h19
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setLastStreamToken$5(ui1Var);
            }
        });
    }

    public void setSessionsToken(ui1 ui1Var) {
        this.b.setSessionToken(ui1Var);
    }

    public void start() {
        this.a.f().run();
        startIndexManager();
        startMutationQueue();
    }

    @mkh
    public Collection<kg5> t() {
        return (Collection) this.a.i("Get indexes", new rqf() { // from class: i19
            @Override // defpackage.rqf
            public final Object get() {
                return this.a.lambda$getFieldIndexes$14();
            }
        });
    }

    @l1b
    @mkh
    public wxf u(lxf lxfVar) {
        Integer num = this.m.get(lxfVar);
        return num != null ? this.l.get(num.intValue()) : this.j.getTargetData(lxfVar);
    }

    public d09 writeLocally(final List<wqa> list) {
        final Timestamp timestampNow = Timestamp.now();
        final HashSet hashSet = new HashSet();
        Iterator<wqa> it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getKey());
        }
        return (d09) this.a.i("Locally write mutations", new rqf() { // from class: a19
            @Override // defpackage.rqf
            public final Object get() {
                return this.a.lambda$writeLocally$2(hashSet, list, timestampNow);
            }
        });
    }
}
