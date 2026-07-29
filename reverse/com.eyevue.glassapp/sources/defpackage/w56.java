package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class w56<T> extends n1<T, T> {
    public final long c;

    public static final class a<T> extends AtomicInteger implements v76<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        public final oof<? super T> a;
        public final xof b;
        public final p1d<? extends T> c;
        public long d;
        public long e;

        public a(oof<? super T> oofVar, long j, xof xofVar, p1d<? extends T> p1dVar) {
            this.a = oofVar;
            this.b = xofVar;
            this.c = p1dVar;
            this.d = j;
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
            long j = this.d;
            if (j != Long.MAX_VALUE) {
                this.d = j - 1;
            }
            if (j != 0) {
                a();
            } else {
                this.a.onComplete();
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

    public w56(ww5<T> ww5Var, long j) {
        super(ww5Var);
        this.c = j;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        xof xofVar = new xof(false);
        oofVar.onSubscribe(xofVar);
        long j = this.c;
        new a(oofVar, j != Long.MAX_VALUE ? j - 1 : Long.MAX_VALUE, xofVar, this.b).a();
    }
}
