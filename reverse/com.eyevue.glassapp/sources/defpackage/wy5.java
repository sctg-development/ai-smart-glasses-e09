package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class wy5<T> extends n1<T, T> {
    public final ai2 c;

    public wy5(ww5<T> ww5Var, ai2 ai2Var) {
        super(ww5Var);
        this.c = ai2Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c));
    }

    public static final class a<T> extends AtomicReference<p84> implements v76<T>, nh2, vof {
        private static final long serialVersionUID = -7346385463600070225L;
        public final oof<? super T> a;
        public vof b;
        public ai2 c;
        public boolean d;

        public a(oof<? super T> oofVar, ai2 ai2Var) {
            this.a = oofVar;
            this.c = ai2Var;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.b.cancel();
            d94.dispose(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                this.a.onComplete();
                return;
            }
            this.d = true;
            this.b = cpf.CANCELLED;
            ai2 ai2Var = this.c;
            this.c = null;
            ai2Var.subscribe(this);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.b, vofVar)) {
                this.b = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.b.request(j);
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }
    }
}
