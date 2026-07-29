package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public class uf9<K, V> {
    public final Map<K, V> a;

    @tv1
    public volatile transient Map.Entry<K, V> b;

    public class a extends AbstractSet<K> {

        /* JADX INFO: renamed from: uf9$a$a, reason: collision with other inner class name */
        public class C0714a extends i3h<K> {
            public final /* synthetic */ Iterator a;
            public final /* synthetic */ a b;

            public C0714a(final a this$1, final Iterator val$entryIterator) {
                this.a = val$entryIterator;
                this.b = this$1;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                Map.Entry entry = (Map.Entry) this.a.next();
                uf9.this.b = entry;
                return (K) entry.getKey();
            }
        }

        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object key) {
            return uf9.this.e(key);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return uf9.this.a.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public i3h<K> iterator() {
            return new C0714a(this, uf9.this.a.entrySet().iterator());
        }
    }

    public uf9(Map<K, V> backingMap) {
        this.a = (Map) bqc.checkNotNull(backingMap);
    }

    public final void c() {
        d();
        this.a.clear();
    }

    public void d() {
        this.b = null;
    }

    public final boolean e(@tv1 Object key) {
        return g(key) != null || this.a.containsKey(key);
    }

    @tv1
    public V f(Object key) {
        bqc.checkNotNull(key);
        V vG = g(key);
        return vG == null ? h(key) : vG;
    }

    @tv1
    public V g(@tv1 Object key) {
        Map.Entry<K, V> entry = this.b;
        if (entry == null || entry.getKey() != key) {
            return null;
        }
        return entry.getValue();
    }

    @tv1
    public final V h(Object key) {
        bqc.checkNotNull(key);
        return this.a.get(key);
    }

    @vn1
    @tv1
    public final V i(K key, V value) {
        bqc.checkNotNull(key);
        bqc.checkNotNull(value);
        d();
        return this.a.put(key, value);
    }

    @vn1
    @tv1
    public final V j(Object key) {
        bqc.checkNotNull(key);
        d();
        return this.a.remove(key);
    }

    public final Set<K> k() {
        return new a();
    }
}
