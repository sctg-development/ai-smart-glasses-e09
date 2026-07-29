package defpackage;

import android.database.Cursor;
import android.text.TextUtils;
import android.util.Pair;
import com.google.firebase.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
public final class pzd implements qn7 {
    public static final String k = "pzd";
    public static final byte[] l = new byte[0];
    public final n0e a;
    public final n09 b;
    public final String c;
    public final Map<lxf, List<lxf>> d = new HashMap();
    public final oaa.a e = new oaa.a();
    public final Map<String, Map<Integer, kg5>> f = new HashMap();
    public final Queue<kg5> g = new PriorityQueue(10, new Comparator() { // from class: jzd
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return pzd.lambda$new$0((kg5) obj, (kg5) obj2);
        }
    });
    public boolean h = false;
    public int i = -1;
    public long j = -1;

    public pzd(n0e n0eVar, n09 n09Var, c7h c7hVar) {
        this.a = n0eVar;
        this.b = n09Var;
        this.c = c7hVar.isAuthenticated() ? c7hVar.getUid() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addIndexEntry, reason: merged with bridge method [inline-methods] */
    public void lambda$updateEntries$4(sa4 sa4Var, on7 on7Var) {
        this.a.p("INSERT INTO index_entries (index_id, uid, array_value, directional_value, document_key) VALUES(?, ?, ?, ?, ?)", Integer.valueOf(on7Var.getIndexId()), this.c, on7Var.getArrayValue(), on7Var.getDirectionalValue(), sa4Var.getKey().toString());
    }

    private SortedSet<on7> computeIndexEntries(sa4 sa4Var, kg5 kg5Var) {
        TreeSet treeSet = new TreeSet();
        byte[] bArrEncodeDirectionalElements = encodeDirectionalElements(kg5Var, sa4Var);
        if (bArrEncodeDirectionalElements == null) {
            return treeSet;
        }
        kg5.c arraySegment = kg5Var.getArraySegment();
        if (arraySegment != null) {
            fah field = sa4Var.getField(arraySegment.getFieldPath());
            if (wah.isArray(field)) {
                Iterator<fah> it = field.getArrayValue().getValuesList().iterator();
                while (it.hasNext()) {
                    treeSet.add(on7.create(kg5Var.getIndexId(), sa4Var.getKey(), encodeSingleElement(it.next()), bArrEncodeDirectionalElements));
                }
            }
        } else {
            treeSet.add(on7.create(kg5Var.getIndexId(), sa4Var.getKey(), new byte[0], bArrEncodeDirectionalElements));
        }
        return treeSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: deleteIndexEntry, reason: merged with bridge method [inline-methods] */
    public void lambda$updateEntries$5(sa4 sa4Var, on7 on7Var) {
        this.a.p("DELETE FROM index_entries WHERE index_id = ? AND uid = ? AND array_value = ? AND directional_value = ? AND document_key = ?", Integer.valueOf(on7Var.getIndexId()), this.c, on7Var.getArrayValue(), on7Var.getDirectionalValue(), sa4Var.getKey().toString());
    }

    private Object[] encodeBound(kg5 kg5Var, lxf lxfVar, na1 na1Var) {
        return encodeValues(kg5Var, lxfVar, na1Var.getPosition());
    }

    @l1b
    private byte[] encodeDirectionalElements(kg5 kg5Var, sa4 sa4Var) {
        nn7 nn7Var = new nn7();
        for (kg5.c cVar : kg5Var.getDirectionalSegments()) {
            fah field = sa4Var.getField(cVar.getFieldPath());
            if (field == null) {
                return null;
            }
            wp5.p.writeIndexValue(field, nn7Var.forKind(cVar.getKind()));
        }
        return nn7Var.getEncodedBytes();
    }

    private byte[] encodeSegments(kg5 kg5Var) {
        return this.b.encodeFieldIndexSegments(kg5Var.getSegments()).toByteArray();
    }

    private byte[] encodeSingleElement(fah fahVar) {
        nn7 nn7Var = new nn7();
        wp5.p.writeIndexValue(fahVar, nn7Var.forKind(kg5.c.a.ASCENDING));
        return nn7Var.getEncodedBytes();
    }

    @l1b
    private Object[] encodeValues(kg5 kg5Var, lxf lxfVar, @l1b Collection<fah> collection) {
        if (collection == null) {
            return null;
        }
        List<nn7> arrayList = new ArrayList<>();
        arrayList.add(new nn7());
        Iterator<fah> it = collection.iterator();
        for (kg5.c cVar : kg5Var.getDirectionalSegments()) {
            fah next = it.next();
            for (nn7 nn7Var : arrayList) {
                if (isInFilter(lxfVar, cVar.getFieldPath()) && wah.isArray(next)) {
                    arrayList = expandIndexValues(arrayList, cVar, next);
                } else {
                    wp5.p.writeIndexValue(next, nn7Var.forKind(cVar.getKind()));
                }
            }
        }
        return getEncodedBytes(arrayList);
    }

    private List<nn7> expandIndexValues(List<nn7> list, kg5.c cVar, fah fahVar) {
        ArrayList<nn7> arrayList = new ArrayList(list);
        ArrayList arrayList2 = new ArrayList();
        for (fah fahVar2 : fahVar.getArrayValue().getValuesList()) {
            for (nn7 nn7Var : arrayList) {
                nn7 nn7Var2 = new nn7();
                nn7Var2.seed(nn7Var.getEncodedBytes());
                wp5.p.writeIndexValue(fahVar2, nn7Var2.forKind(cVar.getKind()));
                arrayList2.add(nn7Var2);
            }
        }
        return arrayList2;
    }

    private Object[] fillBounds(int i, int i2, @l1b List<fah> list, Object[] objArr, Object[] objArr2, @l1b Object[] objArr3) {
        int size = i / (list != null ? list.size() : 1);
        int i3 = 0;
        Object[] objArr4 = new Object[(i * 5) + (objArr3 != null ? objArr3.length : 0)];
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            objArr4[i4] = Integer.valueOf(i2);
            int i6 = i4 + 2;
            objArr4[i4 + 1] = this.c;
            int i7 = i4 + 3;
            objArr4[i6] = list != null ? encodeSingleElement(list.get(i5 / size)) : l;
            int i8 = i4 + 4;
            int i9 = i5 % size;
            objArr4[i7] = objArr[i9];
            i4 += 5;
            objArr4[i8] = objArr2[i9];
        }
        if (objArr3 != null) {
            int length = objArr3.length;
            while (i3 < length) {
                objArr4[i4] = objArr3[i3];
                i3++;
                i4++;
            }
        }
        return objArr4;
    }

    private Object[] generateQueryAndBindings(lxf lxfVar, int i, @l1b List<fah> list, Object[] objArr, String str, Object[] objArr2, String str2, @l1b Object[] objArr3) {
        StringBuilder sb;
        int iMax = Math.max(objArr.length, objArr2.length) * (list != null ? list.size() : 1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT document_key, directional_value FROM index_entries ");
        sb2.append("WHERE index_id = ? AND uid = ? ");
        sb2.append("AND array_value = ? ");
        sb2.append("AND directional_value ");
        sb2.append(str);
        sb2.append(" ? ");
        sb2.append("AND directional_value ");
        sb2.append(str2);
        sb2.append(" ? ");
        CharSequence charSequenceRepeatSequence = v8h.repeatSequence(sb2, iMax, " UNION ");
        if (objArr3 != null) {
            StringBuilder sb3 = new StringBuilder("SELECT document_key, directional_value FROM (");
            sb3.append(charSequenceRepeatSequence);
            sb3.append(") WHERE directional_value NOT IN (");
            sb3.append((CharSequence) v8h.repeatSequence("?", objArr3.length, ", "));
            sb3.append(wja.d);
            sb = sb3;
        } else {
            sb = charSequenceRepeatSequence;
        }
        Object[] objArrFillBounds = fillBounds(iMax, i, list, objArr, objArr2, objArr3);
        ArrayList arrayList = new ArrayList();
        arrayList.add(sb.toString());
        arrayList.addAll(Arrays.asList(objArrFillBounds));
        return arrayList.toArray();
    }

    private Object[] getEncodedBytes(List<nn7> list) {
        Object[] objArr = new Object[list.size()];
        for (int i = 0; i < list.size(); i++) {
            objArr[i] = list.get(i).getEncodedBytes();
        }
        return objArr;
    }

    private SortedSet<on7> getExistingIndexEntries(final fb4 fb4Var, final kg5 kg5Var) {
        final TreeSet treeSet = new TreeSet();
        this.a.t("SELECT array_value, directional_value FROM index_entries WHERE index_id = ? AND document_key = ? AND uid = ?").b(Integer.valueOf(kg5Var.getIndexId()), fb4Var.toString(), this.c).e(new ru2() { // from class: mzd
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                pzd.lambda$getExistingIndexEntries$6(treeSet, kg5Var, fb4Var, (Cursor) obj);
            }
        });
        return treeSet;
    }

    @l1b
    private kg5 getFieldIndex(lxf lxfVar) {
        n80.hardAssert(this.h, "IndexManager not started", new Object[0]);
        cyf cyfVar = new cyf(lxfVar);
        Collection<kg5> fieldIndexes = getFieldIndexes(lxfVar.getCollectionGroup() != null ? lxfVar.getCollectionGroup() : lxfVar.getPath().getLastSegment());
        kg5 kg5Var = null;
        if (fieldIndexes.isEmpty()) {
            return null;
        }
        for (kg5 kg5Var2 : fieldIndexes) {
            if (cyfVar.servedByIndex(kg5Var2) && (kg5Var == null || kg5Var2.getSegments().size() > kg5Var.getSegments().size())) {
                kg5Var = kg5Var2;
            }
        }
        return kg5Var;
    }

    private kg5.a getMinOffset(Collection<kg5> collection) {
        n80.hardAssert(!collection.isEmpty(), "Found empty index group when looking for least recent index offset.", new Object[0]);
        Iterator<kg5> it = collection.iterator();
        kg5.a offset = it.next().getIndexState().getOffset();
        int largestBatchId = offset.getLargestBatchId();
        while (it.hasNext()) {
            kg5.a offset2 = it.next().getIndexState().getOffset();
            if (offset2.compareTo(offset) < 0) {
                offset = offset2;
            }
            largestBatchId = Math.max(offset2.getLargestBatchId(), largestBatchId);
        }
        return kg5.a.create(offset.getReadTime(), offset.getDocumentKey(), largestBatchId);
    }

    private List<lxf> getSubTargets(lxf lxfVar) {
        if (this.d.containsKey(lxfVar)) {
            return this.d.get(lxfVar);
        }
        ArrayList arrayList = new ArrayList();
        if (lxfVar.getFilters().isEmpty()) {
            arrayList.add(lxfVar);
        } else {
            Iterator<tj5> it = r69.getDnfTerms(new bn2(lxfVar.getFilters(), bn2.a.AND)).iterator();
            while (it.hasNext()) {
                arrayList.add(new lxf(lxfVar.getPath(), lxfVar.getCollectionGroup(), it.next().getFilters(), lxfVar.getOrderBy(), lxfVar.getLimit(), lxfVar.getStartAt(), lxfVar.getEndAt()));
            }
        }
        this.d.put(lxfVar, arrayList);
        return arrayList;
    }

    private boolean isInFilter(lxf lxfVar, yg5 yg5Var) {
        for (tj5 tj5Var : lxfVar.getFilters()) {
            if (tj5Var instanceof hg5) {
                hg5 hg5Var = (hg5) tj5Var;
                if (hg5Var.getField().equals(yg5Var)) {
                    hg5.b operator = hg5Var.getOperator();
                    if (operator.equals(hg5.b.IN) || operator.equals(hg5.b.NOT_IN)) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getCollectionParents$3(ArrayList arrayList, Cursor cursor) {
        arrayList.add(bt4.b(cursor.getString(0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getDocumentsMatchingTarget$7(List list, Cursor cursor) {
        list.add(fb4.fromPath(iod.fromString(cursor.getString(0))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getExistingIndexEntries$6(SortedSet sortedSet, kg5 kg5Var, fb4 fb4Var, Cursor cursor) {
        sortedSet.add(on7.create(kg5Var.getIndexId(), fb4Var, cursor.getBlob(0), cursor.getBlob(1)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$new$0(kg5 kg5Var, kg5 kg5Var2) {
        int iCompare = Long.compare(kg5Var.getIndexState().getSequenceNumber(), kg5Var2.getIndexState().getSequenceNumber());
        return iCompare == 0 ? kg5Var.getCollectionGroup().compareTo(kg5Var2.getCollectionGroup()) : iCompare;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$start$1(Map map, Cursor cursor) {
        map.put(Integer.valueOf(cursor.getInt(0)), kg5.b.create(cursor.getLong(1), new v7f(new Timestamp(cursor.getLong(2), cursor.getInt(3))), fb4.fromPath(bt4.b(cursor.getString(4))), cursor.getInt(5)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$2(Map map, Cursor cursor) {
        try {
            int i = cursor.getInt(0);
            memoizeIndex(kg5.create(i, cursor.getString(1), this.b.decodeFieldIndexSegments(gn7.parseFrom(cursor.getBlob(2))), map.containsKey(Integer.valueOf(i)) ? (kg5.b) map.get(Integer.valueOf(i)) : kg5.d));
        } catch (j18 e) {
            throw n80.fail("Failed to decode index: " + e, new Object[0]);
        }
    }

    private void memoizeIndex(kg5 kg5Var) {
        Map<Integer, kg5> map = this.f.get(kg5Var.getCollectionGroup());
        if (map == null) {
            map = new HashMap<>();
            this.f.put(kg5Var.getCollectionGroup(), map);
        }
        kg5 kg5Var2 = map.get(Integer.valueOf(kg5Var.getIndexId()));
        if (kg5Var2 != null) {
            this.g.remove(kg5Var2);
        }
        map.put(Integer.valueOf(kg5Var.getIndexId()), kg5Var);
        this.g.add(kg5Var);
        this.i = Math.max(this.i, kg5Var.getIndexId());
        this.j = Math.max(this.j, kg5Var.getIndexState().getSequenceNumber());
    }

    private void updateEntries(final sa4 sa4Var, SortedSet<on7> sortedSet, SortedSet<on7> sortedSet2) {
        x59.debug(k, "Updating index entries for document '%s'", sa4Var.getKey());
        v8h.diffCollections(sortedSet, sortedSet2, new ru2() { // from class: hzd
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                this.a.lambda$updateEntries$4(sa4Var, (on7) obj);
            }
        }, new ru2() { // from class: izd
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                this.a.lambda$updateEntries$5(sa4Var, (on7) obj);
            }
        });
    }

    @Override // defpackage.qn7
    public void addFieldIndex(kg5 kg5Var) {
        n80.hardAssert(this.h, "IndexManager not started", new Object[0]);
        int i = this.i + 1;
        kg5 kg5VarCreate = kg5.create(i, kg5Var.getCollectionGroup(), kg5Var.getSegments(), kg5Var.getIndexState());
        this.a.p("INSERT INTO index_configuration (index_id, collection_group, index_proto) VALUES(?, ?, ?)", Integer.valueOf(i), kg5VarCreate.getCollectionGroup(), encodeSegments(kg5VarCreate));
        memoizeIndex(kg5VarCreate);
    }

    @Override // defpackage.qn7
    public void addToCollectionParentIndex(iod iodVar) {
        n80.hardAssert(this.h, "IndexManager not started", new Object[0]);
        n80.hardAssert(iodVar.length() % 2 == 1, "Expected a collection path.", new Object[0]);
        if (this.e.a(iodVar)) {
            this.a.p("INSERT OR REPLACE INTO collection_parents (collection_id, parent) VALUES (?, ?)", iodVar.getLastSegment(), bt4.c(iodVar.popLast()));
        }
    }

    @Override // defpackage.qn7
    public void createTargetIndexes(lxf lxfVar) {
        n80.hardAssert(this.h, "IndexManager not started", new Object[0]);
        for (lxf lxfVar2 : getSubTargets(lxfVar)) {
            qn7.a indexType = getIndexType(lxfVar2);
            if (indexType == qn7.a.NONE || indexType == qn7.a.PARTIAL) {
                kg5 kg5VarBuildTargetIndex = new cyf(lxfVar2).buildTargetIndex();
                if (kg5VarBuildTargetIndex != null) {
                    addFieldIndex(kg5VarBuildTargetIndex);
                }
            }
        }
    }

    @Override // defpackage.qn7
    public void deleteAllFieldIndexes() {
        this.a.p("DELETE FROM index_configuration", new Object[0]);
        this.a.p("DELETE FROM index_entries", new Object[0]);
        this.a.p("DELETE FROM index_state", new Object[0]);
        this.g.clear();
        this.f.clear();
    }

    @Override // defpackage.qn7
    public void deleteFieldIndex(kg5 kg5Var) {
        this.a.p("DELETE FROM index_configuration WHERE index_id = ?", Integer.valueOf(kg5Var.getIndexId()));
        this.a.p("DELETE FROM index_entries WHERE index_id = ?", Integer.valueOf(kg5Var.getIndexId()));
        this.a.p("DELETE FROM index_state WHERE index_id = ?", Integer.valueOf(kg5Var.getIndexId()));
        this.g.remove(kg5Var);
        Map<Integer, kg5> map = this.f.get(kg5Var.getCollectionGroup());
        if (map != null) {
            map.remove(Integer.valueOf(kg5Var.getIndexId()));
        }
    }

    @Override // defpackage.qn7
    public List<iod> getCollectionParents(String str) {
        n80.hardAssert(this.h, "IndexManager not started", new Object[0]);
        final ArrayList arrayList = new ArrayList();
        this.a.t("SELECT parent FROM collection_parents WHERE collection_id = ?").b(str).e(new ru2() { // from class: kzd
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                pzd.lambda$getCollectionParents$3(arrayList, (Cursor) obj);
            }
        });
        return arrayList;
    }

    @Override // defpackage.qn7
    public List<fb4> getDocumentsMatchingTarget(lxf lxfVar) {
        n80.hardAssert(this.h, "IndexManager not started", new Object[0]);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (lxf lxfVar2 : getSubTargets(lxfVar)) {
            kg5 fieldIndex = getFieldIndex(lxfVar2);
            if (fieldIndex == null) {
                return null;
            }
            arrayList3.add(Pair.create(lxfVar2, fieldIndex));
        }
        Iterator it = arrayList3.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Pair pair = (Pair) it.next();
            lxf lxfVar3 = (lxf) pair.first;
            kg5 kg5Var = (kg5) pair.second;
            List<fah> arrayValues = lxfVar3.getArrayValues(kg5Var);
            Collection<fah> notInValues = lxfVar3.getNotInValues(kg5Var);
            na1 lowerBound = lxfVar3.getLowerBound(kg5Var);
            na1 upperBound = lxfVar3.getUpperBound(kg5Var);
            if (x59.isDebugEnabled()) {
                x59.debug(k, "Using index '%s' to execute '%s' (Arrays: %s, Lower bound: %s, Upper bound: %s)", kg5Var, lxfVar3, arrayValues, lowerBound, upperBound);
            }
            Object[] objArrGenerateQueryAndBindings = generateQueryAndBindings(lxfVar3, kg5Var.getIndexId(), arrayValues, encodeBound(kg5Var, lxfVar3, lowerBound), lowerBound.isInclusive() ? ">=" : ">", encodeBound(kg5Var, lxfVar3, upperBound), upperBound.isInclusive() ? "<=" : "<", encodeValues(kg5Var, lxfVar3, notInValues));
            arrayList.add(String.valueOf(objArrGenerateQueryAndBindings[0]));
            arrayList2.addAll(Arrays.asList(objArrGenerateQueryAndBindings).subList(1, objArrGenerateQueryAndBindings.length));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(TextUtils.join(" UNION ", arrayList));
        sb.append("ORDER BY directional_value, document_key ");
        sb.append(lxfVar.getKeyOrder().equals(rqb.a.ASCENDING) ? "asc " : "desc ");
        String str = "SELECT DISTINCT document_key FROM (" + sb.toString() + wja.d;
        if (lxfVar.hasLimit()) {
            str = str + " LIMIT " + lxfVar.getLimit();
        }
        n80.hardAssert(arrayList2.size() < 1000, "Cannot perform query with more than 999 bind elements", new Object[0]);
        n0e.d dVarB = this.a.t(str).b(arrayList2.toArray());
        final ArrayList arrayList4 = new ArrayList();
        dVarB.e(new ru2() { // from class: lzd
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                pzd.lambda$getDocumentsMatchingTarget$7(arrayList4, (Cursor) obj);
            }
        });
        x59.debug(k, "Index scan returned %s documents", Integer.valueOf(arrayList4.size()));
        return arrayList4;
    }

    @Override // defpackage.qn7
    public Collection<kg5> getFieldIndexes(String str) {
        n80.hardAssert(this.h, "IndexManager not started", new Object[0]);
        Map<Integer, kg5> map = this.f.get(str);
        return map == null ? Collections.emptyList() : map.values();
    }

    @Override // defpackage.qn7
    public qn7.a getIndexType(lxf lxfVar) {
        qn7.a aVar = qn7.a.FULL;
        List<lxf> subTargets = getSubTargets(lxfVar);
        for (lxf lxfVar2 : subTargets) {
            kg5 fieldIndex = getFieldIndex(lxfVar2);
            if (fieldIndex == null) {
                aVar = qn7.a.NONE;
                break;
            }
            if (fieldIndex.getSegments().size() < lxfVar2.getSegmentCount()) {
                aVar = qn7.a.PARTIAL;
            }
        }
        return (lxfVar.hasLimit() && subTargets.size() > 1 && aVar == qn7.a.FULL) ? qn7.a.PARTIAL : aVar;
    }

    @Override // defpackage.qn7
    @l1b
    public String getNextCollectionGroupToUpdate() {
        n80.hardAssert(this.h, "IndexManager not started", new Object[0]);
        kg5 kg5VarPeek = this.g.peek();
        if (kg5VarPeek != null) {
            return kg5VarPeek.getCollectionGroup();
        }
        return null;
    }

    @Override // defpackage.qn7
    public void start() {
        final HashMap map = new HashMap();
        this.a.t("SELECT index_id, sequence_number, read_time_seconds, read_time_nanos, document_key, largest_batch_id FROM index_state WHERE uid = ?").b(this.c).e(new ru2() { // from class: nzd
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                pzd.lambda$start$1(map, (Cursor) obj);
            }
        });
        this.a.t("SELECT index_id, collection_group, index_proto FROM index_configuration").e(new ru2() { // from class: ozd
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                this.a.lambda$start$2(map, (Cursor) obj);
            }
        });
        this.h = true;
    }

    @Override // defpackage.qn7
    public void updateCollectionGroup(String str, kg5.a aVar) {
        n80.hardAssert(this.h, "IndexManager not started", new Object[0]);
        this.j++;
        for (kg5 kg5Var : getFieldIndexes(str)) {
            kg5 kg5VarCreate = kg5.create(kg5Var.getIndexId(), kg5Var.getCollectionGroup(), kg5Var.getSegments(), kg5.b.create(this.j, aVar));
            this.a.p("REPLACE INTO index_state (index_id, uid,  sequence_number, read_time_seconds, read_time_nanos, document_key, largest_batch_id) VALUES(?, ?, ?, ?, ?, ?, ?)", Integer.valueOf(kg5Var.getIndexId()), this.c, Long.valueOf(this.j), Long.valueOf(aVar.getReadTime().getTimestamp().getSeconds()), Integer.valueOf(aVar.getReadTime().getTimestamp().getNanoseconds()), bt4.c(aVar.getDocumentKey().getPath()), Integer.valueOf(aVar.getLargestBatchId()));
            memoizeIndex(kg5VarCreate);
        }
    }

    @Override // defpackage.qn7
    public void updateIndexEntries(tl7<fb4, sa4> tl7Var) {
        n80.hardAssert(this.h, "IndexManager not started", new Object[0]);
        for (Map.Entry<fb4, sa4> entry : tl7Var) {
            for (kg5 kg5Var : getFieldIndexes(entry.getKey().getCollectionGroup())) {
                SortedSet<on7> existingIndexEntries = getExistingIndexEntries(entry.getKey(), kg5Var);
                SortedSet<on7> sortedSetComputeIndexEntries = computeIndexEntries(entry.getValue(), kg5Var);
                if (!existingIndexEntries.equals(sortedSetComputeIndexEntries)) {
                    updateEntries(entry.getValue(), existingIndexEntries, sortedSetComputeIndexEntries);
                }
            }
        }
    }

    @Override // defpackage.qn7
    public Collection<kg5> getFieldIndexes() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map<Integer, kg5>> it = this.f.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().values());
        }
        return arrayList;
    }

    @Override // defpackage.qn7
    public kg5.a getMinOffset(String str) {
        Collection<kg5> fieldIndexes = getFieldIndexes(str);
        n80.hardAssert(!fieldIndexes.isEmpty(), "minOffset was called for collection without indexes", new Object[0]);
        return getMinOffset(fieldIndexes);
    }

    @Override // defpackage.qn7
    public kg5.a getMinOffset(lxf lxfVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<lxf> it = getSubTargets(lxfVar).iterator();
        while (it.hasNext()) {
            kg5 fieldIndex = getFieldIndex(it.next());
            if (fieldIndex != null) {
                arrayList.add(fieldIndex);
            }
        }
        return getMinOffset(arrayList);
    }
}
