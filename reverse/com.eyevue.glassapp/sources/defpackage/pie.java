package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class pie<T> implements vgb<T>, p84 {
    public static final int m = 4;
    public final vgb<? super T> a;
    public final boolean b;
    public p84 c;
    public boolean d;
    public c40<Object> e;
    public volatile boolean f;

    public pie(@hya vgb<? super T> vgbVar) {
        this(vgbVar, false);
    }

    public void a() {
        c40<Object> c40Var;
        do {
            synchronized (this) {
                try {
                    c40Var = this.e;
                    if (c40Var == null) {
                        this.d = false;
                        return;
                    }
                    this.e = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (!c40Var.accept(this.a));
    }

    @Override // defpackage.p84
    public void dispose() {
        this.c.dispose();
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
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
                    c40<Object> c40Var = this.e;
                    if (c40Var == null) {
                        c40Var = new c40<>(4);
                        this.e = c40Var;
                    }
                    c40Var.add(j0b.complete());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(@hya Throwable th) {
        if (this.f) {
            exd.onError(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.f) {
                    if (this.d) {
                        this.f = true;
                        c40<Object> c40Var = this.e;
                        if (c40Var == null) {
                            c40Var = new c40<>(4);
                            this.e = c40Var;
                        }
                        Object objError = j0b.error(th);
                        if (this.b) {
                            c40Var.add(objError);
                        } else {
                            c40Var.setFirst(objError);
                        }
                        return;
                    }
                    this.f = true;
                    this.d = true;
                    z = false;
                }
                if (z) {
                    exd.onError(th);
                } else {
                    this.a.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.vgb
    public void onNext(@hya T t) {
        if (this.f) {
            return;
        }
        if (t == null) {
            this.c.dispose();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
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
                    c40<Object> c40Var = this.e;
                    if (c40Var == null) {
                        c40Var = new c40<>(4);
                        this.e = c40Var;
                    }
                    c40Var.add(j0b.next(t));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(@hya p84 p84Var) {
        if (d94.validate(this.c, p84Var)) {
            this.c = p84Var;
            this.a.onSubscribe(this);
        }
    }

    public pie(@hya vgb<? super T> vgbVar, boolean z) {
        this.a = vgbVar;
        this.b = z;
    }
}
