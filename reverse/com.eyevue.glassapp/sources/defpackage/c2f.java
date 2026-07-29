package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class c2f<T> extends oxe<T> {
    public final n2f<? extends T> a;
    public final im6<? super Throwable, ? extends n2f<? extends T>> b;

    public static final class a<T> extends AtomicReference<o84> implements l1f<T>, o84 {
        private static final long serialVersionUID = -5314538511045349925L;
        public final l1f<? super T> a;
        public final im6<? super Throwable, ? extends n2f<? extends T>> b;

        public a(l1f<? super T> actual, im6<? super Throwable, ? extends n2f<? extends T>> nextFunction) {
            this.a = actual;
            this.b = nextFunction;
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
            try {
                n2f<? extends T> n2fVarApply = this.b.apply(e);
                Objects.requireNonNull(n2fVarApply, "The nextFunction returned a null SingleSource.");
                n2fVarApply.subscribe(new vpd(this, this.a));
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(new an2(e, th));
            }
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this, d)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            this.a.onSuccess(value);
        }
    }

    public c2f(n2f<? extends T> source, im6<? super Throwable, ? extends n2f<? extends T>> nextFunction) {
        this.a = source;
        this.b = nextFunction;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
