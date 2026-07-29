package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class rie<T> extends b56<T> {
    public final b56<T> b;
    public boolean c;
    public c40<Object> d;
    public volatile boolean e;

    public rie(b56<T> b56Var) {
        this.b = b56Var;
    }

    public void b() {
        c40<Object> c40Var;
        while (true) {
            synchronized (this) {
                try {
                    c40Var = this.d;
                    if (c40Var == null) {
                        this.c = false;
                        return;
                    }
                    this.d = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            c40Var.accept(this.b);
        }
    }

    @Override // defpackage.b56
    @g1b
    public Throwable getThrowable() {
        return this.b.getThrowable();
    }

    @Override // defpackage.b56
    public boolean hasComplete() {
        return this.b.hasComplete();
    }

    @Override // defpackage.b56
    public boolean hasSubscribers() {
        return this.b.hasSubscribers();
    }

    @Override // defpackage.b56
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
                c40<Object> c40Var = this.d;
                if (c40Var == null) {
                    c40Var = new c40<>(4);
                    this.d = c40Var;
                }
                c40Var.add(j0b.complete());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.oof
    public void onError(Throwable th) {
        if (this.e) {
            exd.onError(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.e) {
                    this.e = true;
                    if (this.c) {
                        c40<Object> c40Var = this.d;
                        if (c40Var == null) {
                            c40Var = new c40<>(4);
                            this.d = c40Var;
                        }
                        c40Var.setFirst(j0b.error(th));
                        return;
                    }
                    this.c = true;
                    z = false;
                }
                if (z) {
                    exd.onError(th);
                } else {
                    this.b.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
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
                    c40<Object> c40Var = this.d;
                    if (c40Var == null) {
                        c40Var = new c40<>(4);
                        this.d = c40Var;
                    }
                    c40Var.add(j0b.next(t));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.oof
    public void onSubscribe(vof vofVar) {
        boolean z = true;
        if (!this.e) {
            synchronized (this) {
                try {
                    if (!this.e) {
                        if (this.c) {
                            c40<Object> c40Var = this.d;
                            if (c40Var == null) {
                                c40Var = new c40<>(4);
                                this.d = c40Var;
                            }
                            c40Var.add(j0b.subscription(vofVar));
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
            vofVar.cancel();
        } else {
            this.b.onSubscribe(vofVar);
            b();
        }
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe(oofVar);
    }
}
