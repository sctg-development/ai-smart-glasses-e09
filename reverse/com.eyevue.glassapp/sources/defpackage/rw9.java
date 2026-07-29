package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class rw9<T> extends c3<T, T> {
    public final d6e b;

    public static final class a<T> extends AtomicReference<p84> implements zv9<T>, p84 {
        private static final long serialVersionUID = 8571289934935992137L;
        public final dhe a = new dhe();
        public final zv9<? super T> b;

        public a(zv9<? super T> zv9Var) {
            this.b = zv9Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
            this.a.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.b.onComplete();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.b.onError(th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            this.b.onSuccess(t);
        }
    }

    public static final class b<T> implements Runnable {
        public final zv9<? super T> a;
        public final ow9<T> b;

        public b(zv9<? super T> zv9Var, ow9<T> ow9Var) {
            this.a = zv9Var;
            this.b = ow9Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.subscribe(this.a);
        }
    }

    public rw9(ow9<T> ow9Var, d6e d6eVar) {
        super(ow9Var);
        this.b = d6eVar;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        a aVar = new a(zv9Var);
        zv9Var.onSubscribe(aVar);
        aVar.a.replace(this.b.scheduleDirect(new b(aVar, this.a)));
    }
}
