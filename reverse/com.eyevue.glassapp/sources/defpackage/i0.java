package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public abstract class i0<K, V> extends tg6<K, V> implements gz0<K, V>, Serializable {

    @g17
    @i48
    private static final long serialVersionUID = 0;
    public transient Map<K, V> a;

    @zpd
    public transient i0<V, K> b;

    @tv1
    @jm8
    public transient Set<K> c;

    @tv1
    @jm8
    public transient Set<V> d;

    @tv1
    @jm8
    public transient Set<Map.Entry<K, V>> e;

    public class a implements Iterator<Map.Entry<K, V>> {

        @tv1
        public Map.Entry<K, V> a;
        public final /* synthetic */ Iterator b;
        public final /* synthetic */ i0 c;

        public a(final i0 this$0, final Iterator val$iterator) {
            this.b = val$iterator;
            this.c = this$0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            Map.Entry<K, V> entry = this.a;
            if (entry == null) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            V value = entry.getValue();
            this.b.remove();
            this.c.removeFromInverseMap(value);
            this.a = null;
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            Map.Entry<K, V> entry = (Map.Entry) this.b.next();
            this.a = entry;
            return new b(entry);
        }
    }

    public class b extends ug6<K, V> {
        public final Map.Entry<K, V> a;

        public b(Map.Entry<K, V> delegate) {
            this.a = delegate;
        }

        @Override // defpackage.ug6, defpackage.ch6
        /* JADX INFO: renamed from: a */
        public Map.Entry<K, V> m() {
            return this.a;
        }

        @Override // defpackage.ug6, java.util.Map.Entry
        public V setValue(V value) {
            i0.this.p(value);
            bqc.checkState(i0.this.entrySet().contains(this), "entry no longer in map");
            if (v3b.equal(value, getValue())) {
                return value;
            }
            bqc.checkArgument(!i0.this.containsValue(value), "value already present: %s", value);
            V value2 = this.a.setValue(value);
            bqc.checkState(v3b.equal(value, i0.this.get(getKey())), "entry no longer in map");
            i0.this.updateInverseMap(getKey(), true, value2, value);
            return value2;
        }
    }

    public class c extends lh6<Map.Entry<K, V>> {
        public final Set<Map.Entry<K, V>> a;

        private c() {
            this.a = i0.this.a.entrySet();
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public void clear() {
            i0.this.clear();
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object o) {
            return lg9.l(m(), o);
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> c) {
            return e(c);
        }

        @Override // defpackage.pf6, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return i0.this.q();
        }

        @Override // defpackage.lh6, defpackage.pf6, defpackage.ch6
        public Set<Map.Entry<K, V>> m() {
            return this.a;
        }

        @Override // defpackage.pf6, java.util.Collection
        public boolean remove(@tv1 Object object) {
            if (!this.a.contains(object) || !(object instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) object;
            i0.this.b.a.remove(entry.getValue());
            this.a.remove(entry);
            return true;
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> c) {
            return h(c);
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> c) {
            return i(c);
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return j();
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) k(tArr);
        }

        public /* synthetic */ c(i0 i0Var, a aVar) {
            this();
        }
    }

    public static class d<K, V> extends i0<K, V> {

        @g17
        @i48
        private static final long serialVersionUID = 0;

        public d(Map<K, V> backward, i0<V, K> forward) {
            super(backward, forward, null);
        }

        @g17
        @i48
        private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
            stream.defaultReadObject();
            Object object = stream.readObject();
            Objects.requireNonNull(object);
            t((i0) object);
        }

        @g17
        @i48
        private void writeObject(ObjectOutputStream stream) throws IOException {
            stream.defaultWriteObject();
            stream.writeObject(inverse());
        }

        @Override // defpackage.i0, defpackage.tg6, defpackage.ch6
        /* JADX INFO: renamed from: delegate */
        public /* bridge */ /* synthetic */ Object m() {
            return super.m();
        }

        @Override // defpackage.i0
        @kzb
        public K o(@kzb K key) {
            return this.b.p(key);
        }

        @Override // defpackage.i0
        @kzb
        public V p(@kzb V value) {
            return this.b.o(value);
        }

        @g17
        @i48
        public Object readResolve() {
            return inverse().inverse();
        }

        @Override // defpackage.i0, defpackage.tg6, java.util.Map, defpackage.gz0
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }
    }

    public class e extends lh6<K> {
        private e() {
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public void clear() {
            i0.this.clear();
        }

        @Override // defpackage.pf6, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return lg9.r(i0.this.entrySet().iterator());
        }

        @Override // defpackage.lh6, defpackage.pf6, defpackage.ch6
        public Set<K> m() {
            return i0.this.a.keySet();
        }

        @Override // defpackage.pf6, java.util.Collection
        public boolean remove(@tv1 Object key) {
            if (!contains(key)) {
                return false;
            }
            i0.this.removeFromBothMaps(key);
            return true;
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> keysToRemove) {
            return h(keysToRemove);
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> keysToRetain) {
            return i(keysToRetain);
        }

        public /* synthetic */ e(i0 i0Var, a aVar) {
            this();
        }
    }

    public class f extends lh6<V> {
        public final Set<V> a;

        private f() {
            this.a = i0.this.b.keySet();
        }

        @Override // defpackage.pf6, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<V> iterator() {
            return lg9.G(i0.this.entrySet().iterator());
        }

        @Override // defpackage.lh6, defpackage.pf6, defpackage.ch6
        public Set<V> m() {
            return this.a;
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return j();
        }

        @Override // defpackage.ch6, defpackage.nna
        public String toString() {
            return l();
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) k(tArr);
        }

        public /* synthetic */ f(i0 i0Var, a aVar) {
            this();
        }
    }

    public /* synthetic */ i0(Map map, i0 i0Var, a aVar) {
        this(map, i0Var);
    }

    @tv1
    private V putInBothMaps(@kzb K key, @kzb V value, boolean force) {
        o(key);
        p(value);
        boolean zContainsKey = containsKey(key);
        if (zContainsKey && v3b.equal(value, get(key))) {
            return value;
        }
        if (force) {
            inverse().remove(value);
        } else {
            bqc.checkArgument(!containsValue(value), "value already present: %s", value);
        }
        V vPut = this.a.put(key, value);
        updateInverseMap(key, zContainsKey, vPut, value);
        return vPut;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @vn1
    @kzb
    public V removeFromBothMaps(@tv1 Object obj) {
        V v = (V) w1b.a(this.a.remove(obj));
        removeFromInverseMap(v);
        return v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeFromInverseMap(@kzb V oldValue) {
        this.b.a.remove(oldValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateInverseMap(@kzb K key, boolean containedKey, @tv1 V oldValue, @kzb V newValue) {
        if (containedKey) {
            removeFromInverseMap(w1b.a(oldValue));
        }
        this.b.a.put(newValue, key);
    }

    @Override // defpackage.tg6, defpackage.ch6
    /* JADX INFO: renamed from: a */
    public Map<K, V> m() {
        return this.a;
    }

    @Override // defpackage.tg6, java.util.Map
    public void clear() {
        this.a.clear();
        this.b.a.clear();
    }

    @Override // defpackage.tg6, java.util.Map
    public boolean containsValue(@tv1 Object value) {
        return this.b.containsKey(value);
    }

    @Override // defpackage.tg6, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.e;
        if (set != null) {
            return set;
        }
        c cVar = new c(this, null);
        this.e = cVar;
        return cVar;
    }

    @Override // defpackage.gz0
    @vn1
    @tv1
    public V forcePut(@kzb K key, @kzb V value) {
        return putInBothMaps(key, value, true);
    }

    @Override // defpackage.gz0
    public gz0<V, K> inverse() {
        return this.b;
    }

    @Override // defpackage.tg6, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.c;
        if (set != null) {
            return set;
        }
        e eVar = new e(this, null);
        this.c = eVar;
        return eVar;
    }

    @vn1
    @kzb
    public K o(@kzb K key) {
        return key;
    }

    @vn1
    @kzb
    public V p(@kzb V value) {
        return value;
    }

    @Override // defpackage.tg6, java.util.Map
    @vn1
    @tv1
    public V put(@kzb K key, @kzb V value) {
        return putInBothMaps(key, value, false);
    }

    @Override // defpackage.tg6, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public Iterator<Map.Entry<K, V>> q() {
        return new a(this, this.a.entrySet().iterator());
    }

    public i0<V, K> r(Map<V, K> backward) {
        return new d(backward, this);
    }

    @Override // defpackage.tg6, java.util.Map
    @vn1
    @tv1
    public V remove(@tv1 Object key) {
        if (containsKey(key)) {
            return removeFromBothMaps(key);
        }
        return null;
    }

    public void s(Map<K, V> forward, Map<V, K> backward) {
        bqc.checkState(this.a == null);
        bqc.checkState(this.b == null);
        bqc.checkArgument(forward.isEmpty());
        bqc.checkArgument(backward.isEmpty());
        bqc.checkArgument(forward != backward);
        this.a = forward;
        this.b = r(backward);
    }

    public void t(i0<V, K> inverse) {
        this.b = inverse;
    }

    public i0(Map<K, V> forward, Map<V, K> backward) {
        s(forward, backward);
    }

    @Override // defpackage.tg6, java.util.Map, defpackage.gz0
    public Set<V> values() {
        Set<V> set = this.d;
        if (set != null) {
            return set;
        }
        f fVar = new f(this, null);
        this.d = fVar;
        return fVar;
    }

    private i0(Map<K, V> backward, i0<V, K> forward) {
        this.a = backward;
        this.b = forward;
    }
}
