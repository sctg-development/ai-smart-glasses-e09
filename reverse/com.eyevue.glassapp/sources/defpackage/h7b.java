package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class h7b<T> extends w3<T, T> {
    public final k8 b;

    public static final class a<T> extends nt0<T> implements wgb<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        public final wgb<? super T> a;
        public final k8 b;
        public o84 c;
        public j4d<T> d;
        public boolean e;

        public a(wgb<? super T> actual, k8 onFinally) {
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

        @Override // defpackage.exe
        public void clear() {
            this.d.clear();
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
            a();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return this.d.isEmpty();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
            a();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.a.onError(t);
            a();
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                if (d instanceof j4d) {
                    this.d = (j4d) d;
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

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            j4d<T> j4dVar = this.d;
            if (j4dVar == null || (mode & 4) != 0) {
                return 0;
            }
            int iRequestFusion = j4dVar.requestFusion(mode);
            if (iRequestFusion != 0) {
                this.e = iRequestFusion == 1;
            }
            return iRequestFusion;
        }
    }

    public h7b(deb<T> source, k8 onFinally) {
        super(source);
        this.b = onFinally;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
