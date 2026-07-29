package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class em7<R, C, V> extends k5<R, C, V> implements Serializable {
    private static final long serialVersionUID = 912559;

    @ma4
    public static final class a<R, C, V> {
        public final List<lvf.a<R, C, V>> a = dy8.newArrayList();

        @tv1
        public Comparator<? super R> b;

        @tv1
        public Comparator<? super C> c;

        @vn1
        public a<R, C, V> a(a<R, C, V> other) {
            this.a.addAll(other.a);
            return this;
        }

        public em7<R, C, V> build() {
            return buildOrThrow();
        }

        public em7<R, C, V> buildOrThrow() {
            int size = this.a.size();
            if (size != 0) {
                return size != 1 ? qfd.m(this.a, this.b, this.c) : new t3f((lvf.a) e48.getOnlyElement(this.a));
            }
            return em7.of();
        }

        @vn1
        public a<R, C, V> orderColumnsBy(Comparator<? super C> columnComparator) {
            this.c = (Comparator) bqc.checkNotNull(columnComparator, "columnComparator");
            return this;
        }

        @vn1
        public a<R, C, V> orderRowsBy(Comparator<? super R> rowComparator) {
            this.b = (Comparator) bqc.checkNotNull(rowComparator, "rowComparator");
            return this;
        }

        @vn1
        public a<R, C, V> put(R rowKey, C columnKey, V value) {
            this.a.add(em7.f(rowKey, columnKey, value));
            return this;
        }

        @vn1
        public a<R, C, V> putAll(lvf<? extends R, ? extends C, ? extends V> table) {
            Iterator<lvf.a<? extends R, ? extends C, ? extends V>> it = table.cellSet().iterator();
            while (it.hasNext()) {
                put(it.next());
            }
            return this;
        }

        @vn1
        public a<R, C, V> put(lvf.a<? extends R, ? extends C, ? extends V> cell) {
            if (cell instanceof owf.c) {
                bqc.checkNotNull(cell.getRowKey(), "row");
                bqc.checkNotNull(cell.getColumnKey(), "column");
                bqc.checkNotNull(cell.getValue(), "value");
                this.a.add(cell);
            } else {
                put(cell.getRowKey(), cell.getColumnKey(), cell.getValue());
            }
            return this;
        }
    }

    public static final class b implements Serializable {
        private static final long serialVersionUID = 0;
        public final Object[] a;
        public final Object[] b;
        public final Object[] c;
        public final int[] d;
        public final int[] e;

        private b(Object[] rowKeys, Object[] columnKeys, Object[] cellValues, int[] cellRowIndices, int[] cellColumnIndices) {
            this.a = rowKeys;
            this.b = columnKeys;
            this.c = cellValues;
            this.d = cellRowIndices;
            this.e = cellColumnIndices;
        }

        public static b a(em7<?, ?, ?> table, int[] cellRowIndices, int[] cellColumnIndices) {
            return new b(table.rowKeySet().toArray(), table.columnKeySet().toArray(), table.values().toArray(), cellRowIndices, cellColumnIndices);
        }

        public Object readResolve() {
            Object[] objArr = this.c;
            if (objArr.length == 0) {
                return em7.of();
            }
            int i = 0;
            if (objArr.length == 1) {
                return em7.of(this.a[0], this.b[0], objArr[0]);
            }
            qk7.a aVar = new qk7.a(objArr.length);
            while (true) {
                Object[] objArr2 = this.c;
                if (i >= objArr2.length) {
                    return qfd.n(aVar.build(), ml7.copyOf(this.a), ml7.copyOf(this.b));
                }
                aVar.add(em7.f(this.a[this.d[i]], this.b[this.e[i]], objArr2[i]));
                i++;
            }
        }
    }

    public static <R, C, V> a<R, C, V> builder() {
        return new a<>();
    }

    public static <R, C, V> em7<R, C, V> copyOf(lvf<? extends R, ? extends C, ? extends V> table) {
        return table instanceof em7 ? (em7) table : g(table.cellSet());
    }

    public static <R, C, V> lvf.a<R, C, V> f(R rowKey, C columnKey, V value) {
        return owf.immutableCell(bqc.checkNotNull(rowKey, "rowKey"), bqc.checkNotNull(columnKey, "columnKey"), bqc.checkNotNull(value, "value"));
    }

    public static <R, C, V> em7<R, C, V> g(Iterable<? extends lvf.a<? extends R, ? extends C, ? extends V>> cells) {
        a aVarBuilder = builder();
        Iterator<? extends lvf.a<? extends R, ? extends C, ? extends V>> it = cells.iterator();
        while (it.hasNext()) {
            aVarBuilder.put(it.next());
        }
        return aVarBuilder.build();
    }

    public static <R, C, V> em7<R, C, V> of() {
        return (em7<R, C, V>) yaf.m;
    }

    @g17
    @i48
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @ye7
    public static <T, R, C, V> Collector<T, ?, em7<R, C, V>> toImmutableTable(Function<? super T, ? extends R> rowFunction, Function<? super T, ? extends C> columnFunction, Function<? super T, ? extends V> valueFunction) {
        return dwf.i(rowFunction, columnFunction, valueFunction);
    }

    @Override // defpackage.k5, defpackage.lvf
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lvf
    public abstract uk7<C, Map<R, V>> columnMap();

    @Override // defpackage.k5, defpackage.lvf
    public boolean contains(@tv1 Object rowKey, @tv1 Object columnKey) {
        return get(rowKey, columnKey) != null;
    }

    @Override // defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ boolean containsColumn(@tv1 Object columnKey) {
        return super.containsColumn(columnKey);
    }

    @Override // defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ boolean containsRow(@tv1 Object rowKey) {
        return super.containsRow(rowKey);
    }

    @Override // defpackage.k5, defpackage.lvf
    public boolean containsValue(@tv1 Object value) {
        return values().contains(value);
    }

    @Override // defpackage.k5
    public final Iterator<V> d() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.k5
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final i3h<lvf.a<R, C, V>> a() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ boolean equals(@tv1 Object obj) {
        return super.equals(obj);
    }

    @Override // defpackage.k5, defpackage.lvf
    @tv1
    public /* bridge */ /* synthetic */ Object get(@tv1 Object rowKey, @tv1 Object columnKey) {
        return super.get(rowKey, columnKey);
    }

    @Override // defpackage.k5
    /* JADX INFO: renamed from: h */
    public abstract ml7<lvf.a<R, C, V>> b();

    @Override // defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // defpackage.k5
    /* JADX INFO: renamed from: i */
    public abstract gk7<V> c();

    @Override // defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // defpackage.k5, defpackage.lvf
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    @tv1
    public final V put(R rowKey, C columnKey, V value) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.k5, defpackage.lvf
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public final void putAll(lvf<? extends R, ? extends C, ? extends V> table) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.k5, defpackage.lvf
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    @tv1
    public final V remove(@tv1 Object rowKey, @tv1 Object columnKey) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lvf
    public abstract uk7<R, Map<C, V>> rowMap();

    @Override // defpackage.k5
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @g17
    @i48
    public abstract Object writeReplace();

    public static <R, C, V> em7<R, C, V> of(R rowKey, C columnKey, V value) {
        return new t3f(rowKey, columnKey, value);
    }

    @ye7
    public static <T, R, C, V> Collector<T, ?, em7<R, C, V>> toImmutableTable(Function<? super T, ? extends R> rowFunction, Function<? super T, ? extends C> columnFunction, Function<? super T, ? extends V> valueFunction, BinaryOperator<V> mergeFunction) {
        return dwf.j(rowFunction, columnFunction, valueFunction, mergeFunction);
    }

    @Override // defpackage.k5, defpackage.lvf
    public ml7<lvf.a<R, C, V>> cellSet() {
        return (ml7) super.cellSet();
    }

    @Override // defpackage.lvf
    public uk7<R, V> column(C columnKey) {
        bqc.checkNotNull(columnKey, "columnKey");
        return (uk7) tia.firstNonNull((uk7) columnMap().get(columnKey), uk7.of());
    }

    @Override // defpackage.k5, defpackage.lvf
    public ml7<C> columnKeySet() {
        return columnMap().keySet();
    }

    @Override // defpackage.lvf
    public uk7<C, V> row(R rowKey) {
        bqc.checkNotNull(rowKey, "rowKey");
        return (uk7) tia.firstNonNull((uk7) rowMap().get(rowKey), uk7.of());
    }

    @Override // defpackage.k5, defpackage.lvf
    public ml7<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // defpackage.k5, defpackage.lvf
    public gk7<V> values() {
        return (gk7) super.values();
    }
}
