package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ux9<T> extends c3<T, T> {
    public final d6e b;

    public static final class a<T> extends AtomicReference<p84> implements zv9<T>, p84, Runnable {
        private static final long serialVersionUID = 3256698449646456986L;
        public final zv9<? super T> a;
        public final d6e b;
        public p84 c;

        public a(zv9<? super T> zv9Var, d6e d6eVar) {
            this.a = zv9Var;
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

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this, p84Var)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            this.a.onSuccess(t);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.dispose();
        }
    }

    public ux9(ow9<T> ow9Var, d6e d6eVar) {
        super(ow9Var);
        this.b = d6eVar;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var, this.b));
    }
}
