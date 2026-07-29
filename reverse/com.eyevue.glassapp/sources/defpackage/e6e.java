package defpackage;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e6e {
    public static boolean a = Boolean.getBoolean("rx3.scheduler.use-nanotime");
    public static final long b = a(Long.getLong("rx3.scheduler.drift-tolerance", 15).longValue(), System.getProperty("rx3.scheduler.drift-tolerance-unit", "minutes"));

    public static final class a implements o84, Runnable, n6e {

        @iya
        public final Runnable a;

        @iya
        public final c b;

        @h1b
        public Thread c;

        public a(@iya Runnable decoratedRun, @iya c w) {
            this.a = decoratedRun;
            this.b = w;
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.c == Thread.currentThread()) {
                c cVar = this.b;
                if (cVar instanceof dwa) {
                    ((dwa) cVar).shutdown();
                    return;
                }
            }
            this.b.dispose();
        }

        @Override // defpackage.n6e
        public Runnable getWrappedRunnable() {
            return this.a;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c = Thread.currentThread();
            try {
                this.a.run();
                dispose();
                this.c = null;
            } catch (Throwable th) {
                try {
                    dxd.onError(th);
                    throw th;
                } catch (Throwable th2) {
                    dispose();
                    this.c = null;
                    throw th2;
                }
            }
        }
    }

    public static final class b implements o84, Runnable, n6e {

        @iya
        public final Runnable a;

        @iya
        public final c b;
        public volatile boolean c;

        public b(@iya Runnable run, @iya c worker) {
            this.a = run;
            this.b = worker;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c = true;
            this.b.dispose();
        }

        @Override // defpackage.n6e
        public Runnable getWrappedRunnable() {
            return this.a;
        }

        @Override // defpackage.o84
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
                dispose();
                dxd.onError(th);
                throw th;
            }
        }
    }

    public static abstract class c implements o84 {

        public final class a implements Runnable, n6e {

            @iya
            public final Runnable a;

            @iya
            public final che b;
            public final long c;
            public long d;
            public long e;
            public long f;

            public a(@iya long firstStartInNanoseconds, Runnable decoratedRun, @iya long firstNowNanoseconds, che sd, long periodInNanoseconds) {
                this.a = decoratedRun;
                this.b = sd;
                this.c = periodInNanoseconds;
                this.e = firstNowNanoseconds;
                this.f = firstStartInNanoseconds;
            }

            @Override // defpackage.n6e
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
                long j2 = e6e.b;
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

        public long now(@iya TimeUnit unit) {
            return e6e.b(unit);
        }

        @iya
        public o84 schedule(@iya Runnable run) {
            return schedule(run, 0L, TimeUnit.NANOSECONDS);
        }

        @iya
        public abstract o84 schedule(@iya Runnable run, long delay, @iya TimeUnit unit);

        @iya
        public o84 schedulePeriodically(@iya Runnable run, final long initialDelay, final long period, @iya final TimeUnit unit) {
            che cheVar = new che();
            che cheVar2 = new che(cheVar);
            Runnable runnableOnSchedule = dxd.onSchedule(run);
            long nanos = unit.toNanos(period);
            long jNow = now(TimeUnit.NANOSECONDS);
            o84 o84VarSchedule = schedule(new a(jNow + unit.toNanos(initialDelay), runnableOnSchedule, jNow, cheVar2, nanos), initialDelay, unit);
            if (o84VarSchedule == ur4.INSTANCE) {
                return o84VarSchedule;
            }
            cheVar.replace(o84VarSchedule);
            return cheVar2;
        }
    }

    public static long a(long time, String timeUnit) {
        if ("seconds".equalsIgnoreCase(timeUnit)) {
            return TimeUnit.SECONDS.toNanos(time);
        }
        return "milliseconds".equalsIgnoreCase(timeUnit) ? TimeUnit.MILLISECONDS.toNanos(time) : TimeUnit.MINUTES.toNanos(time);
    }

    public static long b(TimeUnit unit) {
        return !a ? unit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : unit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    public static long clockDriftTolerance() {
        return b;
    }

    @iya
    public abstract c createWorker();

    public long now(@iya TimeUnit unit) {
        return b(unit);
    }

    @iya
    public o84 scheduleDirect(@iya Runnable run) {
        return scheduleDirect(run, 0L, TimeUnit.NANOSECONDS);
    }

    @iya
    public o84 schedulePeriodicallyDirect(@iya Runnable run, long initialDelay, long period, @iya TimeUnit unit) {
        c cVarCreateWorker = createWorker();
        b bVar = new b(dxd.onSchedule(run), cVarCreateWorker);
        o84 o84VarSchedulePeriodically = cVarCreateWorker.schedulePeriodically(bVar, initialDelay, period, unit);
        return o84VarSchedulePeriodically == ur4.INSTANCE ? o84VarSchedulePeriodically : bVar;
    }

    public void shutdown() {
    }

    public void start() {
    }

    @iya
    public <S extends e6e & o84> S when(@iya im6<vw5<vw5<he2>>, he2> combine) {
        Objects.requireNonNull(combine, "combine is null");
        return new t6e(combine, this);
    }

    @iya
    public o84 scheduleDirect(@iya Runnable run, long delay, @iya TimeUnit unit) {
        c cVarCreateWorker = createWorker();
        a aVar = new a(dxd.onSchedule(run), cVarCreateWorker);
        cVarCreateWorker.schedule(aVar, delay, unit);
        return aVar;
    }
}
