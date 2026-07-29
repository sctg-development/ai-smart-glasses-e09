package defpackage;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class wh6<K, V> extends mh6<K, V> implements d9f<K, V> {
    @Override // defpackage.mh6, defpackage.wg6, defpackage.ch6
    /* JADX INFO: renamed from: delegate */
    public abstract d9f<K, V> m();

    @Override // defpackage.d9f
    @tv1
    public Comparator<? super V> valueComparator() {
        return m().valueComparator();
    }

    @Override // defpackage.mh6, defpackage.wg6, defpackage.ena
    public SortedSet<V> get(@kzb K key) {
        return m().get((Object) key);
    }

    @Override // defpackage.mh6, defpackage.wg6, defpackage.ena
    public SortedSet<V> removeAll(@tv1 Object key) {
        return m().removeAll(key);
    }

    @Override // defpackage.mh6, defpackage.wg6, defpackage.ena
    public SortedSet<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
        return m().replaceValues((Object) key, (Iterable) values);
    }
}
