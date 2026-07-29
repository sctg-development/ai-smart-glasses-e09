package defpackage;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class xo2 extends d6e implements i6e {
    public static final String C = "rx2.computation-threads";
    public static final int F = b(Runtime.getRuntime().availableProcessors(), Integer.getInteger(C, 0).intValue());
    public static final c H;
    public static final String L = "rx2.computation-priority";
    public static final b e;
    public static final String f = "RxComputationThreadPool";
    public static final fxd m;
    public final ThreadFactory c;
    public final AtomicReference<b> d;

    public static final class b implements i6e {
        public final int a;
        public final c[] b;
        public long c;

        public b(int i, ThreadFactory threadFactory) {
            this.a = i;
            this.b = new c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.b[i2] = new c(threadFactory);
            }
        }

        @Override // defpackage.i6e
        public void createWorkers(int i, i6e.a aVar) {
            int i2 = this.a;
            if (i2 == 0) {
                for (int i3 = 0; i3 < i; i3++) {
                    aVar.onWorker(i3, xo2.H);
                }
                return;
            }
            int i4 = ((int) this.c) % i2;
            for (int i5 = 0; i5 < i; i5++) {
                aVar.onWorker(i5, new a(this.b[i4]));
                i4++;
                if (i4 == i2) {
                    i4 = 0;
                }
            }
            this.c = i4;
        }

        public c getEventLoop() {
            int i = this.a;
            if (i == 0) {
                return xo2.H;
            }
            c[] cVarArr = this.b;
            long j = this.c;
            this.c = 1 + j;
            return cVarArr[(int) (j % ((long) i))];
        }

        public void shutdown() {
            for (c cVar : this.b) {
                cVar.dispose();
            }
        }
    }

    public static final class c extends ewa {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        c cVar = new c(new fxd("RxComputationShutdown"));
        H = cVar;
        cVar.dispose();
        fxd fxdVar = new fxd("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger(L, 5).intValue())), true);
        m = fxdVar;
        b bVar = new b(0, fxdVar);
        e = bVar;
        bVar.shutdown();
    }

    public xo2() {
        this(m);
    }

    public static int b(int i, int i2) {
        return (i2 <= 0 || i2 > i) ? i : i2;
    }

    @Override // defpackage.d6e
    @hya
    public d6e.c createWorker() {
        return new a(this.d.get().getEventLoop());
    }

    @Override // defpackage.i6e
    public void createWorkers(int i, i6e.a aVar) {
        d3b.verifyPositive(i, "number > 0 required");
        this.d.get().createWorkers(i, aVar);
    }

    @Override // defpackage.d6e
    @hya
    public p84 scheduleDirect(@hya Runnable runnable, long j, TimeUnit timeUnit) {
        return this.d.get().getEventLoop().scheduleDirect(runnable, j, timeUnit);
    }

    @Override // defpackage.d6e
    @hya
    public p84 schedulePeriodicallyDirect(@hya Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return this.d.get().getEventLoop().schedulePeriodicallyDirect(runnable, j, j2, timeUnit);
    }

    @Override // defpackage.d6e
    public void shutdown() {
        b bVar;
        b bVar2;
        do {
            bVar = this.d.get();
            bVar2 = e;
            if (bVar == bVar2) {
                return;
            }
        } while (!fra.a(this.d, bVar, bVar2));
        bVar.shutdown();
    }

    @Override // defpackage.d6e
    public void start() {
        b bVar = new b(F, this.c);
        if (fra.a(this.d, e, bVar)) {
            return;
        }
        bVar.shutdown();
    }

    public xo2(ThreadFactory threadFactory) {
        this.c = threadFactory;
        this.d = new AtomicReference<>(e);
        start();
    }

    public static final class a extends d6e.c {
        public final vv8 a;
        public final xm2 b;
        public final vv8 c;
        public final c d;
        public volatile boolean e;

        public a(c cVar) {
            this.d = cVar;
            vv8 vv8Var = new vv8();
            this.a = vv8Var;
            xm2 xm2Var = new xm2();
            this.b = xm2Var;
            vv8 vv8Var2 = new vv8();
            this.c = vv8Var2;
            vv8Var2.add(vv8Var);
            vv8Var2.add(xm2Var);
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.c.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.e;
        }

        @Override // d6e.c
        @hya
        public p84 schedule(@hya Runnable runnable) {
            return this.e ? vr4.INSTANCE : this.d.scheduleActual(runnable, 0L, TimeUnit.MILLISECONDS, this.a);
        }

        @Override // d6e.c
        @hya
        public p84 schedule(@hya Runnable runnable, long j, @hya TimeUnit timeUnit) {
            if (this.e) {
                return vr4.INSTANCE;
            }
            return this.d.scheduleActual(runnable, j, timeUnit, this.b);
        }
    }
}
