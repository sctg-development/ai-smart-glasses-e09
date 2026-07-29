package defpackage;

import java.util.AbstractQueue;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Queue;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public final class mfa<E> extends AbstractQueue<E> {
    public static final int C = -1431655766;
    public static final int F = 11;
    public static final int m = 1431655765;
    public final mfa<E>.c a;
    public final mfa<E>.c b;

    @nkh
    public final int c;
    public Object[] d;
    public int e;
    public int f;

    public static final class b<B> {
        public static final int d = -1;
        public final Comparator<B> a;
        public int b;
        public int c;

        /* JADX INFO: Access modifiers changed from: private */
        public <T extends B> wqb<T> ordering() {
            return wqb.from(this.a);
        }

        public <T extends B> mfa<T> create() {
            return create(Collections.emptySet());
        }

        @vn1
        public b<B> expectedSize(int expectedSize) {
            bqc.checkArgument(expectedSize >= 0);
            this.b = expectedSize;
            return this;
        }

        @vn1
        public b<B> maximumSize(int maximumSize) {
            bqc.checkArgument(maximumSize > 0);
            this.c = maximumSize;
            return this;
        }

        private b(Comparator<B> comparator) {
            this.b = -1;
            this.c = Integer.MAX_VALUE;
            this.a = (Comparator) bqc.checkNotNull(comparator);
        }

        public <T extends B> mfa<T> create(Iterable<? extends T> initialContents) {
            mfa<T> mfaVar = new mfa<>(this, mfa.f(this.b, this.c, initialContents));
            Iterator<? extends T> it = initialContents.iterator();
            while (it.hasNext()) {
                mfaVar.offer(it.next());
            }
            return mfaVar;
        }
    }

    public class c {
        public final wqb<E> a;

        @zoh
        public mfa<E>.c b;

        public c(wqb<E> ordering) {
            this.a = ordering;
        }

        private int getGrandparentIndex(int i) {
            return getParentIndex(getParentIndex(i));
        }

        private int getLeftChildIndex(int i) {
            return (i * 2) + 1;
        }

        private int getParentIndex(int i) {
            return (i - 1) / 2;
        }

        private int getRightChildIndex(int i) {
            return (i * 2) + 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean verifyIndex(int i) {
            if (getLeftChildIndex(i) < mfa.this.e && d(i, getLeftChildIndex(i)) > 0) {
                return false;
            }
            if (getRightChildIndex(i) < mfa.this.e && d(i, getRightChildIndex(i)) > 0) {
                return false;
            }
            if (i <= 0 || d(i, getParentIndex(i)) <= 0) {
                return i <= 2 || d(getGrandparentIndex(i), i) <= 0;
            }
            return false;
        }

        public void b(int index, E x) {
            c cVar;
            int iF = f(index, x);
            if (iF == index) {
                iF = index;
                cVar = this;
            } else {
                cVar = this.b;
            }
            cVar.c(iF, x);
        }

        @vn1
        public int c(int i, E e) {
            while (i > 2) {
                int grandparentIndex = getGrandparentIndex(i);
                Object objE = mfa.this.e(grandparentIndex);
                if (this.a.compare((E) objE, e) <= 0) {
                    break;
                }
                mfa.this.d[i] = objE;
                i = grandparentIndex;
            }
            mfa.this.d[i] = e;
            return i;
        }

        public int d(int i, int i2) {
            return this.a.compare((E) mfa.this.e(i), (E) mfa.this.e(i2));
        }

        public int e(int i, E e) {
            int i2 = i(i);
            if (i2 <= 0 || this.a.compare((E) mfa.this.e(i2), e) >= 0) {
                return f(i, e);
            }
            mfa.this.d[i] = mfa.this.e(i2);
            mfa.this.d[i2] = e;
            return i2;
        }

        public int f(int i, E e) {
            int rightChildIndex;
            if (i == 0) {
                mfa.this.d[0] = e;
                return 0;
            }
            int parentIndex = getParentIndex(i);
            Object objE = mfa.this.e(parentIndex);
            if (parentIndex != 0 && (rightChildIndex = getRightChildIndex(getParentIndex(parentIndex))) != parentIndex && getLeftChildIndex(rightChildIndex) >= mfa.this.e) {
                Object objE2 = mfa.this.e(rightChildIndex);
                if (this.a.compare((E) objE2, (E) objE) < 0) {
                    parentIndex = rightChildIndex;
                    objE = objE2;
                }
            }
            if (this.a.compare((E) objE, e) >= 0) {
                mfa.this.d[i] = e;
                return i;
            }
            mfa.this.d[i] = objE;
            mfa.this.d[parentIndex] = e;
            return parentIndex;
        }

        public int g(int index) {
            while (true) {
                int iJ = j(index);
                if (iJ <= 0) {
                    return index;
                }
                mfa.this.d[index] = mfa.this.e(iJ);
                index = iJ;
            }
        }

        public int h(int index, int len) {
            if (index >= mfa.this.e) {
                return -1;
            }
            bqc.checkState(index > 0);
            int iMin = Math.min(index, mfa.this.e - len) + len;
            for (int i = index + 1; i < iMin; i++) {
                if (d(i, index) < 0) {
                    index = i;
                }
            }
            return index;
        }

        public int i(int index) {
            return h(getLeftChildIndex(index), 2);
        }

        public int j(int index) {
            int leftChildIndex = getLeftChildIndex(index);
            if (leftChildIndex < 0) {
                return -1;
            }
            return h(getLeftChildIndex(leftChildIndex), 4);
        }

        public int k(E e) {
            int rightChildIndex;
            int parentIndex = getParentIndex(mfa.this.e);
            if (parentIndex != 0 && (rightChildIndex = getRightChildIndex(getParentIndex(parentIndex))) != parentIndex && getLeftChildIndex(rightChildIndex) >= mfa.this.e) {
                Object objE = mfa.this.e(rightChildIndex);
                if (this.a.compare((E) objE, e) < 0) {
                    mfa.this.d[rightChildIndex] = e;
                    mfa.this.d[mfa.this.e] = objE;
                    return rightChildIndex;
                }
            }
            return mfa.this.e;
        }

        @tv1
        public d<E> l(int removeIndex, int vacated, E toTrickle) {
            int iE = e(vacated, toTrickle);
            if (iE == vacated) {
                return null;
            }
            Object objE = iE < removeIndex ? mfa.this.e(removeIndex) : mfa.this.e(getParentIndex(removeIndex));
            if (this.b.c(iE, toTrickle) < removeIndex) {
                return new d<>(toTrickle, objE);
            }
            return null;
        }
    }

    public static class d<E> {
        public final E a;
        public final E b;

        public d(E toTrickle, E replaced) {
            this.a = toTrickle;
            this.b = replaced;
        }
    }

    public class e implements Iterator<E> {
        public int a;
        public int b;
        public int c;

        @tv1
        public Queue<E> d;

        @tv1
        public List<E> e;

        @tv1
        public E f;
        public boolean m;

        private e() {
            this.a = -1;
            this.b = -1;
            this.c = mfa.this.f;
        }

        private void checkModCount() {
            if (mfa.this.f != this.c) {
                throw new ConcurrentModificationException();
            }
        }

        private boolean foundAndRemovedExactReference(Iterable<E> elements, E target) {
            Iterator<E> it = elements.iterator();
            while (it.hasNext()) {
                if (it.next() == target) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void nextNotInSkipMe(int c) {
            if (this.b < c) {
                if (this.e != null) {
                    while (c < mfa.this.size() && foundAndRemovedExactReference(this.e, mfa.this.e(c))) {
                        c++;
                    }
                }
                this.b = c;
            }
        }

        private boolean removeExact(Object target) {
            for (int i = 0; i < mfa.this.e; i++) {
                if (mfa.this.d[i] == target) {
                    mfa.this.i(i);
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            checkModCount();
            nextNotInSkipMe(this.a + 1);
            if (this.b < mfa.this.size()) {
                return true;
            }
            Queue<E> queue = this.d;
            return (queue == null || queue.isEmpty()) ? false : true;
        }

        @Override // java.util.Iterator
        public E next() {
            checkModCount();
            nextNotInSkipMe(this.a + 1);
            if (this.b < mfa.this.size()) {
                int i = this.b;
                this.a = i;
                this.m = true;
                return (E) mfa.this.e(i);
            }
            if (this.d != null) {
                this.a = mfa.this.size();
                E ePoll = this.d.poll();
                this.f = ePoll;
                if (ePoll != null) {
                    this.m = true;
                    return ePoll;
                }
            }
            throw new NoSuchElementException("iterator moved past last element in queue.");
        }

        @Override // java.util.Iterator
        public void remove() {
            a82.e(this.m);
            checkModCount();
            this.m = false;
            this.c++;
            if (this.a >= mfa.this.size()) {
                E e = this.f;
                Objects.requireNonNull(e);
                bqc.checkState(removeExact(e));
                this.f = null;
                return;
            }
            d<E> dVarI = mfa.this.i(this.a);
            if (dVarI != null) {
                if (this.d == null || this.e == null) {
                    this.d = new ArrayDeque();
                    this.e = new ArrayList(3);
                }
                if (!foundAndRemovedExactReference(this.e, dVarI.a)) {
                    this.d.add(dVarI.a);
                }
                if (!foundAndRemovedExactReference(this.d, dVarI.b)) {
                    this.e.add(dVarI.b);
                }
            }
            this.a--;
            this.b--;
        }
    }

    private int calculateNewCapacity() {
        int length = this.d.length;
        return capAtMaximumSize(length < 64 ? (length + 1) * 2 : cu7.checkedMultiply(length / 2, 3), this.c);
    }

    private static int capAtMaximumSize(int queueSize, int maximumSize) {
        return Math.min(queueSize - 1, maximumSize) + 1;
    }

    public static <E extends Comparable<E>> mfa<E> create() {
        return new b(wqb.natural()).create();
    }

    public static b<Comparable> expectedSize(int expectedSize) {
        return new b(wqb.natural()).expectedSize(expectedSize);
    }

    @nkh
    public static int f(int configuredExpectedSize, int maximumSize, Iterable<?> initialContents) {
        if (configuredExpectedSize == -1) {
            configuredExpectedSize = 11;
        }
        if (initialContents instanceof Collection) {
            configuredExpectedSize = Math.max(configuredExpectedSize, ((Collection) initialContents).size());
        }
        return capAtMaximumSize(configuredExpectedSize, maximumSize);
    }

    @tv1
    private d<E> fillHole(int index, E toTrickle) {
        mfa<E>.c cVarHeapForIndex = heapForIndex(index);
        int iG = cVarHeapForIndex.g(index);
        int iC = cVarHeapForIndex.c(iG, toTrickle);
        if (iC == iG) {
            return cVarHeapForIndex.l(index, iG, toTrickle);
        }
        if (iC < index) {
            return new d<>(toTrickle, e(index));
        }
        return null;
    }

    @nkh
    public static boolean g(int index) {
        int i = ~(~(index + 1));
        bqc.checkState(i > 0, "negative index");
        return (1431655765 & i) > (i & C);
    }

    private int getMaxElementIndex() {
        int i = this.e;
        if (i != 1) {
            return (i == 2 || this.b.d(1, 2) <= 0) ? 1 : 2;
        }
        return 0;
    }

    private void growIfNeeded() {
        if (this.e > this.d.length) {
            Object[] objArr = new Object[calculateNewCapacity()];
            Object[] objArr2 = this.d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.d = objArr;
        }
    }

    private mfa<E>.c heapForIndex(int i) {
        return g(i) ? this.a : this.b;
    }

    public static b<Comparable> maximumSize(int maximumSize) {
        return new b(wqb.natural()).maximumSize(maximumSize);
    }

    public static <B> b<B> orderedBy(Comparator<B> comparator) {
        return new b<>(comparator);
    }

    private E removeAndGet(int index) {
        E e2 = e(index);
        i(index);
        return e2;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    @vn1
    public boolean add(E element) {
        offer(element);
        return true;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    @vn1
    public boolean addAll(Collection<? extends E> newElements) {
        Iterator<? extends E> it = newElements.iterator();
        boolean z = false;
        while (it.hasNext()) {
            offer(it.next());
            z = true;
        }
        return z;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        for (int i = 0; i < this.e; i++) {
            this.d[i] = null;
        }
        this.e = 0;
    }

    public Comparator<? super E> comparator() {
        return this.a.a;
    }

    @nkh
    public int d() {
        return this.d.length;
    }

    public E e(int i) {
        E e2 = (E) this.d[i];
        Objects.requireNonNull(e2);
        return e2;
    }

    @nkh
    public boolean h() {
        for (int i = 1; i < this.e; i++) {
            if (!heapForIndex(i).verifyIndex(i)) {
                return false;
            }
        }
        return true;
    }

    @vn1
    @tv1
    @nkh
    public d<E> i(int index) {
        bqc.checkPositionIndex(index, this.e);
        this.f++;
        int i = this.e - 1;
        this.e = i;
        if (i == index) {
            this.d[i] = null;
            return null;
        }
        E e2 = e(i);
        int iK = heapForIndex(this.e).k(e2);
        if (iK == index) {
            this.d[this.e] = null;
            return null;
        }
        E e3 = e(this.e);
        this.d[this.e] = null;
        d<E> dVarFillHole = fillHole(index, e3);
        if (iK < index) {
            return dVarFillHole == null ? new d<>(e2, e3) : new d<>(e2, dVarFillHole.b);
        }
        return dVarFillHole;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new e();
    }

    @Override // java.util.Queue
    @vn1
    public boolean offer(E element) {
        bqc.checkNotNull(element);
        this.f++;
        int i = this.e;
        this.e = i + 1;
        growIfNeeded();
        heapForIndex(i).b(i, element);
        return this.e <= this.c || pollLast() != element;
    }

    @Override // java.util.Queue
    @tv1
    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return e(0);
    }

    @tv1
    public E peekFirst() {
        return peek();
    }

    @tv1
    public E peekLast() {
        if (isEmpty()) {
            return null;
        }
        return e(getMaxElementIndex());
    }

    @Override // java.util.Queue
    @vn1
    @tv1
    public E poll() {
        if (isEmpty()) {
            return null;
        }
        return removeAndGet(0);
    }

    @vn1
    @tv1
    public E pollFirst() {
        return poll();
    }

    @vn1
    @tv1
    public E pollLast() {
        if (isEmpty()) {
            return null;
        }
        return removeAndGet(getMaxElementIndex());
    }

    @vn1
    public E removeFirst() {
        return remove();
    }

    @vn1
    public E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return removeAndGet(getMaxElementIndex());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @i48
    public Object[] toArray() {
        int i = this.e;
        Object[] objArr = new Object[i];
        System.arraycopy(this.d, 0, objArr, 0, i);
        return objArr;
    }

    private mfa(b<? super E> builder, int queueSize) {
        wqb wqbVarOrdering = builder.ordering();
        mfa<E>.c cVar = new c(wqbVarOrdering);
        this.a = cVar;
        mfa<E>.c cVar2 = new c(wqbVarOrdering.reverse());
        this.b = cVar2;
        cVar.b = cVar2;
        cVar2.b = cVar;
        this.c = builder.c;
        this.d = new Object[queueSize];
    }

    public static <E extends Comparable<E>> mfa<E> create(Iterable<? extends E> initialContents) {
        return new b(wqb.natural()).create(initialContents);
    }
}
