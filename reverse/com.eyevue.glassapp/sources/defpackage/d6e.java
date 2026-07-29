package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d6e {
    public static boolean a = Boolean.getBoolean("rx2.scheduler.use-nanotime");
    public static final long b = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    public static final class a implements p84, Runnable, m6e {

        @hya
        public final Runnable a;

        @hya
        public final c b;

        @g1b
        public Thread c;

        public a(@hya Runnable runnable, @hya c cVar) {
            this.a = runnable;
            this.b = cVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.c == Thread.currentThread()) {
                c cVar = this.b;
                if (cVar instanceof ewa) {
                    ((ewa) cVar).shutdown();
                    return;
                }
            }
            this.b.dispose();
        }

        @Override // defpackage.m6e
        public Runnable getWrappedRunnable() {
            return this.a;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c = Thread.currentThread();
            try {
                this.a.run();
            } finally {
                dispose();
                this.c = null;
            }
        }
    }

    public static final class b implements p84, Runnable, m6e {

        @hya
        public final Runnable a;

        @hya
        public final c b;
        public volatile boolean c;

        public b(@hya Runnable runnable, @hya c cVar) {
            this.a = runnable;
            this.b = cVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c = true;
            this.b.dispose();
        }

        @Override // defpackage.m6e
        public Runnable getWrappedRunnable() {
            return this.a;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.c) {
                return;
            }
            try {
                this.a.run();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.b.dispose();
                throw az4.wrapOrThrow(th);
            }
        }
    }

    public static abstract class c implements p84 {

        public final class a implements Runnable, m6e {

            @hya
            public final Runnable a;

            @hya
            public final dhe b;
            public final long c;
            public long d;
            public long e;
            public long f;

            public a(@hya long j, Runnable runnable, @hya long j2, dhe dheVar, long j3) {
                this.a = runnable;
                this.b = dheVar;
                this.c = j3;
                this.e = j2;
                this.f = j;
            }

            @Override // defpackage.m6e
            public Runnable getWrappedRunnable() {
                return this.a;
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0034  */
            @Override // java.lang.Runnable
            public void run() {
                long j;
                this.a.run();
                if (this.b.isDisposed()) {
                    return;
                }
                c cVar = c.this;
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                long jNow = cVar.now(timeUnit);
                long j2 = d6e.b;
                long j3 = jNow + j2;
                long j4 = this.e;
                if (j3 >= j4) {
                    long j5 = this.c;
                    if (jNow >= j4 + j5 + j2) {
                        long j6 = this.c;
                        long j7 = jNow + j6;
                        long j8 = this.d + 1;
                        this.d = j8;
                        this.f = j7 - (j6 * j8);
                        j = j7;
                    } else {
                        long j9 = this.f;
                        long j10 = this.d + 1;
                        this.d = j10;
                        j = j9 + (j10 * j5);
                    }
                } else {
                    long j11 = this.c;
                    long j12 = jNow + j11;
                    long j13 = this.d + 1;
                    this.d = j13;
                    this.f = j12 - (j11 * j13);
                    j = j12;
                }
                this.e = jNow;
                this.b.replace(c.this.schedule(this, j - jNow, timeUnit));
            }
        }

        public long now(@hya TimeUnit timeUnit) {
            return d6e.a(timeUnit);
        }

        @hya
        public p84 schedule(@hya Runnable runnable) {
            return schedule(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        @hya
        public abstract p84 schedule(@hya Runnable runnable, long j, @hya TimeUnit timeUnit);

        @hya
        public p84 schedulePeriodically(@hya Runnable runnable, long j, long j2, @hya TimeUnit timeUnit) {
            dhe dheVar = new dhe();
            dhe dheVar2 = new dhe(dheVar);
            Runnable runnableOnSchedule = exd.onSchedule(runnable);
            long nanos = timeUnit.toNanos(j2);
            long jNow = now(TimeUnit.NANOSECONDS);
            p84 p84VarSchedule = schedule(new a(jNow + timeUnit.toNanos(j), runnableOnSchedule, jNow, dheVar2, nanos), j, timeUnit);
            if (p84VarSchedule == vr4.INSTANCE) {
                return p84VarSchedule;
            }
            dheVar.replace(p84VarSchedule);
            return dheVar2;
        }
    }

    public static long a(TimeUnit timeUnit) {
        return !a ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    public static long clockDriftTolerance() {
        return b;
    }

    @hya
    public abstract c createWorker();

    public long now(@hya TimeUnit timeUnit) {
        return a(timeUnit);
    }

    @hya
    public p84 scheduleDirect(@hya Runnable runnable) {
        return scheduleDirect(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    @hya
    public p84 schedulePeriodicallyDirect(@hya Runnable runnable, long j, long j2, @hya TimeUnit timeUnit) {
        c cVarCreateWorker = createWorker();
        b bVar = new b(exd.onSchedule(runnable), cVarCreateWorker);
        p84 p84VarSchedulePeriodically = cVarCreateWorker.schedulePeriodically(bVar, j, j2, timeUnit);
        return p84VarSchedulePeriodically == vr4.INSTANCE ? p84VarSchedulePeriodically : bVar;
    }

    public void shutdown() {
    }

    public void start() {
    }

    @hya
    public <S extends d6e & p84> S when(@hya fm6<ww5<ww5<ie2>>, ie2> fm6Var) {
        return new s6e(fm6Var, this);
    }

    @hya
    public p84 scheduleDirect(@hya Runnable runnable, long j, @hya TimeUnit timeUnit) {
        c cVarCreateWorker = createWorker();
        a aVar = new a(exd.onSchedule(runnable), cVarCreateWorker);
        cVarCreateWorker.schedule(aVar, j, timeUnit);
        return aVar;
    }
}
