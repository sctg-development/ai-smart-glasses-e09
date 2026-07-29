package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public final class owf {
    public static final bn6<? extends Map<?, ?>, ? extends Map<?, ?>> a = new a();

    public class a implements bn6<Map<Object, Object>, Map<Object, Object>> {
        @Override // defpackage.bn6
        public Map<Object, Object> apply(Map<Object, Object> input) {
            return Collections.unmodifiableMap(input);
        }
    }

    public static abstract class b<R, C, V> implements lvf.a<R, C, V> {
        @Override // lvf.a
        public boolean equals(@tv1 Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof lvf.a)) {
                return false;
            }
            lvf.a aVar = (lvf.a) obj;
            return v3b.equal(getRowKey(), aVar.getRowKey()) && v3b.equal(getColumnKey(), aVar.getColumnKey()) && v3b.equal(getValue(), aVar.getValue());
        }

        @Override // lvf.a
        public int hashCode() {
            return v3b.hashCode(getRowKey(), getColumnKey(), getValue());
        }

        public String toString() {
            return wja.c + getRowKey() + "," + getColumnKey() + ")=" + getValue();
        }
    }

    public static final class c<R, C, V> extends b<R, C, V> implements Serializable {
        private static final long serialVersionUID = 0;

        @kzb
        public final R a;

        @kzb
        public final C b;

        @kzb
        public final V c;

        public c(@kzb R rowKey, @kzb C columnKey, @kzb V value) {
            this.a = rowKey;
            this.b = columnKey;
            this.c = value;
        }

        @Override // lvf.a
        @kzb
        public C getColumnKey() {
            return this.b;
        }

        @Override // lvf.a
        @kzb
        public R getRowKey() {
            return this.a;
        }

        @Override // lvf.a
        @kzb
        public V getValue() {
            return this.c;
        }
    }

    public static class d<R, C, V1, V2> extends k5<R, C, V2> {
        public final lvf<R, C, V1> c;
        public final bn6<? super V1, V2> d;

        public class a implements bn6<lvf.a<R, C, V1>, lvf.a<R, C, V2>> {
            public a() {
            }

            @Override // defpackage.bn6
            public lvf.a<R, C, V2> apply(lvf.a<R, C, V1> cell) {
                return owf.immutableCell(cell.getRowKey(), cell.getColumnKey(), d.this.d.apply(cell.getValue()));
            }
        }

        public class b implements bn6<Map<C, V1>, Map<C, V2>> {
            public b() {
            }

            @Override // defpackage.bn6
            public Map<C, V2> apply(Map<C, V1> row) {
                return lg9.transformValues(row, d.this.d);
            }
        }

        public class c implements bn6<Map<R, V1>, Map<R, V2>> {
            public c() {
            }

            @Override // defpackage.bn6
            public Map<R, V2> apply(Map<R, V1> column) {
                return lg9.transformValues(column, d.this.d);
            }
        }

        public d(lvf<R, C, V1> fromTable, bn6<? super V1, V2> function) {
            this.c = (lvf) bqc.checkNotNull(fromTable);
            this.d = (bn6) bqc.checkNotNull(function);
        }

        @Override // defpackage.k5
        public Iterator<lvf.a<R, C, V2>> a() {
            return f48.transform(this.c.cellSet().iterator(), e());
        }

        @Override // defpackage.k5
        public Collection<V2> c() {
            return p82.transform(this.c.values(), this.d);
        }

        @Override // defpackage.k5, defpackage.lvf
        public void clear() {
            this.c.clear();
        }

        @Override // defpackage.lvf
        public Map<R, V2> column(@kzb C columnKey) {
            return lg9.transformValues(this.c.column(columnKey), this.d);
        }

        @Override // defpackage.k5, defpackage.lvf
        public Set<C> columnKeySet() {
            return this.c.columnKeySet();
        }

        @Override // defpackage.lvf
        public Map<C, Map<R, V2>> columnMap() {
            return lg9.transformValues(this.c.columnMap(), new c());
        }

        @Override // defpackage.k5, defpackage.lvf
        public boolean contains(@tv1 Object rowKey, @tv1 Object columnKey) {
            return this.c.contains(rowKey, columnKey);
        }

        public bn6<lvf.a<R, C, V1>, lvf.a<R, C, V2>> e() {
            return new a();
        }

        @Override // defpackage.k5, defpackage.lvf
        @tv1
        public V2 get(@tv1 Object obj, @tv1 Object obj2) {
            if (contains(obj, obj2)) {
                return this.d.apply((Object) w1b.a(this.c.get(obj, obj2)));
            }
            return null;
        }

        @Override // defpackage.k5, defpackage.lvf
        @tv1
        public V2 put(@kzb R rowKey, @kzb C columnKey, @kzb V2 value) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.k5, defpackage.lvf
        public void putAll(lvf<? extends R, ? extends C, ? extends V2> table) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.k5, defpackage.lvf
        @tv1
        public V2 remove(@tv1 Object obj, @tv1 Object obj2) {
            if (contains(obj, obj2)) {
                return this.d.apply((Object) w1b.a(this.c.remove(obj, obj2)));
            }
            return null;
        }

        @Override // defpackage.lvf
        public Map<C, V2> row(@kzb R rowKey) {
            return lg9.transformValues(this.c.row(rowKey), this.d);
        }

        @Override // defpackage.k5, defpackage.lvf
        public Set<R> rowKeySet() {
            return this.c.rowKeySet();
        }

        @Override // defpackage.lvf
        public Map<R, Map<C, V2>> rowMap() {
            return lg9.transformValues(this.c.rowMap(), new b());
        }

        @Override // defpackage.lvf
        public int size() {
            return this.c.size();
        }
    }

    public static class e<C, R, V> extends k5<C, R, V> {
        public final lvf<R, C, V> c;

        public e(lvf<R, C, V> original) {
            this.c = (lvf) bqc.checkNotNull(original);
        }

        @Override // defpackage.k5
        public Iterator<lvf.a<C, R, V>> a() {
            return f48.transform(this.c.cellSet().iterator(), new bn6() { // from class: pwf
                @Override // defpackage.bn6
                public final Object apply(Object obj) {
                    return owf.a((lvf.a) obj);
                }
            });
        }

        @Override // defpackage.k5, defpackage.lvf
        public void clear() {
            this.c.clear();
        }

        @Override // defpackage.lvf
        public Map<C, V> column(@kzb R columnKey) {
            return this.c.row(columnKey);
        }

        @Override // defpackage.k5, defpackage.lvf
        public Set<R> columnKeySet() {
            return this.c.rowKeySet();
        }

        @Override // defpackage.lvf
        public Map<R, Map<C, V>> columnMap() {
            return this.c.rowMap();
        }

        @Override // defpackage.k5, defpackage.lvf
        public boolean contains(@tv1 Object rowKey, @tv1 Object columnKey) {
            return this.c.contains(columnKey, rowKey);
        }

        @Override // defpackage.k5, defpackage.lvf
        public boolean containsColumn(@tv1 Object columnKey) {
            return this.c.containsRow(columnKey);
        }

        @Override // defpackage.k5, defpackage.lvf
        public boolean containsRow(@tv1 Object rowKey) {
            return this.c.containsColumn(rowKey);
        }

        @Override // defpackage.k5, defpackage.lvf
        public boolean containsValue(@tv1 Object value) {
            return this.c.containsValue(value);
        }

        @Override // defpackage.k5, defpackage.lvf
        @tv1
        public V get(@tv1 Object rowKey, @tv1 Object columnKey) {
            return this.c.get(columnKey, rowKey);
        }

        @Override // defpackage.k5, defpackage.lvf
        @tv1
        public V put(@kzb C rowKey, @kzb R columnKey, @kzb V value) {
            return this.c.put(columnKey, rowKey, value);
        }

        @Override // defpackage.k5, defpackage.lvf
        public void putAll(lvf<? extends C, ? extends R, ? extends V> table) {
            this.c.putAll(owf.transpose(table));
        }

        @Override // defpackage.k5, defpackage.lvf
        @tv1
        public V remove(@tv1 Object rowKey, @tv1 Object columnKey) {
            return this.c.remove(columnKey, rowKey);
        }

        @Override // defpackage.lvf
        public Map<R, V> row(@kzb C rowKey) {
            return this.c.column(rowKey);
        }

        @Override // defpackage.k5, defpackage.lvf
        public Set<C> rowKeySet() {
            return this.c.columnKeySet();
        }

        @Override // defpackage.lvf
        public Map<C, Map<R, V>> rowMap() {
            return this.c.columnMap();
        }

        @Override // defpackage.lvf
        public int size() {
            return this.c.size();
        }

        @Override // defpackage.k5, defpackage.lvf
        public Collection<V> values() {
            return this.c.values();
        }
    }

    public static final class f<R, C, V> extends g<R, C, V> implements ztd<R, C, V> {
        private static final long serialVersionUID = 0;

        public f(ztd<R, ? extends C, ? extends V> delegate) {
            super(delegate);
        }

        @Override // owf.g, defpackage.yh6, defpackage.ch6
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ztd<R, C, V> m() {
            return (ztd) super.m();
        }

        @Override // owf.g, defpackage.yh6, defpackage.lvf
        public SortedSet<R> rowKeySet() {
            return Collections.unmodifiableSortedSet(m().rowKeySet());
        }

        @Override // owf.g, defpackage.yh6, defpackage.lvf
        public SortedMap<R, Map<C, V>> rowMap() {
            return Collections.unmodifiableSortedMap(lg9.transformValues((SortedMap) m().rowMap(), owf.unmodifiableWrapper()));
        }
    }

    public static class g<R, C, V> extends yh6<R, C, V> implements Serializable {
        private static final long serialVersionUID = 0;
        public final lvf<? extends R, ? extends C, ? extends V> a;

        public g(lvf<? extends R, ? extends C, ? extends V> delegate) {
            this.a = (lvf) bqc.checkNotNull(delegate);
        }

        @Override // defpackage.yh6, defpackage.ch6
        /* JADX INFO: renamed from: a */
        public lvf<R, C, V> m() {
            return this.a;
        }

        @Override // defpackage.yh6, defpackage.lvf
        public Set<lvf.a<R, C, V>> cellSet() {
            return Collections.unmodifiableSet(super.cellSet());
        }

        @Override // defpackage.yh6, defpackage.lvf
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.yh6, defpackage.lvf
        public Map<R, V> column(@kzb C columnKey) {
            return Collections.unmodifiableMap(super.column(columnKey));
        }

        @Override // defpackage.yh6, defpackage.lvf
        public Set<C> columnKeySet() {
            return Collections.unmodifiableSet(super.columnKeySet());
        }

        @Override // defpackage.yh6, defpackage.lvf
        public Map<C, Map<R, V>> columnMap() {
            return Collections.unmodifiableMap(lg9.transformValues(super.columnMap(), owf.unmodifiableWrapper()));
        }

        @Override // defpackage.yh6, defpackage.lvf
        @tv1
        public V put(@kzb R rowKey, @kzb C columnKey, @kzb V value) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.yh6, defpackage.lvf
        public void putAll(lvf<? extends R, ? extends C, ? extends V> table) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.yh6, defpackage.lvf
        @tv1
        public V remove(@tv1 Object rowKey, @tv1 Object columnKey) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.yh6, defpackage.lvf
        public Map<C, V> row(@kzb R rowKey) {
            return Collections.unmodifiableMap(super.row(rowKey));
        }

        @Override // defpackage.yh6, defpackage.lvf
        public Set<R> rowKeySet() {
            return Collections.unmodifiableSet(super.rowKeySet());
        }

        @Override // defpackage.yh6, defpackage.lvf
        public Map<R, Map<C, V>> rowMap() {
            return Collections.unmodifiableMap(lg9.transformValues(super.rowMap(), owf.unmodifiableWrapper()));
        }

        @Override // defpackage.yh6, defpackage.lvf
        public Collection<V> values() {
            return Collections.unmodifiableCollection(super.values());
        }
    }

    private owf() {
    }

    public static /* synthetic */ lvf.a a(lvf.a aVar) {
        return transposeCell(aVar);
    }

    public static boolean c(lvf<?, ?, ?> table, @tv1 Object obj) {
        if (obj == table) {
            return true;
        }
        if (obj instanceof lvf) {
            return table.cellSet().equals(((lvf) obj).cellSet());
        }
        return false;
    }

    public static <R, C, V> lvf.a<R, C, V> immutableCell(@kzb R rowKey, @kzb C columnKey, @kzb V value) {
        return new c(rowKey, columnKey, value);
    }

    public static <R, C, V> lvf<R, C, V> newCustomTable(Map<R, Map<C, V>> backingMap, qqf<? extends Map<C, V>> factory) {
        bqc.checkArgument(backingMap.isEmpty());
        bqc.checkNotNull(factory);
        return new fef(backingMap, factory);
    }

    @i48
    public static <R, C, V> lvf<R, C, V> synchronizedTable(lvf<R, C, V> table) {
        return btf.v(table, null);
    }

    @ye7
    public static <T, R, C, V, I extends lvf<R, C, V>> Collector<T, ?, I> toTable(Function<? super T, ? extends R> rowFunction, Function<? super T, ? extends C> columnFunction, Function<? super T, ? extends V> valueFunction, Supplier<I> tableSupplier) {
        return dwf.l(rowFunction, columnFunction, valueFunction, tableSupplier);
    }

    public static <R, C, V1, V2> lvf<R, C, V2> transformValues(lvf<R, C, V1> fromTable, bn6<? super V1, V2> function) {
        return new d(fromTable, function);
    }

    public static <R, C, V> lvf<C, R, V> transpose(lvf<R, C, V> lvfVar) {
        return lvfVar instanceof e ? ((e) lvfVar).c : new e(lvfVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <R, C, V> lvf.a<C, R, V> transposeCell(lvf.a<R, C, V> cell) {
        return immutableCell(cell.getColumnKey(), cell.getRowKey(), cell.getValue());
    }

    public static <R, C, V> ztd<R, C, V> unmodifiableRowSortedTable(ztd<R, ? extends C, ? extends V> table) {
        return new f(table);
    }

    public static <R, C, V> lvf<R, C, V> unmodifiableTable(lvf<? extends R, ? extends C, ? extends V> table) {
        return new g(table);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> bn6<Map<K, V>, Map<K, V>> unmodifiableWrapper() {
        return (bn6<Map<K, V>, Map<K, V>>) a;
    }

    @ye7
    public static <T, R, C, V, I extends lvf<R, C, V>> Collector<T, ?, I> toTable(Function<? super T, ? extends R> rowFunction, Function<? super T, ? extends C> columnFunction, Function<? super T, ? extends V> valueFunction, BinaryOperator<V> mergeFunction, Supplier<I> tableSupplier) {
        return dwf.k(rowFunction, columnFunction, valueFunction, mergeFunction, tableSupplier);
    }
}
