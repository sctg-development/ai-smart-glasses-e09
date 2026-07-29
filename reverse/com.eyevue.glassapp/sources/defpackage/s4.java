package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class s4<K, V> extends u2<K, V> implements one<K, V> {
    private static final long serialVersionUID = 7431625294878419160L;

    public s4(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // defpackage.f3, defpackage.ena
    public Map<K, Collection<V>> asMap() {
        return super.asMap();
    }

    @Override // defpackage.f3, defpackage.ena
    public boolean equals(@tv1 Object object) {
        return super.equals(object);
    }

    @Override // defpackage.u2, defpackage.f3, defpackage.ena
    @vn1
    public boolean put(@kzb K key, @kzb V value) {
        return super.put(key, value);
    }

    @Override // defpackage.u2
    public <E> Collection<E> v(Collection<E> collection) {
        return Collections.unmodifiableSet((Set) collection);
    }

    @Override // defpackage.u2
    public Collection<V> w(@kzb K key, Collection<V> collection) {
        return new u2.n(key, (Set) collection);
    }

    @Override // defpackage.u2
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public abstract Set<V> p();

    @Override // defpackage.u2
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public Set<V> t() {
        return Collections.emptySet();
    }

    @Override // defpackage.u2, defpackage.f3, defpackage.ena
    public Set<Map.Entry<K, V>> entries() {
        return (Set) super.entries();
    }

    @Override // defpackage.u2, defpackage.ena
    public Set<V> get(@kzb K key) {
        return (Set) super.get((Object) key);
    }

    @Override // defpackage.u2, defpackage.ena
    @vn1
    public Set<V> removeAll(@tv1 Object key) {
        return (Set) super.removeAll(key);
    }

    @Override // defpackage.u2, defpackage.f3, defpackage.ena
    @vn1
    public Set<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
        return (Set) super.replaceValues((Object) key, (Iterable) values);
    }
}
