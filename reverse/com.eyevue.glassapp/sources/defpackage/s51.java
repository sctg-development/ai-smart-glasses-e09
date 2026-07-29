package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class s51<T> implements Iterable<T> {
    public final ww5<T> a;
    public final T b;

    public static final class a<T> extends ft3<T> {
        public volatile Object b;

        /* JADX INFO: renamed from: s51$a$a, reason: collision with other inner class name */
        public final class C0637a implements Iterator<T> {
            public Object a;

            public C0637a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                Object obj = a.this.b;
                this.a = obj;
                return !j0b.isComplete(obj);
            }

            @Override // java.util.Iterator
            public T next() {
                try {
                    if (this.a == null) {
                        this.a = a.this.b;
                    }
                    if (j0b.isComplete(this.a)) {
                        throw new NoSuchElementException();
                    }
                    if (j0b.isError(this.a)) {
                        throw az4.wrapOrThrow(j0b.getError(this.a));
                    }
                    T t = (T) j0b.getValue(this.a);
                    this.a = null;
                    return t;
                } catch (Throwable th) {
                    this.a = null;
                    throw th;
                }
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }

        public a(T t) {
            this.b = j0b.next(t);
        }

        public a<T>.C0637a getIterable() {
            return new C0637a();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.b = j0b.complete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.b = j0b.error(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.b = j0b.next(t);
        }
    }

    public s51(ww5<T> ww5Var, T t) {
        this.a = ww5Var;
        this.b = t;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a(this.b);
        this.a.subscribe((v76) aVar);
        return aVar.getIterable();
    }
}
