package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(serializable = true)
@np4
public class z47<R, C, V> extends fef<R, C, V> {
    private static final long serialVersionUID = 0;

    public static class a<C, V> implements qqf<Map<C, V>>, Serializable {
        private static final long serialVersionUID = 0;
        public final int a;

        public a(int expectedSize) {
            this.a = expectedSize;
        }

        @Override // defpackage.qqf
        public Map<C, V> get() {
            return lg9.newLinkedHashMapWithExpectedSize(this.a);
        }
    }

    public z47(Map<R, Map<C, V>> backingMap, a<C, V> factory) {
        super(backingMap, factory);
    }

    public static <R, C, V> z47<R, C, V> create() {
        return new z47<>(new LinkedHashMap(), new a(0));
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fef, defpackage.lvf
    public /* bridge */ /* synthetic */ Map row(Object rowKey) {
        return super.row(rowKey);
    }

    @Override // defpackage.fef, defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ Set rowKeySet() {
        return super.rowKeySet();
    }

    @Override // defpackage.fef, defpackage.lvf
    public /* bridge */ /* synthetic */ Map rowMap() {
        return super.rowMap();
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

    public static <R, C, V> z47<R, C, V> create(int expectedRows, int expectedCellsPerRow) {
        a82.b(expectedCellsPerRow, "expectedCellsPerRow");
        return new z47<>(lg9.newLinkedHashMapWithExpectedSize(expectedRows), new a(expectedCellsPerRow));
    }

    public static <R, C, V> z47<R, C, V> create(lvf<? extends R, ? extends C, ? extends V> table) {
        z47<R, C, V> z47VarCreate = create();
        z47VarCreate.putAll(table);
        return z47VarCreate;
    }
}
