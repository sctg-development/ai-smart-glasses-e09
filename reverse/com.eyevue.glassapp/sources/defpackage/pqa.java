package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nMutableVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1220:1\n48#1:1224\n48#1:1225\n523#1:1226\n53#1:1229\n523#1:1230\n48#1:1231\n523#1:1232\n523#1:1233\n523#1:1234\n48#1:1235\n523#1:1236\n48#1:1237\n523#1:1238\n523#1:1239\n523#1:1240\n48#1:1241\n523#1:1242\n48#1:1245\n48#1:1246\n48#1:1247\n523#1:1248\n1864#2,3:1221\n1855#2,2:1227\n1855#2,2:1243\n*S KotlinDebug\n*F\n+ 1 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n249#1:1224\n259#1:1225\n260#1:1226\n292#1:1229\n293#1:1230\n307#1:1231\n308#1:1232\n334#1:1233\n359#1:1234\n595#1:1235\n595#1:1236\n637#1:1237\n637#1:1238\n665#1:1239\n675#1:1240\n768#1:1241\n769#1:1242\n794#1:1245\n821#1:1246\n859#1:1247\n860#1:1248\n185#1:1221,3\n281#1:1227,2\n782#1:1243,2\n*E\n"})
@ddf(parameters = 0)
public final class pqa<T> implements RandomAccess {
    public static final int d = 8;

    @dza
    public T[] a;

    @k1b
    public List<T> b;
    public int c;

    @p9f({"SMAP\nMutableVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector$MutableVectorList\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,1220:1\n523#2:1221\n*S KotlinDebug\n*F\n+ 1 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector$MutableVectorList\n*L\n967#1:1221\n*E\n"})
    public static final class a<T> implements List<T>, gc8 {

        @dza
        public final pqa<T> a;

        public a(@dza pqa<T> pqaVar) {
            this.a = pqaVar;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(T t) {
            return this.a.add(t);
        }

        @Override // java.util.List
        public boolean addAll(int i, @dza Collection<? extends T> collection) {
            return this.a.addAll(i, collection);
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            return this.a.contains(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(@dza Collection<? extends Object> collection) {
            return this.a.containsAll(collection);
        }

        @Override // java.util.List
        public T get(int i) {
            qqa.checkIndex(this, i);
            return this.a.getContent()[i];
        }

        public int getSize() {
            return this.a.getSize();
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            return this.a.indexOf(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        @dza
        public Iterator<T> iterator() {
            return new c(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            return this.a.lastIndexOf(obj);
        }

        @Override // java.util.List
        @dza
        public ListIterator<T> listIterator() {
            return new c(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ T remove(int i) {
            return removeAt(i);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(@dza Collection<? extends Object> collection) {
            return this.a.removeAll(collection);
        }

        public T removeAt(int i) {
            qqa.checkIndex(this, i);
            return this.a.removeAt(i);
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(@dza Collection<? extends Object> collection) {
            return this.a.retainAll(collection);
        }

        @Override // java.util.List
        public T set(int i, T t) {
            qqa.checkIndex(this, i);
            return this.a.set(i, t);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.List
        @dza
        public List<T> subList(int i, int i2) {
            qqa.checkSubIndex(this, i, i2);
            return new b(this, i, i2);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return n82.toArray(this);
        }

        @Override // java.util.List
        public void add(int i, T t) {
            this.a.add(i, t);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(@dza Collection<? extends T> collection) {
            return this.a.addAll(collection);
        }

        @Override // java.util.List
        @dza
        public ListIterator<T> listIterator(int i) {
            return new c(this, i);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            return this.a.remove(obj);
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) n82.toArray(this, tArr);
        }
    }

    @p9f({"SMAP\nMutableVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector$SubList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1220:1\n1855#2,2:1221\n1855#2,2:1223\n*S KotlinDebug\n*F\n+ 1 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector$SubList\n*L\n1039#1:1221,2\n1121#1:1223,2\n*E\n"})
    public static final class b<T> implements List<T>, gc8 {

        @dza
        public final List<T> a;
        public final int b;
        public int c;

        public b(@dza List<T> list, int i, int i2) {
            this.a = list;
            this.b = i;
            this.c = i2;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(T t) {
            List<T> list = this.a;
            int i = this.c;
            this.c = i + 1;
            list.add(i, t);
            return true;
        }

        @Override // java.util.List
        public boolean addAll(int i, @dza Collection<? extends T> collection) {
            this.a.addAll(i + this.b, collection);
            this.c += collection.size();
            return collection.size() > 0;
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            int i = this.c - 1;
            int i2 = this.b;
            if (i2 <= i) {
                while (true) {
                    this.a.remove(i);
                    if (i == i2) {
                        break;
                    } else {
                        i--;
                    }
                }
            }
            this.c = this.b;
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            int i = this.c;
            for (int i2 = this.b; i2 < i; i2++) {
                if (t08.areEqual(this.a.get(i2), obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(@dza Collection<? extends Object> collection) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public T get(int i) {
            qqa.checkIndex(this, i);
            return this.a.get(i + this.b);
        }

        public int getSize() {
            return this.c - this.b;
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            int i = this.c;
            for (int i2 = this.b; i2 < i; i2++) {
                if (t08.areEqual(this.a.get(i2), obj)) {
                    return i2 - this.b;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.c == this.b;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        @dza
        public Iterator<T> iterator() {
            return new c(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            int i = this.c - 1;
            int i2 = this.b;
            if (i2 > i) {
                return -1;
            }
            while (!t08.areEqual(this.a.get(i), obj)) {
                if (i == i2) {
                    return -1;
                }
                i--;
            }
            return i - this.b;
        }

        @Override // java.util.List
        @dza
        public ListIterator<T> listIterator() {
            return new c(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ T remove(int i) {
            return removeAt(i);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(@dza Collection<? extends Object> collection) {
            int i = this.c;
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i != this.c;
        }

        public T removeAt(int i) {
            qqa.checkIndex(this, i);
            T tRemove = this.a.remove(i + this.b);
            this.c--;
            return tRemove;
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(@dza Collection<? extends Object> collection) {
            int i = this.c;
            int i2 = i - 1;
            int i3 = this.b;
            if (i3 <= i2) {
                while (true) {
                    if (!collection.contains(this.a.get(i2))) {
                        this.a.remove(i2);
                        this.c--;
                    }
                    if (i2 == i3) {
                        break;
                    }
                    i2--;
                }
            }
            return i != this.c;
        }

        @Override // java.util.List
        public T set(int i, T t) {
            qqa.checkIndex(this, i);
            return this.a.set(i + this.b, t);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.List
        @dza
        public List<T> subList(int i, int i2) {
            qqa.checkSubIndex(this, i, i2);
            return new b(this, i, i2);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return n82.toArray(this);
        }

        @Override // java.util.List
        public void add(int i, T t) {
            this.a.add(i + this.b, t);
            this.c++;
        }

        @Override // java.util.List
        @dza
        public ListIterator<T> listIterator(int i) {
            return new c(this, i);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            int i = this.c;
            for (int i2 = this.b; i2 < i; i2++) {
                if (t08.areEqual(this.a.get(i2), obj)) {
                    this.a.remove(i2);
                    this.c--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) n82.toArray(this, tArr);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(@dza Collection<? extends T> collection) {
            this.a.addAll(this.c, collection);
            this.c += collection.size();
            return collection.size() > 0;
        }
    }

    public static final class c<T> implements ListIterator<T>, hc8 {

        @dza
        public final List<T> a;
        public int b;

        public c(@dza List<T> list, int i) {
            this.a = list;
            this.b = i;
        }

        @Override // java.util.ListIterator
        public void add(T t) {
            this.a.add(this.b, t);
            this.b++;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.b < this.a.size();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
            List<T> list = this.a;
            int i = this.b;
            this.b = i + 1;
            return list.get(i);
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.b;
        }

        @Override // java.util.ListIterator
        public T previous() {
            int i = this.b - 1;
            this.b = i;
            return this.a.get(i);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            int i = this.b - 1;
            this.b = i;
            this.a.remove(i);
        }

        @Override // java.util.ListIterator
        public void set(T t) {
            this.a.set(this.b, t);
        }
    }

    @o1d
    public pqa(@dza T[] tArr, int i) {
        this.a = tArr;
        this.c = i;
    }

    @o1d
    public static /* synthetic */ void getContent$annotations() {
    }

    public final boolean add(T t) {
        ensureCapacity(this.c + 1);
        T[] tArr = this.a;
        int i = this.c;
        tArr[i] = t;
        this.c = i + 1;
        return true;
    }

    public final boolean addAll(int i, @dza List<? extends T> list) {
        if (list.isEmpty()) {
            return false;
        }
        ensureCapacity(this.c + list.size());
        T[] tArr = this.a;
        if (i != this.c) {
            q70.copyInto(tArr, tArr, list.size() + i, i, this.c);
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            tArr[i + i2] = list.get(i2);
        }
        this.c += list.size();
        return true;
    }

    public final boolean any(@dza gm6<? super T, Boolean> gm6Var) {
        int size = getSize();
        if (size > 0) {
            T[] content = getContent();
            int i = 0;
            while (!gm6Var.invoke(content[i]).booleanValue()) {
                i++;
                if (i >= size) {
                }
            }
            return true;
        }
        return false;
    }

    @dza
    public final List<T> asMutableList() {
        List<T> list = this.b;
        if (list != null) {
            return list;
        }
        a aVar = new a(this);
        this.b = aVar;
        return aVar;
    }

    public final void clear() {
        T[] tArr = this.a;
        int size = getSize();
        while (true) {
            size--;
            if (-1 >= size) {
                this.c = 0;
                return;
            }
            tArr[size] = null;
        }
    }

    public final boolean contains(T t) {
        int size = getSize() - 1;
        if (size >= 0) {
            for (int i = 0; !t08.areEqual(getContent()[i], t); i++) {
                if (i != size) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean containsAll(@dza List<? extends T> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!contains(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final boolean contentEquals(@dza pqa<T> pqaVar) {
        if (pqaVar.c != this.c) {
            return false;
        }
        int size = getSize() - 1;
        if (size >= 0) {
            for (int i = 0; t08.areEqual(pqaVar.getContent()[i], getContent()[i]); i++) {
                if (i != size) {
                }
            }
            return false;
        }
        return true;
    }

    public final void ensureCapacity(int i) {
        T[] tArr = this.a;
        if (tArr.length < i) {
            T[] tArr2 = (T[]) Arrays.copyOf(tArr, Math.max(i, tArr.length * 2));
            t08.checkNotNullExpressionValue(tArr2, "copyOf(this, newSize)");
            this.a = tArr2;
        }
    }

    public final T first() {
        if (isEmpty()) {
            throw new NoSuchElementException("MutableVector is empty.");
        }
        return getContent()[0];
    }

    @k1b
    public final T firstOrNull() {
        if (isEmpty()) {
            return null;
        }
        return getContent()[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> R fold(R r, @dza wm6<? super R, ? super T, ? extends R> wm6Var) {
        int size = getSize();
        if (size > 0) {
            T[] content = getContent();
            int i = 0;
            do {
                r = wm6Var.invoke(r, content[i]);
                i++;
            } while (i < size);
        }
        return r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> R foldIndexed(R r, @dza an6<? super Integer, ? super R, ? super T, ? extends R> an6Var) {
        int size = getSize();
        if (size > 0) {
            T[] content = getContent();
            int i = 0;
            do {
                r = an6Var.invoke(Integer.valueOf(i), r, content[i]);
                i++;
            } while (i < size);
        }
        return r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> R foldRight(R r, @dza wm6<? super T, ? super R, ? extends R> wm6Var) {
        int size = getSize();
        if (size > 0) {
            int i = size - 1;
            T[] content = getContent();
            do {
                r = wm6Var.invoke(content[i], r);
                i--;
            } while (i >= 0);
        }
        return r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> R foldRightIndexed(R r, @dza an6<? super Integer, ? super T, ? super R, ? extends R> an6Var) {
        int size = getSize();
        if (size > 0) {
            int i = size - 1;
            T[] content = getContent();
            do {
                r = an6Var.invoke(Integer.valueOf(i), content[i], r);
                i--;
            } while (i >= 0);
        }
        return r;
    }

    public final void forEach(@dza gm6<? super T, u1h> gm6Var) {
        int size = getSize();
        if (size > 0) {
            T[] content = getContent();
            int i = 0;
            do {
                gm6Var.invoke(content[i]);
                i++;
            } while (i < size);
        }
    }

    public final void forEachIndexed(@dza wm6<? super Integer, ? super T, u1h> wm6Var) {
        int size = getSize();
        if (size > 0) {
            T[] content = getContent();
            int i = 0;
            do {
                wm6Var.invoke(Integer.valueOf(i), content[i]);
                i++;
            } while (i < size);
        }
    }

    public final void forEachReversed(@dza gm6<? super T, u1h> gm6Var) {
        int size = getSize();
        if (size > 0) {
            int i = size - 1;
            T[] content = getContent();
            do {
                gm6Var.invoke(content[i]);
                i--;
            } while (i >= 0);
        }
    }

    public final void forEachReversedIndexed(@dza wm6<? super Integer, ? super T, u1h> wm6Var) {
        if (getSize() > 0) {
            int size = getSize() - 1;
            T[] content = getContent();
            do {
                wm6Var.invoke(Integer.valueOf(size), content[size]);
                size--;
            } while (size >= 0);
        }
    }

    public final T get(int i) {
        return getContent()[i];
    }

    @dza
    public final T[] getContent() {
        return this.a;
    }

    @dza
    public final lu7 getIndices() {
        return new lu7(0, getSize() - 1);
    }

    public final int getLastIndex() {
        return getSize() - 1;
    }

    public final int getSize() {
        return this.c;
    }

    public final int indexOf(T t) {
        int i = this.c;
        if (i <= 0) {
            return -1;
        }
        T[] tArr = this.a;
        int i2 = 0;
        while (!t08.areEqual(t, tArr[i2])) {
            i2++;
            if (i2 >= i) {
                return -1;
            }
        }
        return i2;
    }

    public final int indexOfFirst(@dza gm6<? super T, Boolean> gm6Var) {
        int size = getSize();
        if (size <= 0) {
            return -1;
        }
        T[] content = getContent();
        int i = 0;
        while (!gm6Var.invoke(content[i]).booleanValue()) {
            i++;
            if (i >= size) {
                return -1;
            }
        }
        return i;
    }

    public final int indexOfLast(@dza gm6<? super T, Boolean> gm6Var) {
        int size = getSize();
        if (size <= 0) {
            return -1;
        }
        int i = size - 1;
        T[] content = getContent();
        while (!gm6Var.invoke(content[i]).booleanValue()) {
            i--;
            if (i < 0) {
                return -1;
            }
        }
        return i;
    }

    public final boolean isEmpty() {
        return this.c == 0;
    }

    public final boolean isNotEmpty() {
        return this.c != 0;
    }

    public final T last() {
        if (isEmpty()) {
            throw new NoSuchElementException("MutableVector is empty.");
        }
        return getContent()[getSize() - 1];
    }

    public final int lastIndexOf(T t) {
        int i = this.c;
        if (i <= 0) {
            return -1;
        }
        int i2 = i - 1;
        T[] tArr = this.a;
        while (!t08.areEqual(t, tArr[i2])) {
            i2--;
            if (i2 < 0) {
                return -1;
            }
        }
        return i2;
    }

    @k1b
    public final T lastOrNull() {
        if (isEmpty()) {
            return null;
        }
        return getContent()[getSize() - 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <R> R[] map(gm6<? super T, ? extends R> gm6Var) {
        int size = getSize();
        t08.reifiedOperationMarker(0, "R");
        R[] rArr = (R[]) new Object[size];
        for (int i = 0; i < size; i++) {
            rArr[i] = gm6Var.invoke(getContent()[i]);
        }
        return rArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <R> R[] mapIndexed(wm6<? super Integer, ? super T, ? extends R> wm6Var) {
        int size = getSize();
        t08.reifiedOperationMarker(0, "R");
        R[] rArr = (R[]) new Object[size];
        for (int i = 0; i < size; i++) {
            rArr[i] = wm6Var.invoke(Integer.valueOf(i), getContent()[i]);
        }
        return rArr;
    }

    public final /* synthetic */ <R> pqa<R> mapIndexedNotNull(wm6<? super Integer, ? super T, ? extends R> wm6Var) {
        int size = getSize();
        int i = 0;
        t08.reifiedOperationMarker(0, "R?");
        Object[] objArr = new Object[size];
        if (size > 0) {
            T[] content = getContent();
            int i2 = 0;
            do {
                R rInvoke = wm6Var.invoke(Integer.valueOf(i), content[i]);
                if (rInvoke != null) {
                    objArr[i2] = rInvoke;
                    i2++;
                }
                i++;
            } while (i < size);
            i = i2;
        }
        return new pqa<>(objArr, i);
    }

    public final /* synthetic */ <R> pqa<R> mapNotNull(gm6<? super T, ? extends R> gm6Var) {
        int size = getSize();
        int i = 0;
        t08.reifiedOperationMarker(0, "R?");
        Object[] objArr = new Object[size];
        if (size > 0) {
            T[] content = getContent();
            int i2 = 0;
            do {
                R rInvoke = gm6Var.invoke(content[i]);
                if (rInvoke != null) {
                    objArr[i2] = rInvoke;
                    i2++;
                }
                i++;
            } while (i < size);
            i = i2;
        }
        return new pqa<>(objArr, i);
    }

    public final void minusAssign(T t) {
        remove(t);
    }

    public final void plusAssign(T t) {
        add(t);
    }

    public final boolean remove(T t) {
        int iIndexOf = indexOf(t);
        if (iIndexOf < 0) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    public final boolean removeAll(@dza List<? extends T> list) {
        int i = this.c;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            remove(list.get(i2));
        }
        return i != this.c;
    }

    public final T removeAt(int i) {
        T[] tArr = this.a;
        T t = tArr[i];
        if (i != getSize() - 1) {
            q70.copyInto(tArr, tArr, i, i + 1, this.c);
        }
        int i2 = this.c - 1;
        this.c = i2;
        tArr[i2] = null;
        return t;
    }

    public final void removeIf(@dza gm6<? super T, Boolean> gm6Var) {
        int size = getSize();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            if (gm6Var.invoke(getContent()[i2]).booleanValue()) {
                i++;
            } else if (i > 0) {
                getContent()[i2 - i] = getContent()[i2];
            }
        }
        int i3 = size - i;
        q70.fill(getContent(), (Object) null, i3, size);
        setSize(i3);
    }

    public final void removeRange(int i, int i2) {
        if (i2 > i) {
            int i3 = this.c;
            if (i2 < i3) {
                T[] tArr = this.a;
                q70.copyInto(tArr, tArr, i, i2, i3);
            }
            int i4 = this.c - (i2 - i);
            int size = getSize() - 1;
            if (i4 <= size) {
                int i5 = i4;
                while (true) {
                    this.a[i5] = null;
                    if (i5 == size) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
            this.c = i4;
        }
    }

    public final boolean retainAll(@dza Collection<? extends T> collection) {
        int i = this.c;
        for (int size = getSize() - 1; -1 < size; size--) {
            if (!collection.contains(getContent()[size])) {
                removeAt(size);
            }
        }
        return i != this.c;
    }

    public final boolean reversedAny(@dza gm6<? super T, Boolean> gm6Var) {
        int size = getSize();
        if (size <= 0) {
            return false;
        }
        int i = size - 1;
        T[] content = getContent();
        while (!gm6Var.invoke(content[i]).booleanValue()) {
            i--;
            if (i < 0) {
                return false;
            }
        }
        return true;
    }

    public final T set(int i, T t) {
        T[] tArr = this.a;
        T t2 = tArr[i];
        tArr[i] = t;
        return t2;
    }

    public final void setContent(@dza T[] tArr) {
        this.a = tArr;
    }

    @o1d
    public final void setSize(int i) {
        this.c = i;
    }

    public final void sortWith(@dza Comparator<T> comparator) {
        q70.sortWith(this.a, comparator, 0, this.c);
    }

    public final int sumBy(@dza gm6<? super T, Integer> gm6Var) {
        int size = getSize();
        int iIntValue = 0;
        if (size > 0) {
            T[] content = getContent();
            int i = 0;
            do {
                iIntValue += gm6Var.invoke(content[i]).intValue();
                i++;
            } while (i < size);
        }
        return iIntValue;
    }

    @dza
    @o1d
    public final Void throwNoSuchElementException() {
        throw new NoSuchElementException("MutableVector contains no element matching the predicate.");
    }

    public final boolean containsAll(@dza Collection<? extends T> collection) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @k1b
    public final T firstOrNull(@dza gm6<? super T, Boolean> gm6Var) {
        int size = getSize();
        if (size <= 0) {
            return null;
        }
        T[] content = getContent();
        int i = 0;
        do {
            T t = content[i];
            if (gm6Var.invoke(t).booleanValue()) {
                return t;
            }
            i++;
        } while (i < size);
        return null;
    }

    public final void add(int i, T t) {
        ensureCapacity(this.c + 1);
        T[] tArr = this.a;
        int i2 = this.c;
        if (i != i2) {
            q70.copyInto(tArr, tArr, i + 1, i, i2);
        }
        tArr[i] = t;
        this.c++;
    }

    public final T first(@dza gm6<? super T, Boolean> gm6Var) {
        int size = getSize();
        if (size > 0) {
            T[] content = getContent();
            int i = 0;
            do {
                T t = content[i];
                if (gm6Var.invoke(t).booleanValue()) {
                    return t;
                }
                i++;
            } while (i < size);
        }
        throwNoSuchElementException();
        throw new bg8();
    }

    @k1b
    public final T lastOrNull(@dza gm6<? super T, Boolean> gm6Var) {
        int size = getSize();
        if (size <= 0) {
            return null;
        }
        int i = size - 1;
        T[] content = getContent();
        do {
            T t = content[i];
            if (gm6Var.invoke(t).booleanValue()) {
                return t;
            }
            i--;
        } while (i >= 0);
        return null;
    }

    public final T last(@dza gm6<? super T, Boolean> gm6Var) {
        int size = getSize();
        if (size > 0) {
            int i = size - 1;
            T[] content = getContent();
            do {
                T t = content[i];
                if (gm6Var.invoke(t).booleanValue()) {
                    return t;
                }
                i--;
            } while (i >= 0);
        }
        throwNoSuchElementException();
        throw new bg8();
    }

    public final boolean removeAll(@dza pqa<T> pqaVar) {
        int i = this.c;
        int size = pqaVar.getSize() - 1;
        if (size >= 0) {
            int i2 = 0;
            while (true) {
                remove(pqaVar.getContent()[i2]);
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return i != this.c;
    }

    public final boolean containsAll(@dza pqa<T> pqaVar) {
        lu7 lu7Var = new lu7(0, pqaVar.getSize() - 1);
        int first = lu7Var.getFirst();
        int last = lu7Var.getLast();
        if (first <= last) {
            while (contains(pqaVar.getContent()[first])) {
                if (first != last) {
                    first++;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean removeAll(@dza Collection<? extends T> collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int i = this.c;
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i != this.c;
    }

    public final boolean addAll(int i, @dza pqa<T> pqaVar) {
        if (pqaVar.isEmpty()) {
            return false;
        }
        ensureCapacity(this.c + pqaVar.c);
        T[] tArr = this.a;
        int i2 = this.c;
        if (i != i2) {
            q70.copyInto(tArr, tArr, pqaVar.c + i, i, i2);
        }
        q70.copyInto(pqaVar.a, tArr, i, 0, pqaVar.c);
        this.c += pqaVar.c;
        return true;
    }

    public final boolean addAll(@dza List<? extends T> list) {
        return addAll(getSize(), (List) list);
    }

    public final boolean addAll(@dza pqa<T> pqaVar) {
        return addAll(getSize(), pqaVar);
    }

    public final boolean addAll(@dza T[] tArr) {
        if (tArr.length == 0) {
            return false;
        }
        ensureCapacity(this.c + tArr.length);
        q70.copyInto$default(tArr, this.a, this.c, 0, 0, 12, (Object) null);
        this.c += tArr.length;
        return true;
    }

    public final boolean addAll(int i, @dza Collection<? extends T> collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        ensureCapacity(this.c + collection.size());
        T[] tArr = this.a;
        if (i != this.c) {
            q70.copyInto(tArr, tArr, collection.size() + i, i, this.c);
        }
        for (T t : collection) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                t82.throwIndexOverflow();
            }
            tArr[i2 + i] = t;
            i2 = i3;
        }
        this.c += collection.size();
        return true;
    }

    public final boolean addAll(@dza Collection<? extends T> collection) {
        return addAll(this.c, collection);
    }
}
