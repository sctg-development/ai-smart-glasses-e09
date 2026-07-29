package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class sze<T, R> extends pxe<R> {
    public final o2f<? extends T> a;
    public final fm6<? super T, ? extends o2f<? extends R>> b;

    public static final class a<T, R> extends AtomicReference<p84> implements m1f<T>, p84 {
        private static final long serialVersionUID = 3258103020495908596L;
        public final m1f<? super R> a;
        public final fm6<? super T, ? extends o2f<? extends R>> b;

        /* JADX INFO: renamed from: sze$a$a, reason: collision with other inner class name */
        public static final class C0661a<R> implements m1f<R> {
            public final AtomicReference<p84> a;
            public final m1f<? super R> b;

            public C0661a(AtomicReference<p84> atomicReference, m1f<? super R> m1fVar) {
                this.a = atomicReference;
                this.b = m1fVar;
            }

            @Override // defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                this.b.onError(th);
            }

            @Override // defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.replace(this.a, p84Var);
            }

            @Override // defpackage.m1f
            public void onSuccess(R r) {
                this.b.onSuccess(r);
            }
        }

        public a(m1f<? super R> m1fVar, fm6<? super T, ? extends o2f<? extends R>> fm6Var) {
            this.a = m1fVar;
            this.b = fm6Var;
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
            try {
                o2f o2fVar = (o2f) d3b.requireNonNull(this.b.apply(t), "The single returned by the mapper is null");
                if (isDisposed()) {
                    return;
                }
                o2fVar.subscribe(new C0661a(this, this.a));
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public sze(o2f<? extends T> o2fVar, fm6<? super T, ? extends o2f<? extends R>> fm6Var) {
        this.b = fm6Var;
        this.a = o2fVar;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super R> m1fVar) {
        this.a.subscribe(new a(m1fVar, this.b));
    }
}
