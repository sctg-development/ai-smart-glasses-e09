package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class r46<T> extends m1<T, T> {
    public final tqc<? super Throwable> c;

    public static final class a<T> implements u76<T>, vof {
        public final oof<? super T> a;
        public final tqc<? super Throwable> b;
        public vof c;

        public a(oof<? super T> actual, tqc<? super Throwable> predicate) {
            this.a = actual;
            this.b = predicate;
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
        public void onError(Throwable e) {
            try {
                if (this.b.test(e)) {
                    this.a.onComplete();
                } else {
                    this.a.onError(e);
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(new an2(e, th));
            }
        }

        @Override // defpackage.oof
        public void onNext(T value) {
            this.a.onNext(value);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.c.request(n);
        }
    }

    public r46(vw5<T> source, tqc<? super Throwable> predicate) {
        super(source);
        this.c = predicate;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> observer) {
        this.b.subscribe((u76) new a(observer, this.c));
    }
}
