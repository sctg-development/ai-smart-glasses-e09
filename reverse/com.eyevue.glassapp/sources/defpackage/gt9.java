package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class gt9<T> extends oxe<Boolean> {
    public final nw9<? extends T> a;
    public final nw9<? extends T> b;
    public final hz0<? super T, ? super T> c;

    public static final class a<T> extends AtomicInteger implements o84 {
        public final l1f<? super Boolean> a;
        public final b<T> b;
        public final b<T> c;
        public final hz0<? super T, ? super T> d;

        public a(l1f<? super Boolean> actual, hz0<? super T, ? super T> isEqual) {
            super(2);
            this.a = actual;
            this.d = isEqual;
            this.b = new b<>(this);
            this.c = new b<>(this);
        }

        public void a() {
            if (decrementAndGet() == 0) {
                Object obj = this.b.b;
                Object obj2 = this.c.b;
                if (obj == null || obj2 == null) {
                    this.a.onSuccess(Boolean.valueOf(obj == null && obj2 == null));
                    return;
                }
                try {
                    this.a.onSuccess(Boolean.valueOf(this.d.test(obj, obj2)));
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.a.onError(th);
                }
            }
        }

        public void b(b<T> sender, Throwable ex) {
            if (getAndSet(0) <= 0) {
                dxd.onError(ex);
                return;
            }
            b<T> bVar = this.b;
            if (sender == bVar) {
                this.c.dispose();
            } else {
                bVar.dispose();
            }
            this.a.onError(ex);
        }

        public void c(nw9<? extends T> source1, nw9<? extends T> source2) {
            source1.subscribe(this.b);
            source2.subscribe(this.c);
        }

        @Override // defpackage.o84
        public void dispose() {
            this.b.dispose();
            this.c.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(this.b.get());
        }
    }

    public static final class b<T> extends AtomicReference<o84> implements yv9<T> {
        private static final long serialVersionUID = -3031974433025990931L;
        public final a<T> a;
        public Object b;

        public b(a<T> parent) {
            this.a = parent;
        }

        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.a.a();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.a.b(this, e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.b = value;
            this.a.a();
        }
    }

    public gt9(nw9<? extends T> source1, nw9<? extends T> source2, hz0<? super T, ? super T> isEqual) {
        this.a = source1;
        this.b = source2;
        this.c = isEqual;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super Boolean> observer) {
        a aVar = new a(observer, this.c);
        observer.onSubscribe(aVar);
        aVar.c(this.a, this.b);
    }
}
