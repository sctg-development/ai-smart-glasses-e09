package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class g3f<T> extends pxe<T> {
    public final o2f<T> a;
    public final d6e b;

    public static final class a<T> extends AtomicReference<p84> implements m1f<T>, p84, Runnable {
        private static final long serialVersionUID = 3256698449646456986L;
        public final m1f<? super T> a;
        public final d6e b;
        public p84 c;

        public a(m1f<? super T> m1fVar, d6e d6eVar) {
            this.a = m1fVar;
            this.b = d6eVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94 d94Var = d94.DISPOSED;
            p84 andSet = getAndSet(d94Var);
            if (andSet != d94Var) {
                this.c = andSet;
                this.b.scheduleDirect(this);
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this, p84Var)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            this.a.onSuccess(t);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.dispose();
        }
    }

    public g3f(o2f<T> o2fVar, d6e d6eVar) {
        this.a = o2fVar;
        this.b = d6eVar;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe(new a(m1fVar, this.b));
    }
}
