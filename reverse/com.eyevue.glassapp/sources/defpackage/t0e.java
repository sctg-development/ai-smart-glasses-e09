package defpackage;

import android.database.Cursor;
import com.google.firebase.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class t0e implements igd {

    @mkh
    public static final int e = 9;
    public final n0e a;
    public final n09 b;
    public qn7 c;
    public final c d = new c();

    public enum b {
        NO_DOCUMENT(1),
        FOUND_DOCUMENT(2),
        UNKNOWN_DOCUMENT(3),
        INVALID_DOCUMENT(4);

        public final int a;

        b(int i) {
            this.a = i;
        }

        public static b a(doa doaVar) {
            if (doaVar.isNoDocument()) {
                return NO_DOCUMENT;
            }
            if (doaVar.isFoundDocument()) {
                return FOUND_DOCUMENT;
            }
            if (doaVar.isUnknownDocument()) {
                return UNKNOWN_DOCUMENT;
            }
            n80.hardAssert(!doaVar.isValidDocument(), "MutableDocument has an unknown type", new Object[0]);
            return INVALID_DOCUMENT;
        }
    }

    public static class c {
        public final ConcurrentHashMap<a, b> a;

        public static class a {
            public final String a;
            public final int b;
            public final int c;

            public a(String str, int i, int i2) {
                this.a = str;
                this.b = i;
                this.c = i2;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.b == aVar.b && this.c == aVar.c && Objects.equals(this.a, aVar.a);
            }

            public int hashCode() {
                return Objects.hash(this.a, Integer.valueOf(this.b), Integer.valueOf(this.c));
            }

            @kya
            public String toString() {
                return "DocumentTypeBackfiller.BackfillKey(path=" + this.a + ", readTimeSeconds=" + this.b + ", readTimeNanos=" + this.c + wja.d;
            }
        }

        public static class b {
            public final String a;
            public final Object[] b;
            public final int c;

            public b(String str, Object[] objArr, int i) {
                this.a = str;
                this.b = objArr;
                this.c = i;
            }
        }

        private c() {
            this.a = new ConcurrentHashMap<>();
        }

        public void a(n0e n0eVar) {
            while (true) {
                b bVarB = b();
                if (bVarB == null) {
                    return;
                } else {
                    n0eVar.p(bVarB.a, bVarB.b);
                }
            }
        }

        @i1b
        public b b() {
            if (this.a.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            Iterator<a> it = this.a.keySet().iterator();
            int i = 0;
            while (it.hasNext() && arrayList.size() < 900) {
                a next = it.next();
                b bVarRemove = this.a.remove(next);
                if (bVarRemove != null) {
                    i++;
                    arrayList.add(next.a);
                    int size = arrayList.size();
                    arrayList.add(Integer.valueOf(next.b));
                    int size2 = arrayList.size();
                    arrayList.add(Integer.valueOf(next.c));
                    int size3 = arrayList.size();
                    arrayList.add(Integer.valueOf(bVarRemove.a));
                    int size4 = arrayList.size();
                    sb.append(" WHEN path=?");
                    sb.append(size);
                    sb.append(" AND read_time_seconds=?");
                    sb.append(size2);
                    sb.append(" AND read_time_nanos=?");
                    sb.append(size3);
                    sb.append(" THEN ?");
                    sb.append(size4);
                    if (sb2.length() > 0) {
                        sb2.append(" OR");
                    }
                    sb2.append(" (path=?");
                    sb2.append(size);
                    sb2.append(" AND read_time_seconds=?");
                    sb2.append(size2);
                    sb2.append(" AND read_time_nanos=?");
                    sb2.append(size3);
                    sb2.append(')');
                }
            }
            if (i == 0) {
                return null;
            }
            return new b("UPDATE remote_documents SET document_type = CASE" + ((Object) sb) + " ELSE NULL END WHERE" + ((Object) sb2), arrayList.toArray(), i);
        }

        public void c(String str, int i, int i2, doa doaVar) {
            this.a.putIfAbsent(new a(str, i, i2), b.a(doaVar));
        }
    }

    public t0e(n0e n0eVar, n09 n09Var) {
        this.a = n0eVar;
        this.b = n09Var;
    }

    private doa decodeMaybeDocument(byte[] bArr, int i, int i2) {
        try {
            return this.b.a(ys9.parseFrom(bArr)).setReadTime(new v7f(new Timestamp(i, i2)));
        } catch (j18 e2) {
            throw n80.fail("MaybeDocument failed to parse: %s", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getAll$0(km0 km0Var, Map map, Cursor cursor) {
        processRowInBackground(km0Var, map, cursor, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getAll$1(km0 km0Var, Map map, fn6 fn6Var, f3d f3dVar, Cursor cursor) {
        processRowInBackground(km0Var, map, cursor, fn6Var);
        if (f3dVar != null) {
            f3dVar.incrementDocumentReadCount();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$getDocumentsMatchingQuery$3(d3d d3dVar, Set set, doa doaVar) {
        return Boolean.valueOf(d3dVar.matches(doaVar) || set.contains(doaVar.getKey()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$processRowInBackground$2(byte[] bArr, int i, int i2, boolean z, String str, fn6 fn6Var, Map map) {
        doa doaVarDecodeMaybeDocument = decodeMaybeDocument(bArr, i, i2);
        if (z) {
            this.d.c(str, i, i2, doaVarDecodeMaybeDocument);
        }
        if (fn6Var == null || ((Boolean) fn6Var.apply(doaVarDecodeMaybeDocument)).booleanValue()) {
            synchronized (map) {
                map.put(doaVarDecodeMaybeDocument.getKey(), doaVarDecodeMaybeDocument);
            }
        }
    }

    private void processRowInBackground(km0 km0Var, final Map<fb4, doa> map, Cursor cursor, @i1b final fn6<doa, Boolean> fn6Var) {
        final byte[] blob = cursor.getBlob(0);
        final int i = cursor.getInt(1);
        final int i2 = cursor.getInt(2);
        final boolean zIsNull = cursor.isNull(3);
        final String string = cursor.getString(4);
        Runnable runnable = new Runnable() { // from class: p0e
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$processRowInBackground$2(blob, i, i2, zIsNull, string, fn6Var, map);
            }
        };
        if (cursor.isFirst() && cursor.isLast()) {
            runnable.run();
        } else {
            km0Var.submit(runnable);
        }
    }

    @Override // defpackage.igd
    public void add(doa doaVar, v7f v7fVar) {
        n80.hardAssert(!v7fVar.equals(v7f.b), "Cannot add document to the RemoteDocumentCache with a read time of zero", new Object[0]);
        fb4 key = doaVar.getKey();
        Timestamp timestamp = v7fVar.getTimestamp();
        this.a.p("INSERT OR REPLACE INTO remote_documents (path, path_length, read_time_seconds, read_time_nanos, document_type, contents) VALUES (?, ?, ?, ?, ?, ?)", bt4.c(key.getPath()), Integer.valueOf(key.getPath().length()), Long.valueOf(timestamp.getSeconds()), Integer.valueOf(timestamp.getNanoseconds()), Integer.valueOf(b.a(doaVar).a), this.b.d(doaVar).toByteArray());
        this.c.addToCollectionParentIndex(doaVar.getKey().getCollectionPath());
    }

    @Override // defpackage.igd
    public doa get(fb4 fb4Var) {
        return getAll(Collections.singletonList(fb4Var)).get(fb4Var);
    }

    @Override // defpackage.igd
    public Map<fb4, doa> getAll(Iterable<fb4> iterable) {
        final HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (fb4 fb4Var : iterable) {
            arrayList.add(bt4.c(fb4Var.getPath()));
            map.put(fb4Var, doa.newInvalidDocument(fb4Var));
        }
        n0e.b bVar = new n0e.b(this.a, "SELECT contents, read_time_seconds, read_time_nanos, document_type, path FROM remote_documents WHERE path IN (", arrayList, ") ORDER BY path");
        final km0 km0Var = new km0();
        while (bVar.c()) {
            bVar.d().e(new ru2() { // from class: r0e
                @Override // defpackage.ru2
                public final void accept(Object obj) {
                    this.a.lambda$getAll$0(km0Var, map, (Cursor) obj);
                }
            });
        }
        km0Var.drain();
        this.d.a(this.a);
        synchronized (map) {
        }
        return map;
    }

    @Override // defpackage.igd
    public Map<fb4, doa> getDocumentsMatchingQuery(d3d d3dVar, kg5.a aVar, @tya Set<fb4> set) {
        return getDocumentsMatchingQuery(d3dVar, aVar, set, null);
    }

    @Override // defpackage.igd
    public void removeAll(Collection<fb4> collection) {
        if (collection.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        tl7<fb4, sa4> tl7VarEmptyDocumentMap = xa4.emptyDocumentMap();
        for (fb4 fb4Var : collection) {
            arrayList.add(bt4.c(fb4Var.getPath()));
            tl7VarEmptyDocumentMap = tl7VarEmptyDocumentMap.insert(fb4Var, doa.newNoDocument(fb4Var, v7f.b));
        }
        n0e.b bVar = new n0e.b(this.a, "DELETE FROM remote_documents WHERE path IN (", arrayList, wja.d);
        while (bVar.c()) {
            bVar.a();
        }
        this.c.updateIndexEntries(tl7VarEmptyDocumentMap);
    }

    @Override // defpackage.igd
    public void setIndexManager(qn7 qn7Var) {
        this.c = qn7Var;
    }

    @Override // defpackage.igd
    public Map<fb4, doa> getDocumentsMatchingQuery(final d3d d3dVar, kg5.a aVar, @tya final Set<fb4> set, @i1b f3d f3dVar) {
        return getAll(Collections.singletonList(d3dVar.getPath()), aVar, Integer.MAX_VALUE, b.FOUND_DOCUMENT, new fn6() { // from class: s0e
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return t0e.lambda$getDocumentsMatchingQuery$3(d3dVar, set, (doa) obj);
            }
        }, f3dVar);
    }

    @Override // defpackage.igd
    public Map<fb4, doa> getAll(String str, kg5.a aVar, int i) {
        List<iod> collectionParents = this.c.getCollectionParents(str);
        ArrayList arrayList = new ArrayList(collectionParents.size());
        Iterator<iod> it = collectionParents.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().append(str));
        }
        if (arrayList.isEmpty()) {
            return Collections.emptyMap();
        }
        if (arrayList.size() * 9 < 900) {
            return getAll(arrayList, aVar, i, null);
        }
        HashMap map = new HashMap();
        int i2 = 0;
        while (i2 < arrayList.size()) {
            int i3 = i2 + 100;
            map.putAll(getAll(arrayList.subList(i2, Math.min(arrayList.size(), i3)), aVar, i, null));
            i2 = i3;
        }
        return v8h.firstNEntries(map, i, kg5.a.b);
    }

    private Map<fb4, doa> getAll(List<iod> list, kg5.a aVar, int i, @i1b b bVar, @i1b final fn6<doa, Boolean> fn6Var, @i1b final f3d f3dVar) {
        String str;
        Timestamp timestamp = aVar.getReadTime().getTimestamp();
        fb4 documentKey = aVar.getDocumentKey();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT contents, read_time_seconds, read_time_nanos, document_type, path FROM remote_documents WHERE path >= ? AND path < ? AND path_length = ? ");
        if (bVar == null) {
            str = "";
        } else {
            str = " AND (document_type IS NULL OR document_type = ?) ";
        }
        sb.append(str);
        sb.append("AND (read_time_seconds > ? OR ( read_time_seconds = ? AND read_time_nanos > ?) OR ( read_time_seconds = ? AND read_time_nanos = ? and path > ?)) ");
        StringBuilder sbRepeatSequence = v8h.repeatSequence(sb.toString(), list.size(), " UNION ");
        sbRepeatSequence.append("ORDER BY read_time_seconds, read_time_nanos, path LIMIT ?");
        int i2 = 0;
        Object[] objArr = new Object[(((bVar != null ? 1 : 0) + 9) * list.size()) + 1];
        for (iod iodVar : list) {
            String strC = bt4.c(iodVar);
            objArr[i2] = strC;
            objArr[i2 + 1] = bt4.d(strC);
            int i3 = i2 + 3;
            objArr[i2 + 2] = Integer.valueOf(iodVar.length() + 1);
            if (bVar != null) {
                objArr[i3] = Integer.valueOf(bVar.a);
                i3 = i2 + 4;
            }
            objArr[i3] = Long.valueOf(timestamp.getSeconds());
            objArr[i3 + 1] = Long.valueOf(timestamp.getSeconds());
            objArr[i3 + 2] = Integer.valueOf(timestamp.getNanoseconds());
            objArr[i3 + 3] = Long.valueOf(timestamp.getSeconds());
            objArr[i3 + 4] = Integer.valueOf(timestamp.getNanoseconds());
            objArr[i3 + 5] = bt4.c(documentKey.getPath());
            i2 = i3 + 6;
        }
        objArr[i2] = Integer.valueOf(i);
        final km0 km0Var = new km0();
        final HashMap map = new HashMap();
        this.a.t(sbRepeatSequence.toString()).b(objArr).e(new ru2() { // from class: q0e
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                this.a.lambda$getAll$1(km0Var, map, fn6Var, f3dVar, (Cursor) obj);
            }
        });
        km0Var.drain();
        this.d.a(this.a);
        synchronized (map) {
        }
        return map;
    }

    private Map<fb4, doa> getAll(List<iod> list, kg5.a aVar, int i, @i1b fn6<doa, Boolean> fn6Var) {
        return getAll(list, aVar, i, null, fn6Var, null);
    }
}
