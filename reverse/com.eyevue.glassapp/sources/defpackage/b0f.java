package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class b0f<T, R> extends gr9<R> {
    public final o2f<? extends T> a;
    public final fm6<? super T, ? extends ow9<? extends R>> b;

    public static final class a<R> implements zv9<R> {
        public final AtomicReference<p84> a;
        public final zv9<? super R> b;

        public a(AtomicReference<p84> atomicReference, zv9<? super R> zv9Var) {
            this.a = atomicReference;
            this.b = zv9Var;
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
            d94.replace(this.a, p84Var);
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(R r) {
            this.b.onSuccess(r);
        }
    }

    public static final class b<T, R> extends AtomicReference<p84> implements m1f<T>, p84 {
        private static final long serialVersionUID = -5843758257109742742L;
        public final zv9<? super R> a;
        public final fm6<? super T, ? extends ow9<? extends R>> b;

        public b(zv9<? super R> zv9Var, fm6<? super T, ? extends ow9<? extends R>> fm6Var) {
            this.a = zv9Var;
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
                ow9 ow9Var = (ow9) d3b.requireNonNull(this.b.apply(t), "The mapper returned a null MaybeSource");
                if (isDisposed()) {
                    return;
                }
                ow9Var.subscribe(new a(this, this.a));
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                onError(th);
            }
        }
    }

    public b0f(o2f<? extends T> o2fVar, fm6<? super T, ? extends ow9<? extends R>> fm6Var) {
        this.b = fm6Var;
        this.a = o2fVar;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super R> zv9Var) {
        this.a.subscribe(new b(zv9Var, this.b));
    }
}
