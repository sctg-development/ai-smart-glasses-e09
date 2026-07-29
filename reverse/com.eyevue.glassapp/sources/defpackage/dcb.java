package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class dcb<T, R> extends oxe<R> {
    public final deb<T> a;
    public final R b;
    public final ez0<R, ? super T, R> c;

    public static final class a<T, R> implements wgb<T>, o84 {
        public final l1f<? super R> a;
        public final ez0<R, ? super T, R> b;
        public R c;
        public o84 d;

        public a(l1f<? super R> actual, ez0<R, ? super T, R> reducer, R value) {
            this.a = actual;
            this.c = value;
            this.b = reducer;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.d.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            R r = this.c;
            if (r != null) {
                this.c = null;
                this.a.onSuccess(r);
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            if (this.c == null) {
                dxd.onError(e);
            } else {
                this.c = null;
                this.a.onError(e);
            }
        }

        @Override // defpackage.wgb
        public void onNext(T value) {
            R r = this.c;
            if (r != null) {
                try {
                    R rApply = this.b.apply(r, value);
                    Objects.requireNonNull(rApply, "The reducer returned a null value");
                    this.c = rApply;
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.d.dispose();
                    onError(th);
                }
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.d, d)) {
                this.d = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public dcb(deb<T> source, R seed, ez0<R, ? super T, R> reducer) {
        this.a = source;
        this.b = seed;
        this.c = reducer;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super R> observer) {
        this.a.subscribe(new a(observer, this.c, this.b));
    }
}
