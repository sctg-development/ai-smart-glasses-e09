package defpackage;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public final class c9f {

    public static class a<E> extends ona.h<E> implements SortedSet<E> {

        @zoh
        public final a9f<E> a;

        public a(a9f<E> multiset) {
            this.a = multiset;
        }

        @Override // ona.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final a9f<E> a() {
            return this.a;
        }

        @Override // java.util.SortedSet
        public Comparator<? super E> comparator() {
            return a().comparator();
        }

        @Override // java.util.SortedSet
        @kzb
        public E first() {
            return (E) c9f.getElementOrThrow(a().firstEntry());
        }

        @Override // java.util.SortedSet
        public SortedSet<E> headSet(@kzb E toElement) {
            return a().headMultiset(toElement, oa1.OPEN).elementSet();
        }

        @Override // ona.h, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return ona.c(a().entrySet().iterator());
        }

        @Override // java.util.SortedSet
        @kzb
        public E last() {
            return (E) c9f.getElementOrThrow(a().lastEntry());
        }

        @Override // java.util.SortedSet
        public SortedSet<E> subSet(@kzb E fromElement, @kzb E toElement) {
            return a().subMultiset(fromElement, oa1.CLOSED, toElement, oa1.OPEN).elementSet();
        }

        @Override // java.util.SortedSet
        public SortedSet<E> tailSet(@kzb E fromElement) {
            return a().tailMultiset(fromElement, oa1.CLOSED).elementSet();
        }
    }

    @g17
    public static class b<E> extends a<E> implements NavigableSet<E> {
        public b(a9f<E> multiset) {
            super(multiset);
        }

        @Override // java.util.NavigableSet
        @tv1
        public E ceiling(@kzb E e) {
            return (E) c9f.getElementOrNull(a().tailMultiset(e, oa1.CLOSED).firstEntry());
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            return new b(a().descendingMultiset());
        }

        @Override // java.util.NavigableSet
        @tv1
        public E floor(@kzb E e) {
            return (E) c9f.getElementOrNull(a().headMultiset(e, oa1.CLOSED).lastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(@kzb E toElement, boolean inclusive) {
            return new b(a().headMultiset(toElement, oa1.a(inclusive)));
        }

        @Override // java.util.NavigableSet
        @tv1
        public E higher(@kzb E e) {
            return (E) c9f.getElementOrNull(a().tailMultiset(e, oa1.OPEN).firstEntry());
        }

        @Override // java.util.NavigableSet
        @tv1
        public E lower(@kzb E e) {
            return (E) c9f.getElementOrNull(a().headMultiset(e, oa1.OPEN).lastEntry());
        }

        @Override // java.util.NavigableSet
        @tv1
        public E pollFirst() {
            return (E) c9f.getElementOrNull(a().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        @tv1
        public E pollLast() {
            return (E) c9f.getElementOrNull(a().pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(@kzb E fromElement, boolean fromInclusive, @kzb E toElement, boolean toInclusive) {
            return new b(a().subMultiset(fromElement, oa1.a(fromInclusive), toElement, oa1.a(toInclusive)));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(@kzb E fromElement, boolean inclusive) {
            return new b(a().tailMultiset(fromElement, oa1.a(inclusive)));
        }
    }

    private c9f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @tv1
    public static <E> E getElementOrNull(@tv1 nna.a<E> entry) {
        if (entry == null) {
            return null;
        }
        return entry.getElement();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> E getElementOrThrow(@tv1 nna.a<E> entry) {
        if (entry != null) {
            return entry.getElement();
        }
        throw new NoSuchElementException();
    }
}
