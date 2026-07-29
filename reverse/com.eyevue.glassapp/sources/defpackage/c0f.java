package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class c0f<T, R> extends fr9<R> {
    public final n2f<? extends T> a;
    public final im6<? super T, ? extends nw9<? extends R>> b;

    public static final class a<R> implements yv9<R> {
        public final AtomicReference<o84> a;
        public final yv9<? super R> b;

        public a(AtomicReference<o84> parent, yv9<? super R> downstream) {
            this.a = parent;
            this.b = downstream;
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.b.onComplete();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(final Throwable e) {
            this.b.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(final o84 d) {
            c94.replace(this.a, d);
        }

        @Override // defpackage.yv9
        public void onSuccess(final R value) {
            this.b.onSuccess(value);
        }
    }

    public static final class b<T, R> extends AtomicReference<o84> implements l1f<T>, o84 {
        private static final long serialVersionUID = -5843758257109742742L;
        public final yv9<? super R> a;
        public final im6<? super T, ? extends nw9<? extends R>> b;

        public b(yv9<? super R> actual, im6<? super T, ? extends nw9<? extends R>> mapper) {
            this.a = actual;
            this.b = mapper;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this, d)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            try {
                nw9<? extends R> nw9VarApply = this.b.apply(value);
                Objects.requireNonNull(nw9VarApply, "The mapper returned a null MaybeSource");
                nw9<? extends R> nw9Var = nw9VarApply;
                if (isDisposed()) {
                    return;
                }
                nw9Var.subscribe(new a(this, this.a));
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                onError(th);
            }
        }
    }

    public c0f(n2f<? extends T> source, im6<? super T, ? extends nw9<? extends R>> mapper) {
        this.b = mapper;
        this.a = source;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super R> downstream) {
        this.a.subscribe(new b(downstream, this.b));
    }
}
