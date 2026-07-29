package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class i76<T> extends m1<T, T> {
    public final long c;

    public static final class a<T> implements u76<T>, vof {
        public final oof<? super T> a;
        public long b;
        public vof c;

        public a(oof<? super T> actual, long n) {
            this.a = actual;
            this.b = n;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            long j = this.b;
            if (j != 0) {
                this.b = j - 1;
            } else {
                this.a.onNext(t);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                long j = this.b;
                this.c = s;
                this.a.onSubscribe(this);
                s.request(j);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.c.request(n);
        }
    }

    public i76(vw5<T> source, long n) {
        super(source);
        this.c = n;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c));
    }
}
