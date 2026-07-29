package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public final class ek5<K, V> extends ck5<K, V> implements kk5<K, V> {
    public ek5(one<K, V> unfiltered, rqc<? super Map.Entry<K, V>> predicate) {
        super(unfiltered, predicate);
    }

    @Override // defpackage.ck5, defpackage.f3
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Set<Map.Entry<K, V>> b() {
        return sne.filter(unfiltered().entries(), entryPredicate());
    }

    @Override // defpackage.f3, defpackage.ena
    public Set<Map.Entry<K, V>> entries() {
        return (Set) super.entries();
    }

    @Override // defpackage.ck5, defpackage.ena
    public Set<V> get(@kzb K key) {
        return (Set) super.get((Object) key);
    }

    @Override // defpackage.ck5, defpackage.ena
    public Set<V> removeAll(@tv1 Object key) {
        return (Set) super.removeAll(key);
    }

    @Override // defpackage.f3, defpackage.ena
    public Set<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
        return (Set) super.replaceValues((Object) key, (Iterable) values);
    }

    @Override // defpackage.ck5, defpackage.ik5
    public one<K, V> unfiltered() {
        return (one) this.f;
    }
}
