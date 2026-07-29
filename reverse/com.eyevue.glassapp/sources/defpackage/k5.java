package defpackage;

import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class k5<R, C, V> implements lvf<R, C, V> {

    @tv1
    @jm8
    public transient Set<lvf.a<R, C, V>> a;

    @tv1
    @jm8
    public transient Collection<V> b;

    public class a extends png<lvf.a<R, C, V>, V> {
        public a(Iterator backingIterator) {
            super(backingIterator);
        }

        @Override // defpackage.png
        @kzb
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public V a(lvf.a<R, C, V> cell) {
            return cell.getValue();
        }
    }

    public class b extends AbstractSet<lvf.a<R, C, V>> {
        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            k5.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object o) {
            if (!(o instanceof lvf.a)) {
                return false;
            }
            lvf.a aVar = (lvf.a) o;
            Map map = (Map) lg9.y(k5.this.rowMap(), aVar.getRowKey());
            return map != null && p82.d(map.entrySet(), lg9.immutableEntry(aVar.getColumnKey(), aVar.getValue()));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<lvf.a<R, C, V>> iterator() {
            return k5.this.a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tv1 Object o) {
            if (!(o instanceof lvf.a)) {
                return false;
            }
            lvf.a aVar = (lvf.a) o;
            Map map = (Map) lg9.y(k5.this.rowMap(), aVar.getRowKey());
            return map != null && p82.e(map.entrySet(), lg9.immutableEntry(aVar.getColumnKey(), aVar.getValue()));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return k5.this.size();
        }
    }

    public class c extends AbstractCollection<V> {
        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            k5.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object o) {
            return k5.this.containsValue(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return k5.this.d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return k5.this.size();
        }
    }

    public abstract Iterator<lvf.a<R, C, V>> a();

    public Set<lvf.a<R, C, V>> b() {
        return new b();
    }

    public Collection<V> c() {
        return new c();
    }

    @Override // defpackage.lvf
    public Set<lvf.a<R, C, V>> cellSet() {
        Set<lvf.a<R, C, V>> set = this.a;
        if (set != null) {
            return set;
        }
        Set<lvf.a<R, C, V>> setB = b();
        this.a = setB;
        return setB;
    }

    @Override // defpackage.lvf
    public void clear() {
        f48.b(cellSet().iterator());
    }

    @Override // defpackage.lvf
    public Set<C> columnKeySet() {
        return columnMap().keySet();
    }

    @Override // defpackage.lvf
    public boolean contains(@tv1 Object rowKey, @tv1 Object columnKey) {
        Map map = (Map) lg9.y(rowMap(), rowKey);
        return map != null && lg9.x(map, columnKey);
    }

    @Override // defpackage.lvf
    public boolean containsColumn(@tv1 Object columnKey) {
        return lg9.x(columnMap(), columnKey);
    }

    @Override // defpackage.lvf
    public boolean containsRow(@tv1 Object rowKey) {
        return lg9.x(rowMap(), rowKey);
    }

    @Override // defpackage.lvf
    public boolean containsValue(@tv1 Object value) {
        Iterator<Map<C, V>> it = rowMap().values().iterator();
        while (it.hasNext()) {
            if (it.next().containsValue(value)) {
                return true;
            }
        }
        return false;
    }

    public Iterator<V> d() {
        return new a(cellSet().iterator());
    }

    @Override // defpackage.lvf
    public boolean equals(@tv1 Object obj) {
        return owf.c(this, obj);
    }

    @Override // defpackage.lvf
    @tv1
    public V get(@tv1 Object obj, @tv1 Object obj2) {
        Map map = (Map) lg9.y(rowMap(), obj);
        if (map == null) {
            return null;
        }
        return (V) lg9.y(map, obj2);
    }

    @Override // defpackage.lvf
    public int hashCode() {
        return cellSet().hashCode();
    }

    @Override // defpackage.lvf
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // defpackage.lvf
    @vn1
    @tv1
    public V put(@kzb R rowKey, @kzb C columnKey, @kzb V value) {
        return row(rowKey).put(columnKey, value);
    }

    @Override // defpackage.lvf
    public void putAll(lvf<? extends R, ? extends C, ? extends V> table) {
        for (lvf.a<? extends R, ? extends C, ? extends V> aVar : table.cellSet()) {
            put(aVar.getRowKey(), aVar.getColumnKey(), aVar.getValue());
        }
    }

    @Override // defpackage.lvf
    @vn1
    @tv1
    public V remove(@tv1 Object obj, @tv1 Object obj2) {
        Map map = (Map) lg9.y(rowMap(), obj);
        if (map == null) {
            return null;
        }
        return (V) lg9.z(map, obj2);
    }

    @Override // defpackage.lvf
    public Set<R> rowKeySet() {
        return rowMap().keySet();
    }

    public String toString() {
        return rowMap().toString();
    }

    @Override // defpackage.lvf
    public Collection<V> values() {
        Collection<V> collection = this.b;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionC = c();
        this.b = collectionC;
        return collectionC;
    }
}
