package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@ma4("Use ImmutableTable, HashBasedTable, or another implementation")
@np4
public interface lvf<R, C, V> {

    public interface a<R, C, V> {
        boolean equals(@tv1 Object obj);

        @kzb
        C getColumnKey();

        @kzb
        R getRowKey();

        @kzb
        V getValue();

        int hashCode();
    }

    Set<a<R, C, V>> cellSet();

    void clear();

    Map<R, V> column(@kzb C columnKey);

    Set<C> columnKeySet();

    Map<C, Map<R, V>> columnMap();

    boolean contains(@be2("R") @tv1 Object rowKey, @be2("C") @tv1 Object columnKey);

    boolean containsColumn(@be2("C") @tv1 Object columnKey);

    boolean containsRow(@be2("R") @tv1 Object rowKey);

    boolean containsValue(@be2(b15.X4) @tv1 Object value);

    boolean equals(@tv1 Object obj);

    @tv1
    V get(@be2("R") @tv1 Object rowKey, @be2("C") @tv1 Object columnKey);

    int hashCode();

    boolean isEmpty();

    @vn1
    @tv1
    V put(@kzb R rowKey, @kzb C columnKey, @kzb V value);

    void putAll(lvf<? extends R, ? extends C, ? extends V> table);

    @vn1
    @tv1
    V remove(@be2("R") @tv1 Object rowKey, @be2("C") @tv1 Object columnKey);

    Map<C, V> row(@kzb R rowKey);

    Set<R> rowKeySet();

    Map<R, Map<C, V>> rowMap();

    int size();

    Collection<V> values();
}
