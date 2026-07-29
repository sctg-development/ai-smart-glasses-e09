package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class h5b<T, U> extends oxe<U> implements po6<U> {
    public final deb<T> a;
    public final sqf<? extends U> b;
    public final az0<? super U, ? super T> c;

    public static final class a<T, U> implements wgb<T>, o84 {
        public final l1f<? super U> a;
        public final az0<? super U, ? super T> b;
        public final U c;
        public o84 d;
        public boolean e;

        public a(l1f<? super U> actual, U u, az0<? super U, ? super T> collector) {
            this.a = actual;
            this.b = collector;
            this.c = u;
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
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onSuccess(this.c);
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
            try {
                this.b.accept(this.c, t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.d.dispose();
                onError(th);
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

    public h5b(deb<T> source, sqf<? extends U> initialSupplier, az0<? super U, ? super T> collector) {
        this.a = source;
        this.b = initialSupplier;
        this.c = collector;
    }

    @Override // defpackage.po6
    public c4b<U> fuseToObservable() {
        return dxd.onAssembly(new f5b(this.a, this.b, this.c));
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super U> t) {
        try {
            U u = this.b.get();
            Objects.requireNonNull(u, "The initialSupplier returned a null value");
            this.a.subscribe(new a(t, u, this.c));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, t);
        }
    }
}
