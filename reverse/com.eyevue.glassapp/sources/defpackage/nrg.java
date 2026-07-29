package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public class nrg<K, V> extends w4<K, V> {

    @g17
    @i48
    private static final long serialVersionUID = 0;
    public transient Comparator<? super K> C;
    public transient Comparator<? super V> F;

    public nrg(Comparator<? super K> keyComparator, Comparator<? super V> valueComparator) {
        super(new TreeMap(keyComparator));
        this.C = keyComparator;
        this.F = valueComparator;
    }

    public static <K extends Comparable, V extends Comparable> nrg<K, V> create() {
        return new nrg<>(wqb.natural(), wqb.natural());
    }

    @g17
    @i48
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Comparator<? super K> comparator = (Comparator) stream.readObject();
        Objects.requireNonNull(comparator);
        this.C = comparator;
        Comparator<? super V> comparator2 = (Comparator) stream.readObject();
        Objects.requireNonNull(comparator2);
        this.F = comparator2;
        u(new TreeMap(this.C));
        die.d(this, stream);
    }

    @g17
    @i48
    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(keyComparator());
        stream.writeObject(valueComparator());
        die.j(this, stream);
    }

    @Override // defpackage.y4, defpackage.s4
    /* JADX INFO: renamed from: A */
    public SortedSet<V> p() {
        return new TreeSet(this.F);
    }

    @Override // defpackage.u2, defpackage.f3
    public Map<K, Collection<V>> a() {
        return r();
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

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Deprecated
    public Comparator<? super K> keyComparator() {
        return this.C;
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.u2
    public Collection<V> q(@kzb K key) {
        if (key == 0) {
            keyComparator().compare(key, key);
        }
        return super.q(key);
    }

    @Override // defpackage.f3, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ boolean remove(@tv1 Object key, @tv1 Object value) {
        return super.remove(key, value);
    }

    @Override // defpackage.y4, defpackage.s4, defpackage.u2, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ SortedSet removeAll(@tv1 Object key) {
        return super.removeAll(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.y4, defpackage.s4, defpackage.u2, defpackage.f3, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ SortedSet replaceValues(@kzb Object key, Iterable values) {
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

    @Override // defpackage.d9f
    public Comparator<? super V> valueComparator() {
        return this.F;
    }

    @Override // defpackage.y4, defpackage.u2, defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    public static <K, V> nrg<K, V> create(Comparator<? super K> keyComparator, Comparator<? super V> valueComparator) {
        return new nrg<>((Comparator) bqc.checkNotNull(keyComparator), (Comparator) bqc.checkNotNull(valueComparator));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f3, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ boolean putAll(@kzb Object key, Iterable values) {
        return super.putAll(key, values);
    }

    public static <K extends Comparable, V extends Comparable> nrg<K, V> create(ena<? extends K, ? extends V> multimap) {
        return new nrg<>(wqb.natural(), wqb.natural(), multimap);
    }

    @Override // defpackage.w4, defpackage.y4, defpackage.s4, defpackage.f3, defpackage.ena
    public NavigableMap<K, Collection<V>> asMap() {
        return (NavigableMap) super.asMap();
    }

    @Override // defpackage.w4, defpackage.f3, defpackage.ena
    public NavigableSet<K> keySet() {
        return (NavigableSet) super.keySet();
    }

    private nrg(Comparator<? super K> keyComparator, Comparator<? super V> valueComparator, ena<? extends K, ? extends V> multimap) {
        this(keyComparator, valueComparator);
        putAll(multimap);
    }

    @Override // defpackage.y4, defpackage.s4, defpackage.u2, defpackage.ena
    @g17
    public NavigableSet<V> get(@kzb K key) {
        return (NavigableSet) super.get((Object) key);
    }
}
