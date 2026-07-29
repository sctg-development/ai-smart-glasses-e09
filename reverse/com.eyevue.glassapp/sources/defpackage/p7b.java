package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class p7b<T> extends fr9<T> implements po6<T> {
    public final deb<T> a;
    public final long b;

    public static final class a<T> implements wgb<T>, o84 {
        public final yv9<? super T> a;
        public final long b;
        public o84 c;
        public long d;
        public boolean e;

        public a(yv9<? super T> actual, long index) {
            this.a = actual;
            this.b = index;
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
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.e) {
                dxd.onError(t);
            } else {
                this.e = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            long j = this.d;
            if (j != this.b) {
                this.d = j + 1;
                return;
            }
            this.e = true;
            this.c.dispose();
            this.a.onSuccess(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public p7b(deb<T> source, long index) {
        this.a = source;
        this.b = index;
    }

    @Override // defpackage.po6
    public c4b<T> fuseToObservable() {
        return dxd.onAssembly(new n7b(this.a, this.b, null, false));
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> t) {
        this.a.subscribe(new a(t, this.b));
    }
}
