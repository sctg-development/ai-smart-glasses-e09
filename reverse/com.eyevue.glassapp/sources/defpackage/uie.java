package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class uie<T> extends fof<T> implements d40.a<Object> {
    public final fof<T> a;
    public boolean b;
    public d40<Object> c;
    public volatile boolean d;

    public uie(final fof<T> actual) {
        this.a = actual;
    }

    public void emitLoop() {
        d40<Object> d40Var;
        while (true) {
            synchronized (this) {
                try {
                    d40Var = this.c;
                    if (d40Var == null) {
                        this.b = false;
                        return;
                    }
                    this.c = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            d40Var.forEachWhile(this);
        }
    }

    @Override // defpackage.fof
    @h1b
    public Throwable getThrowable() {
        return this.a.getThrowable();
    }

    @Override // defpackage.fof
    public boolean hasComplete() {
        return this.a.hasComplete();
    }

    @Override // defpackage.fof
    public boolean hasObservers() {
        return this.a.hasObservers();
    }

    @Override // defpackage.fof
    public boolean hasThrowable() {
        return this.a.hasThrowable();
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        if (this.d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.d) {
                    return;
                }
                this.d = true;
                if (!this.b) {
                    this.b = true;
                    this.a.onComplete();
                    return;
                }
                d40<Object> d40Var = this.c;
                if (d40Var == null) {
                    d40Var = new d40<>(4);
                    this.c = d40Var;
                }
                d40Var.add(k0b.complete());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wgb
    public void onError(Throwable t) {
        if (this.d) {
            dxd.onError(t);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.d) {
                    this.d = true;
                    if (this.b) {
                        d40<Object> d40Var = this.c;
                        if (d40Var == null) {
                            d40Var = new d40<>(4);
                            this.c = d40Var;
                        }
                        d40Var.setFirst(k0b.error(t));
                        return;
                    }
                    this.b = true;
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
    public void onNext(T t) {
        if (this.d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.d) {
                    return;
                }
                if (!this.b) {
                    this.b = true;
                    this.a.onNext(t);
                    emitLoop();
                } else {
                    d40<Object> d40Var = this.c;
                    if (d40Var == null) {
                        d40Var = new d40<>(4);
                        this.c = d40Var;
                    }
                    d40Var.add(k0b.next(t));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(o84 d) {
        boolean z = true;
        if (!this.d) {
            synchronized (this) {
                try {
                    if (!this.d) {
                        if (this.b) {
                            d40<Object> d40Var = this.c;
                            if (d40Var == null) {
                                d40Var = new d40<>(4);
                                this.c = d40Var;
                            }
                            d40Var.add(k0b.disposable(d));
                            return;
                        }
                        this.b = true;
                        z = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            d.dispose();
        } else {
            this.a.onSubscribe(d);
            emitLoop();
        }
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(observer);
    }

    @Override // d40.a, defpackage.tqc
    public boolean test(Object o) {
        return k0b.acceptFull(o, this.a);
    }
}
