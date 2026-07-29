package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ft9<T> extends pxe<Boolean> {
    public final ow9<? extends T> a;
    public final ow9<? extends T> b;
    public final iz0<? super T, ? super T> c;

    public static final class a<T> extends AtomicInteger implements p84 {
        public final m1f<? super Boolean> a;
        public final b<T> b;
        public final b<T> c;
        public final iz0<? super T, ? super T> d;

        public a(m1f<? super Boolean> m1fVar, iz0<? super T, ? super T> iz0Var) {
            super(2);
            this.a = m1fVar;
            this.d = iz0Var;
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
                    ez4.throwIfFatal(th);
                    this.a.onError(th);
                }
            }
        }

        public void b(b<T> bVar, Throwable th) {
            if (getAndSet(0) <= 0) {
                exd.onError(th);
                return;
            }
            b<T> bVar2 = this.b;
            if (bVar == bVar2) {
                this.c.dispose();
            } else {
                bVar2.dispose();
            }
            this.a.onError(th);
        }

        public void c(ow9<? extends T> ow9Var, ow9<? extends T> ow9Var2) {
            ow9Var.subscribe(this.b);
            ow9Var2.subscribe(this.c);
        }

        @Override // defpackage.p84
        public void dispose() {
            this.b.dispose();
            this.c.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(this.b.get());
        }
    }

    public static final class b<T> extends AtomicReference<p84> implements zv9<T> {
        private static final long serialVersionUID = -3031974433025990931L;
        public final a<T> a;
        public Object b;

        public b(a<T> aVar) {
            this.a = aVar;
        }

        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.a();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.b(this, th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            this.b = t;
            this.a.a();
        }
    }

    public ft9(ow9<? extends T> ow9Var, ow9<? extends T> ow9Var2, iz0<? super T, ? super T> iz0Var) {
        this.a = ow9Var;
        this.b = ow9Var2;
        this.c = iz0Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super Boolean> m1fVar) {
        a aVar = new a(m1fVar, this.c);
        m1fVar.onSubscribe(aVar);
        aVar.c(this.a, this.b);
    }
}
