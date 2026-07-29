package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes6.dex */
public final class j76<T> extends n1<T, T> {
    public final int c;

    public static final class a<T> extends ArrayDeque<T> implements v76<T>, vof {
        private static final long serialVersionUID = -3807491841935125653L;
        public final oof<? super T> a;
        public final int b;
        public vof c;

        public a(oof<? super T> oofVar, int i) {
            super(i);
            this.a = oofVar;
            this.b = i;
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
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.b == size()) {
                this.a.onNext(poll());
            } else {
                this.c.request(1L);
            }
            offer(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                this.c = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.c.request(j);
        }
    }

    public j76(ww5<T> ww5Var, int i) {
        super(ww5Var);
        this.c = i;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c));
    }
}
