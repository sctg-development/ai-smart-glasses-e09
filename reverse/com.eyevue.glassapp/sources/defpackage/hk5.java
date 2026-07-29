package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public final class hk5<K, V> extends gk5<K, V> implements kk5<K, V> {

    public class a extends gk5<K, V>.c implements Set<Map.Entry<K, V>> {
        public a() {
            super();
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@tv1 Object o) {
            return sne.a(this, o);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return sne.b(this);
        }
    }

    public hk5(one<K, V> unfiltered, rqc<? super K> keyPredicate) {
        super(unfiltered, keyPredicate);
    }

    @Override // defpackage.gk5, defpackage.f3
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set<Map.Entry<K, V>> b() {
        return new a();
    }

    @Override // defpackage.f3, defpackage.ena
    public Set<Map.Entry<K, V>> entries() {
        return (Set) super.entries();
    }

    @Override // defpackage.gk5, defpackage.ena
    public Set<V> get(@kzb K key) {
        return (Set) super.get((Object) key);
    }

    @Override // defpackage.gk5, defpackage.ena
    public Set<V> removeAll(@tv1 Object key) {
        return (Set) super.removeAll(key);
    }

    @Override // defpackage.f3, defpackage.ena
    public Set<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
        return (Set) super.replaceValues((Object) key, (Iterable) values);
    }

    @Override // defpackage.gk5, defpackage.ik5
    public one<K, V> unfiltered() {
        return (one) this.f;
    }
}
