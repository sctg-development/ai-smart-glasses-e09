package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class e66<T> extends n1<T, T> {
    public final iz0<? super Integer, ? super Throwable> c;

    public static final class a<T> extends AtomicInteger implements v76<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        public final oof<? super T> a;
        public final xof b;
        public final p1d<? extends T> c;
        public final iz0<? super Integer, ? super Throwable> d;
        public int e;
        public long f;

        public a(oof<? super T> oofVar, iz0<? super Integer, ? super Throwable> iz0Var, xof xofVar, p1d<? extends T> p1dVar) {
            this.a = oofVar;
            this.b = xofVar;
            this.c = p1dVar;
            this.d = iz0Var;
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
            try {
                iz0<? super Integer, ? super Throwable> iz0Var = this.d;
                int i = this.e + 1;
                this.e = i;
                if (iz0Var.test(Integer.valueOf(i), th)) {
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

    public e66(ww5<T> ww5Var, iz0<? super Integer, ? super Throwable> iz0Var) {
        super(ww5Var);
        this.c = iz0Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        xof xofVar = new xof(false);
        oofVar.onSubscribe(xofVar);
        new a(oofVar, this.c, xofVar, this.b).a();
    }
}
