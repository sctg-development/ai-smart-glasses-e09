package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public abstract class bm7<E> extends ml7<E> implements NavigableSet<E>, w8f<E> {
    private static final long serialVersionUID = 912559;

    @g17
    @tv1
    @jm8
    public transient bm7<E> C;
    public final transient Comparator<? super E> m;

    @i48
    public static class b<E> implements Serializable {
        private static final long serialVersionUID = 0;
        public final Comparator<? super E> a;
        public final Object[] b;

        public b(Comparator<? super E> comparator, Object[] elements) {
            this.a = comparator;
            this.b = elements;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Object readResolve() {
            return new a(this.a).add(this.b).build();
        }
    }

    public bm7(Comparator<? super E> comparator) {
        this.m = comparator;
    }

    @ka4("Use naturalOrder")
    @Deprecated
    public static <E> a<E> builder() {
        throw new UnsupportedOperationException();
    }

    @ka4("Use naturalOrder (which does not accept an expected size)")
    @Deprecated
    public static <E> a<E> builderWithExpectedSize(int expectedSize) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>([TE;)Lbm7<TE;>; */
    public static bm7 copyOf(Comparable[] elements) {
        return j(wqb.natural(), elements.length, (Comparable[]) elements.clone());
    }

    public static <E> bm7<E> copyOfSorted(SortedSet<E> sortedSet) {
        Comparator comparator = x8f.comparator(sortedSet);
        qk7 qk7VarCopyOf = qk7.copyOf((Collection) sortedSet);
        return qk7VarCopyOf.isEmpty() ? l(comparator) : new ofd(qk7VarCopyOf, comparator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> bm7<E> j(Comparator<? super E> comparator, int i, E... eArr) {
        if (i == 0) {
            return l(comparator);
        }
        v2b.c(eArr, i);
        Arrays.sort(eArr, 0, i, comparator);
        int i2 = 1;
        for (int i3 = 1; i3 < i; i3++) {
            a06 a06Var = (Object) eArr[i3];
            if (comparator.compare(a06Var, (Object) eArr[i2 - 1]) != 0) {
                eArr[i2] = a06Var;
                i2++;
            }
        }
        Arrays.fill(eArr, i2, i, (Object) null);
        if (i2 < eArr.length / 2) {
            eArr = (E[]) Arrays.copyOf(eArr, i2);
        }
        return new ofd(qk7.f(eArr, i2), comparator);
    }

    public static <E> ofd<E> l(Comparator<? super E> comparator) {
        return wqb.natural().equals(comparator) ? (ofd<E>) ofd.H : new ofd<>(qk7.of(), comparator);
    }

    public static <E extends Comparable<?>> a<E> naturalOrder() {
        return new a<>(wqb.natural());
    }

    public static <E> bm7<E> of() {
        return ofd.H;
    }

    public static <E> a<E> orderedBy(Comparator<E> comparator) {
        return new a<>(comparator);
    }

    public static int q(Comparator<?> comparator, Object a2, @tv1 Object b2) {
        return comparator.compare(a2, b2);
    }

    @i48
    private void readObject(ObjectInputStream unused) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<?>> a<E> reverseOrder() {
        return new a<>(Collections.reverseOrder());
    }

    @ka4("Use toImmutableSortedSet")
    @Deprecated
    @ye7
    public static <E> Collector<E, ?, ml7<E>> toImmutableSet() {
        throw new UnsupportedOperationException();
    }

    @ye7
    public static <E> Collector<E, ?, bm7<E>> toImmutableSortedSet(Comparator<? super E> comparator) {
        return y72.V(comparator);
    }

    @Override // java.util.NavigableSet
    @tv1
    public E ceiling(E e) {
        return (E) e48.getFirst(tailSet((Object) e, true), null);
    }

    @Override // java.util.SortedSet, defpackage.w8f
    public Comparator<? super E> comparator() {
        return this.m;
    }

    @Override // java.util.NavigableSet
    @g17
    public abstract i3h<E> descendingIterator();

    @Override // java.util.SortedSet
    public E first() {
        return iterator().next();
    }

    @Override // java.util.NavigableSet
    @tv1
    public E floor(E e) {
        return (E) f48.getNext(headSet((Object) e, true).descendingIterator(), null);
    }

    @Override // java.util.NavigableSet
    @g17
    @tv1
    public E higher(E e) {
        return (E) e48.getFirst(tailSet((Object) e, false), null);
    }

    public abstract int indexOf(@tv1 Object target);

    @Override // defpackage.ml7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public abstract i3h<E> iterator();

    @g17
    public abstract bm7<E> k();

    @Override // java.util.SortedSet
    public E last() {
        return descendingIterator().next();
    }

    @Override // java.util.NavigableSet
    @g17
    @tv1
    public E lower(E e) {
        return (E) f48.getNext(headSet((Object) e, false).descendingIterator(), null);
    }

    public abstract bm7<E> m(E toElement, boolean inclusive);

    public abstract bm7<E> n(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive);

    public abstract bm7<E> o(E fromElement, boolean inclusive);

    public int p(Object a2, @tv1 Object b2) {
        return q(this.m, a2, b2);
    }

    @Override // java.util.NavigableSet
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    @g17
    @tv1
    public final E pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    @g17
    @tv1
    public final E pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ml7, defpackage.gk7
    @i48
    public Object writeReplace() {
        return new b(this.m, toArray());
    }

    public static final class a<E> extends ml7.a<E> {
        public final Comparator<? super E> g;

        public a(Comparator<? super E> comparator) {
            this.g = (Comparator) bqc.checkNotNull(comparator);
        }

        @Override // ml7.a
        @vn1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a<E> c(ml7.a<E> builder) {
            super.c(builder);
            return this;
        }

        public a(Comparator<? super E> comparator, int expectedKeys) {
            super(expectedKeys, false);
            this.g = (Comparator) bqc.checkNotNull(comparator);
        }

        @Override // ml7.a, gk7.b
        public bm7<E> build() {
            bm7<E> bm7VarJ = bm7.j(this.g, this.c, this.b);
            this.c = bm7VarJ.size();
            this.d = true;
            return bm7VarJ;
        }

        @Override // ml7.a, gk7.a, gk7.b
        @vn1
        public a<E> addAll(Iterable<? extends E> elements) {
            super.addAll((Iterable) elements);
            return this;
        }

        @Override // ml7.a, gk7.a, gk7.b
        @vn1
        public a<E> add(E element) {
            super.add((Object) element);
            return this;
        }

        @Override // ml7.a, gk7.b
        @vn1
        public a<E> addAll(Iterator<? extends E> elements) {
            super.addAll((Iterator) elements);
            return this;
        }

        @Override // ml7.a, gk7.a, gk7.b
        @vn1
        public a<E> add(E... elements) {
            super.add((Object[]) elements);
            return this;
        }
    }

    public static <E> bm7<E> copyOf(Iterable<? extends E> elements) {
        return copyOf(wqb.natural(), elements);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;)Lbm7<TE;>; */
    public static bm7 of(Comparable e1) {
        return new ofd(qk7.of(e1), wqb.natural());
    }

    @Override // java.util.NavigableSet
    @g17
    public bm7<E> descendingSet() {
        bm7<E> bm7Var = this.C;
        if (bm7Var != null) {
            return bm7Var;
        }
        bm7<E> bm7VarK = k();
        this.C = bm7VarK;
        bm7VarK.C = this;
        return bm7VarK;
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;)Lbm7<TE;>; */
    public static bm7 of(Comparable e1, Comparable e2) {
        return j(wqb.natural(), 2, e1, e2);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public bm7<E> headSet(E toElement) {
        return headSet((Object) toElement, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public bm7<E> subSet(E fromElement, E toElement) {
        return subSet((Object) fromElement, true, (Object) toElement, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public bm7<E> tailSet(E fromElement) {
        return tailSet((Object) fromElement, true);
    }

    public static <E> bm7<E> copyOf(Collection<? extends E> elements) {
        return copyOf((Comparator) wqb.natural(), (Collection) elements);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;)Lbm7<TE;>; */
    public static bm7 of(Comparable e1, Comparable e2, Comparable e3) {
        return j(wqb.natural(), 3, e1, e2, e3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    public bm7<E> headSet(E toElement, boolean inclusive) {
        return m(bqc.checkNotNull(toElement), inclusive);
    }

    @Override // java.util.NavigableSet
    @g17
    public bm7<E> subSet(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive) {
        bqc.checkNotNull(fromElement);
        bqc.checkNotNull(toElement);
        bqc.checkArgument(this.m.compare(fromElement, toElement) <= 0);
        return n(fromElement, fromInclusive, toElement, toInclusive);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    public bm7<E> tailSet(E fromElement, boolean inclusive) {
        return o(bqc.checkNotNull(fromElement), inclusive);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;)Lbm7<TE;>; */
    public static bm7 of(Comparable e1, Comparable e2, Comparable e3, Comparable e4) {
        return j(wqb.natural(), 4, e1, e2, e3, e4);
    }

    public static <E> bm7<E> copyOf(Iterator<? extends E> elements) {
        return copyOf(wqb.natural(), elements);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;)Lbm7<TE;>; */
    public static bm7 of(Comparable e1, Comparable e2, Comparable e3, Comparable e4, Comparable e5) {
        return j(wqb.natural(), 5, e1, e2, e3, e4, e5);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;TE;[TE;)Lbm7<TE;>; */
    public static bm7 of(Comparable e1, Comparable e2, Comparable e3, Comparable e4, Comparable e5, Comparable e6, Comparable... remaining) {
        int length = remaining.length + 6;
        Comparable[] comparableArr = new Comparable[length];
        comparableArr[0] = e1;
        comparableArr[1] = e2;
        comparableArr[2] = e3;
        comparableArr[3] = e4;
        comparableArr[4] = e5;
        comparableArr[5] = e6;
        System.arraycopy(remaining, 0, comparableArr, 6, remaining.length);
        return j(wqb.natural(), length, comparableArr);
    }

    public static <E> bm7<E> copyOf(Comparator<? super E> comparator, Iterator<? extends E> elements) {
        return new a(comparator).addAll((Iterator) elements).build();
    }

    public static <E> bm7<E> copyOf(Comparator<? super E> comparator, Iterable<? extends E> elements) {
        bqc.checkNotNull(comparator);
        if (x8f.hasSameComparator(comparator, elements) && (elements instanceof bm7)) {
            bm7<E> bm7Var = (bm7) elements;
            if (!bm7Var.isPartialView()) {
                return bm7Var;
            }
        }
        Object[] objArrB = e48.b(elements);
        return j(comparator, objArrB.length, objArrB);
    }

    public static <E> bm7<E> copyOf(Comparator<? super E> comparator, Collection<? extends E> elements) {
        return copyOf((Comparator) comparator, (Iterable) elements);
    }

    @ka4("Pass a parameter of type Comparable")
    @Deprecated
    public static <E> bm7<E> of(E e1) {
        throw new UnsupportedOperationException();
    }

    @ka4("Pass parameters of type Comparable")
    @Deprecated
    public static <Z> bm7<Z> copyOf(Z[] elements) {
        throw new UnsupportedOperationException();
    }

    @ka4("Pass parameters of type Comparable")
    @Deprecated
    public static <E> bm7<E> of(E e1, E e2) {
        throw new UnsupportedOperationException();
    }

    @ka4("Pass parameters of type Comparable")
    @Deprecated
    public static <E> bm7<E> of(E e1, E e2, E e3) {
        throw new UnsupportedOperationException();
    }

    @ka4("Pass parameters of type Comparable")
    @Deprecated
    public static <E> bm7<E> of(E e1, E e2, E e3, E e4) {
        throw new UnsupportedOperationException();
    }

    @ka4("Pass parameters of type Comparable")
    @Deprecated
    public static <E> bm7<E> of(E e1, E e2, E e3, E e4, E e5) {
        throw new UnsupportedOperationException();
    }

    @ka4("Pass parameters of type Comparable")
    @Deprecated
    public static <E> bm7<E> of(E e1, E e2, E e3, E e4, E e5, E e6, E... remaining) {
        throw new UnsupportedOperationException();
    }
}
