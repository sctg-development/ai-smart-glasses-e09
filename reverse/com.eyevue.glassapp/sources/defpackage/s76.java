package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class s76<T> extends n1<T, T> {
    public final d6e c;
    public final boolean d;

    public static final class a<T> extends AtomicReference<Thread> implements v76<T>, vof, Runnable {
        private static final long serialVersionUID = 8094547886072529208L;
        public final oof<? super T> a;
        public final d6e.c b;
        public final AtomicReference<vof> c = new AtomicReference<>();
        public final AtomicLong d = new AtomicLong();
        public final boolean e;
        public p1d<T> f;

        /* JADX INFO: renamed from: s76$a$a, reason: collision with other inner class name */
        public static final class RunnableC0641a implements Runnable {
            public final vof a;
            public final long b;

            public RunnableC0641a(vof vofVar, long j) {
                this.a = vofVar;
                this.b = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.request(this.b);
            }
        }

        public a(oof<? super T> oofVar, d6e.c cVar, p1d<T> p1dVar, boolean z) {
            this.a = oofVar;
            this.b = cVar;
            this.f = p1dVar;
            this.e = !z;
        }

        public void a(long j, vof vofVar) {
            if (this.e || Thread.currentThread() == get()) {
                vofVar.request(j);
            } else {
                this.b.schedule(new RunnableC0641a(vofVar, j));
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            cpf.cancel(this.c);
            this.b.dispose();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
            this.b.dispose();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
            this.b.dispose();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.setOnce(this.c, vofVar)) {
                long andSet = this.d.getAndSet(0L);
                if (andSet != 0) {
                    a(andSet, vofVar);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                vof vofVar = this.c.get();
                if (vofVar != null) {
                    a(j, vofVar);
                    return;
                }
                xm0.add(this.d, j);
                vof vofVar2 = this.c.get();
                if (vofVar2 != null) {
                    long andSet = this.d.getAndSet(0L);
                    if (andSet != 0) {
                        a(andSet, vofVar2);
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            lazySet(Thread.currentThread());
            p1d<T> p1dVar = this.f;
            this.f = null;
            p1dVar.subscribe(this);
        }
    }

    public s76(ww5<T> ww5Var, d6e d6eVar, boolean z) {
        super(ww5Var);
        this.c = d6eVar;
        this.d = z;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        d6e.c cVarCreateWorker = this.c.createWorker();
        a aVar = new a(oofVar, cVarCreateWorker, this.b, this.d);
        oofVar.onSubscribe(aVar);
        cVarCreateWorker.schedule(aVar);
    }
}
