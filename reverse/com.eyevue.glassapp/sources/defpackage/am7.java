package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes5.dex */
@g17
@np4
public abstract class am7<E> extends cl7<E> implements a9f<E> {
    private static final long serialVersionUID = 912559;

    @tv1
    @jm8
    public transient am7<E> e;

    public static class a<E> extends cl7.b<E> {
        public final Comparator<? super E> e;

        @nkh
        public E[] f;
        public int[] g;
        public int h;
        public boolean i;

        public a(Comparator<? super E> comparator) {
            super(true);
            this.e = (Comparator) bqc.checkNotNull(comparator);
            this.f = (E[]) new Object[4];
            this.g = new int[4];
        }

        private void dedupAndCoalesce(boolean z) {
            int i = this.h;
            if (i == 0) {
                return;
            }
            Object[] objArr = (E[]) Arrays.copyOf(this.f, i);
            Arrays.sort(objArr, this.e);
            int i2 = 1;
            for (int i3 = 1; i3 < objArr.length; i3++) {
                if (this.e.compare((Object) objArr[i2 - 1], (Object) objArr[i3]) < 0) {
                    objArr[i2] = objArr[i3];
                    i2++;
                }
            }
            Arrays.fill(objArr, i2, this.h, (Object) null);
            if (z) {
                int i4 = i2 * 4;
                int i5 = this.h;
                if (i4 > i5 * 3) {
                    objArr = (E[]) Arrays.copyOf(objArr, cu7.saturatedAdd(i5, (i5 / 2) + 1));
                }
            }
            int[] iArr = new int[objArr.length];
            for (int i6 = 0; i6 < this.h; i6++) {
                int iBinarySearch = Arrays.binarySearch(objArr, 0, i2, this.f[i6], this.e);
                int i7 = this.g[i6];
                if (i7 >= 0) {
                    iArr[iBinarySearch] = iArr[iBinarySearch] + i7;
                } else {
                    iArr[iBinarySearch] = ~i7;
                }
            }
            this.f = (E[]) objArr;
            this.g = iArr;
            this.h = i2;
        }

        private void dedupAndCoalesceAndDeleteEmpty() {
            dedupAndCoalesce(false);
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = this.h;
                if (i >= i3) {
                    Arrays.fill(this.f, i2, i3, (Object) null);
                    Arrays.fill(this.g, i2, this.h, 0);
                    this.h = i2;
                    return;
                }
                int[] iArr = this.g;
                int i4 = iArr[i];
                if (i4 > 0) {
                    E[] eArr = this.f;
                    eArr[i2] = eArr[i];
                    iArr[i2] = i4;
                    i2++;
                }
                i++;
            }
        }

        private void maintenance() {
            int i = this.h;
            E[] eArr = this.f;
            if (i == eArr.length) {
                dedupAndCoalesce(true);
            } else if (this.i) {
                this.f = (E[]) Arrays.copyOf(eArr, eArr.length);
            }
            this.i = false;
        }

        @Override // cl7.b
        @vn1
        public a<E> addCopies(E element, int occurrences) {
            bqc.checkNotNull(element);
            a82.b(occurrences, "occurrences");
            if (occurrences == 0) {
                return this;
            }
            maintenance();
            E[] eArr = this.f;
            int i = this.h;
            eArr[i] = element;
            this.g[i] = occurrences;
            this.h = i + 1;
            return this;
        }

        @Override // cl7.b
        @vn1
        public a<E> setCount(E element, int count) {
            bqc.checkNotNull(element);
            a82.b(count, "count");
            maintenance();
            E[] eArr = this.f;
            int i = this.h;
            eArr[i] = element;
            this.g[i] = ~count;
            this.h = i + 1;
            return this;
        }

        @Override // cl7.b, gk7.b
        public am7<E> build() {
            dedupAndCoalesceAndDeleteEmpty();
            int i = this.h;
            if (i == 0) {
                return am7.m(this.e);
            }
            ofd ofdVar = (ofd) bm7.j(this.e, i, this.f);
            long[] jArr = new long[this.h + 1];
            int i2 = 0;
            while (i2 < this.h) {
                int i3 = i2 + 1;
                jArr[i3] = jArr[i2] + ((long) this.g[i2]);
                i2 = i3;
            }
            this.i = true;
            return new nfd(ofdVar, jArr, 0, this.h);
        }

        @Override // cl7.b, gk7.b
        @vn1
        public a<E> add(E element) {
            return addCopies((Object) element, 1);
        }

        @Override // cl7.b, gk7.b
        @vn1
        public a<E> addAll(Iterable<? extends E> elements) {
            if (elements instanceof nna) {
                for (nna.a<E> aVar : ((nna) elements).entrySet()) {
                    addCopies((Object) aVar.getElement(), aVar.getCount());
                }
            } else {
                Iterator<? extends E> it = elements.iterator();
                while (it.hasNext()) {
                    add((Object) it.next());
                }
            }
            return this;
        }

        @Override // cl7.b, gk7.b
        @vn1
        public a<E> add(E... elements) {
            for (E e : elements) {
                add((Object) e);
            }
            return this;
        }

        @Override // cl7.b, gk7.b
        @vn1
        public a<E> addAll(Iterator<? extends E> elements) {
            while (elements.hasNext()) {
                add((Object) elements.next());
            }
            return this;
        }
    }

    @i48
    public static final class b<E> implements Serializable {
        public final Comparator<? super E> a;
        public final E[] b;
        public final int[] c;

        public b(a9f<E> a9fVar) {
            this.a = a9fVar.comparator();
            int size = a9fVar.entrySet().size();
            this.b = (E[]) new Object[size];
            this.c = new int[size];
            int i = 0;
            for (nna.a<E> aVar : a9fVar.entrySet()) {
                this.b[i] = aVar.getElement();
                this.c[i] = aVar.getCount();
                i++;
            }
        }

        public Object readResolve() {
            int length = this.b.length;
            a aVar = new a(this.a);
            for (int i = 0; i < length; i++) {
                aVar.addCopies((Object) this.b[i], this.c[i]);
            }
            return aVar.build();
        }
    }

    @ka4("Use naturalOrder.")
    @Deprecated
    public static <E> a<E> builder() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>([TE;)Lam7<TE;>; */
    public static am7 copyOf(Comparable[] elements) {
        return copyOf(wqb.natural(), Arrays.asList(elements));
    }

    public static <E> am7<E> copyOfSorted(a9f<E> sortedMultiset) {
        return copyOfSortedEntries(sortedMultiset.comparator(), dy8.newArrayList(sortedMultiset.entrySet()));
    }

    private static <E> am7<E> copyOfSortedEntries(Comparator<? super E> comparator, Collection<nna.a<E>> entries) {
        if (entries.isEmpty()) {
            return m(comparator);
        }
        qk7.a aVar = new qk7.a(entries.size());
        long[] jArr = new long[entries.size() + 1];
        int i = 0;
        for (nna.a<E> aVar2 : entries) {
            aVar.add((Object) aVar2.getElement());
            int i2 = i + 1;
            jArr[i2] = jArr[i] + ((long) aVar2.getCount());
            i = i2;
        }
        return new nfd(new ofd(aVar.build(), comparator), jArr, 0, entries.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$toImmutableSortedMultiset$0(Object obj) {
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ nna lambda$toImmutableSortedMultiset$3(nna nnaVar, nna nnaVar2) {
        nnaVar.addAll(nnaVar2);
        return nnaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ am7 lambda$toImmutableSortedMultiset$4(Comparator comparator, nna nnaVar) {
        return copyOfSortedEntries(comparator, nnaVar.entrySet());
    }

    public static <E> am7<E> m(Comparator<? super E> comparator) {
        return wqb.natural().equals(comparator) ? (am7<E>) nfd.L : new nfd(comparator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @ye7
    public static <T, E> void mapAndAdd(T t, nna<E> multiset, Function<? super T, ? extends E> elementFunction, ToIntFunction<? super T> countFunction) {
        multiset.add(bqc.checkNotNull(elementFunction.apply(t)), countFunction.applyAsInt(t));
    }

    public static <E extends Comparable<?>> a<E> naturalOrder() {
        return new a<>(wqb.natural());
    }

    public static <E> am7<E> of() {
        return (am7<E>) nfd.L;
    }

    public static <E> a<E> orderedBy(Comparator<E> comparator) {
        return new a<>(comparator);
    }

    @i48
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<?>> a<E> reverseOrder() {
        return new a<>(wqb.natural().reverse());
    }

    @ka4("Use toImmutableSortedMultiset.")
    @Deprecated
    @ye7
    public static <E> Collector<E, ?, cl7<E>> toImmutableMultiset() {
        throw new UnsupportedOperationException();
    }

    @ye7
    public static <E> Collector<E, ?, am7<E>> toImmutableSortedMultiset(Comparator<? super E> comparator) {
        return toImmutableSortedMultiset(comparator, Function.identity(), new ToIntFunction() { // from class: zl7
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return am7.lambda$toImmutableSortedMultiset$0(obj);
            }
        });
    }

    @Override // defpackage.a9f, defpackage.w8f
    public final Comparator<? super E> comparator() {
        return elementSet().comparator();
    }

    @Override // defpackage.cl7, defpackage.nna
    public abstract bm7<E> elementSet();

    @Override // defpackage.a9f
    public abstract am7<E> headMultiset(E upperBound, oa1 boundType);

    @Override // defpackage.a9f
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    @tv1
    public final nna.a<E> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.a9f
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    @tv1
    public final nna.a<E> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.a9f
    public abstract am7<E> tailMultiset(E lowerBound, oa1 boundType);

    @Override // defpackage.cl7, defpackage.gk7
    @i48
    public Object writeReplace() {
        return new b(this);
    }

    public static <E> am7<E> copyOf(Iterable<? extends E> elements) {
        return copyOf(wqb.natural(), elements);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;)Lam7<TE;>; */
    public static am7 of(Comparable e1) {
        return new nfd((ofd) bm7.of(e1), new long[]{0, 1}, 0, 1);
    }

    @ka4("Use toImmutableSortedMultiset.")
    @Deprecated
    @ye7
    public static <T, E> Collector<T, ?, cl7<E>> toImmutableMultiset(Function<? super T, ? extends E> elementFunction, ToIntFunction<? super T> countFunction) {
        throw new UnsupportedOperationException();
    }

    @ye7
    public static <T, E> Collector<T, ?, am7<E>> toImmutableSortedMultiset(final Comparator<? super E> comparator, final Function<? super T, ? extends E> elementFunction, final ToIntFunction<? super T> countFunction) {
        bqc.checkNotNull(comparator);
        bqc.checkNotNull(elementFunction);
        bqc.checkNotNull(countFunction);
        return Collector.of(new Supplier() { // from class: vl7
            @Override // java.util.function.Supplier
            public final Object get() {
                return org.create(comparator);
            }
        }, new BiConsumer() { // from class: wl7
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                am7.mapAndAdd(obj2, (nna) obj, elementFunction, countFunction);
            }
        }, new BinaryOperator() { // from class: xl7
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return am7.lambda$toImmutableSortedMultiset$3((nna) obj, (nna) obj2);
            }
        }, new Function() { // from class: yl7
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return am7.lambda$toImmutableSortedMultiset$4(comparator, (nna) obj);
            }
        }, new Collector.Characteristics[0]);
    }

    @Override // defpackage.a9f
    public am7<E> descendingMultiset() {
        am7<E> am7VarM = this.e;
        if (am7VarM == null) {
            am7VarM = isEmpty() ? m(wqb.from(comparator()).reverse()) : new d04<>(this);
            this.e = am7VarM;
        }
        return am7VarM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.a9f
    public am7<E> subMultiset(E lowerBound, oa1 lowerBoundType, E upperBound, oa1 upperBoundType) {
        bqc.checkArgument(comparator().compare(lowerBound, upperBound) <= 0, "Expected lowerBound <= upperBound but %s > %s", lowerBound, upperBound);
        return tailMultiset((Object) lowerBound, lowerBoundType).headMultiset((Object) upperBound, upperBoundType);
    }

    public static <E> am7<E> copyOf(Iterator<? extends E> elements) {
        return copyOf(wqb.natural(), elements);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;)Lam7<TE;>; */
    public static am7 of(Comparable e1, Comparable e2) {
        return copyOf(wqb.natural(), Arrays.asList(e1, e2));
    }

    public static <E> am7<E> copyOf(Comparator<? super E> comparator, Iterator<? extends E> elements) {
        bqc.checkNotNull(comparator);
        return new a(comparator).addAll((Iterator) elements).build();
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;)Lam7<TE;>; */
    public static am7 of(Comparable e1, Comparable e2, Comparable e3) {
        return copyOf(wqb.natural(), Arrays.asList(e1, e2, e3));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;)Lam7<TE;>; */
    public static am7 of(Comparable e1, Comparable e2, Comparable e3, Comparable e4) {
        return copyOf(wqb.natural(), Arrays.asList(e1, e2, e3, e4));
    }

    public static <E> am7<E> copyOf(Comparator<? super E> comparator, Iterable<? extends E> elements) {
        if (elements instanceof am7) {
            am7<E> am7Var = (am7) elements;
            if (comparator.equals(am7Var.comparator())) {
                return am7Var.isPartialView() ? copyOfSortedEntries(comparator, am7Var.entrySet().asList()) : am7Var;
            }
        }
        return new a(comparator).addAll((Iterable) elements).build();
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;)Lam7<TE;>; */
    public static am7 of(Comparable e1, Comparable e2, Comparable e3, Comparable e4, Comparable e5) {
        return copyOf(wqb.natural(), Arrays.asList(e1, e2, e3, e4, e5));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;TE;[TE;)Lam7<TE;>; */
    public static am7 of(Comparable e1, Comparable e2, Comparable e3, Comparable e4, Comparable e5, Comparable e6, Comparable... remaining) {
        ArrayList arrayListNewArrayListWithCapacity = dy8.newArrayListWithCapacity(remaining.length + 6);
        Collections.addAll(arrayListNewArrayListWithCapacity, e1, e2, e3, e4, e5, e6);
        Collections.addAll(arrayListNewArrayListWithCapacity, remaining);
        return copyOf(wqb.natural(), arrayListNewArrayListWithCapacity);
    }

    @ka4("Elements must be Comparable. (Or, pass a Comparator to orderedBy or copyOf.)")
    @Deprecated
    public static <Z> am7<Z> copyOf(Z[] elements) {
        throw new UnsupportedOperationException();
    }

    @ka4("Elements must be Comparable. (Or, pass a Comparator to orderedBy or copyOf.)")
    @Deprecated
    public static <E> am7<E> of(E e1) {
        throw new UnsupportedOperationException();
    }

    @ka4("Elements must be Comparable. (Or, pass a Comparator to orderedBy or copyOf.)")
    @Deprecated
    public static <E> am7<E> of(E e1, E e2) {
        throw new UnsupportedOperationException();
    }

    @ka4("Elements must be Comparable. (Or, pass a Comparator to orderedBy or copyOf.)")
    @Deprecated
    public static <E> am7<E> of(E e1, E e2, E e3) {
        throw new UnsupportedOperationException();
    }

    @ka4("Elements must be Comparable. (Or, pass a Comparator to orderedBy or copyOf.)")
    @Deprecated
    public static <E> am7<E> of(E e1, E e2, E e3, E e4) {
        throw new UnsupportedOperationException();
    }

    @ka4("Elements must be Comparable. (Or, pass a Comparator to orderedBy or copyOf.)")
    @Deprecated
    public static <E> am7<E> of(E e1, E e2, E e3, E e4, E e5) {
        throw new UnsupportedOperationException();
    }

    @ka4("Elements must be Comparable. (Or, pass a Comparator to orderedBy or copyOf.)")
    @Deprecated
    public static <E> am7<E> of(E e1, E e2, E e3, E e4, E e5, E e6, E... remaining) {
        throw new UnsupportedOperationException();
    }
}
