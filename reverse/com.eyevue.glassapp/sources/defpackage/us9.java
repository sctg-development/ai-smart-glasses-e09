package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class us9<T> extends b3<T, T> {
    public final az0<? super T, ? super Throwable> b;

    public static final class a<T> implements yv9<T>, o84 {
        public final yv9<? super T> a;
        public final az0<? super T, ? super Throwable> b;
        public o84 c;

        public a(yv9<? super T> actual, az0<? super T, ? super Throwable> onEvent) {
            this.a = actual;
            this.b = onEvent;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
            this.c = c94.DISPOSED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.c = c94.DISPOSED;
            try {
                this.b.accept(null, null);
                this.a.onComplete();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.c = c94.DISPOSED;
            try {
                this.b.accept(null, e);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                e = new an2(e, th);
            }
            this.a.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.c = c94.DISPOSED;
            try {
                this.b.accept(value, null);
                this.a.onSuccess(value);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public us9(nw9<T> source, az0<? super T, ? super Throwable> onEvent) {
        super(source);
        this.b = onEvent;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
