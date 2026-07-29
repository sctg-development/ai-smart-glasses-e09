package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class j1f<T> extends pxe<T> {
    public final o2f<T> a;
    public final d6e b;

    public static final class a<T> extends AtomicReference<p84> implements m1f<T>, p84, Runnable {
        private static final long serialVersionUID = 3528003840217436037L;
        public final m1f<? super T> a;
        public final d6e b;
        public T c;
        public Throwable d;

        public a(m1f<? super T> m1fVar, d6e d6eVar) {
            this.a = m1fVar;
            this.b = d6eVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.d = th;
            d94.replace(this, this.b.scheduleDirect(this));
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this, p84Var)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            this.c = t;
            d94.replace(this, this.b.scheduleDirect(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.d;
            if (th != null) {
                this.a.onError(th);
            } else {
                this.a.onSuccess(this.c);
            }
        }
    }

    public j1f(o2f<T> o2fVar, d6e d6eVar) {
        this.a = o2fVar;
        this.b = d6eVar;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe(new a(m1fVar, this.b));
    }
}
