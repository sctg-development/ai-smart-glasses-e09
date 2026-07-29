package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class tg6<K, V> extends ch6 implements Map<K, V> {

    public abstract class a extends lg9.s<K, V> {
        public a() {
        }

        @Override // lg9.s
        public Map<K, V> a() {
            return tg6.this;
        }
    }

    public class b extends lg9.b0<K, V> {
        public b() {
            super(tg6.this);
        }
    }

    public class c extends lg9.q0<K, V> {
        public c() {
            super(tg6.this);
        }
    }

    @Override // defpackage.ch6
    /* JADX INFO: renamed from: a */
    public abstract Map<K, V> m();

    public void b() {
        f48.b(entrySet().iterator());
    }

    public boolean c(@tv1 Object key) {
        return lg9.m(this, key);
    }

    public void clear() {
        m().clear();
    }

    public boolean containsKey(@tv1 Object key) {
        return m().containsKey(key);
    }

    public boolean containsValue(@tv1 Object value) {
        return m().containsValue(value);
    }

    public boolean d(@tv1 Object value) {
        return lg9.n(this, value);
    }

    public boolean e(@tv1 Object object) {
        return lg9.o(this, object);
    }

    public Set<Map.Entry<K, V>> entrySet() {
        return m().entrySet();
    }

    public boolean equals(@tv1 Object object) {
        return object == this || m().equals(object);
    }

    public int f() {
        return sne.b(entrySet());
    }

    public boolean g() {
        return !entrySet().iterator().hasNext();
    }

    @tv1
    public V get(@tv1 Object key) {
        return m().get(key);
    }

    public void h(Map<? extends K, ? extends V> map) {
        lg9.v(this, map);
    }

    public int hashCode() {
        return m().hashCode();
    }

    @tv1
    public V i(@tv1 Object key) {
        Iterator<Map.Entry<K, V>> it = entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (v3b.equal(next.getKey(), key)) {
                V value = next.getValue();
                it.remove();
                return value;
            }
        }
        return null;
    }

    public boolean isEmpty() {
        return m().isEmpty();
    }

    public String j() {
        return lg9.A(this);
    }

    public Set<K> keySet() {
        return m().keySet();
    }

    @vn1
    @tv1
    public V put(@kzb K key, @kzb V value) {
        return m().put(key, value);
    }

    public void putAll(Map<? extends K, ? extends V> map) {
        m().putAll(map);
    }

    @vn1
    @tv1
    public V remove(@tv1 Object key) {
        return m().remove(key);
    }

    public int size() {
        return m().size();
    }

    public Collection<V> values() {
        return m().values();
    }
}
