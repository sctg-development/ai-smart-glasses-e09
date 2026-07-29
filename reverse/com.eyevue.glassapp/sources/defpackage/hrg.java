package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes5.dex */
@d17(serializable = true)
@np4
public class hrg<R, C, V> extends def<R, C, V> {
    private static final long serialVersionUID = 0;
    public final Comparator<? super C> C;

    public class a extends d2<C> {

        @tv1
        public C c;
        public final /* synthetic */ Iterator d;
        public final /* synthetic */ Comparator e;
        public final /* synthetic */ hrg f;

        public a(final hrg this$0, final Iterator val$merged, final Comparator val$comparator) {
            this.d = val$merged;
            this.e = val$comparator;
            this.f = this$0;
        }

        @Override // defpackage.d2
        @tv1
        public C computeNext() {
            while (this.d.hasNext()) {
                C c = (C) this.d.next();
                C c2 = this.c;
                if (c2 == null || this.e.compare(c, c2) != 0) {
                    this.c = c;
                    return c;
                }
            }
            this.c = null;
            return a();
        }
    }

    public static class b<C, V> implements qqf<Map<C, V>>, Serializable {
        private static final long serialVersionUID = 0;
        public final Comparator<? super C> a;

        public b(Comparator<? super C> comparator) {
            this.a = comparator;
        }

        @Override // defpackage.qqf
        public Map<C, V> get() {
            return new TreeMap(this.a);
        }
    }

    public class c extends fef<R, C, V>.g implements SortedMap<C, V> {

        @tv1
        public final C d;

        @tv1
        public final C e;

        @tv1
        public transient SortedMap<C, V> f;

        public c(final hrg this$0, R rowKey) {
            this(rowKey, null, null);
        }

        @Override // fef.g
        public void c() {
            i();
            SortedMap<C, V> sortedMap = this.f;
            if (sortedMap == null || !sortedMap.isEmpty()) {
                return;
            }
            hrg.this.c.remove(this.a);
            this.f = null;
            this.b = null;
        }

        @Override // java.util.SortedMap
        public Comparator<? super C> comparator() {
            return hrg.this.columnComparator();
        }

        @Override // fef.g, java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return h(key) && super.containsKey(key);
        }

        public int f(Object a, Object b) {
            return comparator().compare(a, b);
        }

        @Override // java.util.SortedMap
        public C firstKey() {
            d();
            Map<C, V> map = this.b;
            if (map != null) {
                return (C) ((SortedMap) map).firstKey();
            }
            throw new NoSuchElementException();
        }

        @Override // fef.g
        @tv1
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public SortedMap<C, V> b() {
            i();
            SortedMap<C, V> sortedMapTailMap = this.f;
            if (sortedMapTailMap == null) {
                return null;
            }
            C c = this.d;
            if (c != null) {
                sortedMapTailMap = sortedMapTailMap.tailMap(c);
            }
            C c2 = this.e;
            return c2 != null ? sortedMapTailMap.headMap(c2) : sortedMapTailMap;
        }

        public boolean h(@tv1 Object o) {
            C c;
            C c2;
            return o != null && ((c = this.d) == null || f(c, o) <= 0) && ((c2 = this.e) == null || f(c2, o) > 0);
        }

        @Override // java.util.SortedMap
        public SortedMap<C, V> headMap(C toKey) {
            bqc.checkArgument(h(bqc.checkNotNull(toKey)));
            return new c(this.a, this.d, toKey);
        }

        public void i() {
            SortedMap<C, V> sortedMap = this.f;
            if (sortedMap == null || (sortedMap.isEmpty() && hrg.this.c.containsKey(this.a))) {
                this.f = (SortedMap) hrg.this.c.get(this.a);
            }
        }

        @Override // java.util.SortedMap
        public C lastKey() {
            d();
            Map<C, V> map = this.b;
            if (map != null) {
                return (C) ((SortedMap) map).lastKey();
            }
            throw new NoSuchElementException();
        }

        @Override // fef.g, java.util.AbstractMap, java.util.Map
        @tv1
        public V put(C c, V v) {
            bqc.checkArgument(h(bqc.checkNotNull(c)));
            return (V) super.put(c, v);
        }

        @Override // java.util.SortedMap
        public SortedMap<C, V> subMap(C fromKey, C toKey) {
            bqc.checkArgument(h(bqc.checkNotNull(fromKey)) && h(bqc.checkNotNull(toKey)));
            return new c(this.a, fromKey, toKey);
        }

        @Override // java.util.SortedMap
        public SortedMap<C, V> tailMap(C fromKey) {
            bqc.checkArgument(h(bqc.checkNotNull(fromKey)));
            return new c(this.a, fromKey, this.e);
        }

        public c(@tv1 R rowKey, @tv1 C lowerBound, C upperBound) {
            super(rowKey);
            this.d = lowerBound;
            this.e = upperBound;
            bqc.checkArgument(lowerBound == null || upperBound == null || f(lowerBound, upperBound) <= 0);
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public SortedSet<C> keySet() {
            return new lg9.g0(this);
        }
    }

    public hrg(Comparator<? super R> rowComparator, Comparator<? super C> columnComparator) {
        super(new TreeMap(rowComparator), new b(columnComparator));
        this.C = columnComparator;
    }

    public static <R extends Comparable, C extends Comparable, V> hrg<R, C, V> create() {
        return new hrg<>(wqb.natural(), wqb.natural());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Iterator lambda$createColumnKeyIterator$0(Map map) {
        return map.keySet().iterator();
    }

    @Override // defpackage.fef, defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ Set cellSet() {
        return super.cellSet();
    }

    @Override // defpackage.fef, defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fef, defpackage.lvf
    public /* bridge */ /* synthetic */ Map column(Object columnKey) {
        return super.column(columnKey);
    }

    @Deprecated
    public Comparator<? super C> columnComparator() {
        return this.C;
    }

    @Override // defpackage.fef, defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ Set columnKeySet() {
        return super.columnKeySet();
    }

    @Override // defpackage.fef, defpackage.lvf
    public /* bridge */ /* synthetic */ Map columnMap() {
        return super.columnMap();
    }

    @Override // defpackage.fef, defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ boolean contains(@tv1 Object rowKey, @tv1 Object columnKey) {
        return super.contains(rowKey, columnKey);
    }

    @Override // defpackage.fef, defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ boolean containsColumn(@tv1 Object columnKey) {
        return super.containsColumn(columnKey);
    }

    @Override // defpackage.fef, defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ boolean containsRow(@tv1 Object rowKey) {
        return super.containsRow(rowKey);
    }

    @Override // defpackage.fef, defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ boolean containsValue(@tv1 Object value) {
        return super.containsValue(value);
    }

    @Override // defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ boolean equals(@tv1 Object obj) {
        return super.equals(obj);
    }

    @Override // defpackage.fef, defpackage.k5, defpackage.lvf
    @tv1
    public /* bridge */ /* synthetic */ Object get(@tv1 Object rowKey, @tv1 Object columnKey) {
        return super.get(rowKey, columnKey);
    }

    @Override // defpackage.fef
    public Iterator<C> h() {
        Comparator<? super C> comparatorColumnComparator = columnComparator();
        return new a(this, f48.mergeSorted(e48.transform(this.c.values(), new bn6() { // from class: grg
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return hrg.lambda$createColumnKeyIterator$0((Map) obj);
            }
        }), comparatorColumnComparator), comparatorColumnComparator);
    }

    @Override // defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // defpackage.fef, defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fef, defpackage.k5, defpackage.lvf
    @vn1
    @tv1
    public /* bridge */ /* synthetic */ Object put(Object rowKey, Object columnKey, Object value) {
        return super.put(rowKey, columnKey, value);
    }

    @Override // defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ void putAll(lvf table) {
        super.putAll(table);
    }

    @Override // defpackage.fef, defpackage.k5, defpackage.lvf
    @vn1
    @tv1
    public /* bridge */ /* synthetic */ Object remove(@tv1 Object rowKey, @tv1 Object columnKey) {
        return super.remove(rowKey, columnKey);
    }

    @Deprecated
    public Comparator<? super R> rowComparator() {
        Comparator<? super R> comparator = rowKeySet().comparator();
        Objects.requireNonNull(comparator);
        return comparator;
    }

    @Override // defpackage.fef, defpackage.lvf
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // defpackage.k5
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // defpackage.fef, defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    public static <R, C, V> hrg<R, C, V> create(Comparator<? super R> rowComparator, Comparator<? super C> columnComparator) {
        bqc.checkNotNull(rowComparator);
        bqc.checkNotNull(columnComparator);
        return new hrg<>(rowComparator, columnComparator);
    }

    @Override // defpackage.fef, defpackage.lvf
    public SortedMap<C, V> row(R rowKey) {
        return new c(this, rowKey);
    }

    @Override // defpackage.def, defpackage.fef, defpackage.k5, defpackage.lvf
    public SortedSet<R> rowKeySet() {
        return super.rowKeySet();
    }

    @Override // defpackage.def, defpackage.fef, defpackage.lvf
    public SortedMap<R, Map<C, V>> rowMap() {
        return super.rowMap();
    }

    public static <R, C, V> hrg<R, C, V> create(hrg<R, C, ? extends V> table) {
        hrg<R, C, V> hrgVar = new hrg<>(table.rowComparator(), table.columnComparator());
        hrgVar.putAll(table);
        return hrgVar;
    }
}
