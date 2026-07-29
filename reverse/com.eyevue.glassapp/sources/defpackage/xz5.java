package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class xz5<T> extends m1<T, T> {

    public static final class a<T> implements u76<T>, vof {
        public oof<? super T> a;
        public vof b;

        public a(oof<? super T> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.vof
        public void cancel() {
            vof vofVar = this.b;
            this.b = qr4.INSTANCE;
            this.a = qr4.asSubscriber();
            vofVar.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            oof<? super T> oofVar = this.a;
            this.b = qr4.INSTANCE;
            this.a = qr4.asSubscriber();
            oofVar.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            oof<? super T> oofVar = this.a;
            this.b = qr4.INSTANCE;
            this.a = qr4.asSubscriber();
            oofVar.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.b, s)) {
                this.b = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.b.request(n);
        }
    }

    public xz5(vw5<T> source) {
        super(source);
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s));
    }
}
