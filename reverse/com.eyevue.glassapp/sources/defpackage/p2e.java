package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class p2e<T> implements v76<T>, vof {
    public final oof<? super T> a;
    public vof b;
    public boolean c;

    public p2e(oof<? super T> oofVar) {
        this.a = oofVar;
    }

    public void a() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.a.onSubscribe(ps4.INSTANCE);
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
            this.a.onSubscribe(ps4.INSTANCE);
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

    @Override // defpackage.vof
    public void cancel() {
        try {
            this.b.cancel();
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            exd.onError(th);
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
            ez4.throwIfFatal(th);
            exd.onError(th);
        }
    }

    @Override // defpackage.oof
    public void onError(Throwable th) {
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
            this.a.onSubscribe(ps4.INSTANCE);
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

    @Override // defpackage.oof
    public void onNext(T t) {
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
                this.b.cancel();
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
                this.b.cancel();
                onError(th2);
            } catch (Throwable th3) {
                ez4.throwIfFatal(th3);
                onError(new zm2(th2, th3));
            }
        }
    }

    @Override // defpackage.v76, defpackage.oof
    public void onSubscribe(vof vofVar) {
        if (cpf.validate(this.b, vofVar)) {
            this.b = vofVar;
            try {
                this.a.onSubscribe(this);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.c = true;
                try {
                    vofVar.cancel();
                    exd.onError(th);
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    exd.onError(new zm2(th, th2));
                }
            }
        }
    }

    @Override // defpackage.vof
    public void request(long j) {
        try {
            this.b.request(j);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            try {
                this.b.cancel();
                exd.onError(th);
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                exd.onError(new zm2(th, th2));
            }
        }
    }
}
