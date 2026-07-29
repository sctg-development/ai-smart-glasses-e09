package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class v0f {

    public enum a implements sqf<NoSuchElementException> {
        INSTANCE;

        @Override // defpackage.sqf
        public NoSuchElementException get() {
            return new NoSuchElementException();
        }
    }

    public enum b implements im6<n2f, p1d> {
        INSTANCE;

        @Override // defpackage.im6
        public p1d apply(n2f v) {
            return new b3f(v);
        }
    }

    public static final class c<T> implements Iterable<vw5<T>> {
        public final Iterable<? extends n2f<? extends T>> a;

        public c(Iterable<? extends n2f<? extends T>> sources) {
            this.a = sources;
        }

        @Override // java.lang.Iterable
        public Iterator<vw5<T>> iterator() {
            return new d(this.a.iterator());
        }
    }

    public static final class d<T> implements Iterator<vw5<T>> {
        public final Iterator<? extends n2f<? extends T>> a;

        public d(Iterator<? extends n2f<? extends T>> sit) {
            this.a = sit;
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
        public vw5<T> next() {
            return new b3f(this.a.next());
        }
    }

    private v0f() {
        throw new IllegalStateException("No instances!");
    }

    public static sqf<NoSuchElementException> emptyThrower() {
        return a.INSTANCE;
    }

    public static <T> Iterable<? extends vw5<T>> iterableToFlowable(final Iterable<? extends n2f<? extends T>> sources) {
        return new c(sources);
    }

    public static <T> im6<n2f<? extends T>, p1d<? extends T>> toFlowable() {
        return b.INSTANCE;
    }
}
