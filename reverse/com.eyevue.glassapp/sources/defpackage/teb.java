package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class teb<T> extends w3<T, T> {
    public final long b;

    public static final class a<T> implements wgb<T>, o84 {
        public final wgb<? super T> a;
        public boolean b;
        public o84 c;
        public long d;

        public a(wgb<? super T> actual, long limit) {
            this.a = actual;
            this.d = limit;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.b) {
                return;
            }
            this.b = true;
            this.c.dispose();
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.b) {
                dxd.onError(t);
                return;
            }
            this.b = true;
            this.c.dispose();
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.b) {
                return;
            }
            long j = this.d;
            long j2 = j - 1;
            this.d = j2;
            if (j > 0) {
                boolean z = j2 == 0;
                this.a.onNext(t);
                if (z) {
                    onComplete();
                }
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                if (this.d != 0) {
                    this.a.onSubscribe(this);
                    return;
                }
                this.b = true;
                d.dispose();
                ur4.complete(this.a);
            }
        }
    }

    public teb(deb<T> source, long limit) {
        super(source);
        this.b = limit;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
