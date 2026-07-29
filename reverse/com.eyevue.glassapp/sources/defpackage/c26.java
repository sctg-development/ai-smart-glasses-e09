package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class c26<T> extends vw5<T> {
    public final deb<T> b;

    public static final class a<T> implements wgb<T>, vof {
        public final oof<? super T> a;
        public o84 b;

        public a(oof<? super T> s) {
            this.a = s;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.b.dispose();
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
        public void onNext(T value) {
            this.a.onNext(value);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            this.b = d;
            this.a.onSubscribe(this);
        }

        @Override // defpackage.vof
        public void request(long n) {
        }
    }

    public c26(deb<T> upstream) {
        this.b = upstream;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe(new a(s));
    }
}
