package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class lnh<T> extends AtomicInteger implements List<T>, RandomAccess {
    private static final long serialVersionUID = 3972397474470203923L;
    public final ArrayList<T> a;

    public lnh() {
        this.a = new ArrayList<>();
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(T e) {
        boolean zAdd = this.a.add(e);
        lazySet(this.a.size());
        return zAdd;
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(@iya Collection<? extends T> c) {
        boolean zAddAll = this.a.addAll(c);
        lazySet(this.a.size());
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.a.clear();
        lazySet(0);
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object o) {
        return this.a.contains(o);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(@iya Collection<?> c) {
        return this.a.containsAll(c);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        return obj instanceof lnh ? this.a.equals(((lnh) obj).a) : this.a.equals(obj);
    }

    @Override // java.util.List
    public T get(int index) {
        return this.a.get(index);
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object o) {
        return this.a.indexOf(o);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return get() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        return this.a.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object o) {
        return this.a.lastIndexOf(o);
    }

    @Override // java.util.List
    public ListIterator<T> listIterator() {
        return this.a.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object o) {
        boolean zRemove = this.a.remove(o);
        lazySet(this.a.size());
        return zRemove;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(@iya Collection<?> c) {
        boolean zRemoveAll = this.a.removeAll(c);
        lazySet(this.a.size());
        return zRemoveAll;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(@iya Collection<?> c) {
        boolean zRetainAll = this.a.retainAll(c);
        lazySet(this.a.size());
        return zRetainAll;
    }

    @Override // java.util.List
    public T set(int index, T element) {
        return this.a.set(index, element);
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return get();
    }

    @Override // java.util.List
    public List<T> subList(int fromIndex, int toIndex) {
        return this.a.subList(fromIndex, toIndex);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.a.toArray();
    }

    @Override // java.util.concurrent.atomic.AtomicInteger
    public String toString() {
        return this.a.toString();
    }

    @Override // java.util.List
    public ListIterator<T> listIterator(int index) {
        return this.a.listIterator(index);
    }

    @Override // java.util.List, java.util.Collection
    public <E> E[] toArray(@iya E[] eArr) {
        return (E[]) this.a.toArray(eArr);
    }

    public lnh(int initialCapacity) {
        this.a = new ArrayList<>(initialCapacity);
    }

    @Override // java.util.List
    public void add(int index, T element) {
        this.a.add(index, element);
        lazySet(this.a.size());
    }

    @Override // java.util.List
    public boolean addAll(int index, @iya Collection<? extends T> c) {
        boolean zAddAll = this.a.addAll(index, c);
        lazySet(this.a.size());
        return zAddAll;
    }

    @Override // java.util.List
    public T remove(int index) {
        T tRemove = this.a.remove(index);
        lazySet(this.a.size());
        return tRemove;
    }
}
