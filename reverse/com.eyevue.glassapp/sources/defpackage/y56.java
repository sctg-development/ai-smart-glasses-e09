package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class y56<T> extends n1<T, T> {
    public final l91 c;

    public static final class a<T> extends AtomicInteger implements v76<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        public final oof<? super T> a;
        public final xof b;
        public final p1d<? extends T> c;
        public final l91 d;
        public long e;

        public a(oof<? super T> oofVar, l91 l91Var, xof xofVar, p1d<? extends T> p1dVar) {
            this.a = oofVar;
            this.b = xofVar;
            this.c = p1dVar;
            this.d = l91Var;
        }

        public void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.b.isCancelled()) {
                    long j = this.e;
                    if (j != 0) {
                        this.e = 0L;
                        this.b.produced(j);
                    }
                    this.c.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            try {
                if (this.d.getAsBoolean()) {
                    this.a.onComplete();
                } else {
                    a();
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.e++;
            this.a.onNext(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            this.b.setSubscription(vofVar);
        }
    }

    public y56(ww5<T> ww5Var, l91 l91Var) {
        super(ww5Var);
        this.c = l91Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        xof xofVar = new xof(false);
        oofVar.onSubscribe(xofVar);
        new a(oofVar, this.c, xofVar, this.b).a();
    }
}
