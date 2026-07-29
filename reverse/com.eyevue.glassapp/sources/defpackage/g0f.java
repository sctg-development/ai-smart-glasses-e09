package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class g0f<T, R> extends ww5<R> {
    public final o2f<T> b;
    public final fm6<? super T, ? extends p1d<? extends R>> c;

    public g0f(o2f<T> o2fVar, fm6<? super T, ? extends p1d<? extends R>> fm6Var) {
        this.b = o2fVar;
        this.c = fm6Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        this.b.subscribe(new a(oofVar, this.c));
    }

    public static final class a<S, T> extends AtomicLong implements m1f<S>, v76<T>, vof {
        private static final long serialVersionUID = 7759721921468635667L;
        public final oof<? super T> a;
        public final fm6<? super S, ? extends p1d<? extends T>> b;
        public final AtomicReference<vof> c = new AtomicReference<>();
        public p84 d;

        public a(oof<? super T> oofVar, fm6<? super S, ? extends p1d<? extends T>> fm6Var) {
            this.a = oofVar;
            this.b = fm6Var;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.d.dispose();
            cpf.cancel(this.c);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.d = p84Var;
            this.a.onSubscribe(this);
        }

        @Override // defpackage.m1f
        public void onSuccess(S s) {
            try {
                ((p1d) d3b.requireNonNull(this.b.apply(s), "the mapper returned a null Publisher")).subscribe(this);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            cpf.deferredRequest(this.c, this, j);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.deferredSetOnce(this.c, this, vofVar);
        }
    }
}
