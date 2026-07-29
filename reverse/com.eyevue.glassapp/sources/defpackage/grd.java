package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes7.dex */
public class grd<T> extends l2<T> {

    @dza
    public final List<T> a;

    public static final class a implements ListIterator<T>, cc8 {
        public final ListIterator<T> a;
        public final /* synthetic */ grd<T> b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(grd<? extends T> grdVar, int i) {
            this.b = grdVar;
            this.a = grdVar.a.listIterator(z82.reversePositionIndex$CollectionsKt__ReversedViewsKt(grdVar, i));
        }

        @Override // java.util.ListIterator
        public void add(T t) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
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
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public void set(T t) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public grd(@dza List<? extends T> list) {
        t08.checkNotNullParameter(list, "delegate");
        this.a = list;
    }

    @Override // defpackage.l2, java.util.List
    public T get(int i) {
        return this.a.get(z82.reverseElementIndex$CollectionsKt__ReversedViewsKt(this, i));
    }

    @Override // defpackage.l2, defpackage.s0
    public int getSize() {
        return this.a.size();
    }

    @Override // defpackage.l2, defpackage.s0, java.util.Collection, java.lang.Iterable, java.util.List
    @dza
    public Iterator<T> iterator() {
        return listIterator(0);
    }

    @Override // defpackage.l2, java.util.List
    @dza
    public ListIterator<T> listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.l2, java.util.List
    @dza
    public ListIterator<T> listIterator(int i) {
        return new a(this, i);
    }
}
