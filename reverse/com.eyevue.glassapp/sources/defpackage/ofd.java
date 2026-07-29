package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public final class ofd<E> extends bm7<E> {
    public static final ofd<Comparable> H = new ofd<>(qk7.of(), wqb.natural());

    @nkh
    public final transient qk7<E> F;

    public ofd(qk7<E> elements, Comparator<? super E> comparator) {
        super(comparator);
        this.F = elements;
    }

    private int unsafeBinarySearch(Object key) throws ClassCastException {
        return Collections.binarySearch(this.F, key, u());
    }

    @Override // defpackage.gk7
    public int a(Object[] dst, int offset) {
        return this.F.a(dst, offset);
    }

    @Override // defpackage.ml7, defpackage.gk7
    public qk7<E> asList() {
        return this.F;
    }

    @Override // defpackage.gk7
    @tv1
    public Object[] b() {
        return this.F.b();
    }

    @Override // defpackage.gk7
    public int c() {
        return this.F.c();
    }

    @Override // defpackage.bm7, java.util.NavigableSet
    @tv1
    public E ceiling(E element) {
        int iT = t(element, true);
        if (iT == size()) {
            return null;
        }
        return this.F.get(iT);
    }

    @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
    public boolean contains(@tv1 Object o) {
        if (o == null) {
            return false;
        }
        try {
            return unsafeBinarySearch(o) >= 0;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> targets) {
        if (targets instanceof nna) {
            targets = ((nna) targets).elementSet();
        }
        if (!x8f.hasSameComparator(comparator(), targets) || targets.size() <= 1) {
            return super.containsAll(targets);
        }
        i3h<E> it = iterator();
        Iterator<?> it2 = targets.iterator();
        if (!it.hasNext()) {
            return false;
        }
        Object next = it2.next();
        E next2 = it.next();
        while (true) {
            try {
                int iP = p(next2, next);
                if (iP < 0) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    next2 = it.next();
                } else if (iP == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iP > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    @Override // defpackage.gk7
    public int d() {
        return this.F.d();
    }

    @Override // defpackage.ml7, java.util.Collection, java.util.Set
    public boolean equals(@tv1 Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Set)) {
            return false;
        }
        Set set = (Set) object;
        if (size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!x8f.hasSameComparator(this.m, set)) {
            return containsAll(set);
        }
        Iterator<E> it = set.iterator();
        try {
            i3h<E> it2 = iterator();
            while (it2.hasNext()) {
                E next = it2.next();
                E next2 = it.next();
                if (next2 == null || p(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // defpackage.bm7, java.util.SortedSet
    public E first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.F.get(0);
    }

    @Override // defpackage.bm7, java.util.NavigableSet
    @tv1
    public E floor(E element) {
        int iS = s(element, true) - 1;
        if (iS == -1) {
            return null;
        }
        return this.F.get(iS);
    }

    @Override // defpackage.bm7, java.util.NavigableSet
    @tv1
    public E higher(E element) {
        int iT = t(element, false);
        if (iT == size()) {
            return null;
        }
        return this.F.get(iT);
    }

    @Override // defpackage.bm7
    public int indexOf(@tv1 Object target) {
        if (target == null) {
            return -1;
        }
        try {
            int iBinarySearch = Collections.binarySearch(this.F, target, u());
            if (iBinarySearch >= 0) {
                return iBinarySearch;
            }
            return -1;
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    @Override // defpackage.gk7
    public boolean isPartialView() {
        return this.F.isPartialView();
    }

    @Override // defpackage.bm7
    public bm7<E> k() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.m);
        return isEmpty() ? bm7.l(comparatorReverseOrder) : new ofd(this.F.reverse(), comparatorReverseOrder);
    }

    @Override // defpackage.bm7, java.util.SortedSet
    public E last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.F.get(size() - 1);
    }

    @Override // defpackage.bm7, java.util.NavigableSet
    @tv1
    public E lower(E element) {
        int iS = s(element, false) - 1;
        if (iS == -1) {
            return null;
        }
        return this.F.get(iS);
    }

    @Override // defpackage.bm7
    public bm7<E> m(E toElement, boolean inclusive) {
        return r(0, s(toElement, inclusive));
    }

    @Override // defpackage.bm7
    public bm7<E> n(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive) {
        return o(fromElement, fromInclusive).m(toElement, toInclusive);
    }

    @Override // defpackage.bm7
    public bm7<E> o(E fromElement, boolean inclusive) {
        return r(t(fromElement, inclusive), size());
    }

    public ofd<E> r(int newFromIndex, int newToIndex) {
        if (newFromIndex == 0 && newToIndex == size()) {
            return this;
        }
        return newFromIndex < newToIndex ? new ofd<>(this.F.subList(newFromIndex, newToIndex), this.m) : bm7.l(this.m);
    }

    public int s(E toElement, boolean inclusive) {
        int iBinarySearch = Collections.binarySearch(this.F, bqc.checkNotNull(toElement), comparator());
        if (iBinarySearch >= 0) {
            return inclusive ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.F.size();
    }

    public int t(E fromElement, boolean inclusive) {
        int iBinarySearch = Collections.binarySearch(this.F, bqc.checkNotNull(fromElement), comparator());
        if (iBinarySearch >= 0) {
            return inclusive ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    public Comparator<Object> u() {
        return this.m;
    }

    @Override // defpackage.bm7, defpackage.ml7, defpackage.gk7
    @g17
    @i48
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.bm7, java.util.NavigableSet
    @g17
    public i3h<E> descendingIterator() {
        return this.F.reverse().iterator();
    }

    @Override // defpackage.bm7, defpackage.ml7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public i3h<E> iterator() {
        return this.F.iterator();
    }
}
