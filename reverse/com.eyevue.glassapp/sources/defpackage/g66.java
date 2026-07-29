package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class g66<T> extends n1<T, T> {
    public final sqc<? super Throwable> c;
    public final long d;

    public static final class a<T> extends AtomicInteger implements v76<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        public final oof<? super T> a;
        public final xof b;
        public final p1d<? extends T> c;
        public final sqc<? super Throwable> d;
        public long e;
        public long f;

        public a(oof<? super T> oofVar, long j, sqc<? super Throwable> sqcVar, xof xofVar, p1d<? extends T> p1dVar) {
            this.a = oofVar;
            this.b = xofVar;
            this.c = p1dVar;
            this.d = sqcVar;
            this.e = j;
        }

        public void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.b.isCancelled()) {
                    long j = this.f;
                    if (j != 0) {
                        this.f = 0L;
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
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            long j = this.e;
            if (j != Long.MAX_VALUE) {
                this.e = j - 1;
            }
            if (j == 0) {
                this.a.onError(th);
                return;
            }
            try {
                if (this.d.test(th)) {
                    a();
                } else {
                    this.a.onError(th);
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.a.onError(new zm2(th, th2));
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.f++;
            this.a.onNext(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            this.b.setSubscription(vofVar);
        }
    }

    public g66(ww5<T> ww5Var, long j, sqc<? super Throwable> sqcVar) {
        super(ww5Var);
        this.c = sqcVar;
        this.d = j;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        xof xofVar = new xof(false);
        oofVar.onSubscribe(xofVar);
        new a(oofVar, this.d, this.c, xofVar, this.b).a();
    }
}
