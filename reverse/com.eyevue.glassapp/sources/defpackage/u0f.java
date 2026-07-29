package defpackage;

import io.reactivex.Observable;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class u0f {

    public enum a implements Callable<NoSuchElementException> {
        INSTANCE;

        @Override // java.util.concurrent.Callable
        public NoSuchElementException call() throws Exception {
            return new NoSuchElementException();
        }
    }

    public enum b implements fm6<o2f, p1d> {
        INSTANCE;

        @Override // defpackage.fm6
        public p1d apply(o2f o2fVar) {
            return new a3f(o2fVar);
        }
    }

    public static final class c<T> implements Iterable<ww5<T>> {
        public final Iterable<? extends o2f<? extends T>> a;

        public c(Iterable<? extends o2f<? extends T>> iterable) {
            this.a = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<ww5<T>> iterator() {
            return new d(this.a.iterator());
        }
    }

    public static final class d<T> implements Iterator<ww5<T>> {
        public final Iterator<? extends o2f<? extends T>> a;

        public d(Iterator<? extends o2f<? extends T>> it) {
            this.a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public ww5<T> next() {
            return new a3f(this.a.next());
        }
    }

    public enum e implements fm6<o2f, Observable> {
        INSTANCE;

        @Override // defpackage.fm6
        public Observable apply(o2f o2fVar) {
            return new c3f(o2fVar);
        }
    }

    private u0f() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> Callable<NoSuchElementException> emptyThrower() {
        return a.INSTANCE;
    }

    public static <T> Iterable<? extends ww5<T>> iterableToFlowable(Iterable<? extends o2f<? extends T>> iterable) {
        return new c(iterable);
    }

    public static <T> fm6<o2f<? extends T>, p1d<? extends T>> toFlowable() {
        return b.INSTANCE;
    }

    public static <T> fm6<o2f<? extends T>, Observable<? extends T>> toObservable() {
        return e.INSTANCE;
    }
}
