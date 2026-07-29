package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public final class fk5<K, V> extends gk5<K, V> implements lw8<K, V> {
    public fk5(lw8<K, V> unfiltered, rqc<? super K> keyPredicate) {
        super(unfiltered, keyPredicate);
    }

    @Override // defpackage.gk5, defpackage.ena
    public List<V> get(@kzb K key) {
        return (List) super.get((Object) key);
    }

    @Override // defpackage.gk5, defpackage.ena
    public List<V> removeAll(@tv1 Object key) {
        return (List) super.removeAll(key);
    }

    @Override // defpackage.f3, defpackage.ena
    public List<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
        return (List) super.replaceValues((Object) key, (Iterable) values);
    }

    @Override // defpackage.gk5, defpackage.ik5
    public lw8<K, V> unfiltered() {
        return (lw8) super.unfiltered();
    }
}
