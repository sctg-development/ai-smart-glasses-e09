package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class hi2 extends ie2 {
    public final ai2 a;
    public final long b;
    public final TimeUnit c;
    public final d6e d;
    public final ai2 e;

    public final class a implements Runnable {
        public final AtomicBoolean a;
        public final xm2 b;
        public final nh2 c;

        /* JADX INFO: renamed from: hi2$a$a, reason: collision with other inner class name */
        public final class C0399a implements nh2 {
            public C0399a() {
            }

            @Override // defpackage.nh2
            public void onComplete() {
                a.this.b.dispose();
                a.this.c.onComplete();
            }

            @Override // defpackage.nh2
            public void onError(Throwable th) {
                a.this.b.dispose();
                a.this.c.onError(th);
            }

            @Override // defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                a.this.b.add(p84Var);
            }
        }

        public a(AtomicBoolean atomicBoolean, xm2 xm2Var, nh2 nh2Var) {
            this.a = atomicBoolean;
            this.b = xm2Var;
            this.c = nh2Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.compareAndSet(false, true)) {
                this.b.clear();
                ai2 ai2Var = hi2.this.e;
                if (ai2Var != null) {
                    ai2Var.subscribe(new C0399a());
                    return;
                }
                nh2 nh2Var = this.c;
                hi2 hi2Var = hi2.this;
                nh2Var.onError(new TimeoutException(az4.timeoutMessage(hi2Var.b, hi2Var.c)));
            }
        }
    }

    public static final class b implements nh2 {
        public final xm2 a;
        public final AtomicBoolean b;
        public final nh2 c;

        public b(xm2 xm2Var, AtomicBoolean atomicBoolean, nh2 nh2Var) {
            this.a = xm2Var;
            this.b = atomicBoolean;
            this.c = nh2Var;
        }

        @Override // defpackage.nh2
        public void onComplete() {
            if (this.b.compareAndSet(false, true)) {
                this.a.dispose();
                this.c.onComplete();
            }
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            if (!this.b.compareAndSet(false, true)) {
                exd.onError(th);
            } else {
                this.a.dispose();
                this.c.onError(th);
            }
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.a.add(p84Var);
        }
    }

    public hi2(ai2 ai2Var, long j, TimeUnit timeUnit, d6e d6eVar, ai2 ai2Var2) {
        this.a = ai2Var;
        this.b = j;
        this.c = timeUnit;
        this.d = d6eVar;
        this.e = ai2Var2;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        xm2 xm2Var = new xm2();
        nh2Var.onSubscribe(xm2Var);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        xm2Var.add(this.d.scheduleDirect(new a(atomicBoolean, xm2Var, nh2Var), this.b, this.c));
        this.a.subscribe(new b(xm2Var, atomicBoolean, nh2Var));
    }
}
