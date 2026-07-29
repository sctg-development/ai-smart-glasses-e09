package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class qie<T> extends a56<T> {
    public final a56<T> b;
    public boolean c;
    public d40<Object> d;
    public volatile boolean e;

    public qie(final a56<T> actual) {
        this.b = actual;
    }

    public void b() {
        d40<Object> d40Var;
        while (true) {
            synchronized (this) {
                try {
                    d40Var = this.d;
                    if (d40Var == null) {
                        this.c = false;
                        return;
                    }
                    this.d = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            d40Var.accept(this.b);
        }
    }

    @Override // defpackage.a56
    @h1b
    public Throwable getThrowable() {
        return this.b.getThrowable();
    }

    @Override // defpackage.a56
    public boolean hasComplete() {
        return this.b.hasComplete();
    }

    @Override // defpackage.a56
    public boolean hasSubscribers() {
        return this.b.hasSubscribers();
    }

    @Override // defpackage.a56
    public boolean hasThrowable() {
        return this.b.hasThrowable();
    }

    @Override // defpackage.oof
    public void onComplete() {
        if (this.e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.e) {
                    return;
                }
                this.e = true;
                if (!this.c) {
                    this.c = true;
                    this.b.onComplete();
                    return;
                }
                d40<Object> d40Var = this.d;
                if (d40Var == null) {
                    d40Var = new d40<>(4);
                    this.d = d40Var;
                }
                d40Var.add(k0b.complete());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.oof
    public void onError(Throwable t) {
        if (this.e) {
            dxd.onError(t);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.e) {
                    this.e = true;
                    if (this.c) {
                        d40<Object> d40Var = this.d;
                        if (d40Var == null) {
                            d40Var = new d40<>(4);
                            this.d = d40Var;
                        }
                        d40Var.setFirst(k0b.error(t));
                        return;
                    }
                    this.c = true;
                    z = false;
                }
                if (z) {
                    dxd.onError(t);
                } else {
                    this.b.onError(t);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        if (this.e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.e) {
                    return;
                }
                if (!this.c) {
                    this.c = true;
                    this.b.onNext(t);
                    b();
                } else {
                    d40<Object> d40Var = this.d;
                    if (d40Var == null) {
                        d40Var = new d40<>(4);
                        this.d = d40Var;
                    }
                    d40Var.add(k0b.next(t));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.oof
    public void onSubscribe(vof s) {
        boolean z = true;
        if (!this.e) {
            synchronized (this) {
                try {
                    if (!this.e) {
                        if (this.c) {
                            d40<Object> d40Var = this.d;
                            if (d40Var == null) {
                                d40Var = new d40<>(4);
                                this.d = d40Var;
                            }
                            d40Var.add(k0b.subscription(s));
                            return;
                        }
                        this.c = true;
                        z = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            s.cancel();
        } else {
            this.b.onSubscribe(s);
            b();
        }
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe(s);
    }
}
