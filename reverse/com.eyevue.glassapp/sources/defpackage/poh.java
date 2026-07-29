package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class poh {
    public static final String g = "WatchChangeAggregator";
    public final c a;
    public final Map<Integer, jyf> b = new HashMap();
    public Map<fb4, doa> c = new HashMap();
    public Map<fb4, Set<Integer>> d = new HashMap();
    public Map<Integer, f4d> e = new HashMap();
    public final hh3 f;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ooh.e.values().length];
            a = iArr;
            try {
                iArr[ooh.e.NoChange.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ooh.e.Added.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ooh.e.Removed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ooh.e.Current.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ooh.e.Reset.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum b {
        SUCCESS,
        SKIPPED,
        FALSE_POSITIVE
    }

    public interface c {
        cm7<fb4> getRemoteKeysForTarget(int i);

        @l1b
        wxf getTargetDataForTarget(int i);
    }

    public poh(hh3 hh3Var, c cVar) {
        this.f = hh3Var;
        this.a = cVar;
    }

    private void addDocumentToTarget(int i, doa doaVar) {
        if (isActiveTarget(i)) {
            ensureTargetState(i).a(doaVar.getKey(), targetContainsDocument(i, doaVar.getKey()) ? fc4.a.MODIFIED : fc4.a.ADDED);
            this.c.put(doaVar.getKey(), doaVar);
            ensureDocumentTargetMapping(doaVar.getKey()).add(Integer.valueOf(i));
        }
    }

    private b applyBloomFilter(u61 u61Var, ooh.c cVar, int i) {
        return cVar.getExistenceFilter().getCount() == i - filterRemovedDocuments(u61Var, cVar.getTargetId()) ? b.SUCCESS : b.FALSE_POSITIVE;
    }

    private Set<Integer> ensureDocumentTargetMapping(fb4 fb4Var) {
        Set<Integer> set = this.d.get(fb4Var);
        if (set != null) {
            return set;
        }
        HashSet hashSet = new HashSet();
        this.d.put(fb4Var, hashSet);
        return hashSet;
    }

    private jyf ensureTargetState(int i) {
        jyf jyfVar = this.b.get(Integer.valueOf(i));
        if (jyfVar != null) {
            return jyfVar;
        }
        jyf jyfVar2 = new jyf();
        this.b.put(Integer.valueOf(i), jyfVar2);
        return jyfVar2;
    }

    private int filterRemovedDocuments(u61 u61Var, int i) {
        cm7<fb4> remoteKeysForTarget = this.a.getRemoteKeysForTarget(i);
        String str = "projects/" + this.f.getProjectId() + "/databases/" + this.f.getDatabaseId() + "/documents/";
        int i2 = 0;
        for (fb4 fb4Var : remoteKeysForTarget) {
            if (!u61Var.mightContain(str + fb4Var.getPath().canonicalString())) {
                removeDocumentFromTarget(i, fb4Var, null);
                i2++;
            }
        }
        return i2;
    }

    private int getCurrentDocumentCountForTarget(int i) {
        uxf uxfVarJ = ensureTargetState(i).j();
        return (this.a.getRemoteKeysForTarget(i).size() + uxfVarJ.getAddedDocuments().size()) - uxfVarJ.getRemovedDocuments().size();
    }

    private Collection<Integer> getTargetIds(ooh.d dVar) {
        List<Integer> targetIds = dVar.getTargetIds();
        if (!targetIds.isEmpty()) {
            return targetIds;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : this.b.keySet()) {
            if (isActiveTarget(num.intValue())) {
                arrayList.add(num);
            }
        }
        return arrayList;
    }

    private boolean isActiveTarget(int i) {
        return queryDataForActiveTarget(i) != null;
    }

    @l1b
    private u61 parseBloomFilter(ooh.c cVar) {
        v61 unchangedNames = cVar.getExistenceFilter().getUnchangedNames();
        if (unchangedNames != null && unchangedNames.hasBits()) {
            try {
                u61 u61VarCreate = u61.create(unchangedNames.getBits().getBitmap(), unchangedNames.getBits().getPadding(), unchangedNames.getHashCount());
                if (u61VarCreate.a() == 0) {
                    return null;
                }
                return u61VarCreate;
            } catch (u61.a e) {
                x59.warn(g, "Applying bloom filter failed: (" + e.getMessage() + "); ignoring the bloom filter and falling back to full re-query.", new Object[0]);
            }
        }
        return null;
    }

    @l1b
    private wxf queryDataForActiveTarget(int i) {
        jyf jyfVar = this.b.get(Integer.valueOf(i));
        if (jyfVar == null || !jyfVar.e()) {
            return this.a.getTargetDataForTarget(i);
        }
        return null;
    }

    private void removeDocumentFromTarget(int i, fb4 fb4Var, @l1b doa doaVar) {
        if (isActiveTarget(i)) {
            jyf jyfVarEnsureTargetState = ensureTargetState(i);
            if (targetContainsDocument(i, fb4Var)) {
                jyfVarEnsureTargetState.a(fb4Var, fc4.a.REMOVED);
            } else {
                jyfVarEnsureTargetState.i(fb4Var);
            }
            ensureDocumentTargetMapping(fb4Var).add(Integer.valueOf(i));
            if (doaVar != null) {
                this.c.put(fb4Var, doaVar);
            }
        }
    }

    private void resetTarget(int i) {
        n80.hardAssert((this.b.get(Integer.valueOf(i)) == null || this.b.get(Integer.valueOf(i)).e()) ? false : true, "Should only reset active targets", new Object[0]);
        this.b.put(Integer.valueOf(i), new jyf());
        Iterator<fb4> it = this.a.getRemoteKeysForTarget(i).iterator();
        while (it.hasNext()) {
            removeDocumentFromTarget(i, it.next(), null);
        }
    }

    private boolean targetContainsDocument(int i, fb4 fb4Var) {
        return this.a.getRemoteKeysForTarget(i).contains(fb4Var);
    }

    public void a(int i) {
        ensureTargetState(i).g();
    }

    public void b(int i) {
        this.b.remove(Integer.valueOf(i));
    }

    public kgd createRemoteEvent(v7f v7fVar) {
        HashMap map = new HashMap();
        for (Map.Entry<Integer, jyf> entry : this.b.entrySet()) {
            Integer key = entry.getKey();
            int iIntValue = key.intValue();
            jyf value = entry.getValue();
            wxf wxfVarQueryDataForActiveTarget = queryDataForActiveTarget(iIntValue);
            if (wxfVarQueryDataForActiveTarget != null) {
                if (value.d() && wxfVarQueryDataForActiveTarget.getTarget().isDocumentQuery()) {
                    fb4 fb4VarFromPath = fb4.fromPath(wxfVarQueryDataForActiveTarget.getTarget().getPath());
                    if (this.c.get(fb4VarFromPath) == null && !targetContainsDocument(iIntValue, fb4VarFromPath)) {
                        removeDocumentFromTarget(iIntValue, fb4VarFromPath, doa.newNoDocument(fb4VarFromPath, v7fVar));
                    }
                }
                if (value.c()) {
                    map.put(key, value.j());
                    value.b();
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (Map.Entry<fb4, Set<Integer>> entry2 : this.d.entrySet()) {
            fb4 key2 = entry2.getKey();
            Iterator<Integer> it = entry2.getValue().iterator();
            while (true) {
                if (!it.hasNext()) {
                    hashSet.add(key2);
                    break;
                }
                wxf wxfVarQueryDataForActiveTarget2 = queryDataForActiveTarget(it.next().intValue());
                if (wxfVarQueryDataForActiveTarget2 != null && !wxfVarQueryDataForActiveTarget2.getPurpose().equals(f4d.LIMBO_RESOLUTION)) {
                    break;
                }
            }
        }
        Iterator<doa> it2 = this.c.values().iterator();
        while (it2.hasNext()) {
            it2.next().setReadTime(v7fVar);
        }
        kgd kgdVar = new kgd(v7fVar, Collections.unmodifiableMap(map), Collections.unmodifiableMap(this.e), Collections.unmodifiableMap(this.c), Collections.unmodifiableSet(hashSet));
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new HashMap();
        return kgdVar;
    }

    public void handleDocumentChange(ooh.b bVar) {
        doa newDocument = bVar.getNewDocument();
        fb4 documentKey = bVar.getDocumentKey();
        Iterator<Integer> it = bVar.getUpdatedTargetIds().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (newDocument == null || !newDocument.isFoundDocument()) {
                removeDocumentFromTarget(iIntValue, documentKey, newDocument);
            } else {
                addDocumentToTarget(iIntValue, newDocument);
            }
        }
        Iterator<Integer> it2 = bVar.getRemovedTargetIds().iterator();
        while (it2.hasNext()) {
            removeDocumentFromTarget(it2.next().intValue(), documentKey, bVar.getNewDocument());
        }
    }

    public void handleExistenceFilter(ooh.c cVar) {
        int targetId = cVar.getTargetId();
        int count = cVar.getExistenceFilter().getCount();
        wxf wxfVarQueryDataForActiveTarget = queryDataForActiveTarget(targetId);
        if (wxfVarQueryDataForActiveTarget != null) {
            lxf target = wxfVarQueryDataForActiveTarget.getTarget();
            if (target.isDocumentQuery()) {
                if (count != 0) {
                    n80.hardAssert(count == 1, "Single document existence filter with count: %d", Integer.valueOf(count));
                    return;
                } else {
                    fb4 fb4VarFromPath = fb4.fromPath(target.getPath());
                    removeDocumentFromTarget(targetId, fb4VarFromPath, doa.newNoDocument(fb4VarFromPath, v7f.b));
                    return;
                }
            }
            int currentDocumentCountForTarget = getCurrentDocumentCountForTarget(targetId);
            if (currentDocumentCountForTarget != count) {
                u61 bloomFilter = parseBloomFilter(cVar);
                b bVarApplyBloomFilter = bloomFilter != null ? applyBloomFilter(bloomFilter, cVar, currentDocumentCountForTarget) : b.SKIPPED;
                if (bVarApplyBloomFilter != b.SUCCESS) {
                    resetTarget(targetId);
                    this.e.put(Integer.valueOf(targetId), bVarApplyBloomFilter == b.FALSE_POSITIVE ? f4d.EXISTENCE_FILTER_MISMATCH_BLOOM : f4d.EXISTENCE_FILTER_MISMATCH);
                }
                w0g.c().d(w0g.b.e(currentDocumentCountForTarget, cVar.getExistenceFilter(), this.f, bloomFilter, bVarApplyBloomFilter));
            }
        }
    }

    public void handleTargetChange(ooh.d dVar) {
        Iterator<Integer> it = getTargetIds(dVar).iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            jyf jyfVarEnsureTargetState = ensureTargetState(iIntValue);
            int i = a.a[dVar.getChangeType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    jyfVarEnsureTargetState.h();
                    if (!jyfVarEnsureTargetState.e()) {
                        jyfVarEnsureTargetState.b();
                    }
                    jyfVarEnsureTargetState.k(dVar.getResumeToken());
                } else if (i == 3) {
                    jyfVarEnsureTargetState.h();
                    if (!jyfVarEnsureTargetState.e()) {
                        b(iIntValue);
                    }
                    n80.hardAssert(dVar.getCause() == null, "WatchChangeAggregator does not handle errored targets", new Object[0]);
                } else if (i != 4) {
                    if (i != 5) {
                        throw n80.fail("Unknown target watch change state: %s", dVar.getChangeType());
                    }
                    if (isActiveTarget(iIntValue)) {
                        resetTarget(iIntValue);
                        jyfVarEnsureTargetState.k(dVar.getResumeToken());
                    }
                } else if (isActiveTarget(iIntValue)) {
                    jyfVarEnsureTargetState.f();
                    jyfVarEnsureTargetState.k(dVar.getResumeToken());
                }
            } else if (isActiveTarget(iIntValue)) {
                jyfVarEnsureTargetState.k(dVar.getResumeToken());
            }
        }
    }
}
