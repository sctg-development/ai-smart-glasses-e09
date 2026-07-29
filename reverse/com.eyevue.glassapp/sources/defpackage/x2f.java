package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class x2f<T> extends oxe<T> {
    public final n2f<T> a;
    public final long b;
    public final TimeUnit c;
    public final e6e d;
    public final n2f<? extends T> e;

    public static final class a<T> extends AtomicReference<o84> implements l1f<T>, Runnable, o84 {
        private static final long serialVersionUID = 37497744973048446L;
        public final l1f<? super T> a;
        public final AtomicReference<o84> b = new AtomicReference<>();
        public final C0767a<T> c;
        public n2f<? extends T> d;
        public final long e;
        public final TimeUnit f;

        /* JADX INFO: renamed from: x2f$a$a, reason: collision with other inner class name */
        public static final class C0767a<T> extends AtomicReference<o84> implements l1f<T> {
            private static final long serialVersionUID = 2071387740092105509L;
            public final l1f<? super T> a;

            public C0767a(l1f<? super T> downstream) {
                this.a = downstream;
            }

            @Override // defpackage.l1f
            public void onError(Throwable e) {
                this.a.onError(e);
            }

            @Override // defpackage.l1f
            public void onSubscribe(o84 d) {
                c94.setOnce(this, d);
            }

            @Override // defpackage.l1f
            public void onSuccess(T t) {
                this.a.onSuccess(t);
            }
        }

        public a(l1f<? super T> actual, n2f<? extends T> other, long timeout, TimeUnit unit) {
            this.a = actual;
            this.d = other;
            this.e = timeout;
            this.f = unit;
            if (other != null) {
                this.c = new C0767a<>(actual);
            } else {
                this.c = null;
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
            c94.dispose(this.b);
            C0767a<T> c0767a = this.c;
            if (c0767a != null) {
                c94.dispose(c0767a);
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            o84 o84Var = get();
            c94 c94Var = c94.DISPOSED;
            if (o84Var == c94Var || !compareAndSet(o84Var, c94Var)) {
                dxd.onError(e);
            } else {
                c94.dispose(this.b);
                this.a.onError(e);
            }
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }

        @Override // defpackage.l1f
        public void onSuccess(T t) {
            o84 o84Var = get();
            c94 c94Var = c94.DISPOSED;
            if (o84Var == c94Var || !compareAndSet(o84Var, c94Var)) {
                return;
            }
            c94.dispose(this.b);
            this.a.onSuccess(t);
        }

        @Override // java.lang.Runnable
        public void run() {
            o84 o84Var = get();
            c94 c94Var = c94.DISPOSED;
            if (o84Var == c94Var || !compareAndSet(o84Var, c94Var)) {
                return;
            }
            if (o84Var != null) {
                o84Var.dispose();
            }
            n2f<? extends T> n2fVar = this.d;
            if (n2fVar == null) {
                this.a.onError(new TimeoutException(bz4.timeoutMessage(this.e, this.f)));
            } else {
                this.d = null;
                n2fVar.subscribe(this.c);
            }
        }
    }

    public x2f(n2f<T> source, long timeout, TimeUnit unit, e6e scheduler, n2f<? extends T> other) {
        this.a = source;
        this.b = timeout;
        this.c = unit;
        this.d = scheduler;
        this.e = other;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super T> observer) {
        a aVar = new a(observer, this.e, this.b, this.c);
        observer.onSubscribe(aVar);
        c94.replace(aVar.b, this.d.scheduleDirect(aVar, this.b, this.c));
        this.a.subscribe(aVar);
    }
}
