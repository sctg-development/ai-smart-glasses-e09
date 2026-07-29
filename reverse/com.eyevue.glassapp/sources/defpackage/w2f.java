package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class w2f<T> extends pxe<T> {
    public final o2f<T> a;
    public final long b;
    public final TimeUnit c;
    public final d6e d;
    public final o2f<? extends T> e;

    public static final class a<T> extends AtomicReference<p84> implements m1f<T>, Runnable, p84 {
        private static final long serialVersionUID = 37497744973048446L;
        public final m1f<? super T> a;
        public final AtomicReference<p84> b = new AtomicReference<>();
        public final C0753a<T> c;
        public o2f<? extends T> d;
        public final long e;
        public final TimeUnit f;

        /* JADX INFO: renamed from: w2f$a$a, reason: collision with other inner class name */
        public static final class C0753a<T> extends AtomicReference<p84> implements m1f<T> {
            private static final long serialVersionUID = 2071387740092105509L;
            public final m1f<? super T> a;

            public C0753a(m1f<? super T> m1fVar) {
                this.a = m1fVar;
            }

            @Override // defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                this.a.onError(th);
            }

            @Override // defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(this, p84Var);
            }

            @Override // defpackage.m1f
            public void onSuccess(T t) {
                this.a.onSuccess(t);
            }
        }

        public a(m1f<? super T> m1fVar, o2f<? extends T> o2fVar, long j, TimeUnit timeUnit) {
            this.a = m1fVar;
            this.d = o2fVar;
            this.e = j;
            this.f = timeUnit;
            if (o2fVar != null) {
                this.c = new C0753a<>(m1fVar);
            } else {
                this.c = null;
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
            d94.dispose(this.b);
            C0753a<T> c0753a = this.c;
            if (c0753a != null) {
                d94.dispose(c0753a);
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            p84 p84Var = get();
            d94 d94Var = d94.DISPOSED;
            if (p84Var == d94Var || !compareAndSet(p84Var, d94Var)) {
                exd.onError(th);
            } else {
                d94.dispose(this.b);
                this.a.onError(th);
            }
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            p84 p84Var = get();
            d94 d94Var = d94.DISPOSED;
            if (p84Var == d94Var || !compareAndSet(p84Var, d94Var)) {
                return;
            }
            d94.dispose(this.b);
            this.a.onSuccess(t);
        }

        @Override // java.lang.Runnable
        public void run() {
            p84 p84Var = get();
            d94 d94Var = d94.DISPOSED;
            if (p84Var == d94Var || !compareAndSet(p84Var, d94Var)) {
                return;
            }
            if (p84Var != null) {
                p84Var.dispose();
            }
            o2f<? extends T> o2fVar = this.d;
            if (o2fVar == null) {
                this.a.onError(new TimeoutException(az4.timeoutMessage(this.e, this.f)));
            } else {
                this.d = null;
                o2fVar.subscribe(this.c);
            }
        }
    }

    public w2f(o2f<T> o2fVar, long j, TimeUnit timeUnit, d6e d6eVar, o2f<? extends T> o2fVar2) {
        this.a = o2fVar;
        this.b = j;
        this.c = timeUnit;
        this.d = d6eVar;
        this.e = o2fVar2;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        a aVar = new a(m1fVar, this.e, this.b, this.c);
        m1fVar.onSubscribe(aVar);
        d94.replace(aVar.b, this.d.scheduleDirect(aVar, this.b, this.c));
        this.a.subscribe(aVar);
    }
}
