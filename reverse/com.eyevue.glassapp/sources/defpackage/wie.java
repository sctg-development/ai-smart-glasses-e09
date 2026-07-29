package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class wie<T> implements u76<T>, vof {
    public static final int m = 4;
    public final oof<? super T> a;
    public final boolean b;
    public vof c;
    public boolean d;
    public d40<Object> e;
    public volatile boolean f;

    public wie(oof<? super T> downstream) {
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

    @Override // defpackage.vof
    public void cancel() {
        this.c.cancel();
    }

    @Override // defpackage.oof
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

    @Override // defpackage.oof
    public void onError(Throwable t) {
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

    @Override // defpackage.oof
    public void onNext(@iya T t) {
        if (this.f) {
            return;
        }
        if (t == null) {
            this.c.cancel();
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

    @Override // defpackage.u76, defpackage.oof
    public void onSubscribe(@iya vof s) {
        if (bpf.validate(this.c, s)) {
            this.c = s;
            this.a.onSubscribe(this);
        }
    }

    @Override // defpackage.vof
    public void request(long n) {
        this.c.request(n);
    }

    public wie(@iya oof<? super T> actual, boolean delayError) {
        this.a = actual;
        this.b = delayError;
    }
}
