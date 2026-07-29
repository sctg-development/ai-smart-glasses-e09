package defpackage;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nArrayDeque.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrayDeque.kt\nkotlin/collections/ArrayDeque\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,660:1\n476#1,53:665\n476#1,53:718\n37#2:661\n36#2,3:662\n*S KotlinDebug\n*F\n+ 1 ArrayDeque.kt\nkotlin/collections/ArrayDeque\n*L\n471#1:665,53\n473#1:718,53\n46#1:661\n46#1:662,3\n*E\n"})
@nxe(version = "1.4")
public final class a60<E> extends i3<E> {

    @dza
    public static final a d = new a(null);

    @dza
    public static final Object[] e = new Object[0];
    public static final int f = 10;
    public int a;

    @dza
    public Object[] b;
    public int c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public a60(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = e;
        } else {
            if (i <= 0) {
                throw new IllegalArgumentException("Illegal Capacity: " + i);
            }
            objArr = new Object[i];
        }
        this.b = objArr;
    }

    private final void copyCollectionElements(int i, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.b.length;
        while (i < length && it.hasNext()) {
            this.b[i] = it.next();
            i++;
        }
        int i2 = this.a;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.b[i3] = it.next();
        }
        this.c = size() + collection.size();
    }

    private final void copyElements(int i) {
        Object[] objArr = new Object[i];
        Object[] objArr2 = this.b;
        q70.copyInto(objArr2, objArr, 0, this.a, objArr2.length);
        Object[] objArr3 = this.b;
        int length = objArr3.length;
        int i2 = this.a;
        q70.copyInto(objArr3, objArr, length - i2, 0, i2);
        this.a = 0;
        this.b = objArr;
    }

    private final int decremented(int i) {
        return i == 0 ? a80.getLastIndex(this.b) : i - 1;
    }

    private final void ensureCapacity(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.b;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == e) {
            this.b = new Object[y6d.coerceAtLeast(i, 10)];
        } else {
            copyElements(l2.Companion.newCapacity$kotlin_stdlib(objArr.length, i));
        }
    }

    private final boolean filterInPlace(gm6<? super E, Boolean> gm6Var) {
        int iPositiveMod;
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iPositiveMod2 = positiveMod(this.a + size());
            int i = this.a;
            if (i < iPositiveMod2) {
                iPositiveMod = i;
                while (i < iPositiveMod2) {
                    Object obj = this.b[i];
                    if (gm6Var.invoke(obj).booleanValue()) {
                        this.b[iPositiveMod] = obj;
                        iPositiveMod++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                q70.fill(this.b, (Object) null, iPositiveMod, iPositiveMod2);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.b;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (gm6Var.invoke(obj2).booleanValue()) {
                        this.b[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iPositiveMod = positiveMod(i2);
                for (int i3 = 0; i3 < iPositiveMod2; i3++) {
                    Object[] objArr2 = this.b;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (gm6Var.invoke(obj3).booleanValue()) {
                        this.b[iPositiveMod] = obj3;
                        iPositiveMod = incremented(iPositiveMod);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                registerModification();
                this.c = negativeMod(iPositiveMod - this.a);
            }
        }
        return z;
    }

    private final int incremented(int i) {
        if (i == a80.getLastIndex(this.b)) {
            return 0;
        }
        return i + 1;
    }

    @bq7
    private final E internalGet(int i) {
        return (E) this.b[i];
    }

    @bq7
    private final int internalIndex(int i) {
        return positiveMod(this.a + i);
    }

    private final int negativeMod(int i) {
        return i < 0 ? i + this.b.length : i;
    }

    private final void nullifyNonEmpty(int i, int i2) {
        if (i < i2) {
            q70.fill(this.b, (Object) null, i, i2);
            return;
        }
        Object[] objArr = this.b;
        q70.fill(objArr, (Object) null, i, objArr.length);
        q70.fill(this.b, (Object) null, 0, i2);
    }

    private final int positiveMod(int i) {
        Object[] objArr = this.b;
        return i >= objArr.length ? i - objArr.length : i;
    }

    private final void registerModification() {
        ((AbstractList) this).modCount++;
    }

    private final void removeRangeShiftPreceding(int i, int i2) {
        int iPositiveMod = positiveMod(this.a + (i - 1));
        int iPositiveMod2 = positiveMod(this.a + (i2 - 1));
        while (i > 0) {
            int i3 = iPositiveMod + 1;
            int iMin = Math.min(i, Math.min(i3, iPositiveMod2 + 1));
            Object[] objArr = this.b;
            int i4 = iPositiveMod2 - iMin;
            int i5 = iPositiveMod - iMin;
            q70.copyInto(objArr, objArr, i4 + 1, i5 + 1, i3);
            iPositiveMod = negativeMod(i5);
            iPositiveMod2 = negativeMod(i4);
            i -= iMin;
        }
    }

    private final void removeRangeShiftSucceeding(int i, int i2) {
        int iPositiveMod = positiveMod(this.a + i2);
        int iPositiveMod2 = positiveMod(this.a + i);
        int size = size();
        while (true) {
            size -= i2;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.b;
            i2 = Math.min(size, Math.min(objArr.length - iPositiveMod, objArr.length - iPositiveMod2));
            Object[] objArr2 = this.b;
            int i3 = iPositiveMod + i2;
            q70.copyInto(objArr2, objArr2, iPositiveMod2, iPositiveMod, i3);
            iPositiveMod = positiveMod(i3);
            iPositiveMod2 = positiveMod(iPositiveMod2 + i2);
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e2) {
        addLast(e2);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@dza Collection<? extends E> collection) {
        t08.checkNotNullParameter(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        registerModification();
        ensureCapacity(size() + collection.size());
        copyCollectionElements(positiveMod(this.a + size()), collection);
        return true;
    }

    public final void addFirst(E e2) {
        registerModification();
        ensureCapacity(size() + 1);
        int iDecremented = decremented(this.a);
        this.a = iDecremented;
        this.b[iDecremented] = e2;
        this.c = size() + 1;
    }

    public final void addLast(E e2) {
        registerModification();
        ensureCapacity(size() + 1);
        this.b[positiveMod(this.a + size())] = e2;
        this.c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            registerModification();
            nullifyNonEmpty(this.a, positiveMod(this.a + size()));
        }
        this.a = 0;
        this.c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final E first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.b[this.a];
    }

    @k1b
    public final E firstOrNull() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.b[this.a];
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        l2.Companion.checkElementIndex$kotlin_stdlib(i, size());
        return (E) this.b[positiveMod(this.a + i)];
    }

    @Override // defpackage.i3
    public int getSize() {
        return this.c;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i;
        int iPositiveMod = positiveMod(this.a + size());
        int length = this.a;
        if (length < iPositiveMod) {
            while (length < iPositiveMod) {
                if (t08.areEqual(obj, this.b[length])) {
                    i = this.a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iPositiveMod) {
            return -1;
        }
        int length2 = this.b.length;
        while (length < length2) {
            if (t08.areEqual(obj, this.b[length])) {
                i = this.a;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iPositiveMod; i2++) {
            if (t08.areEqual(obj, this.b[i2])) {
                length = i2 + this.b.length;
                i = this.a;
            }
        }
        return -1;
        return length - i;
    }

    public final void internalStructure$kotlin_stdlib(@dza wm6<? super Integer, ? super Object[], u1h> wm6Var) {
        int i;
        t08.checkNotNullParameter(wm6Var, "structure");
        wm6Var.invoke(Integer.valueOf((isEmpty() || (i = this.a) < positiveMod(this.a + size())) ? this.a : i - this.b.length), toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final E last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.b[positiveMod(this.a + t82.getLastIndex(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int lastIndex;
        int i;
        int iPositiveMod = positiveMod(this.a + size());
        int i2 = this.a;
        if (i2 < iPositiveMod) {
            lastIndex = iPositiveMod - 1;
            if (i2 <= lastIndex) {
                while (!t08.areEqual(obj, this.b[lastIndex])) {
                    if (lastIndex != i2) {
                        lastIndex--;
                    }
                }
                i = this.a;
                return lastIndex - i;
            }
            return -1;
        }
        if (i2 > iPositiveMod) {
            for (int i3 = iPositiveMod - 1; -1 < i3; i3--) {
                if (t08.areEqual(obj, this.b[i3])) {
                    lastIndex = i3 + this.b.length;
                    i = this.a;
                    return lastIndex - i;
                }
            }
            lastIndex = a80.getLastIndex(this.b);
            int i4 = this.a;
            if (i4 <= lastIndex) {
                while (!t08.areEqual(obj, this.b[lastIndex])) {
                    if (lastIndex != i4) {
                        lastIndex--;
                    }
                }
                i = this.a;
                return lastIndex - i;
            }
        }
        return -1;
    }

    @k1b
    public final E lastOrNull() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.b[positiveMod(this.a + t82.getLastIndex(this))];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@dza Collection<? extends Object> collection) {
        int iPositiveMod;
        t08.checkNotNullParameter(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iPositiveMod2 = positiveMod(this.a + size());
            int i = this.a;
            if (i < iPositiveMod2) {
                iPositiveMod = i;
                while (i < iPositiveMod2) {
                    Object obj = this.b[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.b[iPositiveMod] = obj;
                        iPositiveMod++;
                    }
                    i++;
                }
                q70.fill(this.b, (Object) null, iPositiveMod, iPositiveMod2);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.b;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.b[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iPositiveMod = positiveMod(i2);
                for (int i3 = 0; i3 < iPositiveMod2; i3++) {
                    Object[] objArr2 = this.b;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.b[iPositiveMod] = obj3;
                        iPositiveMod = incremented(iPositiveMod);
                    }
                }
                z = z2;
            }
            if (z) {
                registerModification();
                this.c = negativeMod(iPositiveMod - this.a);
            }
        }
        return z;
    }

    @Override // defpackage.i3
    public E removeAt(int i) {
        l2.Companion.checkElementIndex$kotlin_stdlib(i, size());
        if (i == t82.getLastIndex(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        registerModification();
        int iPositiveMod = positiveMod(this.a + i);
        E e2 = (E) this.b[iPositiveMod];
        if (i < (size() >> 1)) {
            int i2 = this.a;
            if (iPositiveMod >= i2) {
                Object[] objArr = this.b;
                q70.copyInto(objArr, objArr, i2 + 1, i2, iPositiveMod);
            } else {
                Object[] objArr2 = this.b;
                q70.copyInto(objArr2, objArr2, 1, 0, iPositiveMod);
                Object[] objArr3 = this.b;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i3 = this.a;
                q70.copyInto(objArr3, objArr3, i3 + 1, i3, objArr3.length - 1);
            }
            Object[] objArr4 = this.b;
            int i4 = this.a;
            objArr4[i4] = null;
            this.a = incremented(i4);
        } else {
            int iPositiveMod2 = positiveMod(this.a + t82.getLastIndex(this));
            if (iPositiveMod <= iPositiveMod2) {
                Object[] objArr5 = this.b;
                q70.copyInto(objArr5, objArr5, iPositiveMod, iPositiveMod + 1, iPositiveMod2 + 1);
            } else {
                Object[] objArr6 = this.b;
                q70.copyInto(objArr6, objArr6, iPositiveMod, iPositiveMod + 1, objArr6.length);
                Object[] objArr7 = this.b;
                objArr7[objArr7.length - 1] = objArr7[0];
                q70.copyInto(objArr7, objArr7, 0, 1, iPositiveMod2 + 1);
            }
            this.b[iPositiveMod2] = null;
        }
        this.c = size() - 1;
        return e2;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        registerModification();
        Object[] objArr = this.b;
        int i = this.a;
        E e2 = (E) objArr[i];
        objArr[i] = null;
        this.a = incremented(i);
        this.c = size() - 1;
        return e2;
    }

    @k1b
    public final E removeFirstOrNull() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        registerModification();
        int iPositiveMod = positiveMod(this.a + t82.getLastIndex(this));
        Object[] objArr = this.b;
        E e2 = (E) objArr[iPositiveMod];
        objArr[iPositiveMod] = null;
        this.c = size() - 1;
        return e2;
    }

    @k1b
    public final E removeLastOrNull() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, size());
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == size()) {
            clear();
            return;
        }
        if (i3 == 1) {
            remove(i);
            return;
        }
        registerModification();
        if (i < size() - i2) {
            removeRangeShiftPreceding(i, i2);
            int iPositiveMod = positiveMod(this.a + i3);
            nullifyNonEmpty(this.a, iPositiveMod);
            this.a = iPositiveMod;
        } else {
            removeRangeShiftSucceeding(i, i2);
            int iPositiveMod2 = positiveMod(this.a + size());
            nullifyNonEmpty(negativeMod(iPositiveMod2 - i3), iPositiveMod2);
        }
        this.c = size() - i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(@dza Collection<? extends Object> collection) {
        int iPositiveMod;
        t08.checkNotNullParameter(collection, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iPositiveMod2 = positiveMod(this.a + size());
            int i = this.a;
            if (i < iPositiveMod2) {
                iPositiveMod = i;
                while (i < iPositiveMod2) {
                    Object obj = this.b[i];
                    if (collection.contains(obj)) {
                        this.b[iPositiveMod] = obj;
                        iPositiveMod++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                q70.fill(this.b, (Object) null, iPositiveMod, iPositiveMod2);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.b;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        this.b[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iPositiveMod = positiveMod(i2);
                for (int i3 = 0; i3 < iPositiveMod2; i3++) {
                    Object[] objArr2 = this.b;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        this.b[iPositiveMod] = obj3;
                        iPositiveMod = incremented(iPositiveMod);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                registerModification();
                this.c = negativeMod(iPositiveMod - this.a);
            }
        }
        return z;
    }

    @Override // defpackage.i3, java.util.AbstractList, java.util.List
    public E set(int i, E e2) {
        l2.Companion.checkElementIndex$kotlin_stdlib(i, size());
        int iPositiveMod = positiveMod(this.a + i);
        Object[] objArr = this.b;
        E e3 = (E) objArr[iPositiveMod];
        objArr[iPositiveMod] = e2;
        return e3;
    }

    public final void testRemoveRange$kotlin_stdlib(int i, int i2) {
        removeRange(i, i2);
    }

    @dza
    public final <T> T[] testToArray$kotlin_stdlib(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "array");
        return (T[]) toArray(tArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @dza
    public <T> T[] toArray(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "array");
        if (tArr.length < size()) {
            tArr = (T[]) o70.arrayOfNulls(tArr, size());
        }
        int iPositiveMod = positiveMod(this.a + size());
        int i = this.a;
        if (i < iPositiveMod) {
            q70.copyInto$default(this.b, tArr, 0, i, iPositiveMod, 2, (Object) null);
        } else if (!isEmpty()) {
            Object[] objArr = this.b;
            q70.copyInto(objArr, tArr, 0, this.a, objArr.length);
            Object[] objArr2 = this.b;
            q70.copyInto(objArr2, tArr, objArr2.length - this.a, 0, iPositiveMod);
        }
        return (T[]) s82.terminateCollectionToArray(size(), tArr);
    }

    @Override // defpackage.i3, java.util.AbstractList, java.util.List
    public void add(int i, E e2) {
        l2.Companion.checkPositionIndex$kotlin_stdlib(i, size());
        if (i == size()) {
            addLast(e2);
            return;
        }
        if (i == 0) {
            addFirst(e2);
            return;
        }
        registerModification();
        ensureCapacity(size() + 1);
        int iPositiveMod = positiveMod(this.a + i);
        if (i < ((size() + 1) >> 1)) {
            int iDecremented = decremented(iPositiveMod);
            int iDecremented2 = decremented(this.a);
            int i2 = this.a;
            if (iDecremented >= i2) {
                Object[] objArr = this.b;
                objArr[iDecremented2] = objArr[i2];
                q70.copyInto(objArr, objArr, i2, i2 + 1, iDecremented + 1);
            } else {
                Object[] objArr2 = this.b;
                q70.copyInto(objArr2, objArr2, i2 - 1, i2, objArr2.length);
                Object[] objArr3 = this.b;
                objArr3[objArr3.length - 1] = objArr3[0];
                q70.copyInto(objArr3, objArr3, 0, 1, iDecremented + 1);
            }
            this.b[iDecremented] = e2;
            this.a = iDecremented2;
        } else {
            int iPositiveMod2 = positiveMod(this.a + size());
            if (iPositiveMod < iPositiveMod2) {
                Object[] objArr4 = this.b;
                q70.copyInto(objArr4, objArr4, iPositiveMod + 1, iPositiveMod, iPositiveMod2);
            } else {
                Object[] objArr5 = this.b;
                q70.copyInto(objArr5, objArr5, 1, 0, iPositiveMod2);
                Object[] objArr6 = this.b;
                objArr6[0] = objArr6[objArr6.length - 1];
                q70.copyInto(objArr6, objArr6, iPositiveMod + 1, iPositiveMod, objArr6.length - 1);
            }
            this.b[iPositiveMod] = e2;
        }
        this.c = size() + 1;
    }

    @dza
    public final Object[] testToArray$kotlin_stdlib() {
        return toArray();
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, @dza Collection<? extends E> collection) {
        t08.checkNotNullParameter(collection, "elements");
        l2.Companion.checkPositionIndex$kotlin_stdlib(i, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i == size()) {
            return addAll(collection);
        }
        registerModification();
        ensureCapacity(size() + collection.size());
        int iPositiveMod = positiveMod(this.a + size());
        int iPositiveMod2 = positiveMod(this.a + i);
        int size = collection.size();
        if (i < ((size() + 1) >> 1)) {
            int i2 = this.a;
            int length = i2 - size;
            if (iPositiveMod2 < i2) {
                Object[] objArr = this.b;
                q70.copyInto(objArr, objArr, length, i2, objArr.length);
                if (size >= iPositiveMod2) {
                    Object[] objArr2 = this.b;
                    q70.copyInto(objArr2, objArr2, objArr2.length - size, 0, iPositiveMod2);
                } else {
                    Object[] objArr3 = this.b;
                    q70.copyInto(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.b;
                    q70.copyInto(objArr4, objArr4, 0, size, iPositiveMod2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.b;
                q70.copyInto(objArr5, objArr5, length, i2, iPositiveMod2);
            } else {
                Object[] objArr6 = this.b;
                length += objArr6.length;
                int i3 = iPositiveMod2 - i2;
                int length2 = objArr6.length - length;
                if (length2 >= i3) {
                    q70.copyInto(objArr6, objArr6, length, i2, iPositiveMod2);
                } else {
                    q70.copyInto(objArr6, objArr6, length, i2, i2 + length2);
                    Object[] objArr7 = this.b;
                    q70.copyInto(objArr7, objArr7, 0, this.a + length2, iPositiveMod2);
                }
            }
            this.a = length;
            copyCollectionElements(negativeMod(iPositiveMod2 - size), collection);
        } else {
            int i4 = iPositiveMod2 + size;
            if (iPositiveMod2 < iPositiveMod) {
                int i5 = size + iPositiveMod;
                Object[] objArr8 = this.b;
                if (i5 <= objArr8.length) {
                    q70.copyInto(objArr8, objArr8, i4, iPositiveMod2, iPositiveMod);
                } else if (i4 >= objArr8.length) {
                    q70.copyInto(objArr8, objArr8, i4 - objArr8.length, iPositiveMod2, iPositiveMod);
                } else {
                    int length3 = iPositiveMod - (i5 - objArr8.length);
                    q70.copyInto(objArr8, objArr8, 0, length3, iPositiveMod);
                    Object[] objArr9 = this.b;
                    q70.copyInto(objArr9, objArr9, i4, iPositiveMod2, length3);
                }
            } else {
                Object[] objArr10 = this.b;
                q70.copyInto(objArr10, objArr10, size, 0, iPositiveMod);
                Object[] objArr11 = this.b;
                if (i4 >= objArr11.length) {
                    q70.copyInto(objArr11, objArr11, i4 - objArr11.length, iPositiveMod2, objArr11.length);
                } else {
                    q70.copyInto(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.b;
                    q70.copyInto(objArr12, objArr12, i4, iPositiveMod2, objArr12.length - size);
                }
            }
            copyCollectionElements(iPositiveMod2, collection);
        }
        return true;
    }

    public a60() {
        this.b = e;
    }

    public a60(@dza Collection<? extends E> collection) {
        t08.checkNotNullParameter(collection, "elements");
        Object[] array = collection.toArray(new Object[0]);
        this.b = array;
        this.c = array.length;
        if (array.length == 0) {
            this.b = e;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @dza
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
