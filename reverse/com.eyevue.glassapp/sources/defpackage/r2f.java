package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class r2f<T> extends pxe<T> {
    public final o2f<? extends T> a;
    public final d6e b;

    public static final class a<T> extends AtomicReference<p84> implements m1f<T>, p84, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        public final m1f<? super T> a;
        public final dhe b = new dhe();
        public final o2f<? extends T> c;

        public a(m1f<? super T> m1fVar, o2f<? extends T> o2fVar) {
            this.a = m1fVar;
            this.c = o2fVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
            this.b.dispose();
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
            d94.setOnce(this, p84Var);
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            this.a.onSuccess(t);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.subscribe(this);
        }
    }

    public r2f(o2f<? extends T> o2fVar, d6e d6eVar) {
        this.a = o2fVar;
        this.b = d6eVar;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        a aVar = new a(m1fVar, this.a);
        m1fVar.onSubscribe(aVar);
        aVar.b.replace(this.b.scheduleDirect(aVar));
    }
}
