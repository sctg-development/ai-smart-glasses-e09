package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class xt9<T, R> extends c3<T, R> {
    public final fm6<? super T, ? extends ow9<? extends R>> b;
    public final fm6<? super Throwable, ? extends ow9<? extends R>> c;
    public final Callable<? extends ow9<? extends R>> d;

    public static final class a<T, R> extends AtomicReference<p84> implements zv9<T>, p84 {
        private static final long serialVersionUID = 4375739915521278546L;
        public final zv9<? super R> a;
        public final fm6<? super T, ? extends ow9<? extends R>> b;
        public final fm6<? super Throwable, ? extends ow9<? extends R>> c;
        public final Callable<? extends ow9<? extends R>> d;
        public p84 e;

        /* JADX INFO: renamed from: xt9$a$a, reason: collision with other inner class name */
        public final class C0782a implements zv9<R> {
            public C0782a() {
            }

            @Override // defpackage.zv9, defpackage.nh2
            public void onComplete() {
                a.this.a.onComplete();
            }

            @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                a.this.a.onError(th);
            }

            @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(a.this, p84Var);
            }

            @Override // defpackage.zv9, defpackage.m1f
            public void onSuccess(R r) {
                a.this.a.onSuccess(r);
            }
        }

        public a(zv9<? super R> zv9Var, fm6<? super T, ? extends ow9<? extends R>> fm6Var, fm6<? super Throwable, ? extends ow9<? extends R>> fm6Var2, Callable<? extends ow9<? extends R>> callable) {
            this.a = zv9Var;
            this.b = fm6Var;
            this.c = fm6Var2;
            this.d = callable;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
            this.e.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            try {
                ((ow9) d3b.requireNonNull(this.d.call(), "The onCompleteSupplier returned a null MaybeSource")).subscribe(new C0782a());
            } catch (Exception e) {
                ez4.throwIfFatal(e);
                this.a.onError(e);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            try {
                ((ow9) d3b.requireNonNull(this.c.apply(th), "The onErrorMapper returned a null MaybeSource")).subscribe(new C0782a());
            } catch (Exception e) {
                ez4.throwIfFatal(e);
                this.a.onError(new zm2(th, e));
            }
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.e, p84Var)) {
                this.e = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            try {
                ((ow9) d3b.requireNonNull(this.b.apply(t), "The onSuccessMapper returned a null MaybeSource")).subscribe(new C0782a());
            } catch (Exception e) {
                ez4.throwIfFatal(e);
                this.a.onError(e);
            }
        }
    }

    public xt9(ow9<T> ow9Var, fm6<? super T, ? extends ow9<? extends R>> fm6Var, fm6<? super Throwable, ? extends ow9<? extends R>> fm6Var2, Callable<? extends ow9<? extends R>> callable) {
        super(ow9Var);
        this.b = fm6Var;
        this.c = fm6Var2;
        this.d = callable;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super R> zv9Var) {
        this.a.subscribe(new a(zv9Var, this.b, this.c, this.d));
    }
}
