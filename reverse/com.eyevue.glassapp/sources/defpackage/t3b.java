package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class t3b implements Cloneable {
    public static final /* synthetic */ boolean e = false;
    public final Object a;

    @l1b
    public volatile fah b;

    @k07("lock")
    public fah c;

    @k07("lock")
    public final Map<String, Object> d;

    public t3b(fah fahVar) {
        this.a = new Object();
        this.d = new HashMap();
        n80.hardAssert(fahVar.getValueTypeCase() == fah.c.MAP_VALUE, "ObjectValues should be backed by a MapValue", new Object[0]);
        n80.hardAssert(!ale.isServerTimestamp(fahVar), "ServerTimestamps should not be used as an ObjectValue", new Object[0]);
        this.b = fahVar;
    }

    @l1b
    private static fg9 applyOverlay(fah fahVar, yg5 yg5Var, Map<String, Object> map) {
        fah fahVarExtractNestedValue = extractNestedValue(fahVar, yg5Var);
        fg9.b builder = wah.isMapValue(fahVarExtractNestedValue) ? fahVarExtractNestedValue.getMapValue().toBuilder() : fg9.newBuilder();
        boolean z = false;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Map) {
                fg9 fg9VarApplyOverlay = applyOverlay(fahVar, yg5Var.append(key), (Map) value);
                if (fg9VarApplyOverlay != null) {
                    builder.putFields(key, fah.newBuilder().setMapValue(fg9VarApplyOverlay).build());
                    z = true;
                }
            } else {
                if (value instanceof fah) {
                    builder.putFields(key, (fah) value);
                } else if (builder.containsFields(key)) {
                    n80.hardAssert(value == null, "Expected entry to be a Map, a Value or null", new Object[0]);
                    builder.removeFields(key);
                }
                z = true;
            }
        }
        if (z) {
            return builder.build();
        }
        return null;
    }

    private fah buildProto() {
        fg9 fg9VarApplyOverlay;
        fah fahVarBuild = this.b;
        if (fahVarBuild == null) {
            synchronized (this.a) {
                try {
                    fahVarBuild = this.b;
                    if (fahVarBuild == null) {
                        fahVarBuild = (this.d.isEmpty() || (fg9VarApplyOverlay = applyOverlay(this.c, yg5.c, this.d)) == null) ? this.c : fah.newBuilder().setMapValue(fg9VarApplyOverlay).build();
                        this.b = fahVarBuild;
                        this.c = null;
                        this.d.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fahVarBuild;
    }

    private qg5 extractFieldMask(fg9 fg9Var) {
        HashSet hashSet = new HashSet();
        for (Map.Entry<String, fah> entry : fg9Var.getFieldsMap().entrySet()) {
            yg5 yg5VarFromSingleSegment = yg5.fromSingleSegment(entry.getKey());
            if (wah.isMapValue(entry.getValue())) {
                Set<yg5> mask = extractFieldMask(entry.getValue().getMapValue()).getMask();
                if (mask.isEmpty()) {
                    hashSet.add(yg5VarFromSingleSegment);
                } else {
                    Iterator<yg5> it = mask.iterator();
                    while (it.hasNext()) {
                        hashSet.add(yg5VarFromSingleSegment.append(it.next()));
                    }
                }
            } else {
                hashSet.add(yg5VarFromSingleSegment);
            }
        }
        return qg5.fromSet(hashSet);
    }

    @l1b
    private static fah extractNestedValue(fah fahVar, yg5 yg5Var) {
        if (yg5Var.isEmpty()) {
            return fahVar;
        }
        for (int i = 0; i < yg5Var.length() - 1; i++) {
            fahVar = fahVar.getMapValue().getFieldsOrDefault(yg5Var.getSegment(i), null);
            if (!wah.isMapValue(fahVar)) {
                return null;
            }
        }
        return fahVar.getMapValue().getFieldsOrDefault(yg5Var.getLastSegment(), null);
    }

    public static t3b fromMap(Map<String, fah> map) {
        return new t3b(fah.newBuilder().setMapValue(fg9.newBuilder().putAllFields(map)).build());
    }

    private void setOverlay(yg5 yg5Var, @l1b fah fahVar) {
        synchronized (this.a) {
            try {
                if (this.b != null) {
                    this.c = this.b;
                    this.b = null;
                }
                setOverlay(this.d, yg5Var, fahVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void delete(yg5 yg5Var) {
        n80.hardAssert(!yg5Var.isEmpty(), "Cannot delete field for empty path on ObjectValue", new Object[0]);
        setOverlay(yg5Var, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t3b) {
            return wah.equals(buildProto(), ((t3b) obj).buildProto());
        }
        return false;
    }

    @l1b
    public fah get(yg5 yg5Var) {
        return extractNestedValue(buildProto(), yg5Var);
    }

    public qg5 getFieldMask() {
        return extractFieldMask(buildProto().getMapValue());
    }

    public Map<String, fah> getFieldsMap() {
        return buildProto().getMapValue().getFieldsMap();
    }

    public int hashCode() {
        return buildProto().hashCode();
    }

    public void set(yg5 yg5Var, fah fahVar) {
        n80.hardAssert(!yg5Var.isEmpty(), "Cannot set field for empty path on ObjectValue", new Object[0]);
        setOverlay(yg5Var, fahVar);
    }

    public void setAll(Map<yg5, fah> map) {
        for (Map.Entry<yg5, fah> entry : map.entrySet()) {
            yg5 key = entry.getKey();
            if (entry.getValue() == null) {
                delete(key);
            } else {
                set(key, entry.getValue());
            }
        }
    }

    @kya
    public String toString() {
        return "ObjectValue{internalValue=" + wah.canonicalId(buildProto()) + '}';
    }

    @kya
    public t3b clone() {
        return new t3b(buildProto());
    }

    private static void setOverlay(Map<String, Object> map, yg5 yg5Var, @l1b fah fahVar) {
        Map<String, Object> map2;
        for (int i = 0; i < yg5Var.length() - 1; i++) {
            String segment = yg5Var.getSegment(i);
            Object obj = map.get(segment);
            if (obj instanceof Map) {
                map2 = (Map) obj;
            } else {
                if (obj instanceof fah) {
                    fah fahVar2 = (fah) obj;
                    if (fahVar2.getValueTypeCase() == fah.c.MAP_VALUE) {
                        HashMap map3 = new HashMap(fahVar2.getMapValue().getFieldsMap());
                        map.put(segment, map3);
                        map = map3;
                    }
                }
                map2 = new HashMap<>();
                map.put(segment, map2);
            }
            map = map2;
        }
        map.put(yg5Var.getLastSegment(), fahVar);
    }

    public t3b() {
        this(fah.newBuilder().setMapValue(fg9.getDefaultInstance()).build());
    }
}
