package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class wh2 extends he2 {
    public final zh2 a;
    public final tu2<? super o84> b;
    public final tu2<? super Throwable> c;
    public final k8 d;
    public final k8 e;
    public final k8 f;
    public final k8 m;

    public final class a implements mh2, o84 {
        public final mh2 a;
        public o84 b;

        public a(mh2 downstream) {
            this.a = downstream;
        }

        public void a() {
            try {
                wh2.this.f.run();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(th);
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            try {
                wh2.this.m.run();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(th);
            }
            this.b.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.mh2
        public void onComplete() {
            if (this.b == c94.DISPOSED) {
                return;
            }
            try {
                wh2.this.d.run();
                wh2.this.e.run();
                this.a.onComplete();
                a();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            if (this.b == c94.DISPOSED) {
                dxd.onError(e);
                return;
            }
            try {
                wh2.this.c.accept(e);
                wh2.this.e.run();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                e = new an2(e, th);
            }
            this.a.onError(e);
            a();
        }

        @Override // defpackage.mh2
        public void onSubscribe(final o84 d) {
            try {
                wh2.this.b.accept(d);
                if (c94.validate(this.b, d)) {
                    this.b = d;
                    this.a.onSubscribe(this);
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                d.dispose();
                this.b = c94.DISPOSED;
                ur4.error(th, this.a);
            }
        }
    }

    public wh2(zh2 source, tu2<? super o84> onSubscribe, tu2<? super Throwable> onError, k8 onComplete, k8 onTerminate, k8 onAfterTerminate, k8 onDispose) {
        this.a = source;
        this.b = onSubscribe;
        this.c = onError;
        this.d = onComplete;
        this.e = onTerminate;
        this.f = onAfterTerminate;
        this.m = onDispose;
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 observer) {
        this.a.subscribe(new a(observer));
    }
}
