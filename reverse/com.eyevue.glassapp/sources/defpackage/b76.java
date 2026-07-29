package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class b76<T> extends m1<T, T> {
    public final T c;
    public final boolean d;

    public static final class a<T> extends kw3<T> implements u76<T> {
        private static final long serialVersionUID = -5526049321428043809L;
        public final T L;
        public final boolean M;
        public vof N;
        public boolean Q;

        public a(oof<? super T> actual, T defaultValue, boolean failOnEmpty) {
            super(actual);
            this.L = defaultValue;
            this.M = failOnEmpty;
        }

        @Override // defpackage.kw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.N.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.Q) {
                return;
            }
            this.Q = true;
            T t = this.b;
            this.b = null;
            if (t == null) {
                t = this.L;
            }
            if (t != null) {
                complete(t);
            } else if (this.M) {
                this.a.onError(new NoSuchElementException());
            } else {
                this.a.onComplete();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.Q) {
                dxd.onError(t);
            } else {
                this.Q = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.Q) {
                return;
            }
            if (this.b == null) {
                this.b = t;
                return;
            }
            this.Q = true;
            this.N.cancel();
            this.a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.N, s)) {
                this.N = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
    }

    public b76(vw5<T> source, T defaultValue, boolean failOnEmpty) {
        super(source);
        this.c = defaultValue;
        this.d = failOnEmpty;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c, this.d));
    }
}
