package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class eu9<T, R> extends fr9<R> {
    public final nw9<T> a;
    public final im6<? super T, ? extends n2f<? extends R>> b;

    public static final class a<T, R> extends AtomicReference<o84> implements yv9<T>, o84 {
        private static final long serialVersionUID = 4827726964688405508L;
        public final yv9<? super R> a;
        public final im6<? super T, ? extends n2f<? extends R>> b;

        public a(yv9<? super R> actual, im6<? super T, ? extends n2f<? extends R>> mapper) {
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
            if (c94.setOnce(this, d)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            try {
                n2f<? extends R> n2fVarApply = this.b.apply(value);
                Objects.requireNonNull(n2fVarApply, "The mapper returned a null SingleSource");
                n2f<? extends R> n2fVar = n2fVarApply;
                if (isDisposed()) {
                    return;
                }
                n2fVar.subscribe(new b(this, this.a));
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                onError(th);
            }
        }
    }

    public static final class b<R> implements l1f<R> {
        public final AtomicReference<o84> a;
        public final yv9<? super R> b;

        public b(AtomicReference<o84> parent, yv9<? super R> downstream) {
            this.a = parent;
            this.b = downstream;
        }

        @Override // defpackage.l1f
        public void onError(final Throwable e) {
            this.b.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(final o84 d) {
            c94.replace(this.a, d);
        }

        @Override // defpackage.l1f
        public void onSuccess(final R value) {
            this.b.onSuccess(value);
        }
    }

    public eu9(nw9<T> source, im6<? super T, ? extends n2f<? extends R>> mapper) {
        this.a = source;
        this.b = mapper;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super R> downstream) {
        this.a.subscribe(new a(downstream, this.b));
    }
}
