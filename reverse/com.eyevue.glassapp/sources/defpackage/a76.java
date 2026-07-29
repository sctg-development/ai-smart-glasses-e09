package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class a76<T> extends n1<T, T> {
    public final T c;
    public final boolean d;

    public static final class a<T> extends lw3<T> implements v76<T> {
        private static final long serialVersionUID = -5526049321428043809L;
        public final T L;
        public final boolean M;
        public vof N;
        public boolean Q;

        public a(oof<? super T> oofVar, T t, boolean z) {
            super(oofVar);
            this.L = t;
            this.M = z;
        }

        @Override // defpackage.lw3, defpackage.vof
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
        public void onError(Throwable th) {
            if (this.Q) {
                exd.onError(th);
            } else {
                this.Q = true;
                this.a.onError(th);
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

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.N, vofVar)) {
                this.N = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public a76(ww5<T> ww5Var, T t, boolean z) {
        super(ww5Var);
        this.c = t;
        this.d = z;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c, this.d));
    }
}
