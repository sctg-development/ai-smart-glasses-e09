package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class k06<T> extends n1<T, T> {
    public final long c;
    public final T d;
    public final boolean e;

    public static final class a<T> extends lw3<T> implements v76<T> {
        private static final long serialVersionUID = 4066607327284737757L;
        public final long L;
        public final T M;
        public final boolean N;
        public vof Q;
        public long X;
        public boolean Y;

        public a(oof<? super T> oofVar, long j, T t, boolean z) {
            super(oofVar);
            this.L = j;
            this.M = t;
            this.N = z;
        }

        @Override // defpackage.lw3, defpackage.vof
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
        public void onError(Throwable th) {
            if (this.Y) {
                exd.onError(th);
            } else {
                this.Y = true;
                this.a.onError(th);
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

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.Q, vofVar)) {
                this.Q = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public k06(ww5<T> ww5Var, long j, T t, boolean z) {
        super(ww5Var);
        this.c = j;
        this.d = t;
        this.e = z;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c, this.d, this.e));
    }
}
