package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class bu9<T, R> extends ww5<R> {
    public final ow9<T> b;
    public final fm6<? super T, ? extends p1d<? extends R>> c;

    public bu9(ow9<T> ow9Var, fm6<? super T, ? extends p1d<? extends R>> fm6Var) {
        this.b = ow9Var;
        this.c = fm6Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        this.b.subscribe(new a(oofVar, this.c));
    }

    public static final class a<T, R> extends AtomicReference<vof> implements v76<R>, zv9<T>, vof {
        private static final long serialVersionUID = -8948264376121066672L;
        public final oof<? super R> a;
        public final fm6<? super T, ? extends p1d<? extends R>> b;
        public p84 c;
        public final AtomicLong d = new AtomicLong();

        public a(oof<? super R> oofVar, fm6<? super T, ? extends p1d<? extends R>> fm6Var) {
            this.a = oofVar;
            this.b = fm6Var;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.dispose();
            cpf.cancel(this);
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
        public void onNext(R r) {
            this.a.onNext(r);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            try {
                ((p1d) d3b.requireNonNull(this.b.apply(t), "The mapper returned a null Publisher")).subscribe(this);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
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
