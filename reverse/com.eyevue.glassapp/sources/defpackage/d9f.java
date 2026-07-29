package defpackage;

import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public interface d9f<K, V> extends one<K, V> {
    @Override // defpackage.one, defpackage.ena
    Map<K, Collection<V>> asMap();

    @Override // defpackage.one, defpackage.ena
    SortedSet<V> get(@kzb K key);

    @Override // defpackage.one, defpackage.ena
    @vn1
    SortedSet<V> removeAll(@tv1 Object key);

    @Override // defpackage.one, defpackage.ena
    @vn1
    SortedSet<V> replaceValues(@kzb K key, Iterable<? extends V> values);

    @tv1
    Comparator<? super V> valueComparator();
}
