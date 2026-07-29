package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class rdb<T> extends oxe<T> {
    public final deb<? extends T> a;
    public final T b;

    public static final class a<T> implements wgb<T>, o84 {
        public final l1f<? super T> a;
        public final T b;
        public o84 c;
        public T d;
        public boolean e;

        public a(l1f<? super T> actual, T defaultValue) {
            this.a = actual;
            this.b = defaultValue;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            T t = this.d;
            this.d = null;
            if (t == null) {
                t = this.b;
            }
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onError(new NoSuchElementException());
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.e) {
                dxd.onError(t);
            } else {
                this.e = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            if (this.d == null) {
                this.d = t;
                return;
            }
            this.e = true;
            this.c.dispose();
            this.a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public rdb(deb<? extends T> source, T defaultValue) {
        this.a = source;
        this.b = defaultValue;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> t) {
        this.a.subscribe(new a(t, this.b));
    }
}
