package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class cbb<T> extends x3<T, T> {
    public final d6e b;
    public final boolean c;
    public final int d;

    public static final class a<T> extends ot0<T> implements vgb<T>, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;
        public volatile boolean C;
        public volatile boolean F;
        public int H;
        public boolean L;
        public final vgb<? super T> a;
        public final d6e.c b;
        public final boolean c;
        public final int d;
        public fxe<T> e;
        public p84 f;
        public Throwable m;

        public a(vgb<? super T> vgbVar, d6e.c cVar, boolean z, int i) {
            this.a = vgbVar;
            this.b = cVar;
            this.c = z;
            this.d = i;
        }

        public boolean a(boolean z, boolean z2, vgb<? super T> vgbVar) {
            if (this.F) {
                this.e.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable th = this.m;
            if (this.c) {
                if (!z2) {
                    return false;
                }
                this.F = true;
                if (th != null) {
                    vgbVar.onError(th);
                } else {
                    vgbVar.onComplete();
                }
                this.b.dispose();
                return true;
            }
            if (th != null) {
                this.F = true;
                this.e.clear();
                vgbVar.onError(th);
                this.b.dispose();
                return true;
            }
            if (!z2) {
                return false;
            }
            this.F = true;
            vgbVar.onComplete();
            this.b.dispose();
            return true;
        }

        public void b() {
            int iAddAndGet = 1;
            while (!this.F) {
                boolean z = this.C;
                Throwable th = this.m;
                if (!this.c && z && th != null) {
                    this.F = true;
                    this.a.onError(this.m);
                    this.b.dispose();
                    return;
                }
                this.a.onNext(null);
                if (z) {
                    this.F = true;
                    Throwable th2 = this.m;
                    if (th2 != null) {
                        this.a.onError(th2);
                    } else {
                        this.a.onComplete();
                    }
                    this.b.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        public void c() {
            fxe<T> fxeVar = this.e;
            vgb<? super T> vgbVar = this.a;
            int iAddAndGet = 1;
            while (!a(this.C, fxeVar.isEmpty(), vgbVar)) {
                while (true) {
                    boolean z = this.C;
                    try {
                        T tPoll = fxeVar.poll();
                        boolean z2 = tPoll == null;
                        if (a(z, z2, vgbVar)) {
                            return;
                        }
                        if (z2) {
                            break;
                        } else {
                            vgbVar.onNext(tPoll);
                        }
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        this.F = true;
                        this.f.dispose();
                        fxeVar.clear();
                        vgbVar.onError(th);
                        this.b.dispose();
                        return;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // defpackage.fxe
        public void clear() {
            this.e.clear();
        }

        public void d() {
            if (getAndIncrement() == 0) {
                this.b.schedule(this);
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.F) {
                return;
            }
            this.F = true;
            this.f.dispose();
            this.b.dispose();
            if (this.L || getAndIncrement() != 0) {
                return;
            }
            this.e.clear();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.F;
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return this.e.isEmpty();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.C) {
                return;
            }
            this.C = true;
            d();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.C) {
                exd.onError(th);
                return;
            }
            this.m = th;
            this.C = true;
            d();
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.C) {
                return;
            }
            if (this.H != 2) {
                this.e.offer(t);
            }
            d();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.f, p84Var)) {
                this.f = p84Var;
                if (p84Var instanceof k4d) {
                    k4d k4dVar = (k4d) p84Var;
                    int iRequestFusion = k4dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.H = iRequestFusion;
                        this.e = k4dVar;
                        this.C = true;
                        this.a.onSubscribe(this);
                        d();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.H = iRequestFusion;
                        this.e = k4dVar;
                        this.a.onSubscribe(this);
                        return;
                    }
                }
                this.e = new ucf(this.d);
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            return this.e.poll();
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.L = true;
            return 2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.L) {
                b();
            } else {
                c();
            }
        }
    }

    public cbb(eeb<T> eebVar, d6e d6eVar, boolean z, int i) {
        super(eebVar);
        this.b = d6eVar;
        this.c = z;
        this.d = i;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        d6e d6eVar = this.b;
        if (d6eVar instanceof khg) {
            this.a.subscribe(vgbVar);
        } else {
            this.a.subscribe(new a(vgbVar, d6eVar.createWorker(), this.c, this.d));
        }
    }
}
