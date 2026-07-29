package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public final class n60<K, V> extends o60<K, V> {
    public static final int F = 3;

    @g17
    @i48
    private static final long serialVersionUID = 0;

    @nkh
    public transient int C;

    private n60() {
        this(12, 3);
    }

    public static <K, V> n60<K, V> create() {
        return new n60<>();
    }

    @g17
    @i48
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        this.C = 3;
        int iH = die.h(stream);
        u(vc2.create());
        die.e(this, stream, iH);
    }

    @g17
    @i48
    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        die.j(this, stream);
    }

    @Override // defpackage.n2, defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // defpackage.u2, defpackage.ena
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ boolean containsEntry(@tv1 Object key, @tv1 Object value) {
        return super.containsEntry(key, value);
    }

    @Override // defpackage.u2, defpackage.ena
    public /* bridge */ /* synthetic */ boolean containsKey(@tv1 Object key) {
        return super.containsKey(key);
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ boolean containsValue(@tv1 Object value) {
        return super.containsValue(value);
    }

    @Override // defpackage.u2, defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ Collection entries() {
        return super.entries();
    }

    @Override // defpackage.n2, defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ boolean equals(@tv1 Object object) {
        return super.equals(object);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.n2, defpackage.u2, defpackage.ena
    public /* bridge */ /* synthetic */ List get(@kzb Object key) {
        return super.get(key);
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ nna keys() {
        return super.keys();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.n2, defpackage.u2, defpackage.f3, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ boolean put(@kzb Object key, @kzb Object value) {
        return super.put(key, value);
    }

    @Override // defpackage.f3, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ boolean putAll(ena multimap) {
        return super.putAll(multimap);
    }

    @Override // defpackage.f3, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ boolean remove(@tv1 Object key, @tv1 Object value) {
        return super.remove(key, value);
    }

    @Override // defpackage.n2, defpackage.u2, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ List removeAll(@tv1 Object key) {
        return super.removeAll(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.n2, defpackage.u2, defpackage.f3, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ List replaceValues(@kzb Object key, Iterable values) {
        return super.replaceValues(key, values);
    }

    @Override // defpackage.u2, defpackage.ena
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // defpackage.f3
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Deprecated
    public void trimToSize() {
        Iterator<Collection<V>> it = o().values().iterator();
        while (it.hasNext()) {
            ((ArrayList) it.next()).trimToSize();
        }
    }

    @Override // defpackage.u2, defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    @Override // defpackage.n2, defpackage.u2
    /* JADX INFO: renamed from: y */
    public List<V> p() {
        return new ArrayList(this.C);
    }

    private n60(int expectedKeys, int expectedValuesPerKey) {
        super(qfc.d(expectedKeys));
        a82.b(expectedValuesPerKey, "expectedValuesPerKey");
        this.C = expectedValuesPerKey;
    }

    public static <K, V> n60<K, V> create(int expectedKeys, int expectedValuesPerKey) {
        return new n60<>(expectedKeys, expectedValuesPerKey);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f3, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ boolean putAll(@kzb Object key, Iterable values) {
        return super.putAll(key, values);
    }

    public static <K, V> n60<K, V> create(ena<? extends K, ? extends V> multimap) {
        return new n60<>(multimap);
    }

    private n60(ena<? extends K, ? extends V> multimap) {
        this(multimap.keySet().size(), multimap instanceof n60 ? ((n60) multimap).C : 3);
        putAll(multimap);
    }
}
