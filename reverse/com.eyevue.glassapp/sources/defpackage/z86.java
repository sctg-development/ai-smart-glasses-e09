package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class z86<T> extends n1<T, T> {
    public final long c;
    public final TimeUnit d;
    public final d6e e;

    public static final class a<T> extends AtomicLong implements v76<T>, vof, Runnable {
        private static final long serialVersionUID = -9102637559663639004L;
        public boolean C;
        public final oof<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final d6e.c d;
        public vof e;
        public final dhe f = new dhe();
        public volatile boolean m;

        public a(oof<? super T> oofVar, long j, TimeUnit timeUnit, d6e.c cVar) {
            this.a = oofVar;
            this.b = j;
            this.c = timeUnit;
            this.d = cVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.e.cancel();
            this.d.dispose();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.C) {
                return;
            }
            this.C = true;
            this.a.onComplete();
            this.d.dispose();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.C) {
                exd.onError(th);
                return;
            }
            this.C = true;
            this.a.onError(th);
            this.d.dispose();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.C || this.m) {
                return;
            }
            this.m = true;
            if (get() == 0) {
                this.C = true;
                cancel();
                this.a.onError(new rfa("Could not deliver value due to lack of requests"));
            } else {
                this.a.onNext(t);
                xm0.produced(this, 1L);
                p84 p84Var = this.f.get();
                if (p84Var != null) {
                    p84Var.dispose();
                }
                this.f.replace(this.d.schedule(this, this.b, this.c));
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.e, vofVar)) {
                this.e = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this, j);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.m = false;
        }
    }

    public z86(ww5<T> ww5Var, long j, TimeUnit timeUnit, d6e d6eVar) {
        super(ww5Var);
        this.c = j;
        this.d = timeUnit;
        this.e = d6eVar;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(new vie(oofVar), this.c, this.d, this.e.createWorker()));
    }
}
