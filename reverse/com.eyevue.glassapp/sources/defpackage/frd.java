package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes7.dex */
public final class frd<T> extends i3<T> {

    @dza
    public final List<T> a;

    public static final class a implements ListIterator<T>, hc8 {
        public final ListIterator<T> a;
        public final /* synthetic */ frd<T> b;

        public a(frd<T> frdVar, int i) {
            this.b = frdVar;
            this.a = frdVar.a.listIterator(z82.reversePositionIndex$CollectionsKt__ReversedViewsKt(frdVar, i));
        }

        @Override // java.util.ListIterator
        public void add(T t) {
            this.a.add(t);
            this.a.previous();
        }

        public final ListIterator<T> getDelegateIterator() {
            return this.a;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.a.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
            return this.a.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return z82.reverseIteratorIndex$CollectionsKt__ReversedViewsKt(this.b, this.a.previousIndex());
        }

        @Override // java.util.ListIterator
        public T previous() {
            return this.a.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return z82.reverseIteratorIndex$CollectionsKt__ReversedViewsKt(this.b, this.a.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            this.a.remove();
        }

        @Override // java.util.ListIterator
        public void set(T t) {
            this.a.set(t);
        }
    }

    public frd(@dza List<T> list) {
        t08.checkNotNullParameter(list, "delegate");
        this.a = list;
    }

    @Override // defpackage.i3, java.util.AbstractList, java.util.List
    public void add(int i, T t) {
        this.a.add(z82.reversePositionIndex$CollectionsKt__ReversedViewsKt(this, i), t);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i) {
        return this.a.get(z82.reverseElementIndex$CollectionsKt__ReversedViewsKt(this, i));
    }

    @Override // defpackage.i3
    public int getSize() {
        return this.a.size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @dza
    public Iterator<T> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    @dza
    public ListIterator<T> listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.i3
    public T removeAt(int i) {
        return this.a.remove(z82.reverseElementIndex$CollectionsKt__ReversedViewsKt(this, i));
    }

    @Override // defpackage.i3, java.util.AbstractList, java.util.List
    public T set(int i, T t) {
        return this.a.set(z82.reverseElementIndex$CollectionsKt__ReversedViewsKt(this, i), t);
    }

    @Override // java.util.AbstractList, java.util.List
    @dza
    public ListIterator<T> listIterator(int i) {
        return new a(this, i);
    }
}
