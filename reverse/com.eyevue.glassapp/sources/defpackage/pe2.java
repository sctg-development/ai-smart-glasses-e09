package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class pe2<R> extends ww5<R> {
    public final ai2 b;
    public final p1d<? extends R> c;

    public pe2(ai2 ai2Var, p1d<? extends R> p1dVar) {
        this.b = ai2Var;
        this.c = p1dVar;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        this.b.subscribe(new a(oofVar, this.c));
    }

    public static final class a<R> extends AtomicReference<vof> implements v76<R>, nh2, vof {
        private static final long serialVersionUID = -8948264376121066672L;
        public final oof<? super R> a;
        public p1d<? extends R> b;
        public p84 c;
        public final AtomicLong d = new AtomicLong();

        public a(oof<? super R> oofVar, p1d<? extends R> p1dVar) {
            this.a = oofVar;
            this.b = p1dVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.dispose();
            cpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
            p1d<? extends R> p1dVar = this.b;
            if (p1dVar == null) {
                this.a.onComplete();
            } else {
                this.b = null;
                p1dVar.subscribe(this);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(R r) {
            this.a.onNext(r);
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            cpf.deferredRequest(this, this.d, j);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.deferredSetOnce(this, this.d, vofVar);
        }
    }
}
