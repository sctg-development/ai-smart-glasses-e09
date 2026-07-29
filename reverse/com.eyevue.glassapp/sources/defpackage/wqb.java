package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class wqb<T> implements Comparator<T> {
    public static final int a = 1;
    public static final int b = -1;

    @i48
    @nkh
    public static class a extends wqb<Object> {
        public final AtomicInteger c = new AtomicInteger(0);
        public final ConcurrentMap<Object, Integer> d = qfc.m(new yf9()).makeMap();

        private Integer getUid(Object obj) {
            Integer num = this.d.get(obj);
            if (num != null) {
                return num;
            }
            Integer numValueOf = Integer.valueOf(this.c.getAndIncrement());
            Integer numPutIfAbsent = this.d.putIfAbsent(obj, numValueOf);
            return numPutIfAbsent != null ? numPutIfAbsent : numValueOf;
        }

        public int b(Object object) {
            return System.identityHashCode(object);
        }

        @Override // defpackage.wqb, java.util.Comparator
        public int compare(@tv1 Object left, @tv1 Object right) {
            if (left == right) {
                return 0;
            }
            if (left == null) {
                return -1;
            }
            if (right == null) {
                return 1;
            }
            int iB = b(left);
            int iB2 = b(right);
            if (iB != iB2) {
                return iB < iB2 ? -1 : 1;
            }
            int iCompareTo = getUid(left).compareTo(getUid(right));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            throw new AssertionError();
        }

        public String toString() {
            return "Ordering.arbitrary()";
        }
    }

    @i48
    public static class b {
        public static final wqb<Object> a = new a();

        private b() {
        }
    }

    public static class c extends ClassCastException {
        private static final long serialVersionUID = 0;
        public final Object a;

        public c(Object value) {
            super("Cannot compare value: " + value);
            this.a = value;
        }
    }

    @d17(serializable = true)
    public static wqb<Object> allEqual() {
        return zm.c;
    }

    @i48
    public static wqb<Object> arbitrary() {
        return b.a;
    }

    @d17(serializable = true)
    public static <T> wqb<T> explicit(List<T> valuesInOrder) {
        return new y65(valuesInOrder);
    }

    @d17(serializable = true)
    public static <T> wqb<T> from(Comparator<T> comparator) {
        return comparator instanceof wqb ? (wqb) comparator : new dd2(comparator);
    }

    @d17(serializable = true)
    public static <C extends Comparable> wqb<C> natural() {
        return ata.e;
    }

    @d17(serializable = true)
    public static wqb<Object> usingToString() {
        return r7h.c;
    }

    public <T2 extends T> wqb<Map.Entry<T2, ?>> a() {
        return (wqb<Map.Entry<T2, ?>>) onResultOf(lg9.q());
    }

    @Deprecated
    public int binarySearch(List<? extends T> sortedList, @kzb T key) {
        return Collections.binarySearch(sortedList, key, this);
    }

    @Override // java.util.Comparator
    public abstract int compare(@kzb T left, @kzb T right);

    @d17(serializable = true)
    public <U extends T> wqb<U> compound(Comparator<? super U> secondaryComparator) {
        return new jo2(this, (Comparator) bqc.checkNotNull(secondaryComparator));
    }

    public <E extends T> List<E> greatestOf(Iterable<E> iterable, int k) {
        return reverse().leastOf(iterable, k);
    }

    public <E extends T> qk7<E> immutableSortedCopy(Iterable<E> elements) {
        return qk7.sortedCopyOf(this, elements);
    }

    public boolean isOrdered(Iterable<? extends T> iterable) {
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public boolean isStrictlyOrdered(Iterable<? extends T> iterable) {
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (compare(next, next2) >= 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public <E extends T> List<E> leastOf(Iterable<E> iterable, int k) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= ((long) k) * 2) {
                Object[] array = collection.toArray();
                Arrays.sort(array, this);
                if (array.length > k) {
                    array = Arrays.copyOf(array, k);
                }
                return Collections.unmodifiableList(Arrays.asList(array));
            }
        }
        return leastOf(iterable.iterator(), k);
    }

    @d17(serializable = true)
    public <S extends T> wqb<Iterable<S>> lexicographical() {
        return new pr8(this);
    }

    @kzb
    public <E extends T> E max(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) max(next, it.next());
        }
        return next;
    }

    @kzb
    public <E extends T> E min(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) min(next, it.next());
        }
        return next;
    }

    @d17(serializable = true)
    public <S extends T> wqb<S> nullsFirst() {
        return new z1b(this);
    }

    @d17(serializable = true)
    public <S extends T> wqb<S> nullsLast() {
        return new a2b(this);
    }

    @d17(serializable = true)
    public <F> wqb<F> onResultOf(bn6<F, ? extends T> function) {
        return new yg1(function, this);
    }

    @d17(serializable = true)
    public <S extends T> wqb<S> reverse() {
        return new drd(this);
    }

    public <E extends T> List<E> sortedCopy(Iterable<E> elements) {
        Object[] objArrB = e48.b(elements);
        Arrays.sort(objArrB, this);
        return dy8.newArrayList(Arrays.asList(objArrB));
    }

    @d17(serializable = true)
    public static <T> wqb<T> compound(Iterable<? extends Comparator<? super T>> comparators) {
        return new jo2(comparators);
    }

    @d17(serializable = true)
    public static <T> wqb<T> explicit(T leastValue, T... remainingValuesInOrder) {
        return explicit(dy8.asList(leastValue, remainingValuesInOrder));
    }

    public <E extends T> List<E> greatestOf(Iterator<E> iterator, int k) {
        return reverse().leastOf(iterator, k);
    }

    @d17(serializable = true)
    @Deprecated
    public static <T> wqb<T> from(wqb<T> ordering) {
        return (wqb) bqc.checkNotNull(ordering);
    }

    @kzb
    public <E extends T> E max(Iterable<E> iterable) {
        return (E) max(iterable.iterator());
    }

    @kzb
    public <E extends T> E min(Iterable<E> iterable) {
        return (E) min(iterable.iterator());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @kzb
    public <E extends T> E max(@kzb E a2, @kzb E b2) {
        return compare(a2, b2) >= 0 ? a2 : b2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @kzb
    public <E extends T> E min(@kzb E a2, @kzb E b2) {
        return compare(a2, b2) <= 0 ? a2 : b2;
    }

    @kzb
    public <E extends T> E max(@kzb E e, @kzb E e2, @kzb E e3, E... eArr) {
        E e4 = (E) max(max(e, e2), e3);
        for (E e5 : eArr) {
            e4 = (E) max(e4, e5);
        }
        return e4;
    }

    @kzb
    public <E extends T> E min(@kzb E e, @kzb E e2, @kzb E e3, E... eArr) {
        E e4 = (E) min(min(e, e2), e3);
        for (E e5 : eArr) {
            e4 = (E) min(e4, e5);
        }
        return e4;
    }

    public <E extends T> List<E> leastOf(Iterator<E> iterator, int k) {
        bqc.checkNotNull(iterator);
        a82.b(k, "k");
        if (k == 0 || !iterator.hasNext()) {
            return Collections.emptyList();
        }
        if (k >= 1073741823) {
            ArrayList arrayListNewArrayList = dy8.newArrayList(iterator);
            Collections.sort(arrayListNewArrayList, this);
            if (arrayListNewArrayList.size() > k) {
                arrayListNewArrayList.subList(k, arrayListNewArrayList.size()).clear();
            }
            arrayListNewArrayList.trimToSize();
            return Collections.unmodifiableList(arrayListNewArrayList);
        }
        cfg cfgVarLeast = cfg.least(k, this);
        cfgVarLeast.offerAll(iterator);
        return cfgVarLeast.topK();
    }
}
