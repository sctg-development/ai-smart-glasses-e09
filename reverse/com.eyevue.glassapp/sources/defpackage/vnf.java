package defpackage;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSnapshotStateList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateList.kt\nandroidx/compose/runtime/snapshots/SubList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n*L\n1#1,496:1\n1726#2,3:497\n1855#2,2:500\n33#3,7:502\n*S KotlinDebug\n*F\n+ 1 SnapshotStateList.kt\nandroidx/compose/runtime/snapshots/SubList\n*L\n348#1:497,3\n357#1:500,2\n483#1:502,7\n*E\n"})
public final class vnf<T> implements List<T>, gc8 {

    @dza
    public final p7f<T> a;
    public final int b;
    public int c;
    public int d;

    public static final class a implements ListIterator<T>, hc8 {
        public final /* synthetic */ gdd.f a;
        public final /* synthetic */ vnf<T> b;

        public a(gdd.f fVar, vnf<T> vnfVar) {
            this.a = fVar;
            this.b = vnfVar;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.a.a < this.b.size() - 1;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.a.a >= 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
            int i = this.a.a + 1;
            q7f.validateRange(i, this.b.size());
            this.a.a = i;
            return this.b.get(i);
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.a.a + 1;
        }

        @Override // java.util.ListIterator
        public T previous() {
            int i = this.a.a;
            q7f.validateRange(i, this.b.size());
            this.a.a = i - 1;
            return this.b.get(i);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.a.a;
        }

        @Override // java.util.ListIterator
        @dza
        public Void add(T t) {
            q7f.modificationError();
            throw new bg8();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        @dza
        public Void remove() {
            q7f.modificationError();
            throw new bg8();
        }

        @Override // java.util.ListIterator
        @dza
        public Void set(T t) {
            q7f.modificationError();
            throw new bg8();
        }
    }

    public vnf(@dza p7f<T> p7fVar, int i, int i2) {
        this.a = p7fVar;
        this.b = i;
        this.c = p7fVar.getStructure$runtime_release();
        this.d = i2 - i;
    }

    private final void validateModification() {
        if (this.a.getStructure$runtime_release() != this.c) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(T t) {
        validateModification();
        this.a.add(this.b + size(), t);
        this.d = size() + 1;
        this.c = this.a.getStructure$runtime_release();
        return true;
    }

    @Override // java.util.List
    public boolean addAll(int i, @dza Collection<? extends T> collection) {
        validateModification();
        boolean zAddAll = this.a.addAll(i + this.b, collection);
        if (zAddAll) {
            this.d = size() + collection.size();
            this.c = this.a.getStructure$runtime_release();
        }
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        if (size() > 0) {
            validateModification();
            p7f<T> p7fVar = this.a;
            int i = this.b;
            p7fVar.removeRange(i, size() + i);
            this.d = 0;
            this.c = this.a.getStructure$runtime_release();
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(@dza Collection<? extends Object> collection) {
        Collection<? extends Object> collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public T get(int i) {
        validateModification();
        q7f.validateRange(i, size());
        return this.a.get(this.b + i);
    }

    @dza
    public final p7f<T> getParentList() {
        return this.a;
    }

    public int getSize() {
        return this.d;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        validateModification();
        int i = this.b;
        Iterator<Integer> it = y6d.until(i, size() + i).iterator();
        while (it.hasNext()) {
            int iNextInt = ((ut7) it).nextInt();
            if (t08.areEqual(obj, this.a.get(iNextInt))) {
                return iNextInt - this.b;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @dza
    public Iterator<T> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        validateModification();
        int size = this.b + size();
        do {
            size--;
            if (size < this.b) {
                return -1;
            }
        } while (!t08.areEqual(obj, this.a.get(size)));
        return size - this.b;
    }

    @Override // java.util.List
    @dza
    public ListIterator<T> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final /* bridge */ T remove(int i) {
        return removeAt(i);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(@dza Collection<? extends Object> collection) {
        Iterator<? extends Object> it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    public T removeAt(int i) {
        validateModification();
        T tRemove = this.a.remove(this.b + i);
        this.d = size() - 1;
        this.c = this.a.getStructure$runtime_release();
        return tRemove;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(@dza Collection<? extends Object> collection) {
        validateModification();
        p7f<T> p7fVar = this.a;
        int i = this.b;
        int iRetainAllInRange$runtime_release = p7fVar.retainAllInRange$runtime_release(collection, i, size() + i);
        if (iRetainAllInRange$runtime_release > 0) {
            this.c = this.a.getStructure$runtime_release();
            this.d = size() - iRetainAllInRange$runtime_release;
        }
        return iRetainAllInRange$runtime_release > 0;
    }

    @Override // java.util.List
    public T set(int i, T t) {
        q7f.validateRange(i, size());
        validateModification();
        T t2 = this.a.set(i + this.b, t);
        this.c = this.a.getStructure$runtime_release();
        return t2;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.List
    @dza
    public List<T> subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= size())) {
            gqc.throwIllegalArgumentException("fromIndex or toIndex are out of bounds");
        }
        validateModification();
        p7f<T> p7fVar = this.a;
        int i3 = this.b;
        return new vnf(p7fVar, i + i3, i2 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return n82.toArray(this);
    }

    @Override // java.util.List
    @dza
    public ListIterator<T> listIterator(int i) {
        validateModification();
        gdd.f fVar = new gdd.f();
        fVar.a = i - 1;
        return new a(fVar, this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) n82.toArray(this, tArr);
    }

    @Override // java.util.List
    public void add(int i, T t) {
        validateModification();
        this.a.add(this.b + i, t);
        this.d = size() + 1;
        this.c = this.a.getStructure$runtime_release();
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(@dza Collection<? extends T> collection) {
        return addAll(size(), collection);
    }
}
