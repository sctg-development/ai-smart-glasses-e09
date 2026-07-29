package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class xe9<K, V> extends x2<Map.Entry<K, V>, K, V> {

    @dza
    public final ve9<K, V> a;

    public xe9(@dza ve9<K, V> ve9Var) {
        t08.checkNotNullParameter(ve9Var, "backing");
        this.a = ve9Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(@dza Collection<? extends Map.Entry<K, V>> collection) {
        t08.checkNotNullParameter(collection, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(@dza Collection<? extends Object> collection) {
        t08.checkNotNullParameter(collection, "elements");
        return this.a.containsAllEntries$kotlin_stdlib(collection);
    }

    @Override // defpackage.x2
    public boolean containsEntry(@dza Map.Entry<? extends K, ? extends V> entry) {
        t08.checkNotNullParameter(entry, "element");
        return this.a.containsEntry$kotlin_stdlib(entry);
    }

    @dza
    public final ve9<K, V> getBacking() {
        return this.a;
    }

    @Override // defpackage.k3
    public int getSize() {
        return this.a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @dza
    public Iterator<Map.Entry<K, V>> iterator() {
        return this.a.entriesIterator$kotlin_stdlib();
    }

    @Override // defpackage.x2
    public boolean remove(@dza Map.Entry entry) {
        t08.checkNotNullParameter(entry, "element");
        return this.a.removeEntry$kotlin_stdlib(entry);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(@dza Collection<? extends Object> collection) {
        t08.checkNotNullParameter(collection, "elements");
        this.a.checkIsMutable$kotlin_stdlib();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(@dza Collection<? extends Object> collection) {
        t08.checkNotNullParameter(collection, "elements");
        this.a.checkIsMutable$kotlin_stdlib();
        return super.retainAll(collection);
    }

    @Override // defpackage.k3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(@dza Map.Entry<K, V> entry) {
        t08.checkNotNullParameter(entry, "element");
        throw new UnsupportedOperationException();
    }
}
