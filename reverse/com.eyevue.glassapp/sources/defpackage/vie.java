package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class vie<T> implements v76<T>, vof {
    public static final int m = 4;
    public final oof<? super T> a;
    public final boolean b;
    public vof c;
    public boolean d;
    public c40<Object> e;
    public volatile boolean f;

    public vie(oof<? super T> oofVar) {
        this(oofVar, false);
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

    @Override // defpackage.oof
    public void onError(Throwable th) {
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

    @Override // defpackage.oof
    public void onNext(T t) {
        if (this.f) {
            return;
        }
        if (t == null) {
            this.c.cancel();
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

    @Override // defpackage.v76, defpackage.oof
    public void onSubscribe(vof vofVar) {
        if (cpf.validate(this.c, vofVar)) {
            this.c = vofVar;
            this.a.onSubscribe(this);
        }
    }

    @Override // defpackage.vof
    public void request(long j) {
        this.c.request(j);
    }

    public vie(oof<? super T> oofVar, boolean z) {
        this.a = oofVar;
        this.b = z;
    }
}
