package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class g3<E> extends AbstractCollection<E> implements nna<E> {

    @tv1
    @jm8
    public transient Set<E> a;

    @tv1
    @jm8
    public transient Set<nna.a<E>> b;

    public class a extends ona.h<E> {
        public a() {
        }

        @Override // ona.h
        public nna<E> a() {
            return g3.this;
        }

        @Override // ona.h, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return g3.this.c();
        }
    }

    public class b extends ona.i<E> {
        public b() {
        }

        @Override // ona.i
        public nna<E> a() {
            return g3.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<nna.a<E>> iterator() {
            return g3.this.d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return g3.this.b();
        }
    }

    public Set<E> a() {
        return new a();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, defpackage.nna
    @vn1
    public final boolean add(@kzb E element) {
        add(element, 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @vn1
    public final boolean addAll(Collection<? extends E> elementsToAdd) {
        return ona.a(this, elementsToAdd);
    }

    public abstract int b();

    public abstract Iterator<E> c();

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract void clear();

    @Override // java.util.AbstractCollection, java.util.Collection, defpackage.nna
    public boolean contains(@tv1 Object element) {
        return count(element) > 0;
    }

    public Set<nna.a<E>> createEntrySet() {
        return new b();
    }

    public abstract Iterator<nna.a<E>> d();

    @Override // defpackage.nna
    public Set<E> elementSet() {
        Set<E> set = this.a;
        if (set != null) {
            return set;
        }
        Set<E> setA = a();
        this.a = setA;
        return setA;
    }

    public Set<nna.a<E>> entrySet() {
        Set<nna.a<E>> set = this.b;
        if (set != null) {
            return set;
        }
        Set<nna.a<E>> setCreateEntrySet = createEntrySet();
        this.b = setCreateEntrySet;
        return setCreateEntrySet;
    }

    @Override // java.util.Collection, defpackage.nna
    public final boolean equals(@tv1 Object object) {
        return ona.d(this, object);
    }

    @Override // java.util.Collection, defpackage.nna
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, defpackage.nna
    @vn1
    public final boolean remove(@tv1 Object element) {
        return remove(element, 1) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, defpackage.nna
    @vn1
    public final boolean removeAll(Collection<?> elementsToRemove) {
        return ona.h(this, elementsToRemove);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, defpackage.nna
    @vn1
    public final boolean retainAll(Collection<?> elementsToRetain) {
        return ona.i(this, elementsToRetain);
    }

    @Override // defpackage.nna
    @vn1
    public int setCount(@kzb E element, int count) {
        return ona.j(this, element, count);
    }

    @Override // java.util.AbstractCollection, defpackage.nna
    public final String toString() {
        return entrySet().toString();
    }

    @Override // defpackage.nna
    @vn1
    public int add(@kzb E element, int occurrences) {
        throw new UnsupportedOperationException();
    }

    @vn1
    public int remove(@tv1 Object element, int occurrences) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.nna
    @vn1
    public boolean setCount(@kzb E element, int oldCount, int newCount) {
        return ona.k(this, element, oldCount, newCount);
    }
}
