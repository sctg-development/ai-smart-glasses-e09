package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class q76<T> extends m1<T, T> {
    public final tqc<? super T> c;

    public static final class a<T> implements u76<T>, vof {
        public final oof<? super T> a;
        public final tqc<? super T> b;
        public vof c;
        public boolean d;

        public a(oof<? super T> actual, tqc<? super T> predicate) {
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
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                this.a.onNext(t);
                return;
            }
            try {
                if (this.b.test(t)) {
                    this.c.request(1L);
                } else {
                    this.d = true;
                    this.a.onNext(t);
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.c.cancel();
                this.a.onError(th);
            }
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

    public q76(vw5<T> source, tqc<? super T> predicate) {
        super(source);
        this.c = predicate;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c));
    }
}
