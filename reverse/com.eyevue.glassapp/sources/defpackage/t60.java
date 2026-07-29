package defpackage;

import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class t60<K, V> extends rte<K, V> implements Map<K, V> {

    @l1b
    public t60<K, V>.a d;

    @l1b
    public t60<K, V>.c e;

    @l1b
    public t60<K, V>.e f;

    public final class a extends AbstractSet<Map.Entry<K, V>> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        @kya
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return t60.this.size();
        }
    }

    public final class b extends mn7<K> {
        public b() {
            super(t60.this.size());
        }

        @Override // defpackage.mn7
        public K a(int i) {
            return t60.this.keyAt(i);
        }

        @Override // defpackage.mn7
        public void b(int i) {
            t60.this.removeAt(i);
        }
    }

    public final class d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {
        public int a;
        public int b = -1;
        public boolean c;

        public d() {
            this.a = t60.this.size() - 1;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return bv2.equal(entry.getKey(), t60.this.keyAt(this.b)) && bv2.equal(entry.getValue(), t60.this.valueAt(this.b));
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.c) {
                return t60.this.keyAt(this.b);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.c) {
                return t60.this.valueAt(this.b);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b < this.a;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            K kKeyAt = t60.this.keyAt(this.b);
            V vValueAt = t60.this.valueAt(this.b);
            return (kKeyAt == null ? 0 : kKeyAt.hashCode()) ^ (vValueAt != null ? vValueAt.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.c) {
                throw new IllegalStateException();
            }
            t60.this.removeAt(this.b);
            this.b--;
            this.a--;
            this.c = false;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            if (this.c) {
                return t60.this.setValueAt(this.b, v);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.b++;
            this.c = true;
            return this;
        }
    }

    public final class f extends mn7<V> {
        public f() {
            super(t60.this.size());
        }

        @Override // defpackage.mn7
        public V a(int i) {
            return t60.this.valueAt(i);
        }

        @Override // defpackage.mn7
        public void b(int i) {
            t60.this.removeAt(i);
        }
    }

    public t60() {
    }

    public static <T> boolean a(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public boolean containsAll(@kya Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.rte, java.util.Map
    public boolean containsKey(@l1b Object obj) {
        return super.containsKey(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.rte, java.util.Map
    public boolean containsValue(@l1b Object obj) {
        return super.containsValue(obj);
    }

    @Override // java.util.Map
    @kya
    public Set<Map.Entry<K, V>> entrySet() {
        t60<K, V>.a aVar = this.d;
        if (aVar != null) {
            return aVar;
        }
        t60<K, V>.a aVar2 = new a();
        this.d = aVar2;
        return aVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.rte, java.util.Map
    public V get(@l1b Object obj) {
        return (V) super.get(obj);
    }

    @Override // java.util.Map
    @kya
    public Set<K> keySet() {
        t60<K, V>.c cVar = this.e;
        if (cVar != null) {
            return cVar;
        }
        t60<K, V>.c cVar2 = new c();
        this.e = cVar2;
        return cVar2;
    }

    @Override // java.util.Map
    public void putAll(@kya Map<? extends K, ? extends V> map) {
        ensureCapacity(size() + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.rte, java.util.Map
    public V remove(@l1b Object obj) {
        return (V) super.remove(obj);
    }

    public boolean removeAll(@kya Collection<?> collection) {
        int size = size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return size != size();
    }

    public boolean retainAll(@kya Collection<?> collection) {
        int size = size();
        for (int size2 = size() - 1; size2 >= 0; size2--) {
            if (!collection.contains(keyAt(size2))) {
                removeAt(size2);
            }
        }
        return size != size();
    }

    @Override // java.util.Map
    @kya
    public Collection<V> values() {
        t60<K, V>.e eVar = this.f;
        if (eVar != null) {
            return eVar;
        }
        t60<K, V>.e eVar2 = new e();
        this.f = eVar2;
        return eVar2;
    }

    public t60(int i) {
        super(i);
    }

    public final class c implements Set<K> {
        public c() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(@kya Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            t60.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return t60.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(@kya Collection<?> collection) {
            return t60.this.containsAll(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return t60.a(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int size = t60.this.size() - 1; size >= 0; size--) {
                K kKeyAt = t60.this.keyAt(size);
                iHashCode += kKeyAt == null ? 0 : kKeyAt.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return t60.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        @kya
        public Iterator<K> iterator() {
            return new b();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iIndexOfKey = t60.this.indexOfKey(obj);
            if (iIndexOfKey < 0) {
                return false;
            }
            t60.this.removeAt(iIndexOfKey);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(@kya Collection<?> collection) {
            return t60.this.removeAll(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(@kya Collection<?> collection) {
            return t60.this.retainAll(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return t60.this.size();
        }

        @Override // java.util.Set, java.util.Collection
        @kya
        public Object[] toArray() {
            int size = t60.this.size();
            Object[] objArr = new Object[size];
            for (int i = 0; i < size; i++) {
                objArr[i] = t60.this.keyAt(i);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        @kya
        public <T> T[] toArray(@kya T[] tArr) {
            int size = size();
            if (tArr.length < size) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            }
            for (int i = 0; i < size; i++) {
                tArr[i] = t60.this.keyAt(i);
            }
            if (tArr.length > size) {
                tArr[size] = null;
            }
            return tArr;
        }
    }

    public final class e implements Collection<V> {
        public e() {
        }

        @Override // java.util.Collection
        public boolean add(V v) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(@kya Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            t60.this.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return t60.this.__restricted$indexOfValue(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return t60.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        @kya
        public Iterator<V> iterator() {
            return new f();
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int i__restricted$indexOfValue = t60.this.__restricted$indexOfValue(obj);
            if (i__restricted$indexOfValue < 0) {
                return false;
            }
            t60.this.removeAt(i__restricted$indexOfValue);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(@kya Collection<?> collection) {
            int size = t60.this.size();
            int i = 0;
            boolean z = false;
            while (i < size) {
                if (collection.contains(t60.this.valueAt(i))) {
                    t60.this.removeAt(i);
                    i--;
                    size--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public boolean retainAll(@kya Collection<?> collection) {
            int size = t60.this.size();
            int i = 0;
            boolean z = false;
            while (i < size) {
                if (!collection.contains(t60.this.valueAt(i))) {
                    t60.this.removeAt(i);
                    i--;
                    size--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public int size() {
            return t60.this.size();
        }

        @Override // java.util.Collection
        @kya
        public Object[] toArray() {
            int size = t60.this.size();
            Object[] objArr = new Object[size];
            for (int i = 0; i < size; i++) {
                objArr[i] = t60.this.valueAt(i);
            }
            return objArr;
        }

        @Override // java.util.Collection
        @kya
        public <T> T[] toArray(@kya T[] tArr) {
            int size = size();
            if (tArr.length < size) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            }
            for (int i = 0; i < size; i++) {
                tArr[i] = t60.this.valueAt(i);
            }
            if (tArr.length > size) {
                tArr[size] = null;
            }
            return tArr;
        }
    }

    public t60(@l1b rte rteVar) {
        super(rteVar);
    }
}
