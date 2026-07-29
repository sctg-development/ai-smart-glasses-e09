package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class l06<T> extends m1<T, T> {
    public final long c;
    public final T d;
    public final boolean e;

    public static final class a<T> extends kw3<T> implements u76<T> {
        private static final long serialVersionUID = 4066607327284737757L;
        public final long L;
        public final T M;
        public final boolean N;
        public vof Q;
        public long X;
        public boolean Y;

        public a(oof<? super T> actual, long index, T defaultValue, boolean errorOnFewer) {
            super(actual);
            this.L = index;
            this.M = defaultValue;
            this.N = errorOnFewer;
        }

        @Override // defpackage.kw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.Q.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.Y) {
                return;
            }
            this.Y = true;
            T t = this.M;
            if (t != null) {
                complete(t);
            } else if (this.N) {
                this.a.onError(new NoSuchElementException());
            } else {
                this.a.onComplete();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.Y) {
                dxd.onError(t);
            } else {
                this.Y = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.Y) {
                return;
            }
            long j = this.X;
            if (j != this.L) {
                this.X = j + 1;
                return;
            }
            this.Y = true;
            this.Q.cancel();
            complete(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.Q, s)) {
                this.Q = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
    }

    public l06(vw5<T> source, long index, T defaultValue, boolean errorOnFewer) {
        super(source);
        this.c = index;
        this.d = defaultValue;
        this.e = errorOnFewer;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c, this.d, this.e));
    }
}
