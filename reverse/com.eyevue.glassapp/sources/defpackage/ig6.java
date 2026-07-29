package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class ig6<E> extends pf6<E> implements List<E> {
    public void add(int index, @kzb E element) {
        m().add(index, element);
    }

    @vn1
    public boolean addAll(int index, Collection<? extends E> elements) {
        return m().addAll(index, elements);
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(@tv1 Object object) {
        return object == this || m().equals(object);
    }

    @Override // java.util.List
    @kzb
    public E get(int index) {
        return m().get(index);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return m().hashCode();
    }

    @Override // java.util.List
    public int indexOf(@tv1 Object element) {
        return m().indexOf(element);
    }

    @Override // java.util.List
    public int lastIndexOf(@tv1 Object element) {
        return m().lastIndexOf(element);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return m().listIterator();
    }

    @Override // defpackage.pf6, defpackage.ch6
    public abstract List<E> m();

    public boolean n(@kzb E element) {
        add(size(), element);
        return true;
    }

    public boolean o(int index, Iterable<? extends E> elements) {
        return dy8.a(this, index, elements);
    }

    public boolean p(@tv1 Object object) {
        return dy8.d(this, object);
    }

    public int q() {
        return dy8.e(this);
    }

    public int r(@tv1 Object element) {
        return dy8.f(this, element);
    }

    @Override // java.util.List
    @vn1
    @kzb
    public E remove(int index) {
        return m().remove(index);
    }

    public Iterator<E> s() {
        return listIterator();
    }

    @Override // java.util.List
    @vn1
    @kzb
    public E set(int index, @kzb E element) {
        return m().set(index, element);
    }

    @Override // java.util.List
    public List<E> subList(int fromIndex, int toIndex) {
        return m().subList(fromIndex, toIndex);
    }

    public int t(@tv1 Object element) {
        return dy8.g(this, element);
    }

    public ListIterator<E> u() {
        return listIterator(0);
    }

    public ListIterator<E> v(int start) {
        return dy8.h(this, start);
    }

    public List<E> w(int fromIndex, int toIndex) {
        return dy8.i(this, fromIndex, toIndex);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int index) {
        return m().listIterator(index);
    }
}
