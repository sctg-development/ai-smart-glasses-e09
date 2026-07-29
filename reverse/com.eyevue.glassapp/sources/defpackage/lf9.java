package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class lf9<K, V> extends LinkedHashMap<K, V> {
    public static final lf9<?, ?> b;
    public boolean a;

    static {
        lf9<?, ?> lf9Var = new lf9<>();
        b = lf9Var;
        lf9Var.makeImmutable();
    }

    private lf9() {
        this.a = true;
    }

    public static <K, V> int a(Map<K, V> a) {
        int iCalculateHashCodeForObject = 0;
        for (Map.Entry<K, V> entry : a.entrySet()) {
            iCalculateHashCodeForObject += calculateHashCodeForObject(entry.getValue()) ^ calculateHashCodeForObject(entry.getKey());
        }
        return iCalculateHashCodeForObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <K, V> Map<K, V> b(Map<K, V> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(((map.size() * 4) / 3) + 1);
        for (Map.Entry<K, V> entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), copy(entry.getValue()));
        }
        return linkedHashMap;
    }

    public static <K, V> boolean c(Map<K, V> a, Map<K, V> b2) {
        if (a == b2) {
            return true;
        }
        if (a.size() != b2.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : a.entrySet()) {
            if (!b2.containsKey(entry.getKey()) || !equals(entry.getValue(), b2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    private static int calculateHashCodeForObject(Object a) {
        if (a instanceof byte[]) {
            return cx7.hashCode((byte[]) a);
        }
        if (a instanceof cx7.d) {
            throw new UnsupportedOperationException();
        }
        return a.hashCode();
    }

    private static void checkForNullKeysAndValues(Map<?, ?> m) {
        for (Object obj : m.keySet()) {
            cx7.a(obj);
            cx7.a(m.get(obj));
        }
    }

    private static Object copy(Object object) {
        if (!(object instanceof byte[])) {
            return object;
        }
        byte[] bArr = (byte[]) object;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public static <K, V> lf9<K, V> emptyMapField() {
        return (lf9<K, V>) b;
    }

    private void ensureMutable() {
        if (!isMutable()) {
            throw new UnsupportedOperationException();
        }
    }

    private static boolean equals(Object a, Object b2) {
        return ((a instanceof byte[]) && (b2 instanceof byte[])) ? Arrays.equals((byte[]) a, (byte[]) b2) : a.equals(b2);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        ensureMutable();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return a(this);
    }

    public boolean isMutable() {
        return this.a;
    }

    public void makeImmutable() {
        this.a = false;
    }

    public void mergeFrom(lf9<K, V> other) {
        ensureMutable();
        if (other.isEmpty()) {
            return;
        }
        putAll(other);
    }

    public lf9<K, V> mutableCopy() {
        return isEmpty() ? new lf9<>() : new lf9<>(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        ensureMutable();
        cx7.a(k);
        cx7.a(v);
        return (V) super.put(k, v);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> m) {
        ensureMutable();
        checkForNullKeysAndValues(m);
        super.putAll(m);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        ensureMutable();
        return (V) super.remove(obj);
    }

    private lf9(Map<K, V> mapData) {
        super(mapData);
        this.a = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object object) {
        return (object instanceof Map) && c(this, (Map) object);
    }

    public V put(Map.Entry<K, V> entry) {
        return put(entry.getKey(), entry.getValue());
    }
}
