package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class a66<T> extends n1<T, T> {
    public final fm6<? super ww5<Object>, ? extends p1d<?>> c;

    public static final class a<T> extends c<T, Object> {
        private static final long serialVersionUID = -2680129890138081029L;

        public a(oof<? super T> oofVar, b56<Object> b56Var, vof vofVar) {
            super(oofVar, b56Var, vofVar);
        }

        @Override // defpackage.oof
        public void onComplete() {
            c(0);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.L.cancel();
            this.F.onError(th);
        }
    }

    public static final class b<T, U> extends AtomicInteger implements v76<Object>, vof {
        private static final long serialVersionUID = 2827772011130406689L;
        public final p1d<T> a;
        public final AtomicReference<vof> b = new AtomicReference<>();
        public final AtomicLong c = new AtomicLong();
        public c<T, U> d;

        public b(p1d<T> p1dVar) {
            this.a = p1dVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            cpf.cancel(this.b);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.d.cancel();
            this.d.F.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.d.cancel();
            this.d.F.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(Object obj) {
            if (getAndIncrement() == 0) {
                while (this.b.get() != cpf.CANCELLED) {
                    this.a.subscribe(this.d);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.deferredSetOnce(this.b, this.c, vofVar);
        }

        @Override // defpackage.vof
        public void request(long j) {
            cpf.deferredRequest(this.b, this.c, j);
        }
    }

    public static abstract class c<T, U> extends xof implements v76<T> {
        private static final long serialVersionUID = -5604623027276966720L;
        public final oof<? super T> F;
        public final b56<U> H;
        public final vof L;
        public long M;

        public c(oof<? super T> oofVar, b56<U> b56Var, vof vofVar) {
            super(false);
            this.F = oofVar;
            this.H = b56Var;
            this.L = vofVar;
        }

        public final void c(U u) {
            setSubscription(ps4.INSTANCE);
            long j = this.M;
            if (j != 0) {
                this.M = 0L;
                produced(j);
            }
            this.L.request(1L);
            this.H.onNext(u);
        }

        @Override // defpackage.xof, defpackage.vof
        public final void cancel() {
            super.cancel();
            this.L.cancel();
        }

        @Override // defpackage.oof
        public final void onNext(T t) {
            this.M++;
            this.F.onNext(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public final void onSubscribe(vof vofVar) {
            setSubscription(vofVar);
        }
    }

    public a66(ww5<T> ww5Var, fm6<? super ww5<Object>, ? extends p1d<?>> fm6Var) {
        super(ww5Var);
        this.c = fm6Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        vie vieVar = new vie(oofVar);
        b56<T> serialized = f1h.create(8).toSerialized();
        try {
            p1d p1dVar = (p1d) d3b.requireNonNull(this.c.apply(serialized), "handler returned a null Publisher");
            b bVar = new b(this.b);
            a aVar = new a(vieVar, serialized, bVar);
            bVar.d = aVar;
            oofVar.onSubscribe(aVar);
            p1dVar.subscribe(bVar);
            bVar.onNext(0);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            ps4.error(th, oofVar);
        }
    }
}
