package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class k61<T> implements Iterable<T> {
    public final eeb<T> a;
    public final T b;

    public static final class a<T> extends ir3<T> {
        public volatile Object b;

        /* JADX INFO: renamed from: k61$a$a, reason: collision with other inner class name */
        public final class C0463a implements Iterator<T> {
            public Object a;

            public C0463a() {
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

        public a<T>.C0463a getIterable() {
            return new C0463a();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.b = j0b.complete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.b = j0b.error(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.b = j0b.next(t);
        }
    }

    public k61(eeb<T> eebVar, T t) {
        this.a = eebVar;
        this.b = t;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a(this.b);
        this.a.subscribe(aVar);
        return aVar.getIterable();
    }
}
