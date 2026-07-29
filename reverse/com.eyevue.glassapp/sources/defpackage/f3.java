package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class f3<K, V> implements ena<K, V> {

    @tv1
    @jm8
    public transient Collection<Map.Entry<K, V>> a;

    @tv1
    @jm8
    public transient Set<K> b;

    @tv1
    @jm8
    public transient nna<K> c;

    @tv1
    @jm8
    public transient Collection<V> d;

    @tv1
    @jm8
    public transient Map<K, Collection<V>> e;

    public class a extends hna.f<K, V> {
        public a() {
        }

        @Override // hna.f
        public ena<K, V> a() {
            return f3.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return f3.this.f();
        }
    }

    public class b extends f3<K, V>.a implements Set<Map.Entry<K, V>> {
        public b() {
            super();
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@tv1 Object obj) {
            return sne.a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return sne.b(this);
        }
    }

    public class c extends AbstractCollection<V> {
        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            f3.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object o) {
            return f3.this.containsValue(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return f3.this.g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return f3.this.size();
        }
    }

    public abstract Map<K, Collection<V>> a();

    @Override // defpackage.ena
    public Map<K, Collection<V>> asMap() {
        Map<K, Collection<V>> map = this.e;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapA = a();
        this.e = mapA;
        return mapA;
    }

    public abstract Collection<Map.Entry<K, V>> b();

    public abstract Set<K> c();

    @Override // defpackage.ena
    public boolean containsEntry(@tv1 Object key, @tv1 Object value) {
        Collection<V> collection = asMap().get(key);
        return collection != null && collection.contains(value);
    }

    @Override // defpackage.ena
    public boolean containsValue(@tv1 Object value) {
        Iterator<Collection<V>> it = asMap().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(value)) {
                return true;
            }
        }
        return false;
    }

    public abstract nna<K> d();

    public abstract Collection<V> e();

    @Override // defpackage.ena
    public Collection<Map.Entry<K, V>> entries() {
        Collection<Map.Entry<K, V>> collection = this.a;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<K, V>> collectionB = b();
        this.a = collectionB;
        return collectionB;
    }

    @Override // defpackage.ena
    public boolean equals(@tv1 Object object) {
        return hna.c(this, object);
    }

    public abstract Iterator<Map.Entry<K, V>> f();

    public Iterator<V> g() {
        return lg9.G(entries().iterator());
    }

    @Override // defpackage.ena
    public int hashCode() {
        return asMap().hashCode();
    }

    @Override // defpackage.ena
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // defpackage.ena
    public Set<K> keySet() {
        Set<K> set = this.b;
        if (set != null) {
            return set;
        }
        Set<K> setC = c();
        this.b = setC;
        return setC;
    }

    @Override // defpackage.ena
    public nna<K> keys() {
        nna<K> nnaVar = this.c;
        if (nnaVar != null) {
            return nnaVar;
        }
        nna<K> nnaVarD = d();
        this.c = nnaVarD;
        return nnaVarD;
    }

    @Override // defpackage.ena
    @vn1
    public boolean put(@kzb K key, @kzb V value) {
        return get(key).add(value);
    }

    @Override // defpackage.ena
    @vn1
    public boolean putAll(@kzb K key, Iterable<? extends V> values) {
        bqc.checkNotNull(values);
        if (values instanceof Collection) {
            Collection<? extends V> collection = (Collection) values;
            return !collection.isEmpty() && get(key).addAll(collection);
        }
        Iterator<? extends V> it = values.iterator();
        return it.hasNext() && f48.addAll(get(key), it);
    }

    @Override // defpackage.ena
    @vn1
    public boolean remove(@tv1 Object key, @tv1 Object value) {
        Collection<V> collection = asMap().get(key);
        return collection != null && collection.remove(value);
    }

    @Override // defpackage.ena
    @vn1
    public Collection<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
        bqc.checkNotNull(values);
        Collection<V> collectionRemoveAll = removeAll(key);
        putAll(key, values);
        return collectionRemoveAll;
    }

    public String toString() {
        return asMap().toString();
    }

    @Override // defpackage.ena
    public Collection<V> values() {
        Collection<V> collection = this.d;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionE = e();
        this.d = collectionE;
        return collectionE;
    }

    @Override // defpackage.ena
    @vn1
    public boolean putAll(ena<? extends K, ? extends V> multimap) {
        boolean zPut = false;
        for (Map.Entry<? extends K, ? extends V> entry : multimap.entries()) {
            zPut |= put(entry.getKey(), entry.getValue());
        }
        return zPut;
    }
}
