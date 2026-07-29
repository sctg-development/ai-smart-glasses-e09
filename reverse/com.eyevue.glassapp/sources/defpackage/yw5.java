package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class yw5<T> extends m1<T, Boolean> {
    public final tqc<? super T> c;

    public static final class a<T> extends kw3<Boolean> implements u76<T> {
        private static final long serialVersionUID = -3521127104134758517L;
        public final tqc<? super T> L;
        public vof M;
        public boolean N;

        public a(oof<? super Boolean> actual, tqc<? super T> predicate) {
            super(actual);
            this.L = predicate;
        }

        @Override // defpackage.kw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.M.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.N) {
                return;
            }
            this.N = true;
            complete(Boolean.TRUE);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.N) {
                dxd.onError(t);
            } else {
                this.N = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.N) {
                return;
            }
            try {
                if (this.L.test(t)) {
                    return;
                }
                this.N = true;
                this.M.cancel();
                complete(Boolean.FALSE);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.M.cancel();
                onError(th);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.M, s)) {
                this.M = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
    }

    public yw5(vw5<T> source, tqc<? super T> predicate) {
        super(source);
        this.c = predicate;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super Boolean> s) {
        this.b.subscribe((u76) new a(s, this.c));
    }
}
