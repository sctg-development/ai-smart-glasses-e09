package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class k2e<T> implements wgb<T>, o84 {
    public final wgb<? super T> a;
    public o84 b;
    public boolean c;

    public k2e(@iya wgb<? super T> downstream) {
        this.a = downstream;
    }

    public void a() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.a.onSubscribe(ur4.INSTANCE);
            try {
                this.a.onError(nullPointerException);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(new an2(nullPointerException, th));
            }
        } catch (Throwable th2) {
            fz4.throwIfFatal(th2);
            dxd.onError(new an2(nullPointerException, th2));
        }
    }

    public void b() {
        this.c = true;
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.a.onSubscribe(ur4.INSTANCE);
            try {
                this.a.onError(nullPointerException);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(new an2(nullPointerException, th));
            }
        } catch (Throwable th2) {
            fz4.throwIfFatal(th2);
            dxd.onError(new an2(nullPointerException, th2));
        }
    }

    @Override // defpackage.o84
    public void dispose() {
        this.b.dispose();
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        if (this.c) {
            return;
        }
        this.c = true;
        if (this.b == null) {
            a();
            return;
        }
        try {
            this.a.onComplete();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
        }
    }

    @Override // defpackage.wgb
    public void onError(@iya Throwable t) {
        if (this.c) {
            dxd.onError(t);
            return;
        }
        this.c = true;
        if (this.b != null) {
            if (t == null) {
                t = bz4.createNullPointerException("onError called with a null Throwable.");
            }
            try {
                this.a.onError(t);
                return;
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(new an2(t, th));
                return;
            }
        }
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.a.onSubscribe(ur4.INSTANCE);
            try {
                this.a.onError(new an2(t, nullPointerException));
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                dxd.onError(new an2(t, nullPointerException, th2));
            }
        } catch (Throwable th3) {
            fz4.throwIfFatal(th3);
            dxd.onError(new an2(t, nullPointerException, th3));
        }
    }

    @Override // defpackage.wgb
    public void onNext(@iya T t) {
        if (this.c) {
            return;
        }
        if (this.b == null) {
            b();
            return;
        }
        if (t == null) {
            NullPointerException nullPointerExceptionCreateNullPointerException = bz4.createNullPointerException("onNext called with a null value.");
            try {
                this.b.dispose();
                onError(nullPointerExceptionCreateNullPointerException);
                return;
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                onError(new an2(nullPointerExceptionCreateNullPointerException, th));
                return;
            }
        }
        try {
            this.a.onNext(t);
        } catch (Throwable th2) {
            fz4.throwIfFatal(th2);
            try {
                this.b.dispose();
                onError(th2);
            } catch (Throwable th3) {
                fz4.throwIfFatal(th3);
                onError(new an2(th2, th3));
            }
        }
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(@iya o84 d) {
        if (c94.validate(this.b, d)) {
            this.b = d;
            try {
                this.a.onSubscribe(this);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.c = true;
                try {
                    d.dispose();
                    dxd.onError(th);
                } catch (Throwable th2) {
                    fz4.throwIfFatal(th2);
                    dxd.onError(new an2(th, th2));
                }
            }
        }
    }
}
