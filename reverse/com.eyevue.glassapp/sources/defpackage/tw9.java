package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class tw9<T> extends c3<T, T> {
    public final ow9<? extends T> b;

    public static final class a<T> extends AtomicReference<p84> implements zv9<T>, p84 {
        private static final long serialVersionUID = -2223459372976438024L;
        public final zv9<? super T> a;
        public final ow9<? extends T> b;

        /* JADX INFO: renamed from: tw9$a$a, reason: collision with other inner class name */
        public static final class C0699a<T> implements zv9<T> {
            public final zv9<? super T> a;
            public final AtomicReference<p84> b;

            public C0699a(zv9<? super T> zv9Var, AtomicReference<p84> atomicReference) {
                this.a = zv9Var;
                this.b = atomicReference;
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
                d94.setOnce(this.b, p84Var);
            }

            @Override // defpackage.zv9, defpackage.m1f
            public void onSuccess(T t) {
                this.a.onSuccess(t);
            }
        }

        public a(zv9<? super T> zv9Var, ow9<? extends T> ow9Var) {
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

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            p84 p84Var = get();
            if (p84Var == d94.DISPOSED || !compareAndSet(p84Var, null)) {
                return;
            }
            this.b.subscribe(new C0699a(this.a, this));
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
    }

    public tw9(ow9<T> ow9Var, ow9<? extends T> ow9Var2) {
        super(ow9Var);
        this.b = ow9Var2;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var, this.b));
    }
}
