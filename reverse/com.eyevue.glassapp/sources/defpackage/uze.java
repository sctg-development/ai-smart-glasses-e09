package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class uze<T, U, R> extends oxe<R> {
    public final n2f<T> a;
    public final im6<? super T, ? extends n2f<? extends U>> b;
    public final ez0<? super T, ? super U, ? extends R> c;

    public static final class a<T, U, R> implements l1f<T>, o84 {
        public final im6<? super T, ? extends n2f<? extends U>> a;
        public final C0729a<T, U, R> b;

        /* JADX INFO: renamed from: uze$a$a, reason: collision with other inner class name */
        public static final class C0729a<T, U, R> extends AtomicReference<o84> implements l1f<U> {
            private static final long serialVersionUID = -2897979525538174559L;
            public final l1f<? super R> a;
            public final ez0<? super T, ? super U, ? extends R> b;
            public T c;

            public C0729a(l1f<? super R> actual, ez0<? super T, ? super U, ? extends R> resultSelector) {
                this.a = actual;
                this.b = resultSelector;
            }

            @Override // defpackage.l1f
            public void onError(Throwable e) {
                this.a.onError(e);
            }

            @Override // defpackage.l1f
            public void onSubscribe(o84 d) {
                c94.setOnce(this, d);
            }

            @Override // defpackage.l1f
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

        public a(l1f<? super R> actual, im6<? super T, ? extends n2f<? extends U>> mapper, ez0<? super T, ? super U, ? extends R> resultSelector) {
            this.b = new C0729a<>(actual, resultSelector);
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

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.b.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this.b, d)) {
                this.b.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(T t) {
            try {
                n2f<? extends U> n2fVarApply = this.a.apply(t);
                Objects.requireNonNull(n2fVarApply, "The mapper returned a null MaybeSource");
                n2f<? extends U> n2fVar = n2fVarApply;
                if (c94.replace(this.b, null)) {
                    C0729a<T, U, R> c0729a = this.b;
                    c0729a.c = t;
                    n2fVar.subscribe(c0729a);
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.b.a.onError(th);
            }
        }
    }

    public uze(n2f<T> source, im6<? super T, ? extends n2f<? extends U>> mapper, ez0<? super T, ? super U, ? extends R> resultSelector) {
        this.a = source;
        this.b = mapper;
        this.c = resultSelector;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super R> observer) {
        this.a.subscribe(new a(observer, this.b, this.c));
    }
}
