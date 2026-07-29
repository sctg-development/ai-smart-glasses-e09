package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class bcb<T> extends fr9<T> {
    public final deb<T> a;
    public final ez0<T, T, T> b;

    public static final class a<T> implements wgb<T>, o84 {
        public final yv9<? super T> a;
        public final ez0<T, T, T> b;
        public boolean c;
        public T d;
        public o84 e;

        public a(yv9<? super T> observer, ez0<T, T, T> reducer) {
            this.a = observer;
            this.b = reducer;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.e.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            T t = this.d;
            this.d = null;
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onComplete();
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            if (this.c) {
                dxd.onError(e);
                return;
            }
            this.c = true;
            this.d = null;
            this.a.onError(e);
        }

        @Override // defpackage.wgb
        public void onNext(T value) {
            if (this.c) {
                return;
            }
            T t = this.d;
            if (t == null) {
                this.d = value;
                return;
            }
            try {
                T tApply = this.b.apply(t, value);
                Objects.requireNonNull(tApply, "The reducer returned a null value");
                this.d = tApply;
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.e.dispose();
                onError(th);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.e, d)) {
                this.e = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public bcb(deb<T> source, ez0<T, T, T> reducer) {
        this.a = source;
        this.b = reducer;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
