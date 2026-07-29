package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class dw9<T> extends b3<T, T> {
    public final im6<? super Throwable, ? extends nw9<? extends T>> b;

    public static final class a<T> extends AtomicReference<o84> implements yv9<T>, o84 {
        private static final long serialVersionUID = 2026620218879969836L;
        public final yv9<? super T> a;
        public final im6<? super Throwable, ? extends nw9<? extends T>> b;

        /* JADX INFO: renamed from: dw9$a$a, reason: collision with other inner class name */
        public static final class C0327a<T> implements yv9<T> {
            public final yv9<? super T> a;
            public final AtomicReference<o84> b;

            public C0327a(yv9<? super T> actual, AtomicReference<o84> d) {
                this.a = actual;
                this.b = d;
            }

            @Override // defpackage.yv9
            public void onComplete() {
                this.a.onComplete();
            }

            @Override // defpackage.yv9, defpackage.l1f
            public void onError(Throwable e) {
                this.a.onError(e);
            }

            @Override // defpackage.yv9
            public void onSubscribe(o84 d) {
                c94.setOnce(this.b, d);
            }

            @Override // defpackage.yv9
            public void onSuccess(T value) {
                this.a.onSuccess(value);
            }
        }

        public a(yv9<? super T> actual, im6<? super Throwable, ? extends nw9<? extends T>> resumeFunction) {
            this.a = actual;
            this.b = resumeFunction;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            try {
                nw9<? extends T> nw9VarApply = this.b.apply(e);
                Objects.requireNonNull(nw9VarApply, "The resumeFunction returned a null MaybeSource");
                nw9<? extends T> nw9Var = nw9VarApply;
                c94.replace(this, null);
                nw9Var.subscribe(new C0327a(this.a, this));
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(new an2(e, th));
            }
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this, d)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.a.onSuccess(value);
        }
    }

    public dw9(nw9<T> source, im6<? super Throwable, ? extends nw9<? extends T>> resumeFunction) {
        super(source);
        this.b = resumeFunction;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
