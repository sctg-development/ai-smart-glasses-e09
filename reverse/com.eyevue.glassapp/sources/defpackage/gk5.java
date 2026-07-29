package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public class gk5<K, V> extends f3<K, V> implements ik5<K, V> {
    public final ena<K, V> f;
    public final rqc<? super K> m;

    public static class a<K, V> extends ig6<V> {

        @kzb
        public final K a;

        public a(@kzb K key) {
            this.a = key;
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.List
        public boolean add(@kzb V v) {
            add(0, v);
            return true;
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.List
        public boolean addAll(Collection<? extends V> collection) {
            addAll(0, collection);
            return true;
        }

        @Override // defpackage.ig6, defpackage.pf6, defpackage.ch6
        public List<V> m() {
            return Collections.emptyList();
        }

        @Override // defpackage.ig6, java.util.List
        public void add(int index, @kzb V element) {
            bqc.checkPositionIndex(index, 0);
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.a);
        }

        @Override // defpackage.ig6, java.util.List
        @vn1
        public boolean addAll(int index, Collection<? extends V> elements) {
            bqc.checkNotNull(elements);
            bqc.checkPositionIndex(index, 0);
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.a);
        }
    }

    public static class b<K, V> extends lh6<V> {

        @kzb
        public final K a;

        public b(@kzb K key) {
            this.a = key;
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.List
        public boolean add(@kzb V element) {
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.a);
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.List
        public boolean addAll(Collection<? extends V> collection) {
            bqc.checkNotNull(collection);
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.a);
        }

        @Override // defpackage.lh6, defpackage.pf6, defpackage.ch6
        public Set<V> m() {
            return Collections.emptySet();
        }
    }

    public class c extends pf6<Map.Entry<K, V>> {
        public c() {
        }

        @Override // defpackage.pf6, defpackage.ch6
        /* JADX INFO: renamed from: a */
        public Collection<Map.Entry<K, V>> m() {
            return p82.filter(gk5.this.f.entries(), gk5.this.entryPredicate());
        }

        @Override // defpackage.pf6, java.util.Collection
        public boolean remove(@tv1 Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (gk5.this.f.containsKey(entry.getKey()) && gk5.this.m.apply((Object) entry.getKey())) {
                return gk5.this.f.remove(entry.getKey(), entry.getValue());
            }
            return false;
        }
    }

    public gk5(ena<K, V> unfiltered, rqc<? super K> keyPredicate) {
        this.f = (ena) bqc.checkNotNull(unfiltered);
        this.m = (rqc) bqc.checkNotNull(keyPredicate);
    }

    @Override // defpackage.f3
    public Map<K, Collection<V>> a() {
        return lg9.filterKeys(this.f.asMap(), this.m);
    }

    @Override // defpackage.f3
    public Collection<Map.Entry<K, V>> b() {
        return new c();
    }

    @Override // defpackage.f3
    public Set<K> c() {
        return sne.filter(this.f.keySet(), this.m);
    }

    @Override // defpackage.ena
    public void clear() {
        keySet().clear();
    }

    @Override // defpackage.ena
    public boolean containsKey(@tv1 Object key) {
        if (this.f.containsKey(key)) {
            return this.m.apply(key);
        }
        return false;
    }

    @Override // defpackage.f3
    public nna<K> d() {
        return ona.filter(this.f.keys(), this.m);
    }

    @Override // defpackage.f3
    public Collection<V> e() {
        return new jk5(this);
    }

    @Override // defpackage.ik5
    public rqc<? super Map.Entry<K, V>> entryPredicate() {
        return lg9.t(this.m);
    }

    @Override // defpackage.f3
    public Iterator<Map.Entry<K, V>> f() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.ena
    public Collection<V> get(@kzb K key) {
        if (this.m.apply(key)) {
            return this.f.get(key);
        }
        return this.f instanceof one ? new b(key) : new a(key);
    }

    public Collection<V> h() {
        return this.f instanceof one ? Collections.emptySet() : Collections.emptyList();
    }

    @Override // defpackage.ena
    public Collection<V> removeAll(@tv1 Object key) {
        return containsKey(key) ? this.f.removeAll(key) : h();
    }

    @Override // defpackage.ena
    public int size() {
        Iterator<Collection<V>> it = asMap().values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    public ena<K, V> unfiltered() {
        return this.f;
    }
}
