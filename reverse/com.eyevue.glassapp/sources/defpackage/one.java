package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public interface one<K, V> extends ena<K, V> {
    @Override // defpackage.ena
    Map<K, Collection<V>> asMap();

    @Override // defpackage.ena
    Set<Map.Entry<K, V>> entries();

    @Override // defpackage.ena
    boolean equals(@tv1 Object obj);

    @Override // defpackage.ena
    Set<V> get(@kzb K key);

    @Override // defpackage.ena
    @vn1
    Set<V> removeAll(@tv1 Object key);

    @Override // defpackage.ena
    @vn1
    Set<V> replaceValues(@kzb K key, Iterable<? extends V> values);
}
