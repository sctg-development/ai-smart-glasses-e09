package defpackage;

import com.google.firebase.Timestamp;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
public class e09 {
    public final igd a;
    public final cra b;
    public final jb4 c;
    public final qn7 d;

    public e09(igd igdVar, cra craVar, jb4 jb4Var, qn7 qn7Var) {
        this.a = igdVar;
        this.b = craVar;
        this.c = jb4Var;
        this.d = qn7Var;
    }

    private Map<fb4, xsb> computeViews(Map<fb4, doa> map, Map<fb4, usb> map2, Set<fb4> set) {
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        for (doa doaVar : map.values()) {
            usb usbVar = map2.get(doaVar.getKey());
            if (set.contains(doaVar.getKey()) && (usbVar == null || (usbVar.getMutation() instanceof v1c))) {
                map3.put(doaVar.getKey(), doaVar);
            } else if (usbVar != null) {
                map4.put(doaVar.getKey(), usbVar.getMutation().getFieldMask());
                usbVar.getMutation().applyToLocalView(doaVar, usbVar.getMutation().getFieldMask(), Timestamp.now());
            } else {
                map4.put(doaVar.getKey(), qg5.b);
            }
        }
        map4.putAll(recalculateAndSaveOverlays(map3));
        HashMap map5 = new HashMap();
        for (Map.Entry<fb4, doa> entry : map.entrySet()) {
            map5.put(entry.getKey(), new xsb(entry.getValue(), (qg5) map4.get(entry.getKey())));
        }
        return map5;
    }

    private doa getBaseDocument(fb4 fb4Var, @l1b usb usbVar) {
        return (usbVar == null || (usbVar.getMutation() instanceof v1c)) ? this.a.get(fb4Var) : doa.newInvalidDocument(fb4Var);
    }

    private tl7<fb4, sa4> getDocumentsMatchingCollectionGroupQuery(d3d d3dVar, kg5.a aVar, @l1b f3d f3dVar) {
        n80.hardAssert(d3dVar.getPath().isEmpty(), "Currently we only support collection group queries at the root.", new Object[0]);
        String collectionGroup = d3dVar.getCollectionGroup();
        tl7<fb4, sa4> tl7VarEmptyDocumentMap = xa4.emptyDocumentMap();
        Iterator<iod> it = this.d.getCollectionParents(collectionGroup).iterator();
        while (it.hasNext()) {
            for (Map.Entry<fb4, sa4> entry : getDocumentsMatchingCollectionQuery(d3dVar.asCollectionQueryAtPath(it.next().append(collectionGroup)), aVar, f3dVar)) {
                tl7VarEmptyDocumentMap = tl7VarEmptyDocumentMap.insert(entry.getKey(), entry.getValue());
            }
        }
        return tl7VarEmptyDocumentMap;
    }

    private tl7<fb4, sa4> getDocumentsMatchingCollectionQuery(d3d d3dVar, kg5.a aVar, @l1b f3d f3dVar) {
        Map<fb4, usb> overlays = this.c.getOverlays(d3dVar.getPath(), aVar.getLargestBatchId());
        Map<fb4, doa> documentsMatchingQuery = this.a.getDocumentsMatchingQuery(d3dVar, aVar, overlays.keySet(), f3dVar);
        for (Map.Entry<fb4, usb> entry : overlays.entrySet()) {
            if (!documentsMatchingQuery.containsKey(entry.getKey())) {
                documentsMatchingQuery.put(entry.getKey(), doa.newInvalidDocument(entry.getKey()));
            }
        }
        tl7<fb4, sa4> tl7VarEmptyDocumentMap = xa4.emptyDocumentMap();
        for (Map.Entry<fb4, doa> entry2 : documentsMatchingQuery.entrySet()) {
            usb usbVar = overlays.get(entry2.getKey());
            if (usbVar != null) {
                usbVar.getMutation().applyToLocalView(entry2.getValue(), qg5.b, Timestamp.now());
            }
            if (d3dVar.matches(entry2.getValue())) {
                tl7VarEmptyDocumentMap = tl7VarEmptyDocumentMap.insert(entry2.getKey(), entry2.getValue());
            }
        }
        return tl7VarEmptyDocumentMap;
    }

    private tl7<fb4, sa4> getDocumentsMatchingDocumentQuery(iod iodVar) {
        tl7<fb4, sa4> tl7VarEmptyDocumentMap = xa4.emptyDocumentMap();
        sa4 sa4VarA = a(fb4.fromPath(iodVar));
        return sa4VarA.isFoundDocument() ? tl7VarEmptyDocumentMap.insert(sa4VarA.getKey(), sa4VarA) : tl7VarEmptyDocumentMap;
    }

    private void populateOverlays(Map<fb4, usb> map, Set<fb4> set) {
        TreeSet treeSet = new TreeSet();
        for (fb4 fb4Var : set) {
            if (!map.containsKey(fb4Var)) {
                treeSet.add(fb4Var);
            }
        }
        map.putAll(this.c.getOverlays(treeSet));
    }

    private Map<fb4, qg5> recalculateAndSaveOverlays(Map<fb4, doa> map) {
        List<xqa> allMutationBatchesAffectingDocumentKeys = this.b.getAllMutationBatchesAffectingDocumentKeys(map.keySet());
        HashMap map2 = new HashMap();
        TreeMap treeMap = new TreeMap();
        for (xqa xqaVar : allMutationBatchesAffectingDocumentKeys) {
            for (fb4 fb4Var : xqaVar.getKeys()) {
                doa doaVar = map.get(fb4Var);
                if (doaVar != null) {
                    map2.put(fb4Var, xqaVar.applyToLocalView(doaVar, map2.containsKey(fb4Var) ? (qg5) map2.get(fb4Var) : qg5.b));
                    int batchId = xqaVar.getBatchId();
                    if (!treeMap.containsKey(Integer.valueOf(batchId))) {
                        treeMap.put(Integer.valueOf(batchId), new HashSet());
                    }
                    ((Set) treeMap.get(Integer.valueOf(batchId))).add(fb4Var);
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : treeMap.descendingMap().entrySet()) {
            HashMap map3 = new HashMap();
            for (fb4 fb4Var2 : (Set) entry.getValue()) {
                if (!hashSet.contains(fb4Var2)) {
                    wqa wqaVarCalculateOverlayMutation = wqa.calculateOverlayMutation(map.get(fb4Var2), (qg5) map2.get(fb4Var2));
                    if (wqaVarCalculateOverlayMutation != null) {
                        map3.put(fb4Var2, wqaVarCalculateOverlayMutation);
                    }
                    hashSet.add(fb4Var2);
                }
            }
            this.c.saveOverlays(((Integer) entry.getKey()).intValue(), map3);
        }
        return map2;
    }

    public sa4 a(fb4 fb4Var) {
        usb overlay = this.c.getOverlay(fb4Var);
        doa baseDocument = getBaseDocument(fb4Var, overlay);
        if (overlay != null) {
            overlay.getMutation().applyToLocalView(baseDocument, qg5.b, Timestamp.now());
        }
        return baseDocument;
    }

    @mkh
    public jb4 b() {
        return this.c;
    }

    public tl7<fb4, sa4> c(Iterable<fb4> iterable) {
        return f(this.a.getAll(iterable), new HashSet());
    }

    public tl7<fb4, sa4> d(d3d d3dVar, kg5.a aVar) {
        return e(d3dVar, aVar, null);
    }

    public tl7<fb4, sa4> e(d3d d3dVar, kg5.a aVar, @l1b f3d f3dVar) {
        iod path = d3dVar.getPath();
        if (d3dVar.isDocumentQuery()) {
            return getDocumentsMatchingDocumentQuery(path);
        }
        return d3dVar.isCollectionGroupQuery() ? getDocumentsMatchingCollectionGroupQuery(d3dVar, aVar, f3dVar) : getDocumentsMatchingCollectionQuery(d3dVar, aVar, f3dVar);
    }

    public tl7<fb4, sa4> f(Map<fb4, doa> map, Set<fb4> set) {
        HashMap map2 = new HashMap();
        populateOverlays(map2, map.keySet());
        tl7<fb4, sa4> tl7VarEmptyDocumentMap = xa4.emptyDocumentMap();
        for (Map.Entry<fb4, xsb> entry : computeViews(map, map2, set).entrySet()) {
            tl7VarEmptyDocumentMap = tl7VarEmptyDocumentMap.insert(entry.getKey(), entry.getValue().getDocument());
        }
        return tl7VarEmptyDocumentMap;
    }

    @mkh
    public cra g() {
        return this.b;
    }

    public d09 h(String str, kg5.a aVar, int i) {
        Map<fb4, doa> all = this.a.getAll(str, aVar, i);
        Map<fb4, usb> overlays = i - all.size() > 0 ? this.c.getOverlays(str, aVar.getLargestBatchId(), i - all.size()) : new HashMap<>();
        int iMax = -1;
        for (usb usbVar : overlays.values()) {
            if (!all.containsKey(usbVar.getKey())) {
                all.put(usbVar.getKey(), getBaseDocument(usbVar.getKey(), usbVar));
            }
            iMax = Math.max(iMax, usbVar.getLargestBatchId());
        }
        populateOverlays(overlays, all.keySet());
        return d09.fromOverlayedDocuments(iMax, computeViews(all, overlays, Collections.emptySet()));
    }

    public Map<fb4, xsb> i(Map<fb4, doa> map) {
        HashMap map2 = new HashMap();
        populateOverlays(map2, map.keySet());
        return computeViews(map, map2, new HashSet());
    }

    @mkh
    public igd j() {
        return this.a;
    }

    public void k(Set<fb4> set) {
        recalculateAndSaveOverlays(this.a.getAll(set));
    }
}
