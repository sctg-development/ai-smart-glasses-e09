package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ks9<T> extends gr9<T> {
    public final ow9<T> a;
    public final ai2 b;

    public static final class a<T> implements zv9<T> {
        public final AtomicReference<p84> a;
        public final zv9<? super T> b;

        public a(AtomicReference<p84> atomicReference, zv9<? super T> zv9Var) {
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
        public void onSuccess(T t) {
            this.b.onSuccess(t);
        }
    }

    public static final class b<T> extends AtomicReference<p84> implements nh2, p84 {
        private static final long serialVersionUID = 703409937383992161L;
        public final zv9<? super T> a;
        public final ow9<T> b;

        public b(zv9<? super T> zv9Var, ow9<T> ow9Var) {
            this.a = zv9Var;
            this.b = ow9Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.nh2
        public void onComplete() {
            this.b.subscribe(new a(this, this.a));
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this, p84Var)) {
                this.a.onSubscribe(this);
            }
        }
    }

    public ks9(ow9<T> ow9Var, ai2 ai2Var) {
        this.a = ow9Var;
        this.b = ai2Var;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.b.subscribe(new b(zv9Var, this.a));
    }
}
