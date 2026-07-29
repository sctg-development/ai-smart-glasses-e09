package defpackage;

import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class th6<K, V> extends tg6<K, V> implements SortedMap<K, V> {

    public class a extends lg9.g0<K, V> {
        public a() {
            super(th6.this);
        }
    }

    public static int m(@tv1 Comparator<?> comparator, @tv1 Object o1, @tv1 Object o2) {
        return comparator == null ? ((Comparable) o1).compareTo(o2) : comparator.compare(o1, o2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.tg6
    public boolean c(@tv1 Object key) {
        try {
            return m(comparator(), tailMap(key).firstKey(), key) == 0;
        } catch (ClassCastException | NullPointerException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // java.util.SortedMap
    @tv1
    public Comparator<? super K> comparator() {
        return m().comparator();
    }

    @Override // java.util.SortedMap
    @kzb
    public K firstKey() {
        return m().firstKey();
    }

    public SortedMap<K, V> headMap(@kzb K toKey) {
        return m().headMap(toKey);
    }

    @Override // defpackage.tg6, defpackage.ch6
    /* JADX INFO: renamed from: k */
    public abstract SortedMap<K, V> m();

    public SortedMap<K, V> l(K fromKey, K toKey) {
        bqc.checkArgument(m(comparator(), fromKey, toKey) <= 0, "fromKey must be <= toKey");
        return tailMap(fromKey).headMap(toKey);
    }

    @Override // java.util.SortedMap
    @kzb
    public K lastKey() {
        return m().lastKey();
    }

    public SortedMap<K, V> subMap(@kzb K fromKey, @kzb K toKey) {
        return m().subMap(fromKey, toKey);
    }

    public SortedMap<K, V> tailMap(@kzb K fromKey) {
        return m().tailMap(fromKey);
    }
}
