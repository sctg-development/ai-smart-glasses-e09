package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class v16<T> extends vw5<T> implements p47 {
    public final zh2 b;

    public static final class a<T> extends f1<T> implements mh2 {
        public final oof<? super T> a;
        public o84 b;

        public a(oof<? super T> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.f1, defpackage.vof
        public void cancel() {
            this.b.dispose();
            this.b = c94.DISPOSED;
        }

        @Override // defpackage.mh2
        public void onComplete() {
            this.b = c94.DISPOSED;
            this.a.onComplete();
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            this.b = c94.DISPOSED;
            this.a.onError(e);
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            if (c94.validate(this.b, d)) {
                this.b = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public v16(zh2 source) {
        this.b = source;
    }

    @Override // defpackage.p47
    public zh2 source() {
        return this.b;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> observer) {
        this.b.subscribe(new a(observer));
    }
}
