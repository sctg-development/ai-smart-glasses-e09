package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class nf2 extends he2 {
    public final zh2 a;
    public final e6e b;

    public static final class a implements mh2, o84, Runnable {
        public final mh2 a;
        public final e6e b;
        public o84 c;
        public volatile boolean d;

        public a(mh2 observer, e6e scheduler) {
            this.a = observer;
            this.b = scheduler;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.d = true;
            this.b.scheduleDirect(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d;
        }

        @Override // defpackage.mh2
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.a.onComplete();
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            if (this.d) {
                dxd.onError(e);
            } else {
                this.a.onError(e);
            }
        }

        @Override // defpackage.mh2
        public void onSubscribe(final o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.dispose();
            this.c = c94.DISPOSED;
        }
    }

    public nf2(zh2 source, e6e scheduler) {
        this.a = source;
        this.b = scheduler;
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
