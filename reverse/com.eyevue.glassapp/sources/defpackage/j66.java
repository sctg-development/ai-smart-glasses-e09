package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class j66<T> extends m1<T, T> {
    public final im6<? super vw5<Throwable>, ? extends p1d<?>> c;

    public static final class a<T> extends b66.c<T, Throwable> {
        private static final long serialVersionUID = -2680129890138081029L;

        public a(oof<? super T> actual, a56<Throwable> processor, vof receiver) {
            super(actual, processor, receiver);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.L.cancel();
            this.F.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            c(t);
        }
    }

    public j66(vw5<T> source, im6<? super vw5<Throwable>, ? extends p1d<?>> handler) {
        super(source);
        this.c = handler;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        wie wieVar = new wie(s);
        a56<T> serialized = g1h.create(8).toSerialized();
        try {
            p1d<?> p1dVarApply = this.c.apply(serialized);
            Objects.requireNonNull(p1dVarApply, "handler returned a null Publisher");
            p1d<?> p1dVar = p1dVarApply;
            b66.b bVar = new b66.b(this.b);
            a aVar = new a(wieVar, serialized, bVar);
            bVar.d = aVar;
            s.onSubscribe(aVar);
            p1dVar.subscribe(bVar);
            bVar.onNext(0);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            os4.error(th, s);
        }
    }
}
