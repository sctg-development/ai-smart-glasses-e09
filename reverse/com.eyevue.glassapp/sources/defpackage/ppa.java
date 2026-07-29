package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nObjectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectList.kt\nandroidx/collection/MutableObjectList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 6 ObjectList.kt\nandroidx/collection/ObjectList\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1618:1\n948#1,2:1641\n948#1,2:1652\n948#1,2:1656\n652#1:1659\n955#1,2:1662\n955#1,2:1669\n955#1,2:1691\n955#1,2:1701\n955#1,2:1704\n955#1,2:1708\n1864#2,3:1619\n1855#2:1651\n1856#2:1654\n1855#2:1703\n1856#2:1706\n267#3,4:1622\n237#3,7:1626\n248#3,3:1634\n251#3,2:1638\n272#3:1640\n273#3:1643\n254#3,6:1644\n274#3:1650\n267#3,4:1672\n237#3,7:1676\n248#3,3:1684\n251#3,2:1688\n272#3:1690\n273#3:1693\n254#3,6:1694\n274#3:1700\n1810#4:1633\n1672#4:1637\n1810#4:1683\n1672#4:1687\n1295#5:1655\n1296#5:1658\n1295#5:1707\n1296#5:1710\n80#6:1660\n305#6,4:1665\n310#6:1671\n75#6:1711\n75#6:1712\n75#6:1713\n75#6:1714\n75#6:1715\n75#6:1716\n75#6:1717\n75#6:1718\n13579#7:1661\n13580#7:1664\n*S KotlinDebug\n*F\n+ 1 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n864#1:1641,2\n898#1:1652,2\n907#1:1656,2\n927#1:1659\n1050#1:1662,2\n1059#1:1669,2\n1068#1:1691,2\n1077#1:1701,2\n1086#1:1704,2\n1095#1:1708,2\n740#1:1619,3\n897#1:1651\n897#1:1654\n1085#1:1703\n1085#1:1706\n863#1:1622,4\n863#1:1626,7\n863#1:1634,3\n863#1:1638,2\n863#1:1640\n863#1:1643\n863#1:1644,6\n863#1:1650\n1067#1:1672,4\n1067#1:1676,7\n1067#1:1684,3\n1067#1:1688,2\n1067#1:1690\n1067#1:1693\n1067#1:1694,6\n1067#1:1700\n863#1:1633\n863#1:1637\n1067#1:1683\n1067#1:1687\n906#1:1655\n906#1:1658\n1094#1:1707\n1094#1:1710\n979#1:1660\n1058#1:1665,4\n1058#1:1671\n1105#1:1711\n1109#1:1712\n1159#1:1713\n1175#1:1714\n1191#1:1715\n1207#1:1716\n1223#1:1717\n1242#1:1718\n1049#1:1661\n1049#1:1664\n*E\n"})
public final class ppa<E> extends i3b<E> {

    @k1b
    public b<E> c;

    public static final class a<T> implements ListIterator<T>, hc8 {

        @dza
        public final List<T> a;
        public int b;

        public a(@dza List<T> list, int i) {
            t08.checkNotNullParameter(list, "list");
            this.a = list;
            this.b = i - 1;
        }

        @Override // java.util.ListIterator
        public void add(T t) {
            List<T> list = this.a;
            int i = this.b + 1;
            this.b = i;
            list.add(i, t);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.b < this.a.size() - 1;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.b >= 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
            List<T> list = this.a;
            int i = this.b + 1;
            this.b = i;
            return list.get(i);
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.b + 1;
        }

        @Override // java.util.ListIterator
        public T previous() {
            List<T> list = this.a;
            int i = this.b;
            this.b = i - 1;
            return list.get(i);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.b;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            this.a.remove(this.b);
            this.b--;
        }

        @Override // java.util.ListIterator
        public void set(T t) {
            this.a.set(this.b, t);
        }
    }

    public static final class b<T> implements List<T>, gc8 {

        @dza
        public final ppa<T> a;

        public b(@dza ppa<T> ppaVar) {
            t08.checkNotNullParameter(ppaVar, "objectList");
            this.a = ppaVar;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(T t) {
            return this.a.add(t);
        }

        @Override // java.util.List
        public boolean addAll(int i, @dza Collection<? extends T> collection) {
            t08.checkNotNullParameter(collection, "elements");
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
            t08.checkNotNullParameter(collection, "elements");
            return this.a.containsAll(collection);
        }

        @Override // java.util.List
        public T get(int i) {
            j3b.checkIndex(this, i);
            return this.a.get(i);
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
            return new a(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            return this.a.lastIndexOf(obj);
        }

        @Override // java.util.List
        @dza
        public ListIterator<T> listIterator() {
            return new a(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ T remove(int i) {
            return removeAt(i);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(@dza Collection<? extends Object> collection) {
            t08.checkNotNullParameter(collection, "elements");
            return this.a.removeAll(collection);
        }

        public T removeAt(int i) {
            j3b.checkIndex(this, i);
            return this.a.removeAt(i);
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(@dza Collection<? extends Object> collection) {
            t08.checkNotNullParameter(collection, "elements");
            return this.a.retainAll((Collection<? extends T>) collection);
        }

        @Override // java.util.List
        public T set(int i, T t) {
            j3b.checkIndex(this, i);
            return this.a.set(i, t);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.List
        @dza
        public List<T> subList(int i, int i2) {
            j3b.checkSubIndex(this, i, i2);
            return new c(this, i, i2);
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
            t08.checkNotNullParameter(collection, "elements");
            return this.a.addAll(collection);
        }

        @Override // java.util.List
        @dza
        public ListIterator<T> listIterator(int i) {
            return new a(this, i);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            return this.a.remove(obj);
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            t08.checkNotNullParameter(tArr, "array");
            return (T[]) n82.toArray(this, tArr);
        }
    }

    @p9f({"SMAP\nObjectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectList.kt\nandroidx/collection/MutableObjectList$SubList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1618:1\n1855#2,2:1619\n1855#2,2:1621\n*S KotlinDebug\n*F\n+ 1 ObjectList.kt\nandroidx/collection/MutableObjectList$SubList\n*L\n1395#1:1619,2\n1477#1:1621,2\n*E\n"})
    public static final class c<T> implements List<T>, gc8 {

        @dza
        public final List<T> a;
        public final int b;
        public int c;

        public c(@dza List<T> list, int i, int i2) {
            t08.checkNotNullParameter(list, "list");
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
            t08.checkNotNullParameter(collection, "elements");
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
            t08.checkNotNullParameter(collection, "elements");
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
            j3b.checkIndex(this, i);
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
            return new a(this, 0);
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
            return new a(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ T remove(int i) {
            return removeAt(i);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(@dza Collection<? extends Object> collection) {
            t08.checkNotNullParameter(collection, "elements");
            int i = this.c;
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i != this.c;
        }

        public T removeAt(int i) {
            j3b.checkIndex(this, i);
            T tRemove = this.a.remove(i + this.b);
            this.c--;
            return tRemove;
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(@dza Collection<? extends Object> collection) {
            t08.checkNotNullParameter(collection, "elements");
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
            j3b.checkIndex(this, i);
            return this.a.set(i + this.b, t);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.List
        @dza
        public List<T> subList(int i, int i2) {
            j3b.checkSubIndex(this, i, i2);
            return new c(this, i, i2);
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
            return new a(this, i);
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
            t08.checkNotNullParameter(tArr, "array");
            return (T[]) n82.toArray(this, tArr);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(@dza Collection<? extends T> collection) {
            t08.checkNotNullParameter(collection, "elements");
            this.a.addAll(this.c, collection);
            this.c += collection.size();
            return collection.size() > 0;
        }
    }

    public ppa() {
        this(0, 1, null);
    }

    public static /* synthetic */ void trim$default(ppa ppaVar, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = ppaVar.b;
        }
        ppaVar.trim(i);
    }

    public final boolean add(E e) {
        ensureCapacity(this.b + 1);
        Object[] objArr = this.a;
        int i = this.b;
        objArr[i] = e;
        this.b = i + 1;
        return true;
    }

    public final boolean addAll(@nu7(from = 0) int i, @dza E[] eArr) {
        int i2;
        t08.checkNotNullParameter(eArr, "elements");
        if (i < 0 || i > (i2 = this.b)) {
            throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.b);
        }
        if (eArr.length == 0) {
            return false;
        }
        ensureCapacity(i2 + eArr.length);
        Object[] objArr = this.a;
        int i3 = this.b;
        if (i != i3) {
            q70.copyInto(objArr, objArr, eArr.length + i, i, i3);
        }
        q70.copyInto$default(eArr, objArr, i, 0, 0, 12, (Object) null);
        this.b += eArr.length;
        return true;
    }

    @Override // defpackage.i3b
    @dza
    public List<E> asList() {
        return asMutableList();
    }

    @dza
    public final List<E> asMutableList() {
        b<E> bVar = this.c;
        if (bVar != null) {
            return bVar;
        }
        b<E> bVar2 = new b<>(this);
        this.c = bVar2;
        return bVar2;
    }

    public final void clear() {
        q70.fill(this.a, (Object) null, 0, this.b);
        this.b = 0;
    }

    public final void ensureCapacity(int i) {
        Object[] objArr = this.a;
        if (objArr.length < i) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i, (objArr.length * 3) / 2));
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.a = objArrCopyOf;
        }
    }

    public final int getCapacity() {
        return this.a.length;
    }

    public final void minusAssign(E e) {
        remove(e);
    }

    public final void plusAssign(@dza i3b<E> i3bVar) {
        t08.checkNotNullParameter(i3bVar, "elements");
        if (i3bVar.isEmpty()) {
            return;
        }
        ensureCapacity(this.b + i3bVar.b);
        q70.copyInto(i3bVar.a, this.a, this.b, 0, i3bVar.b);
        this.b += i3bVar.b;
    }

    public final boolean remove(E e) {
        int iIndexOf = indexOf(e);
        if (iIndexOf < 0) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    public final boolean removeAll(@dza E[] eArr) {
        t08.checkNotNullParameter(eArr, "elements");
        int i = this.b;
        for (E e : eArr) {
            remove(e);
        }
        return i != this.b;
    }

    public final E removeAt(@nu7(from = 0) int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.b)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Index ");
            sb.append(i);
            sb.append(" must be in 0..");
            sb.append(this.b - 1);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        Object[] objArr = this.a;
        E e = (E) objArr[i];
        if (i != i2 - 1) {
            q70.copyInto(objArr, objArr, i, i + 1, i2);
        }
        int i3 = this.b - 1;
        this.b = i3;
        objArr[i3] = null;
        return e;
    }

    public final void removeIf(@dza gm6<? super E, Boolean> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "predicate");
        int i = this.b;
        Object[] objArr = this.a;
        int i2 = 0;
        lu7 lu7VarUntil = y6d.until(0, i);
        int first = lu7VarUntil.getFirst();
        int last = lu7VarUntil.getLast();
        if (first <= last) {
            while (true) {
                objArr[first - i2] = objArr[first];
                if (gm6Var.invoke(objArr[first]).booleanValue()) {
                    i2++;
                }
                if (first == last) {
                    break;
                } else {
                    first++;
                }
            }
        }
        q70.fill(objArr, (Object) null, i - i2, i);
        this.b -= i2;
    }

    public final void removeRange(@nu7(from = 0) int i, @nu7(from = 0) int i2) {
        int i3;
        if (i < 0 || i > (i3 = this.b) || i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException("Start (" + i + ") and end (" + i2 + ") must be in 0.." + this.b);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("Start (" + i + ") is more than end (" + i2 + ')');
        }
        if (i2 != i) {
            if (i2 < i3) {
                Object[] objArr = this.a;
                q70.copyInto(objArr, objArr, i, i2, i3);
            }
            int i4 = this.b;
            int i5 = i4 - (i2 - i);
            q70.fill(this.a, (Object) null, i5, i4);
            this.b = i5;
        }
    }

    public final boolean retainAll(@dza E[] eArr) {
        t08.checkNotNullParameter(eArr, "elements");
        int i = this.b;
        Object[] objArr = this.a;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (a80.indexOf(eArr, objArr[i2]) < 0) {
                removeAt(i2);
            }
        }
        return i != this.b;
    }

    public final E set(@nu7(from = 0) int i, E e) {
        if (i >= 0 && i < this.b) {
            Object[] objArr = this.a;
            E e2 = (E) objArr[i];
            objArr[i] = e;
            return e2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("set index ");
        sb.append(i);
        sb.append(" must be between 0 .. ");
        sb.append(this.b - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final void trim(int i) {
        int iMax = Math.max(i, this.b);
        Object[] objArr = this.a;
        if (objArr.length > iMax) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, iMax);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.a = objArrCopyOf;
        }
    }

    public /* synthetic */ ppa(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 16 : i);
    }

    public final void minusAssign(@dza List<? extends E> list) {
        t08.checkNotNullParameter(list, "elements");
        int size = list.size();
        for (int i = 0; i < size; i++) {
            remove(list.get(i));
        }
    }

    public ppa(int i) {
        super(i, null);
    }

    public final void add(@nu7(from = 0) int i, E e) {
        int i2;
        if (i >= 0 && i <= (i2 = this.b)) {
            ensureCapacity(i2 + 1);
            Object[] objArr = this.a;
            int i3 = this.b;
            if (i != i3) {
                q70.copyInto(objArr, objArr, i + 1, i, i3);
            }
            objArr[i] = e;
            this.b++;
            return;
        }
        throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.b);
    }

    public final void minusAssign(@dza E[] eArr) {
        t08.checkNotNullParameter(eArr, "elements");
        for (E e : eArr) {
            remove(e);
        }
    }

    public final boolean removeAll(@dza i3b<E> i3bVar) {
        t08.checkNotNullParameter(i3bVar, "elements");
        int i = this.b;
        minusAssign((i3b) i3bVar);
        return i != this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void minusAssign(@dza i3b<E> i3bVar) {
        t08.checkNotNullParameter(i3bVar, "elements");
        Object[] objArr = i3bVar.a;
        int i = i3bVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            remove(objArr[i2]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean retainAll(@dza i3b<E> i3bVar) {
        t08.checkNotNullParameter(i3bVar, "elements");
        int i = this.b;
        Object[] objArr = this.a;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!i3bVar.contains(objArr[i2])) {
                removeAt(i2);
            }
        }
        return i != this.b;
    }

    public final boolean removeAll(@dza o5e<E> o5eVar) {
        t08.checkNotNullParameter(o5eVar, "elements");
        int i = this.b;
        minusAssign((o5e) o5eVar);
        return i != this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void plusAssign(@dza o5e<E> o5eVar) {
        t08.checkNotNullParameter(o5eVar, "elements");
        if (o5eVar.isEmpty()) {
            return;
        }
        ensureCapacity(this.b + o5eVar.getSize());
        Object[] objArr = o5eVar.b;
        long[] jArr = o5eVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        add(objArr[(i << 3) + i3]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final boolean addAll(@nu7(from = 0) int i, @dza Collection<? extends E> collection) {
        t08.checkNotNullParameter(collection, "elements");
        if (i >= 0 && i <= this.b) {
            int i2 = 0;
            if (collection.isEmpty()) {
                return false;
            }
            ensureCapacity(this.b + collection.size());
            Object[] objArr = this.a;
            if (i != this.b) {
                q70.copyInto(objArr, objArr, collection.size() + i, i, this.b);
            }
            for (Object obj : collection) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    t82.throwIndexOverflow();
                }
                objArr[i2 + i] = obj;
                i2 = i3;
            }
            this.b += collection.size();
            return true;
        }
        throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void minusAssign(@dza o5e<E> o5eVar) {
        t08.checkNotNullParameter(o5eVar, "elements");
        Object[] objArr = o5eVar.b;
        long[] jArr = o5eVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        remove(objArr[(i << 3) + i3]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final boolean removeAll(@dza List<? extends E> list) {
        t08.checkNotNullParameter(list, "elements");
        int i = this.b;
        minusAssign((List) list);
        return i != this.b;
    }

    public final boolean retainAll(@dza Collection<? extends E> collection) {
        t08.checkNotNullParameter(collection, "elements");
        int i = this.b;
        Object[] objArr = this.a;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(objArr[i2])) {
                removeAt(i2);
            }
        }
        return i != this.b;
    }

    public final boolean removeAll(@dza Iterable<? extends E> iterable) {
        t08.checkNotNullParameter(iterable, "elements");
        int i = this.b;
        minusAssign((Iterable) iterable);
        return i != this.b;
    }

    public final void minusAssign(@dza Iterable<? extends E> iterable) {
        t08.checkNotNullParameter(iterable, "elements");
        Iterator<? extends E> it = iterable.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    public final void plusAssign(@dza E[] eArr) {
        t08.checkNotNullParameter(eArr, "elements");
        if (eArr.length == 0) {
            return;
        }
        ensureCapacity(this.b + eArr.length);
        q70.copyInto$default(eArr, this.a, this.b, 0, 0, 12, (Object) null);
        this.b += eArr.length;
    }

    public final boolean removeAll(@dza yfe<? extends E> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "elements");
        int i = this.b;
        minusAssign((yfe) yfeVar);
        return i != this.b;
    }

    public final void minusAssign(@dza yfe<? extends E> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "elements");
        Iterator<? extends E> it = yfeVar.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    public final boolean retainAll(@dza Iterable<? extends E> iterable) {
        t08.checkNotNullParameter(iterable, "elements");
        int i = this.b;
        Object[] objArr = this.a;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!d92.contains(iterable, objArr[i2])) {
                removeAt(i2);
            }
        }
        return i != this.b;
    }

    public final void plusAssign(@dza List<? extends E> list) {
        t08.checkNotNullParameter(list, "elements");
        if (list.isEmpty()) {
            return;
        }
        int i = this.b;
        ensureCapacity(list.size() + i);
        Object[] objArr = this.a;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i2 + i] = list.get(i2);
        }
        this.b += list.size();
    }

    public final boolean addAll(@nu7(from = 0) int i, @dza i3b<E> i3bVar) {
        t08.checkNotNullParameter(i3bVar, "elements");
        if (i >= 0 && i <= this.b) {
            if (i3bVar.isEmpty()) {
                return false;
            }
            ensureCapacity(this.b + i3bVar.b);
            Object[] objArr = this.a;
            int i2 = this.b;
            if (i != i2) {
                q70.copyInto(objArr, objArr, i3bVar.b + i, i, i2);
            }
            q70.copyInto(i3bVar.a, objArr, i, 0, i3bVar.b);
            this.b += i3bVar.b;
            return true;
        }
        throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.b);
    }

    public final boolean retainAll(@dza yfe<? extends E> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "elements");
        int i = this.b;
        Object[] objArr = this.a;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!xge.contains(yfeVar, objArr[i2])) {
                removeAt(i2);
            }
        }
        return i != this.b;
    }

    public final void plusAssign(E e) {
        add(e);
    }

    public final void plusAssign(@dza Iterable<? extends E> iterable) {
        t08.checkNotNullParameter(iterable, "elements");
        Iterator<? extends E> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public final void plusAssign(@dza yfe<? extends E> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "elements");
        Iterator<? extends E> it = yfeVar.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public final boolean addAll(@dza i3b<E> i3bVar) {
        t08.checkNotNullParameter(i3bVar, "elements");
        int i = this.b;
        plusAssign((i3b) i3bVar);
        return i != this.b;
    }

    public final boolean addAll(@dza o5e<E> o5eVar) {
        t08.checkNotNullParameter(o5eVar, "elements");
        int i = this.b;
        plusAssign((o5e) o5eVar);
        return i != this.b;
    }

    public final boolean addAll(@dza E[] eArr) {
        t08.checkNotNullParameter(eArr, "elements");
        int i = this.b;
        plusAssign((Object[]) eArr);
        return i != this.b;
    }

    public final boolean addAll(@dza List<? extends E> list) {
        t08.checkNotNullParameter(list, "elements");
        int i = this.b;
        plusAssign((List) list);
        return i != this.b;
    }

    public final boolean addAll(@dza Iterable<? extends E> iterable) {
        t08.checkNotNullParameter(iterable, "elements");
        int i = this.b;
        plusAssign((Iterable) iterable);
        return i != this.b;
    }

    public final boolean addAll(@dza yfe<? extends E> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "elements");
        int i = this.b;
        plusAssign((yfe) yfeVar);
        return i != this.b;
    }
}
