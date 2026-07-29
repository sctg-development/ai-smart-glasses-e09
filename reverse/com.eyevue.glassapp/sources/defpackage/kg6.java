package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class kg6<K, V> extends wg6<K, V> implements lw8<K, V> {
    @Override // defpackage.wg6, defpackage.ch6
    /* JADX INFO: renamed from: delegate */
    public abstract lw8<K, V> m();

    @Override // defpackage.wg6, defpackage.ena
    public List<V> get(@kzb K key) {
        return m().get((Object) key);
    }

    @Override // defpackage.wg6, defpackage.ena
    @vn1
    public List<V> removeAll(@tv1 Object key) {
        return m().removeAll(key);
    }

    @Override // defpackage.wg6, defpackage.ena
    @vn1
    public List<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
        return m().replaceValues((Object) key, (Iterable) values);
    }
}
