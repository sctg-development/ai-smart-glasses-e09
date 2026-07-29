package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class l2e<T> implements vgb<T>, p84 {
    public final vgb<? super T> a;
    public p84 b;
    public boolean c;

    public l2e(@hya vgb<? super T> vgbVar) {
        this.a = vgbVar;
    }

    public void a() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.a.onSubscribe(vr4.INSTANCE);
            try {
                this.a.onError(nullPointerException);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                exd.onError(new zm2(nullPointerException, th));
            }
        } catch (Throwable th2) {
            ez4.throwIfFatal(th2);
            exd.onError(new zm2(nullPointerException, th2));
        }
    }

    public void b() {
        this.c = true;
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.a.onSubscribe(vr4.INSTANCE);
            try {
                this.a.onError(nullPointerException);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                exd.onError(new zm2(nullPointerException, th));
            }
        } catch (Throwable th2) {
            ez4.throwIfFatal(th2);
            exd.onError(new zm2(nullPointerException, th2));
        }
    }

    @Override // defpackage.p84
    public void dispose() {
        this.b.dispose();
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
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
            ez4.throwIfFatal(th);
            exd.onError(th);
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(@hya Throwable th) {
        if (this.c) {
            exd.onError(th);
            return;
        }
        this.c = true;
        if (this.b != null) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            try {
                this.a.onError(th);
                return;
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                exd.onError(new zm2(th, th2));
                return;
            }
        }
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.a.onSubscribe(vr4.INSTANCE);
            try {
                this.a.onError(new zm2(th, nullPointerException));
            } catch (Throwable th3) {
                ez4.throwIfFatal(th3);
                exd.onError(new zm2(th, nullPointerException, th3));
            }
        } catch (Throwable th4) {
            ez4.throwIfFatal(th4);
            exd.onError(new zm2(th, nullPointerException, th4));
        }
    }

    @Override // defpackage.vgb
    public void onNext(@hya T t) {
        if (this.c) {
            return;
        }
        if (this.b == null) {
            b();
            return;
        }
        if (t == null) {
            NullPointerException nullPointerException = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            try {
                this.b.dispose();
                onError(nullPointerException);
                return;
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                onError(new zm2(nullPointerException, th));
                return;
            }
        }
        try {
            this.a.onNext(t);
        } catch (Throwable th2) {
            ez4.throwIfFatal(th2);
            try {
                this.b.dispose();
                onError(th2);
            } catch (Throwable th3) {
                ez4.throwIfFatal(th3);
                onError(new zm2(th2, th3));
            }
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(@hya p84 p84Var) {
        if (d94.validate(this.b, p84Var)) {
            this.b = p84Var;
            try {
                this.a.onSubscribe(this);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.c = true;
                try {
                    p84Var.dispose();
                    exd.onError(th);
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    exd.onError(new zm2(th, th2));
                }
            }
        }
    }
}
