package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class oie<T> implements wgb<T>, o84 {
    public static final int m = 4;
    public final wgb<? super T> a;
    public final boolean b;
    public o84 c;
    public boolean d;
    public d40<Object> e;
    public volatile boolean f;

    public oie(@iya wgb<? super T> downstream) {
        this(downstream, false);
    }

    public void a() {
        d40<Object> d40Var;
        do {
            synchronized (this) {
                try {
                    d40Var = this.e;
                    if (d40Var == null) {
                        this.d = false;
                        return;
                    }
                    this.e = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (!d40Var.accept(this.a));
    }

    @Override // defpackage.o84
    public void dispose() {
        this.f = true;
        this.c.dispose();
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        if (this.f) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f) {
                    return;
                }
                if (!this.d) {
                    this.f = true;
                    this.d = true;
                    this.a.onComplete();
                } else {
                    d40<Object> d40Var = this.e;
                    if (d40Var == null) {
                        d40Var = new d40<>(4);
                        this.e = d40Var;
                    }
                    d40Var.add(k0b.complete());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wgb
    public void onError(@iya Throwable t) {
        if (this.f) {
            dxd.onError(t);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.f) {
                    if (this.d) {
                        this.f = true;
                        d40<Object> d40Var = this.e;
                        if (d40Var == null) {
                            d40Var = new d40<>(4);
                            this.e = d40Var;
                        }
                        Object objError = k0b.error(t);
                        if (this.b) {
                            d40Var.add(objError);
                        } else {
                            d40Var.setFirst(objError);
                        }
                        return;
                    }
                    this.f = true;
                    this.d = true;
                    z = false;
                }
                if (z) {
                    dxd.onError(t);
                } else {
                    this.a.onError(t);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wgb
    public void onNext(@iya T t) {
        if (this.f) {
            return;
        }
        if (t == null) {
            this.c.dispose();
            onError(bz4.createNullPointerException("onNext called with a null value."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f) {
                    return;
                }
                if (!this.d) {
                    this.d = true;
                    this.a.onNext(t);
                    a();
                } else {
                    d40<Object> d40Var = this.e;
                    if (d40Var == null) {
                        d40Var = new d40<>(4);
                        this.e = d40Var;
                    }
                    d40Var.add(k0b.next(t));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(@iya o84 d) {
        if (c94.validate(this.c, d)) {
            this.c = d;
            this.a.onSubscribe(this);
        }
    }

    public oie(@iya wgb<? super T> actual, boolean delayError) {
        this.a = actual;
        this.b = delayError;
    }
}
