package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class yh6<R, C, V> extends ch6 implements lvf<R, C, V> {
    @Override // defpackage.ch6
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public abstract lvf<R, C, V> m();

    public Set<lvf.a<R, C, V>> cellSet() {
        return m().cellSet();
    }

    public void clear() {
        m().clear();
    }

    public Map<R, V> column(@kzb C columnKey) {
        return m().column(columnKey);
    }

    public Set<C> columnKeySet() {
        return m().columnKeySet();
    }

    public Map<C, Map<R, V>> columnMap() {
        return m().columnMap();
    }

    @Override // defpackage.lvf
    public boolean contains(@tv1 Object rowKey, @tv1 Object columnKey) {
        return m().contains(rowKey, columnKey);
    }

    @Override // defpackage.lvf
    public boolean containsColumn(@tv1 Object columnKey) {
        return m().containsColumn(columnKey);
    }

    @Override // defpackage.lvf
    public boolean containsRow(@tv1 Object rowKey) {
        return m().containsRow(rowKey);
    }

    @Override // defpackage.lvf
    public boolean containsValue(@tv1 Object value) {
        return m().containsValue(value);
    }

    @Override // defpackage.lvf
    public boolean equals(@tv1 Object obj) {
        return obj == this || m().equals(obj);
    }

    @Override // defpackage.lvf
    @tv1
    public V get(@tv1 Object rowKey, @tv1 Object columnKey) {
        return m().get(rowKey, columnKey);
    }

    @Override // defpackage.lvf
    public int hashCode() {
        return m().hashCode();
    }

    @Override // defpackage.lvf
    public boolean isEmpty() {
        return m().isEmpty();
    }

    @vn1
    @tv1
    public V put(@kzb R rowKey, @kzb C columnKey, @kzb V value) {
        return m().put(rowKey, columnKey, value);
    }

    public void putAll(lvf<? extends R, ? extends C, ? extends V> table) {
        m().putAll(table);
    }

    @vn1
    @tv1
    public V remove(@tv1 Object rowKey, @tv1 Object columnKey) {
        return m().remove(rowKey, columnKey);
    }

    public Map<C, V> row(@kzb R rowKey) {
        return m().row(rowKey);
    }

    public Set<R> rowKeySet() {
        return m().rowKeySet();
    }

    public Map<R, Map<C, V>> rowMap() {
        return m().rowMap();
    }

    @Override // defpackage.lvf
    public int size() {
        return m().size();
    }

    public Collection<V> values() {
        return m().values();
    }
}
