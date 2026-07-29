package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class s9b<T> extends he2 implements po6<T> {
    public final deb<T> a;

    public static final class a<T> implements wgb<T>, o84 {
        public final mh2 a;
        public o84 b;

        public a(mh2 t) {
            this.a = t;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.b.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.wgb
        public void onNext(T v) {
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            this.b = d;
            this.a.onSubscribe(this);
        }
    }

    public s9b(deb<T> source) {
        this.a = source;
    }

    @Override // defpackage.po6
    public c4b<T> fuseToObservable() {
        return dxd.onAssembly(new q9b(this.a));
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 t) {
        this.a.subscribe(new a(t));
    }
}
