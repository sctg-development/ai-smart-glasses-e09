package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class qt9<T, U, R> extends b3<T, R> {
    public final im6<? super T, ? extends nw9<? extends U>> b;
    public final ez0<? super T, ? super U, ? extends R> c;

    public static final class a<T, U, R> implements yv9<T>, o84 {
        public final im6<? super T, ? extends nw9<? extends U>> a;
        public final C0620a<T, U, R> b;

        /* JADX INFO: renamed from: qt9$a$a, reason: collision with other inner class name */
        public static final class C0620a<T, U, R> extends AtomicReference<o84> implements yv9<U> {
            private static final long serialVersionUID = -2897979525538174559L;
            public final yv9<? super R> a;
            public final ez0<? super T, ? super U, ? extends R> b;
            public T c;

            public C0620a(yv9<? super R> actual, ez0<? super T, ? super U, ? extends R> resultSelector) {
                this.a = actual;
                this.b = resultSelector;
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
                c94.setOnce(this, d);
            }

            @Override // defpackage.yv9
            public void onSuccess(U value) {
                T t = this.c;
                this.c = null;
                try {
                    R rApply = this.b.apply(t, value);
                    Objects.requireNonNull(rApply, "The resultSelector returned a null value");
                    this.a.onSuccess(rApply);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.a.onError(th);
                }
            }
        }

        public a(yv9<? super R> actual, im6<? super T, ? extends nw9<? extends U>> mapper, ez0<? super T, ? super U, ? extends R> resultSelector) {
            this.b = new C0620a<>(actual, resultSelector);
            this.a = mapper;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this.b);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(this.b.get());
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.b.a.onComplete();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.b.a.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this.b, d)) {
                this.b.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T t) {
            try {
                nw9<? extends U> nw9VarApply = this.a.apply(t);
                Objects.requireNonNull(nw9VarApply, "The mapper returned a null MaybeSource");
                nw9<? extends U> nw9Var = nw9VarApply;
                if (c94.replace(this.b, null)) {
                    C0620a<T, U, R> c0620a = this.b;
                    c0620a.c = t;
                    nw9Var.subscribe(c0620a);
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.b.a.onError(th);
            }
        }
    }

    public qt9(nw9<T> source, im6<? super T, ? extends nw9<? extends U>> mapper, ez0<? super T, ? super U, ? extends R> resultSelector) {
        super(source);
        this.b = mapper;
        this.c = resultSelector;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super R> observer) {
        this.a.subscribe(new a(observer, this.b, this.c));
    }
}
