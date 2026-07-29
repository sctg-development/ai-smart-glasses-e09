package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class n2<K, V> extends u2<K, V> implements lw8<K, V> {
    private static final long serialVersionUID = 6588350623831699109L;

    public n2(Map<K, Collection<V>> map) {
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
        return Collections.unmodifiableList((List) collection);
    }

    @Override // defpackage.u2
    public Collection<V> w(@kzb K key, Collection<V> collection) {
        return x(key, (List) collection, null);
    }

    @Override // defpackage.u2
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public abstract List<V> p();

    @Override // defpackage.u2
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public List<V> t() {
        return Collections.emptyList();
    }

    @Override // defpackage.u2, defpackage.ena
    public List<V> get(@kzb K key) {
        return (List) super.get((Object) key);
    }

    @Override // defpackage.u2, defpackage.ena
    @vn1
    public List<V> removeAll(@tv1 Object key) {
        return (List) super.removeAll(key);
    }

    @Override // defpackage.u2, defpackage.f3, defpackage.ena
    @vn1
    public List<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
        return (List) super.replaceValues((Object) key, (Iterable) values);
    }
}
