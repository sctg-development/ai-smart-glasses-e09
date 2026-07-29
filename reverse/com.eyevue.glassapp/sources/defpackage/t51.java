package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class t51<T> implements Iterable<T> {
    public final vw5<T> a;
    public final T b;

    public static final class a<T> extends gt3<T> {
        public volatile Object b;

        /* JADX INFO: renamed from: t51$a$a, reason: collision with other inner class name */
        public final class C0683a implements Iterator<T> {
            public Object a;

            public C0683a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                Object obj = a.this.b;
                this.a = obj;
                return !k0b.isComplete(obj);
            }

            @Override // java.util.Iterator
            public T next() {
                try {
                    if (this.a == null) {
                        this.a = a.this.b;
                    }
                    if (k0b.isComplete(this.a)) {
                        throw new NoSuchElementException();
                    }
                    if (k0b.isError(this.a)) {
                        throw bz4.wrapOrThrow(k0b.getError(this.a));
                    }
                    T t = (T) k0b.getValue(this.a);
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

        public a(T value) {
            this.b = k0b.next(value);
        }

        public a<T>.C0683a getIterable() {
            return new C0683a();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.b = k0b.complete();
        }

        @Override // defpackage.oof
        public void onError(Throwable e) {
            this.b = k0b.error(e);
        }

        @Override // defpackage.oof
        public void onNext(T args) {
            this.b = k0b.next(args);
        }
    }

    public t51(vw5<T> source, T initialValue) {
        this.a = source;
        this.b = initialValue;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a(this.b);
        this.a.subscribe((u76) aVar);
        return aVar.getIterable();
    }
}
