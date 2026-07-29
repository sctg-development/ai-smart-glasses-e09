package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class cw9<T> extends c3<T, T> {
    public final fm6<? super Throwable, ? extends ow9<? extends T>> b;
    public final boolean c;

    public static final class a<T> extends AtomicReference<p84> implements zv9<T>, p84 {
        private static final long serialVersionUID = 2026620218879969836L;
        public final zv9<? super T> a;
        public final fm6<? super Throwable, ? extends ow9<? extends T>> b;
        public final boolean c;

        /* JADX INFO: renamed from: cw9$a$a, reason: collision with other inner class name */
        public static final class C0311a<T> implements zv9<T> {
            public final zv9<? super T> a;
            public final AtomicReference<p84> b;

            public C0311a(zv9<? super T> zv9Var, AtomicReference<p84> atomicReference) {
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

        public a(zv9<? super T> zv9Var, fm6<? super Throwable, ? extends ow9<? extends T>> fm6Var, boolean z) {
            this.a = zv9Var;
            this.b = fm6Var;
            this.c = z;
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
            this.a.onComplete();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (!this.c && !(th instanceof Exception)) {
                this.a.onError(th);
                return;
            }
            try {
                ow9 ow9Var = (ow9) d3b.requireNonNull(this.b.apply(th), "The resumeFunction returned a null MaybeSource");
                d94.replace(this, null);
                ow9Var.subscribe(new C0311a(this.a, this));
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.a.onError(new zm2(th, th2));
            }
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

    public cw9(ow9<T> ow9Var, fm6<? super Throwable, ? extends ow9<? extends T>> fm6Var, boolean z) {
        super(ow9Var);
        this.b = fm6Var;
        this.c = z;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var, this.b, this.c));
    }
}
