package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class q2e<T> implements u76<T>, vof {
    public final oof<? super T> a;
    public vof b;
    public boolean c;

    public q2e(@iya oof<? super T> downstream) {
        this.a = downstream;
    }

    public void a() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.a.onSubscribe(os4.INSTANCE);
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
            this.a.onSubscribe(os4.INSTANCE);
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

    @Override // defpackage.vof
    public void cancel() {
        try {
            this.b.cancel();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
        }
    }

    @Override // defpackage.oof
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

    @Override // defpackage.oof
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
            this.a.onSubscribe(os4.INSTANCE);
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

    @Override // defpackage.oof
    public void onNext(@iya T t) {
        if (this.c) {
            return;
        }
        if (this.b == null) {
            b();
            return;
        }
        if (t == null) {
            NullPointerException nullPointerExceptionCreateNullPointerException = bz4.createNullPointerException("onNext called with a null Throwable.");
            try {
                this.b.cancel();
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
                this.b.cancel();
                onError(th2);
            } catch (Throwable th3) {
                fz4.throwIfFatal(th3);
                onError(new an2(th2, th3));
            }
        }
    }

    @Override // defpackage.u76, defpackage.oof
    public void onSubscribe(@iya vof s) {
        if (bpf.validate(this.b, s)) {
            this.b = s;
            try {
                this.a.onSubscribe(this);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.c = true;
                try {
                    s.cancel();
                    dxd.onError(th);
                } catch (Throwable th2) {
                    fz4.throwIfFatal(th2);
                    dxd.onError(new an2(th, th2));
                }
            }
        }
    }

    @Override // defpackage.vof
    public void request(long n) {
        try {
            this.b.request(n);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            try {
                this.b.cancel();
                dxd.onError(th);
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                dxd.onError(new an2(th, th2));
            }
        }
    }
}
