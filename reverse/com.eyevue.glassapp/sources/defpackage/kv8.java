package defpackage;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,718:1\n1#2:719\n*E\n"})
public final class kv8<E> extends i3<E> implements List<E>, RandomAccess, Serializable, gc8 {

    @dza
    public static final b d = new b(null);

    @dza
    public static final kv8 e;

    @dza
    public E[] a;
    public int b;
    public boolean c;

    public static final class a<E> extends i3<E> implements List<E>, RandomAccess, Serializable, gc8 {

        @dza
        public E[] a;
        public final int b;
        public int c;

        @k1b
        public final a<E> d;

        @dza
        public final kv8<E> e;

        /* JADX INFO: renamed from: kv8$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilder$BuilderSubList$Itr\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,718:1\n1#2:719\n*E\n"})
        public static final class C0477a<E> implements ListIterator<E>, hc8 {

            @dza
            public final a<E> a;
            public int b;
            public int c;
            public int d;

            public C0477a(@dza a<E> aVar, int i) {
                t08.checkNotNullParameter(aVar, "list");
                this.a = aVar;
                this.b = i;
                this.c = -1;
                this.d = ((AbstractList) aVar).modCount;
            }

            private final void checkForComodification() {
                if (((AbstractList) this.a.e).modCount != this.d) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public void add(E e) {
                checkForComodification();
                a<E> aVar = this.a;
                int i = this.b;
                this.b = i + 1;
                aVar.add(i, e);
                this.c = -1;
                this.d = ((AbstractList) this.a).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.b < this.a.c;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.b > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public E next() {
                checkForComodification();
                if (this.b >= this.a.c) {
                    throw new NoSuchElementException();
                }
                int i = this.b;
                this.b = i + 1;
                this.c = i;
                return (E) this.a.a[this.a.b + this.c];
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.b;
            }

            @Override // java.util.ListIterator
            public E previous() {
                checkForComodification();
                int i = this.b;
                if (i <= 0) {
                    throw new NoSuchElementException();
                }
                int i2 = i - 1;
                this.b = i2;
                this.c = i2;
                return (E) this.a.a[this.a.b + this.c];
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.b - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                checkForComodification();
                int i = this.c;
                if (i == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                this.a.remove(i);
                this.b = this.c;
                this.c = -1;
                this.d = ((AbstractList) this.a).modCount;
            }

            @Override // java.util.ListIterator
            public void set(E e) {
                checkForComodification();
                int i = this.c;
                if (i == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.a.set(i, e);
            }
        }

        public a(@dza E[] eArr, int i, int i2, @k1b a<E> aVar, @dza kv8<E> kv8Var) {
            t08.checkNotNullParameter(eArr, "backing");
            t08.checkNotNullParameter(kv8Var, "root");
            this.a = eArr;
            this.b = i;
            this.c = i2;
            this.d = aVar;
            this.e = kv8Var;
            ((AbstractList) this).modCount = ((AbstractList) kv8Var).modCount;
        }

        private final void addAllInternal(int i, Collection<? extends E> collection, int i2) {
            registerModification();
            a<E> aVar = this.d;
            if (aVar != null) {
                aVar.addAllInternal(i, collection, i2);
            } else {
                this.e.addAllInternal(i, collection, i2);
            }
            this.a = (E[]) this.e.a;
            this.c += i2;
        }

        private final void addAtInternal(int i, E e) {
            registerModification();
            a<E> aVar = this.d;
            if (aVar != null) {
                aVar.addAtInternal(i, e);
            } else {
                this.e.addAtInternal(i, e);
            }
            this.a = (E[]) this.e.a;
            this.c++;
        }

        private final void checkForComodification() {
            if (((AbstractList) this.e).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        private final void checkIsMutable() {
            if (isReadOnly()) {
                throw new UnsupportedOperationException();
            }
        }

        private final boolean contentEquals(List<?> list) {
            return lv8.subarrayContentEquals(this.a, this.b, this.c, list);
        }

        private final boolean isReadOnly() {
            return this.e.c;
        }

        private final void registerModification() {
            ((AbstractList) this).modCount++;
        }

        private final E removeAtInternal(int i) {
            registerModification();
            a<E> aVar = this.d;
            E eRemoveAtInternal = aVar != null ? aVar.removeAtInternal(i) : (E) this.e.removeAtInternal(i);
            this.c--;
            return eRemoveAtInternal;
        }

        private final void removeRangeInternal(int i, int i2) {
            if (i2 > 0) {
                registerModification();
            }
            a<E> aVar = this.d;
            if (aVar != null) {
                aVar.removeRangeInternal(i, i2);
            } else {
                this.e.removeRangeInternal(i, i2);
            }
            this.c -= i2;
        }

        private final int retainOrRemoveAllInternal(int i, int i2, Collection<? extends E> collection, boolean z) {
            a<E> aVar = this.d;
            int iRetainOrRemoveAllInternal = aVar != null ? aVar.retainOrRemoveAllInternal(i, i2, collection, z) : this.e.retainOrRemoveAllInternal(i, i2, collection, z);
            if (iRetainOrRemoveAllInternal > 0) {
                registerModification();
            }
            this.c -= iRetainOrRemoveAllInternal;
            return iRetainOrRemoveAllInternal;
        }

        private final Object writeReplace() throws NotSerializableException {
            if (isReadOnly()) {
                return new lie(this, 0);
            }
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(E e) {
            checkIsMutable();
            checkForComodification();
            addAtInternal(this.b + this.c, e);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(@dza Collection<? extends E> collection) {
            t08.checkNotNullParameter(collection, "elements");
            checkIsMutable();
            checkForComodification();
            int size = collection.size();
            addAllInternal(this.b + this.c, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            checkIsMutable();
            checkForComodification();
            removeRangeInternal(this.b, this.c);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@k1b Object obj) {
            checkForComodification();
            return obj == this || ((obj instanceof List) && contentEquals((List) obj));
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int i) {
            checkForComodification();
            l2.Companion.checkElementIndex$kotlin_stdlib(i, this.c);
            return this.a[this.b + i];
        }

        @Override // defpackage.i3
        public int getSize() {
            checkForComodification();
            return this.c;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            checkForComodification();
            return lv8.subarrayContentHashCode(this.a, this.b, this.c);
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            checkForComodification();
            for (int i = 0; i < this.c; i++) {
                if (t08.areEqual(this.a[this.b + i], obj)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            checkForComodification();
            return this.c == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        @dza
        public Iterator<E> iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            checkForComodification();
            for (int i = this.c - 1; i >= 0; i--) {
                if (t08.areEqual(this.a[this.b + i], obj)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        @dza
        public ListIterator<E> listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            checkIsMutable();
            checkForComodification();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                remove(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(@dza Collection<? extends Object> collection) {
            t08.checkNotNullParameter(collection, "elements");
            checkIsMutable();
            checkForComodification();
            return retainOrRemoveAllInternal(this.b, this.c, collection, false) > 0;
        }

        @Override // defpackage.i3
        public E removeAt(int i) {
            checkIsMutable();
            checkForComodification();
            l2.Companion.checkElementIndex$kotlin_stdlib(i, this.c);
            return removeAtInternal(this.b + i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(@dza Collection<? extends Object> collection) {
            t08.checkNotNullParameter(collection, "elements");
            checkIsMutable();
            checkForComodification();
            return retainOrRemoveAllInternal(this.b, this.c, collection, true) > 0;
        }

        @Override // defpackage.i3, java.util.AbstractList, java.util.List
        public E set(int i, E e) {
            checkIsMutable();
            checkForComodification();
            l2.Companion.checkElementIndex$kotlin_stdlib(i, this.c);
            E[] eArr = this.a;
            int i2 = this.b;
            E e2 = eArr[i2 + i];
            eArr[i2 + i] = e;
            return e2;
        }

        @Override // java.util.AbstractList, java.util.List
        @dza
        public List<E> subList(int i, int i2) {
            l2.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, this.c);
            return new a(this.a, this.b + i, i2 - i, this, this.e);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        @dza
        public <T> T[] toArray(@dza T[] tArr) {
            t08.checkNotNullParameter(tArr, "array");
            checkForComodification();
            int length = tArr.length;
            int i = this.c;
            if (length >= i) {
                E[] eArr = this.a;
                int i2 = this.b;
                q70.copyInto(eArr, tArr, 0, i2, i + i2);
                return (T[]) s82.terminateCollectionToArray(this.c, tArr);
            }
            E[] eArr2 = this.a;
            int i3 = this.b;
            T[] tArr2 = (T[]) Arrays.copyOfRange(eArr2, i3, i + i3, tArr.getClass());
            t08.checkNotNullExpressionValue(tArr2, "copyOfRange(...)");
            return tArr2;
        }

        @Override // java.util.AbstractCollection
        @dza
        public String toString() {
            checkForComodification();
            return lv8.subarrayContentToString(this.a, this.b, this.c, this);
        }

        @Override // java.util.AbstractList, java.util.List
        @dza
        public ListIterator<E> listIterator(int i) {
            checkForComodification();
            l2.Companion.checkPositionIndex$kotlin_stdlib(i, this.c);
            return new C0477a(this, i);
        }

        @Override // defpackage.i3, java.util.AbstractList, java.util.List
        public void add(int i, E e) {
            checkIsMutable();
            checkForComodification();
            l2.Companion.checkPositionIndex$kotlin_stdlib(i, this.c);
            addAtInternal(this.b + i, e);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i, @dza Collection<? extends E> collection) {
            t08.checkNotNullParameter(collection, "elements");
            checkIsMutable();
            checkForComodification();
            l2.Companion.checkPositionIndex$kotlin_stdlib(i, this.c);
            int size = collection.size();
            addAllInternal(this.b + i, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        @dza
        public Object[] toArray() {
            checkForComodification();
            E[] eArr = this.a;
            int i = this.b;
            return q70.copyOfRange(eArr, i, this.c + i);
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        private b() {
        }
    }

    @p9f({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilder$Itr\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,718:1\n1#2:719\n*E\n"})
    public static final class c<E> implements ListIterator<E>, hc8 {

        @dza
        public final kv8<E> a;
        public int b;
        public int c;
        public int d;

        public c(@dza kv8<E> kv8Var, int i) {
            t08.checkNotNullParameter(kv8Var, "list");
            this.a = kv8Var;
            this.b = i;
            this.c = -1;
            this.d = ((AbstractList) kv8Var).modCount;
        }

        private final void checkForComodification() {
            if (((AbstractList) this.a).modCount != this.d) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(E e) {
            checkForComodification();
            kv8<E> kv8Var = this.a;
            int i = this.b;
            this.b = i + 1;
            kv8Var.add(i, e);
            this.c = -1;
            this.d = ((AbstractList) this.a).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.b < this.a.b;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public E next() {
            checkForComodification();
            if (this.b >= this.a.b) {
                throw new NoSuchElementException();
            }
            int i = this.b;
            this.b = i + 1;
            this.c = i;
            return (E) this.a.a[this.c];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.b;
        }

        @Override // java.util.ListIterator
        public E previous() {
            checkForComodification();
            int i = this.b;
            if (i <= 0) {
                throw new NoSuchElementException();
            }
            int i2 = i - 1;
            this.b = i2;
            this.c = i2;
            return (E) this.a.a[this.c];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            checkForComodification();
            int i = this.c;
            if (i == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            this.a.remove(i);
            this.b = this.c;
            this.c = -1;
            this.d = ((AbstractList) this.a).modCount;
        }

        @Override // java.util.ListIterator
        public void set(E e) {
            checkForComodification();
            int i = this.c;
            if (i == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.a.set(i, e);
        }
    }

    static {
        kv8 kv8Var = new kv8(0);
        kv8Var.c = true;
        e = kv8Var;
    }

    public kv8() {
        this(0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addAllInternal(int i, Collection<? extends E> collection, int i2) {
        registerModification();
        insertAtInternal(i, i2);
        Iterator<? extends E> it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.a[i + i3] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addAtInternal(int i, E e2) {
        registerModification();
        insertAtInternal(i, 1);
        this.a[i] = e2;
    }

    private final void checkIsMutable() {
        if (this.c) {
            throw new UnsupportedOperationException();
        }
    }

    private final boolean contentEquals(List<?> list) {
        return lv8.subarrayContentEquals(this.a, 0, this.b, list);
    }

    private final void ensureCapacityInternal(int i) {
        if (i < 0) {
            throw new OutOfMemoryError();
        }
        E[] eArr = this.a;
        if (i > eArr.length) {
            this.a = (E[]) lv8.copyOfUninitializedElements(this.a, l2.Companion.newCapacity$kotlin_stdlib(eArr.length, i));
        }
    }

    private final void ensureExtraCapacity(int i) {
        ensureCapacityInternal(this.b + i);
    }

    private final void insertAtInternal(int i, int i2) {
        ensureExtraCapacity(i2);
        E[] eArr = this.a;
        q70.copyInto(eArr, eArr, i + i2, i, this.b);
        this.b += i2;
    }

    private final void registerModification() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final E removeAtInternal(int i) {
        registerModification();
        E[] eArr = this.a;
        E e2 = eArr[i];
        q70.copyInto(eArr, eArr, i, i + 1, this.b);
        lv8.resetAt(this.a, this.b - 1);
        this.b--;
        return e2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeRangeInternal(int i, int i2) {
        if (i2 > 0) {
            registerModification();
        }
        E[] eArr = this.a;
        q70.copyInto(eArr, eArr, i, i + i2, this.b);
        E[] eArr2 = this.a;
        int i3 = this.b;
        lv8.resetRange(eArr2, i3 - i2, i3);
        this.b -= i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int retainOrRemoveAllInternal(int i, int i2, Collection<? extends E> collection, boolean z) {
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i + i3;
            if (collection.contains(this.a[i5]) == z) {
                E[] eArr = this.a;
                i3++;
                eArr[i4 + i] = eArr[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        E[] eArr2 = this.a;
        q70.copyInto(eArr2, eArr2, i + i4, i2 + i, this.b);
        E[] eArr3 = this.a;
        int i7 = this.b;
        lv8.resetRange(eArr3, i7 - i6, i7);
        if (i6 > 0) {
            registerModification();
        }
        this.b -= i6;
        return i6;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.c) {
            return new lie(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e2) {
        checkIsMutable();
        addAtInternal(this.b, e2);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@dza Collection<? extends E> collection) {
        t08.checkNotNullParameter(collection, "elements");
        checkIsMutable();
        int size = collection.size();
        addAllInternal(this.b, collection, size);
        return size > 0;
    }

    @dza
    public final List<E> build() {
        checkIsMutable();
        this.c = true;
        return this.b > 0 ? this : e;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        checkIsMutable();
        removeRangeInternal(0, this.b);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(@k1b Object obj) {
        return obj == this || ((obj instanceof List) && contentEquals((List) obj));
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        l2.Companion.checkElementIndex$kotlin_stdlib(i, this.b);
        return this.a[i];
    }

    @Override // defpackage.i3
    public int getSize() {
        return this.b;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return lv8.subarrayContentHashCode(this.a, 0, this.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i = 0; i < this.b; i++) {
            if (t08.areEqual(this.a[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @dza
    public Iterator<E> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i = this.b - 1; i >= 0; i--) {
            if (t08.areEqual(this.a[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    @dza
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        checkIsMutable();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            remove(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@dza Collection<? extends Object> collection) {
        t08.checkNotNullParameter(collection, "elements");
        checkIsMutable();
        return retainOrRemoveAllInternal(0, this.b, collection, false) > 0;
    }

    @Override // defpackage.i3
    public E removeAt(int i) {
        checkIsMutable();
        l2.Companion.checkElementIndex$kotlin_stdlib(i, this.b);
        return removeAtInternal(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(@dza Collection<? extends Object> collection) {
        t08.checkNotNullParameter(collection, "elements");
        checkIsMutable();
        return retainOrRemoveAllInternal(0, this.b, collection, true) > 0;
    }

    @Override // defpackage.i3, java.util.AbstractList, java.util.List
    public E set(int i, E e2) {
        checkIsMutable();
        l2.Companion.checkElementIndex$kotlin_stdlib(i, this.b);
        E[] eArr = this.a;
        E e3 = eArr[i];
        eArr[i] = e2;
        return e3;
    }

    @Override // java.util.AbstractList, java.util.List
    @dza
    public List<E> subList(int i, int i2) {
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, this.b);
        return new a(this.a, i, i2 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @dza
    public <T> T[] toArray(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "array");
        int length = tArr.length;
        int i = this.b;
        if (length >= i) {
            q70.copyInto(this.a, tArr, 0, 0, i);
            return (T[]) s82.terminateCollectionToArray(this.b, tArr);
        }
        T[] tArr2 = (T[]) Arrays.copyOfRange(this.a, 0, i, tArr.getClass());
        t08.checkNotNullExpressionValue(tArr2, "copyOfRange(...)");
        return tArr2;
    }

    @Override // java.util.AbstractCollection
    @dza
    public String toString() {
        return lv8.subarrayContentToString(this.a, 0, this.b, this);
    }

    public kv8(int i) {
        this.a = (E[]) lv8.arrayOfUninitializedElements(i);
    }

    @Override // java.util.AbstractList, java.util.List
    @dza
    public ListIterator<E> listIterator(int i) {
        l2.Companion.checkPositionIndex$kotlin_stdlib(i, this.b);
        return new c(this, i);
    }

    @Override // defpackage.i3, java.util.AbstractList, java.util.List
    public void add(int i, E e2) {
        checkIsMutable();
        l2.Companion.checkPositionIndex$kotlin_stdlib(i, this.b);
        addAtInternal(i, e2);
    }

    public /* synthetic */ kv8(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 10 : i);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, @dza Collection<? extends E> collection) {
        t08.checkNotNullParameter(collection, "elements");
        checkIsMutable();
        l2.Companion.checkPositionIndex$kotlin_stdlib(i, this.b);
        int size = collection.size();
        addAllInternal(i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @dza
    public Object[] toArray() {
        return q70.copyOfRange(this.a, 0, this.b);
    }
}
