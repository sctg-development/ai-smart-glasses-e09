package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class mh6<K, V> extends wg6<K, V> implements one<K, V> {
    @Override // defpackage.wg6, defpackage.ch6
    /* JADX INFO: renamed from: delegate */
    public abstract one<K, V> m();

    @Override // defpackage.wg6, defpackage.ena
    public Set<Map.Entry<K, V>> entries() {
        return m().entries();
    }

    @Override // defpackage.wg6, defpackage.ena
    public Set<V> get(@kzb K key) {
        return m().get((Object) key);
    }

    @Override // defpackage.wg6, defpackage.ena
    @vn1
    public Set<V> removeAll(@tv1 Object key) {
        return m().removeAll(key);
    }

    @Override // defpackage.wg6, defpackage.ena
    @vn1
    public Set<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
        return m().replaceValues((Object) key, (Iterable) values);
    }
}
