package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class l61<T> implements Iterable<T> {
    public final deb<T> a;
    public final T b;

    public static final class a<T> extends hr3<T> {
        public volatile Object b;

        /* JADX INFO: renamed from: l61$a$a, reason: collision with other inner class name */
        public final class C0497a implements Iterator<T> {
            public Object a;

            public C0497a() {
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

        public a<T>.C0497a getIterable() {
            return new C0497a();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.b = k0b.complete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            this.b = k0b.error(e);
        }

        @Override // defpackage.wgb
        public void onNext(T args) {
            this.b = k0b.next(args);
        }
    }

    public l61(deb<T> source, T initialValue) {
        this.a = source;
        this.b = initialValue;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a(this.b);
        this.a.subscribe(aVar);
        return aVar.getIterable();
    }
}
