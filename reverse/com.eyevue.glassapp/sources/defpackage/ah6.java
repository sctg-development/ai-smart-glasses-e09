package defpackage;

import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes5.dex */
@g17
@np4
public abstract class ah6<E> extends vh6<E> implements NavigableSet<E> {

    public class a extends sne.g<E> {
        public a() {
            super(ah6.this);
        }
    }

    @tv1
    public E A() {
        return (E) f48.h(descendingIterator());
    }

    public NavigableSet<E> B(@kzb E fromElement, boolean fromInclusive, @kzb E toElement, boolean toInclusive) {
        return tailSet(fromElement, fromInclusive).headSet(toElement, toInclusive);
    }

    public SortedSet<E> C(@kzb E fromElement) {
        return tailSet(fromElement, true);
    }

    @Override // java.util.NavigableSet
    @tv1
    public E ceiling(@kzb E e) {
        return m().ceiling(e);
    }

    @Override // java.util.NavigableSet
    public Iterator<E> descendingIterator() {
        return m().descendingIterator();
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> descendingSet() {
        return m().descendingSet();
    }

    @Override // java.util.NavigableSet
    @tv1
    public E floor(@kzb E e) {
        return m().floor(e);
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> headSet(@kzb E toElement, boolean inclusive) {
        return m().headSet(toElement, inclusive);
    }

    @Override // java.util.NavigableSet
    @tv1
    public E higher(@kzb E e) {
        return m().higher(e);
    }

    @Override // java.util.NavigableSet
    @tv1
    public E lower(@kzb E e) {
        return m().lower(e);
    }

    @Override // java.util.NavigableSet
    @tv1
    public E pollFirst() {
        return m().pollFirst();
    }

    @Override // java.util.NavigableSet
    @tv1
    public E pollLast() {
        return m().pollLast();
    }

    @Override // defpackage.vh6
    public SortedSet<E> q(@kzb E fromElement, @kzb E toElement) {
        return subSet(fromElement, true, toElement, false);
    }

    @Override // defpackage.vh6
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public abstract NavigableSet<E> m();

    @tv1
    public E s(@kzb E e) {
        return (E) f48.getNext(tailSet(e, true).iterator(), null);
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> subSet(@kzb E fromElement, boolean fromInclusive, @kzb E toElement, boolean toInclusive) {
        return m().subSet(fromElement, fromInclusive, toElement, toInclusive);
    }

    @kzb
    public E t() {
        return iterator().next();
    }

    @Override // java.util.NavigableSet
    public NavigableSet<E> tailSet(@kzb E fromElement, boolean inclusive) {
        return m().tailSet(fromElement, inclusive);
    }

    @tv1
    public E u(@kzb E e) {
        return (E) f48.getNext(headSet(e, true).descendingIterator(), null);
    }

    public SortedSet<E> v(@kzb E toElement) {
        return headSet(toElement, false);
    }

    @tv1
    public E w(@kzb E e) {
        return (E) f48.getNext(tailSet(e, false).iterator(), null);
    }

    @kzb
    public E x() {
        return descendingIterator().next();
    }

    @tv1
    public E y(@kzb E e) {
        return (E) f48.getNext(headSet(e, false).descendingIterator(), null);
    }

    @tv1
    public E z() {
        return (E) f48.h(iterator());
    }
}
