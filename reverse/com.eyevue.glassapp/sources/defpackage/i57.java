package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public final class i57<K, V> extends j57<K, V> {
    public static final int F = 2;

    @g17
    @i48
    private static final long serialVersionUID = 0;

    @nkh
    public transient int C;

    private i57() {
        this(12, 2);
    }

    public static <K, V> i57<K, V> create() {
        return new i57<>();
    }

    @g17
    @i48
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        this.C = 2;
        int iH = die.h(stream);
        u(qfc.d(12));
        die.e(this, stream, iH);
    }

    @g17
    @i48
    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        die.j(this, stream);
    }

    @Override // defpackage.s4, defpackage.f3, defpackage.ena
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

    @Override // defpackage.s4, defpackage.u2, defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ Set entries() {
        return super.entries();
    }

    @Override // defpackage.s4, defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ boolean equals(@tv1 Object object) {
        return super.equals(object);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.s4, defpackage.u2, defpackage.ena
    public /* bridge */ /* synthetic */ Set get(@kzb Object key) {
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
    @Override // defpackage.s4, defpackage.u2, defpackage.f3, defpackage.ena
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

    @Override // defpackage.s4, defpackage.u2, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ Set removeAll(@tv1 Object key) {
        return super.removeAll(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.s4, defpackage.u2, defpackage.f3, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ Set replaceValues(@kzb Object key, Iterable values) {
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

    @Override // defpackage.u2, defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    @Override // defpackage.s4, defpackage.u2
    /* JADX INFO: renamed from: y */
    public Set<V> p() {
        return qfc.e(this.C);
    }

    private i57(int expectedKeys, int expectedValuesPerKey) {
        super(qfc.d(expectedKeys));
        this.C = 2;
        bqc.checkArgument(expectedValuesPerKey >= 0);
        this.C = expectedValuesPerKey;
    }

    public static <K, V> i57<K, V> create(int expectedKeys, int expectedValuesPerKey) {
        return new i57<>(expectedKeys, expectedValuesPerKey);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f3, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ boolean putAll(@kzb Object key, Iterable values) {
        return super.putAll(key, values);
    }

    public static <K, V> i57<K, V> create(ena<? extends K, ? extends V> multimap) {
        return new i57<>(multimap);
    }

    private i57(ena<? extends K, ? extends V> multimap) {
        super(qfc.d(multimap.keySet().size()));
        this.C = 2;
        putAll(multimap);
    }
}
