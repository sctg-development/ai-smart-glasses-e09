package defpackage;

import java.io.Serializable;
import java.math.RoundingMode;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public final class dy8 {

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class a<E> extends g<E> {

        @i48
        public static final long b = 0;

        public a(List backingList) {
            super(backingList);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<E> listIterator(int index) {
            return this.a.listIterator(index);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class b<E> extends c<E> {

        @i48
        public static final long b = 0;

        public b(List backingList) {
            super(backingList);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<E> listIterator(int index) {
            return this.a.listIterator(index);
        }
    }

    public static class c<E> extends AbstractList<E> {
        public final List<E> a;

        public c(List<E> backingList) {
            this.a = (List) bqc.checkNotNull(backingList);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int index, @kzb E element) {
            this.a.add(index, element);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int index, Collection<? extends E> c) {
            return this.a.addAll(index, c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@tv1 Object o) {
            return this.a.contains(o);
        }

        @Override // java.util.AbstractList, java.util.List
        @kzb
        public E get(int index) {
            return this.a.get(index);
        }

        @Override // java.util.AbstractList, java.util.List
        @kzb
        public E remove(int index) {
            return this.a.remove(index);
        }

        @Override // java.util.AbstractList, java.util.List
        @kzb
        public E set(int index, @kzb E element) {
            return this.a.set(index, element);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.size();
        }
    }

    public static final class d extends AbstractList<Character> {
        public final CharSequence a;

        public d(CharSequence sequence) {
            this.a = sequence;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public Character get(int index) {
            bqc.checkElementIndex(index, size());
            return Character.valueOf(this.a.charAt(index));
        }
    }

    public static class e<E> extends AbstractList<E> implements Serializable, RandomAccess {

        @i48
        private static final long serialVersionUID = 0;

        @kzb
        public final E a;
        public final E[] b;

        public e(@kzb E e, E[] eArr) {
            this.a = e;
            this.b = (E[]) ((Object[]) bqc.checkNotNull(eArr));
        }

        @Override // java.util.AbstractList, java.util.List
        @kzb
        public E get(int index) {
            bqc.checkElementIndex(index, size());
            return index == 0 ? this.a : this.b[index - 1];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return cu7.saturatedAdd(this.b.length, 1);
        }
    }

    public static class f<T> extends AbstractList<List<T>> {
        public final List<T> a;
        public final int b;

        public f(List<T> list, int size) {
            this.a = list;
            this.b = size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return cu7.divide(this.a.size(), this.b, RoundingMode.CEILING);
        }

        @Override // java.util.AbstractList, java.util.List
        public List<T> get(int index) {
            bqc.checkElementIndex(index, size());
            int i = this.b;
            int i2 = index * i;
            return this.a.subList(i2, Math.min(i + i2, this.a.size()));
        }
    }

    public static class g<E> extends c<E> implements RandomAccess {
        public g(List<E> backingList) {
            super(backingList);
        }
    }

    public static class h<T> extends f<T> implements RandomAccess {
        public h(List<T> list, int size) {
            super(list, size);
        }
    }

    public static class i<T> extends j<T> implements RandomAccess {
        public i(List<T> forwardList) {
            super(forwardList);
        }
    }

    public static class j<T> extends AbstractList<T> {
        public final List<T> a;

        public class a implements ListIterator<T> {
            public boolean a;
            public final /* synthetic */ ListIterator b;
            public final /* synthetic */ j c;

            public a(final j this$0, final ListIterator val$forwardIterator) {
                this.b = val$forwardIterator;
                this.c = this$0;
            }

            @Override // java.util.ListIterator
            public void add(@kzb T e) {
                this.b.add(e);
                this.b.previous();
                this.a = false;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.b.hasPrevious();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.b.hasNext();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            @kzb
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.a = true;
                return (T) this.b.previous();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.c.reversePosition(this.b.nextIndex());
            }

            @Override // java.util.ListIterator
            @kzb
            public T previous() {
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.a = true;
                return (T) this.b.next();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return nextIndex() - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                a82.e(this.a);
                this.b.remove();
                this.a = false;
            }

            @Override // java.util.ListIterator
            public void set(@kzb T e) {
                bqc.checkState(this.a);
                this.b.set(e);
            }
        }

        public j(List<T> forwardList) {
            this.a = (List) bqc.checkNotNull(forwardList);
        }

        private int reverseIndex(int index) {
            int size = size();
            bqc.checkElementIndex(index, size);
            return (size - 1) - index;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int reversePosition(int index) {
            int size = size();
            bqc.checkPositionIndex(index, size);
            return size - index;
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int index, @kzb T element) {
            this.a.add(reversePosition(index), element);
        }

        public List<T> b() {
            return this.a;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        @kzb
        public T get(int index) {
            return this.a.get(reverseIndex(index));
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int index) {
            return new a(this, this.a.listIterator(reversePosition(index)));
        }

        @Override // java.util.AbstractList, java.util.List
        @kzb
        public T remove(int index) {
            return this.a.remove(reverseIndex(index));
        }

        @Override // java.util.AbstractList
        public void removeRange(int fromIndex, int toIndex) {
            subList(fromIndex, toIndex).clear();
        }

        @Override // java.util.AbstractList, java.util.List
        @kzb
        public T set(int index, @kzb T element) {
            return this.a.set(reverseIndex(index), element);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<T> subList(int fromIndex, int toIndex) {
            bqc.checkPositionIndexes(fromIndex, toIndex, size());
            return dy8.reverse(this.a.subList(reversePosition(toIndex), reversePosition(fromIndex)));
        }
    }

    public static final class k extends qk7<Character> {
        public final String d;

        public k(String string) {
            this.d = string;
        }

        @Override // defpackage.qk7, java.util.List
        public int indexOf(@tv1 Object object) {
            if (object instanceof Character) {
                return this.d.indexOf(((Character) object).charValue());
            }
            return -1;
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return false;
        }

        @Override // defpackage.qk7, java.util.List
        public int lastIndexOf(@tv1 Object object) {
            if (object instanceof Character) {
                return this.d.lastIndexOf(((Character) object).charValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.d.length();
        }

        @Override // defpackage.qk7, defpackage.gk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // java.util.List
        public Character get(int index) {
            bqc.checkElementIndex(index, size());
            return Character.valueOf(this.d.charAt(index));
        }

        @Override // defpackage.qk7, java.util.List
        public qk7<Character> subList(int fromIndex, int toIndex) {
            bqc.checkPositionIndexes(fromIndex, toIndex, size());
            return dy8.charactersOf(this.d.substring(fromIndex, toIndex));
        }
    }

    public static class l<F, T> extends AbstractList<T> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
        public final List<F> a;
        public final bn6<? super F, ? extends T> b;

        public class a extends qng<F, T> {
            public a(ListIterator backingIterator) {
                super(backingIterator);
            }

            @Override // defpackage.png
            public T a(F from) {
                return l.this.b.apply(from);
            }
        }

        public l(List<F> fromList, bn6<? super F, ? extends T> function) {
            this.a = (List) bqc.checkNotNull(fromList);
            this.b = (bn6) bqc.checkNotNull(function);
        }

        @Override // java.util.AbstractList, java.util.List
        @kzb
        public T get(int i) {
            return this.b.apply(this.a.get(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int index) {
            return new a(this.a.listIterator(index));
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int i) {
            return this.b.apply(this.a.remove(i));
        }

        @Override // java.util.AbstractList
        public void removeRange(int fromIndex, int toIndex) {
            this.a.subList(fromIndex, toIndex).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.size();
        }
    }

    public static class m<F, T> extends AbstractSequentialList<T> implements Serializable {
        private static final long serialVersionUID = 0;
        public final List<F> a;
        public final bn6<? super F, ? extends T> b;

        public class a extends qng<F, T> {
            public a(ListIterator backingIterator) {
                super(backingIterator);
            }

            @Override // defpackage.png
            @kzb
            public T a(@kzb F from) {
                return m.this.b.apply(from);
            }
        }

        public m(List<F> fromList, bn6<? super F, ? extends T> function) {
            this.a = (List) bqc.checkNotNull(fromList);
            this.b = (bn6) bqc.checkNotNull(function);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(final int index) {
            return new a(this.a.listIterator(index));
        }

        @Override // java.util.AbstractList
        public void removeRange(int fromIndex, int toIndex) {
            this.a.subList(fromIndex, toIndex).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.size();
        }
    }

    public static class n<E> extends AbstractList<E> implements Serializable, RandomAccess {

        @i48
        private static final long serialVersionUID = 0;

        @kzb
        public final E a;

        @kzb
        public final E b;
        public final E[] c;

        public n(@kzb E e, @kzb E e2, E[] eArr) {
            this.a = e;
            this.b = e2;
            this.c = (E[]) ((Object[]) bqc.checkNotNull(eArr));
        }

        @Override // java.util.AbstractList, java.util.List
        @kzb
        public E get(int index) {
            if (index == 0) {
                return this.a;
            }
            if (index == 1) {
                return this.b;
            }
            bqc.checkElementIndex(index, size());
            return this.c[index - 2];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return cu7.saturatedAdd(this.c.length, 2);
        }
    }

    private dy8() {
    }

    public static <E> boolean a(List<E> list, int index, Iterable<? extends E> elements) {
        ListIterator<E> listIterator = list.listIterator(index);
        Iterator<? extends E> it = elements.iterator();
        boolean z = false;
        while (it.hasNext()) {
            listIterator.add(it.next());
            z = true;
        }
        return z;
    }

    public static <E> List<E> asList(@kzb E first, E[] rest) {
        return new e(first, rest);
    }

    public static <T> List<T> b(Iterable<T> iterable) {
        return (List) iterable;
    }

    @nkh
    public static int c(int arraySize) {
        a82.b(arraySize, "arraySize");
        return y08.saturatedCast(((long) arraySize) + 5 + ((long) (arraySize / 10)));
    }

    public static <B> List<List<B>> cartesianProduct(List<? extends List<? extends B>> lists) {
        return tq1.c(lists);
    }

    public static qk7<Character> charactersOf(String string) {
        return new k((String) bqc.checkNotNull(string));
    }

    public static boolean d(List<?> thisList, @tv1 Object other) {
        if (other == bqc.checkNotNull(thisList)) {
            return true;
        }
        if (!(other instanceof List)) {
            return false;
        }
        List list = (List) other;
        int size = thisList.size();
        if (size != list.size()) {
            return false;
        }
        if (!(thisList instanceof RandomAccess) || !(list instanceof RandomAccess)) {
            return f48.elementsEqual(thisList.iterator(), list.iterator());
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (!v3b.equal(thisList.get(i2), list.get(i2))) {
                return false;
            }
        }
        return true;
    }

    public static int e(List<?> list) {
        Iterator<?> it = list.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            Object next = it.next();
            i2 = ~(~((i2 * 31) + (next == null ? 0 : next.hashCode())));
        }
        return i2;
    }

    public static int f(List<?> list, @tv1 Object element) {
        if (list instanceof RandomAccess) {
            return indexOfRandomAccess(list, element);
        }
        ListIterator<?> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (v3b.equal(element, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    public static int g(List<?> list, @tv1 Object element) {
        if (list instanceof RandomAccess) {
            return lastIndexOfRandomAccess(list, element);
        }
        ListIterator<?> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (v3b.equal(element, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    public static <E> ListIterator<E> h(List<E> list, int index) {
        return new c(list).listIterator(index);
    }

    public static <E> List<E> i(final List<E> list, int fromIndex, int toIndex) {
        return (list instanceof RandomAccess ? new a(list) : new b(list)).subList(fromIndex, toIndex);
    }

    private static int indexOfRandomAccess(List<?> list, @tv1 Object element) {
        int size = list.size();
        int i2 = 0;
        if (element == null) {
            while (i2 < size) {
                if (list.get(i2) == null) {
                    return i2;
                }
                i2++;
            }
            return -1;
        }
        while (i2 < size) {
            if (element.equals(list.get(i2))) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    private static int lastIndexOfRandomAccess(List<?> list, @tv1 Object element) {
        if (element == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (element.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    @d17(serializable = true)
    public static <E> ArrayList<E> newArrayList() {
        return new ArrayList<>();
    }

    @d17(serializable = true)
    public static <E> ArrayList<E> newArrayListWithCapacity(int initialArraySize) {
        a82.b(initialArraySize, "initialArraySize");
        return new ArrayList<>(initialArraySize);
    }

    @d17(serializable = true)
    public static <E> ArrayList<E> newArrayListWithExpectedSize(int estimatedSize) {
        return new ArrayList<>(c(estimatedSize));
    }

    @g17
    @i48
    public static <E> CopyOnWriteArrayList<E> newCopyOnWriteArrayList() {
        return new CopyOnWriteArrayList<>();
    }

    @d17(serializable = true)
    public static <E> LinkedList<E> newLinkedList() {
        return new LinkedList<>();
    }

    public static <T> List<List<T>> partition(List<T> list, int size) {
        bqc.checkNotNull(list);
        bqc.checkArgument(size > 0);
        return list instanceof RandomAccess ? new h(list, size) : new f(list, size);
    }

    public static <T> List<T> reverse(List<T> list) {
        if (list instanceof qk7) {
            return ((qk7) list).reverse();
        }
        if (list instanceof j) {
            return ((j) list).b();
        }
        return list instanceof RandomAccess ? new i(list) : new j(list);
    }

    public static <F, T> List<T> transform(List<F> fromList, bn6<? super F, ? extends T> function) {
        return fromList instanceof RandomAccess ? new l(fromList, function) : new m(fromList, function);
    }

    public static <E> List<E> asList(@kzb E first, @kzb E second, E[] rest) {
        return new n(first, second, rest);
    }

    @SafeVarargs
    public static <B> List<List<B>> cartesianProduct(List<? extends B>... lists) {
        return cartesianProduct(Arrays.asList(lists));
    }

    public static List<Character> charactersOf(CharSequence sequence) {
        return new d((CharSequence) bqc.checkNotNull(sequence));
    }

    @d17(serializable = true)
    @SafeVarargs
    public static <E> ArrayList<E> newArrayList(E... elements) {
        bqc.checkNotNull(elements);
        ArrayList<E> arrayList = new ArrayList<>(c(elements.length));
        Collections.addAll(arrayList, elements);
        return arrayList;
    }

    @g17
    @i48
    public static <E> CopyOnWriteArrayList<E> newCopyOnWriteArrayList(Iterable<? extends E> elements) {
        return new CopyOnWriteArrayList<>(elements instanceof Collection ? (Collection) elements : newArrayList(elements));
    }

    @d17(serializable = true)
    public static <E> LinkedList<E> newLinkedList(Iterable<? extends E> elements) {
        LinkedList<E> linkedListNewLinkedList = newLinkedList();
        e48.addAll(linkedListNewLinkedList, elements);
        return linkedListNewLinkedList;
    }

    @d17(serializable = true)
    public static <E> ArrayList<E> newArrayList(Iterable<? extends E> elements) {
        bqc.checkNotNull(elements);
        if (elements instanceof Collection) {
            return new ArrayList<>((Collection) elements);
        }
        return newArrayList(elements.iterator());
    }

    @d17(serializable = true)
    public static <E> ArrayList<E> newArrayList(Iterator<? extends E> elements) {
        ArrayList<E> arrayListNewArrayList = newArrayList();
        f48.addAll(arrayListNewArrayList, elements);
        return arrayListNewArrayList;
    }
}
