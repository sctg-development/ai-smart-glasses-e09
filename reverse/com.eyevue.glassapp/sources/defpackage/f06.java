package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class f06<T> extends m1<T, T> {
    public final k8 c;

    public static final class a<T> extends pt0<T> implements cq2<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        public final cq2<? super T> a;
        public final k8 b;
        public vof c;
        public r5d<T> d;
        public boolean e;

        public a(cq2<? super T> actual, k8 onFinally) {
            this.a = actual;
            this.b = onFinally;
        }

        public void a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.b.run();
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    dxd.onError(th);
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
            a();
        }

        @Override // defpackage.exe
        public void clear() {
            this.d.clear();
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return this.d.isEmpty();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
            a();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.onError(t);
            a();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                if (s instanceof r5d) {
                    this.d = (r5d) s;
                }
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.exe
        @h1b
        public T poll() throws Throwable {
            T tPoll = this.d.poll();
            if (tPoll == null && this.e) {
                a();
            }
            return tPoll;
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.c.request(n);
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            r5d<T> r5dVar = this.d;
            if (r5dVar == null || (mode & 4) != 0) {
                return 0;
            }
            int iRequestFusion = r5dVar.requestFusion(mode);
            if (iRequestFusion != 0) {
                this.e = iRequestFusion == 1;
            }
            return iRequestFusion;
        }

        @Override // defpackage.cq2
        public boolean tryOnNext(T t) {
            return this.a.tryOnNext(t);
        }
    }

    public static final class b<T> extends pt0<T> implements u76<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        public final oof<? super T> a;
        public final k8 b;
        public vof c;
        public r5d<T> d;
        public boolean e;

        public b(oof<? super T> actual, k8 onFinally) {
            this.a = actual;
            this.b = onFinally;
        }

        public void a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.b.run();
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    dxd.onError(th);
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
            a();
        }

        @Override // defpackage.exe
        public void clear() {
            this.d.clear();
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return this.d.isEmpty();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
            a();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.onError(t);
            a();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                if (s instanceof r5d) {
                    this.d = (r5d) s;
                }
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.exe
        @h1b
        public T poll() throws Throwable {
            T tPoll = this.d.poll();
            if (tPoll == null && this.e) {
                a();
            }
            return tPoll;
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.c.request(n);
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            r5d<T> r5dVar = this.d;
            if (r5dVar == null || (mode & 4) != 0) {
                return 0;
            }
            int iRequestFusion = r5dVar.requestFusion(mode);
            if (iRequestFusion != 0) {
                this.e = iRequestFusion == 1;
            }
            return iRequestFusion;
        }
    }

    public f06(vw5<T> source, k8 onFinally) {
        super(source);
        this.c = onFinally;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        if (s instanceof cq2) {
            this.b.subscribe((u76) new a((cq2) s, this.c));
        } else {
            this.b.subscribe((u76) new b(s, this.c));
        }
    }
}
