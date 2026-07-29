package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class tie<T> extends eof<T> implements c40.a<Object> {
    public final eof<T> a;
    public boolean b;
    public c40<Object> c;
    public volatile boolean d;

    public tie(eof<T> eofVar) {
        this.a = eofVar;
    }

    public void a() {
        c40<Object> c40Var;
        while (true) {
            synchronized (this) {
                try {
                    c40Var = this.c;
                    if (c40Var == null) {
                        this.b = false;
                        return;
                    }
                    this.c = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            c40Var.forEachWhile(this);
        }
    }

    @Override // defpackage.eof
    @g1b
    public Throwable getThrowable() {
        return this.a.getThrowable();
    }

    @Override // defpackage.eof
    public boolean hasComplete() {
        return this.a.hasComplete();
    }

    @Override // defpackage.eof
    public boolean hasObservers() {
        return this.a.hasObservers();
    }

    @Override // defpackage.eof
    public boolean hasThrowable() {
        return this.a.hasThrowable();
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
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
                c40<Object> c40Var = this.c;
                if (c40Var == null) {
                    c40Var = new c40<>(4);
                    this.c = c40Var;
                }
                c40Var.add(j0b.complete());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        if (this.d) {
            exd.onError(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.d) {
                    this.d = true;
                    if (this.b) {
                        c40<Object> c40Var = this.c;
                        if (c40Var == null) {
                            c40Var = new c40<>(4);
                            this.c = c40Var;
                        }
                        c40Var.setFirst(j0b.error(th));
                        return;
                    }
                    this.b = true;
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
                    a();
                } else {
                    c40<Object> c40Var = this.c;
                    if (c40Var == null) {
                        c40Var = new c40<>(4);
                        this.c = c40Var;
                    }
                    c40Var.add(j0b.next(t));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        boolean z = true;
        if (!this.d) {
            synchronized (this) {
                try {
                    if (!this.d) {
                        if (this.b) {
                            c40<Object> c40Var = this.c;
                            if (c40Var == null) {
                                c40Var = new c40<>(4);
                                this.c = c40Var;
                            }
                            c40Var.add(j0b.disposable(p84Var));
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
            p84Var.dispose();
        } else {
            this.a.onSubscribe(p84Var);
            a();
        }
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(vgbVar);
    }

    @Override // c40.a, defpackage.sqc
    public boolean test(Object obj) {
        return j0b.acceptFull(obj, this.a);
    }
}
