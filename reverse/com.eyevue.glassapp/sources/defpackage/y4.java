package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class y4<K, V> extends s4<K, V> implements d9f<K, V> {
    private static final long serialVersionUID = 430848587173315748L;

    public y4(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // defpackage.s4
    /* JADX INFO: renamed from: A */
    public abstract SortedSet<V> p();

    @Override // defpackage.s4
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public SortedSet<V> t() {
        return (SortedSet<V>) v(p());
    }

    @Override // defpackage.s4, defpackage.u2
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public <E> SortedSet<E> v(Collection<E> collection) {
        return collection instanceof NavigableSet ? sne.unmodifiableNavigableSet((NavigableSet) collection) : Collections.unmodifiableSortedSet((SortedSet) collection);
    }

    @Override // defpackage.s4, defpackage.f3, defpackage.ena
    public Map<K, Collection<V>> asMap() {
        return super.asMap();
    }

    @Override // defpackage.u2, defpackage.f3, defpackage.ena
    public Collection<V> values() {
        return super.values();
    }

    @Override // defpackage.s4, defpackage.u2
    public Collection<V> w(@kzb K key, Collection<V> collection) {
        return collection instanceof NavigableSet ? new u2.m(key, (NavigableSet) collection, null) : new u2.o(key, (SortedSet) collection, null);
    }

    @Override // defpackage.s4, defpackage.u2, defpackage.ena
    public SortedSet<V> get(@kzb K key) {
        return (SortedSet) super.get((Object) key);
    }

    @Override // defpackage.s4, defpackage.u2, defpackage.ena
    @vn1
    public SortedSet<V> removeAll(@tv1 Object key) {
        return (SortedSet) super.removeAll(key);
    }

    @Override // defpackage.s4, defpackage.u2, defpackage.f3, defpackage.ena
    @vn1
    public SortedSet<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
        return (SortedSet) super.replaceValues((Object) key, (Iterable) values);
    }
}
