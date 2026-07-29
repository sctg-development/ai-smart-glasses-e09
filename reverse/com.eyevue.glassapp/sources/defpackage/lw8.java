package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public interface lw8<K, V> extends ena<K, V> {
    @Override // defpackage.ena
    Map<K, Collection<V>> asMap();

    @Override // defpackage.ena
    boolean equals(@tv1 Object obj);

    @Override // defpackage.ena
    List<V> get(@kzb K key);

    @Override // defpackage.ena
    @vn1
    List<V> removeAll(@tv1 Object key);

    @Override // defpackage.ena
    @vn1
    List<V> replaceValues(@kzb K key, Iterable<? extends V> values);
}
