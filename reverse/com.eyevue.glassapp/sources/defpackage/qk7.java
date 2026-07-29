package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public abstract class qk7<E> extends gk7<E> implements List<E>, RandomAccess {
    public static final l3h<Object> c = new b(jfd.f, 0);
    private static final long serialVersionUID = -889275714;

    public static final class a<E> extends gk7.a<E> {
        public a() {
            this(4);
        }

        public qk7<E> c(Comparator<? super E> comparator) {
            this.d = true;
            Arrays.sort(this.b, 0, this.c, comparator);
            return qk7.f(this.b, this.c);
        }

        @vn1
        public a<E> d(a<E> other) {
            b(other.b, other.c);
            return this;
        }

        public a(int capacity) {
            super(capacity);
        }

        @Override // gk7.b
        public qk7<E> build() {
            this.d = true;
            return qk7.f(this.b, this.c);
        }

        @Override // gk7.a, gk7.b
        @vn1
        public a<E> addAll(Iterable<? extends E> elements) {
            super.addAll((Iterable) elements);
            return this;
        }

        @Override // gk7.a, gk7.b
        @vn1
        public a<E> add(E element) {
            super.add((Object) element);
            return this;
        }

        @Override // gk7.b
        @vn1
        public a<E> addAll(Iterator<? extends E> elements) {
            super.addAll((Iterator) elements);
            return this;
        }

        @Override // gk7.a, gk7.b
        @vn1
        public a<E> add(E... elements) {
            super.add((Object[]) elements);
            return this;
        }
    }

    public static class b<E> extends a2<E> {
        public final qk7<E> c;

        public b(qk7<E> list, int index) {
            super(list.size(), index);
            this.c = list;
        }

        @Override // defpackage.a2
        public E get(int index) {
            return this.c.get(index);
        }
    }

    public static class c<E> extends qk7<E> {
        public final transient qk7<E> d;

        public c(qk7<E> backingList) {
            this.d = backingList;
        }

        private int reverseIndex(int index) {
            return (size() - 1) - index;
        }

        private int reversePosition(int index) {
            return size() - index;
        }

        @Override // defpackage.qk7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object object) {
            return this.d.contains(object);
        }

        @Override // java.util.List
        public E get(int index) {
            bqc.checkElementIndex(index, size());
            return this.d.get(reverseIndex(index));
        }

        @Override // defpackage.qk7, java.util.List
        public int indexOf(@tv1 Object object) {
            int iLastIndexOf = this.d.lastIndexOf(object);
            if (iLastIndexOf >= 0) {
                return reverseIndex(iLastIndexOf);
            }
            return -1;
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return this.d.isPartialView();
        }

        @Override // defpackage.qk7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // defpackage.qk7, java.util.List
        public int lastIndexOf(@tv1 Object object) {
            int iIndexOf = this.d.indexOf(object);
            if (iIndexOf >= 0) {
                return reverseIndex(iIndexOf);
            }
            return -1;
        }

        @Override // defpackage.qk7, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // defpackage.qk7
        public qk7<E> reverse() {
            return this.d;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.d.size();
        }

        @Override // defpackage.qk7, defpackage.gk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // defpackage.qk7, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int index) {
            return super.listIterator(index);
        }

        @Override // defpackage.qk7, java.util.List
        public qk7<E> subList(int fromIndex, int toIndex) {
            bqc.checkPositionIndexes(fromIndex, toIndex, size());
            return this.d.subList(reversePosition(toIndex), reversePosition(fromIndex)).reverse();
        }
    }

    @i48
    public static class d implements Serializable {
        private static final long serialVersionUID = 0;
        public final Object[] a;

        public d(Object[] elements) {
            this.a = elements;
        }

        public Object readResolve() {
            return qk7.copyOf(this.a);
        }
    }

    public class e extends qk7<E> {
        public final transient int d;
        public final transient int e;

        public e(int offset, int length) {
            this.d = offset;
            this.e = length;
        }

        @Override // defpackage.gk7
        @tv1
        public Object[] b() {
            return qk7.this.b();
        }

        @Override // defpackage.gk7
        public int c() {
            return qk7.this.d() + this.d + this.e;
        }

        @Override // defpackage.gk7
        public int d() {
            return qk7.this.d() + this.d;
        }

        @Override // java.util.List
        public E get(int index) {
            bqc.checkElementIndex(index, this.e);
            return qk7.this.get(index + this.d);
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return true;
        }

        @Override // defpackage.qk7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // defpackage.qk7, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.e;
        }

        @Override // defpackage.qk7, defpackage.gk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // defpackage.qk7, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int index) {
            return super.listIterator(index);
        }

        @Override // defpackage.qk7, java.util.List
        public qk7<E> subList(int fromIndex, int toIndex) {
            bqc.checkPositionIndexes(fromIndex, toIndex, this.e);
            qk7 qk7Var = qk7.this;
            int i = this.d;
            return qk7Var.subList(fromIndex + i, toIndex + i);
        }
    }

    public static <E> a<E> builder() {
        return new a<>();
    }

    public static <E> a<E> builderWithExpectedSize(int expectedSize) {
        a82.b(expectedSize, "expectedSize");
        return new a<>(expectedSize);
    }

    private static <E> qk7<E> construct(Object... elements) {
        return e(v2b.b(elements));
    }

    public static <E> qk7<E> copyOf(Iterable<? extends E> elements) {
        bqc.checkNotNull(elements);
        return elements instanceof Collection ? copyOf((Collection) elements) : copyOf(elements.iterator());
    }

    public static <E> qk7<E> e(Object[] elements) {
        return f(elements, elements.length);
    }

    public static <E> qk7<E> f(Object[] elements, int length) {
        return length == 0 ? of() : new jfd(elements, length);
    }

    public static <E> qk7<E> of() {
        return (qk7<E>) jfd.f;
    }

    @i48
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<? super E>> qk7<E> sortedCopyOf(Iterable<? extends E> elements) {
        Comparable[] comparableArr = (Comparable[]) e48.c(elements, new Comparable[0]);
        v2b.b(comparableArr);
        Arrays.sort(comparableArr);
        return e(comparableArr);
    }

    @ye7
    public static <E> Collector<E, ?, qk7<E>> toImmutableList() {
        return y72.K();
    }

    @Override // defpackage.gk7
    public int a(Object[] dst, int offset) {
        int size = size();
        for (int i = 0; i < size; i++) {
            dst[offset + i] = get(i);
        }
        return offset + size;
    }

    @Override // java.util.List
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public final void add(int index, E element) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final boolean addAll(int index, Collection<? extends E> newElements) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.gk7
    @Deprecated
    @xp7(replacement = "this")
    public final qk7<E> asList() {
        return this;
    }

    @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
    public boolean contains(@tv1 Object object) {
        return indexOf(object) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(@tv1 Object obj) {
        return dy8.d(this, obj);
    }

    public qk7<E> g(int fromIndex, int toIndex) {
        return new e(fromIndex, toIndex - fromIndex);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~((i * 31) + get(i2).hashCode()));
        }
        return i;
    }

    public int indexOf(@tv1 Object object) {
        if (object == null) {
            return -1;
        }
        return dy8.f(this, object);
    }

    public int lastIndexOf(@tv1 Object object) {
        if (object == null) {
            return -1;
        }
        return dy8.g(this, object);
    }

    @Override // java.util.List
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final E remove(int index) {
        throw new UnsupportedOperationException();
    }

    public qk7<E> reverse() {
        return size() <= 1 ? this : new c(this);
    }

    @Override // java.util.List
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final E set(int index, E element) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.gk7
    @g17
    @i48
    public Object writeReplace() {
        return new d(toArray());
    }

    public static <E> qk7<E> of(E e1) {
        return construct(e1);
    }

    @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public i3h<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public qk7<E> subList(int fromIndex, int toIndex) {
        bqc.checkPositionIndexes(fromIndex, toIndex, size());
        int i = toIndex - fromIndex;
        if (i == size()) {
            return this;
        }
        return i == 0 ? of() : g(fromIndex, toIndex);
    }

    public static <E> qk7<E> of(E e1, E e2) {
        return construct(e1, e2);
    }

    @Override // java.util.List
    public l3h<E> listIterator() {
        return listIterator(0);
    }

    public static <E> qk7<E> of(E e1, E e2, E e3) {
        return construct(e1, e2, e3);
    }

    @Override // java.util.List
    public l3h<E> listIterator(int i) {
        bqc.checkPositionIndex(i, size());
        if (isEmpty()) {
            return (l3h<E>) c;
        }
        return new b(this, i);
    }

    public static <E> qk7<E> copyOf(Collection<? extends E> elements) {
        if (elements instanceof gk7) {
            qk7<E> qk7VarAsList = ((gk7) elements).asList();
            return qk7VarAsList.isPartialView() ? e(qk7VarAsList.toArray()) : qk7VarAsList;
        }
        return construct(elements.toArray());
    }

    public static <E> qk7<E> of(E e1, E e2, E e3, E e4) {
        return construct(e1, e2, e3, e4);
    }

    public static <E> qk7<E> sortedCopyOf(Comparator<? super E> comparator, Iterable<? extends E> elements) {
        bqc.checkNotNull(comparator);
        Object[] objArrB = e48.b(elements);
        v2b.b(objArrB);
        Arrays.sort(objArrB, comparator);
        return e(objArrB);
    }

    public static <E> qk7<E> of(E e1, E e2, E e3, E e4, E e5) {
        return construct(e1, e2, e3, e4, e5);
    }

    public static <E> qk7<E> of(E e1, E e2, E e3, E e4, E e5, E e6) {
        return construct(e1, e2, e3, e4, e5, e6);
    }

    public static <E> qk7<E> of(E e1, E e2, E e3, E e4, E e5, E e6, E e7) {
        return construct(e1, e2, e3, e4, e5, e6, e7);
    }

    public static <E> qk7<E> copyOf(Iterator<? extends E> elements) {
        if (!elements.hasNext()) {
            return of();
        }
        E next = elements.next();
        if (!elements.hasNext()) {
            return of((Object) next);
        }
        return new a().add((Object) next).addAll((Iterator) elements).build();
    }

    public static <E> qk7<E> of(E e1, E e2, E e3, E e4, E e5, E e6, E e7, E e8) {
        return construct(e1, e2, e3, e4, e5, e6, e7, e8);
    }

    public static <E> qk7<E> of(E e1, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9) {
        return construct(e1, e2, e3, e4, e5, e6, e7, e8, e9);
    }

    public static <E> qk7<E> of(E e1, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9, E e10) {
        return construct(e1, e2, e3, e4, e5, e6, e7, e8, e9, e10);
    }

    public static <E> qk7<E> of(E e1, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9, E e10, E e11) {
        return construct(e1, e2, e3, e4, e5, e6, e7, e8, e9, e10, e11);
    }

    @SafeVarargs
    public static <E> qk7<E> of(E e1, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9, E e10, E e11, E e12, E... others) {
        bqc.checkArgument(others.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr = new Object[others.length + 12];
        objArr[0] = e1;
        objArr[1] = e2;
        objArr[2] = e3;
        objArr[3] = e4;
        objArr[4] = e5;
        objArr[5] = e6;
        objArr[6] = e7;
        objArr[7] = e8;
        objArr[8] = e9;
        objArr[9] = e10;
        objArr[10] = e11;
        objArr[11] = e12;
        System.arraycopy(others, 0, objArr, 12, others.length);
        return construct(objArr);
    }

    public static <E> qk7<E> copyOf(E[] elements) {
        if (elements.length == 0) {
            return of();
        }
        return construct((Object[]) elements.clone());
    }
}
