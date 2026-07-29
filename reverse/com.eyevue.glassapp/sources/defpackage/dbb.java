package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class dbb<T> extends w3<T, T> {
    public final e6e b;
    public final boolean c;
    public final int d;

    public static final class a<T> extends nt0<T> implements wgb<T>, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;
        public volatile boolean C;
        public volatile boolean F;
        public int H;
        public boolean L;
        public final wgb<? super T> a;
        public final e6e.c b;
        public final boolean c;
        public final int d;
        public exe<T> e;
        public o84 f;
        public Throwable m;

        public a(wgb<? super T> actual, e6e.c worker, boolean delayError, int bufferSize) {
            this.a = actual;
            this.b = worker;
            this.c = delayError;
            this.d = bufferSize;
        }

        public boolean a(boolean d, boolean empty, wgb<? super T> a) {
            if (this.F) {
                this.e.clear();
                return true;
            }
            if (!d) {
                return false;
            }
            Throwable th = this.m;
            if (this.c) {
                if (!empty) {
                    return false;
                }
                this.F = true;
                if (th != null) {
                    a.onError(th);
                } else {
                    a.onComplete();
                }
                this.b.dispose();
                return true;
            }
            if (th != null) {
                this.F = true;
                this.e.clear();
                a.onError(th);
                this.b.dispose();
                return true;
            }
            if (!empty) {
                return false;
            }
            this.F = true;
            a.onComplete();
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
            exe<T> exeVar = this.e;
            wgb<? super T> wgbVar = this.a;
            int iAddAndGet = 1;
            while (!a(this.C, exeVar.isEmpty(), wgbVar)) {
                while (true) {
                    boolean z = this.C;
                    try {
                        T tPoll = exeVar.poll();
                        boolean z2 = tPoll == null;
                        if (a(z, z2, wgbVar)) {
                            return;
                        }
                        if (z2) {
                            break;
                        } else {
                            wgbVar.onNext(tPoll);
                        }
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        this.F = true;
                        this.f.dispose();
                        exeVar.clear();
                        wgbVar.onError(th);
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

        @Override // defpackage.exe
        public void clear() {
            this.e.clear();
        }

        public void d() {
            if (getAndIncrement() == 0) {
                this.b.schedule(this);
            }
        }

        @Override // defpackage.o84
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

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.F;
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return this.e.isEmpty();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.C) {
                return;
            }
            this.C = true;
            d();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.C) {
                dxd.onError(t);
                return;
            }
            this.m = t;
            this.C = true;
            d();
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.C) {
                return;
            }
            if (this.H != 2) {
                this.e.offer(t);
            }
            d();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.f, d)) {
                this.f = d;
                if (d instanceof j4d) {
                    j4d j4dVar = (j4d) d;
                    int iRequestFusion = j4dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.H = iRequestFusion;
                        this.e = j4dVar;
                        this.C = true;
                        this.a.onSubscribe(this);
                        d();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.H = iRequestFusion;
                        this.e = j4dVar;
                        this.a.onSubscribe(this);
                        return;
                    }
                }
                this.e = new tcf(this.d);
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.exe
        @h1b
        public T poll() throws Throwable {
            return this.e.poll();
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            if ((mode & 2) == 0) {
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

    public dbb(deb<T> source, e6e scheduler, boolean delayError, int bufferSize) {
        super(source);
        this.b = scheduler;
        this.c = delayError;
        this.d = bufferSize;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        e6e e6eVar = this.b;
        if (e6eVar instanceof lhg) {
            this.a.subscribe(observer);
        } else {
            this.a.subscribe(new a(observer, e6eVar.createWorker(), this.c, this.d));
        }
    }
}
