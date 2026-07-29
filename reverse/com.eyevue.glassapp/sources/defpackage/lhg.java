package defpackage;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class lhg extends e6e {
    public static final lhg c = new lhg();

    public static final class a implements Runnable {
        public final Runnable a;
        public final c b;
        public final long c;

        public a(Runnable run, c worker, long execTime) {
            this.a = run;
            this.b = worker;
            this.c = execTime;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b.d) {
                return;
            }
            long jNow = this.b.now(TimeUnit.MILLISECONDS);
            long j = this.c;
            if (j > jNow) {
                try {
                    Thread.sleep(j - jNow);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    dxd.onError(e);
                    return;
                }
            }
            if (this.b.d) {
                return;
            }
            this.a.run();
        }
    }

    public static final class b implements Comparable<b> {
        public final Runnable a;
        public final long b;
        public final int c;
        public volatile boolean d;

        public b(Runnable run, Long execTime, int count) {
            this.a = run;
            this.b = execTime.longValue();
            this.c = count;
        }

        @Override // java.lang.Comparable
        public int compareTo(b that) {
            int iCompare = Long.compare(this.b, that.b);
            return iCompare == 0 ? Integer.compare(this.c, that.c) : iCompare;
        }
    }

    public static final class c extends e6e.c implements o84 {
        public final PriorityBlockingQueue<b> a = new PriorityBlockingQueue<>();
        public final AtomicInteger b = new AtomicInteger();
        public final AtomicInteger c = new AtomicInteger();
        public volatile boolean d;

        public final class a implements Runnable {
            public final b a;

            public a(b timedRunnable) {
                this.a = timedRunnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d = true;
                c.this.a.remove(this.a);
            }
        }

        public o84 a(Runnable action, long execTime) {
            if (this.d) {
                return ur4.INSTANCE;
            }
            b bVar = new b(action, Long.valueOf(execTime), this.c.incrementAndGet());
            this.a.add(bVar);
            if (this.b.getAndIncrement() != 0) {
                return o84.fromRunnable(new a(bVar));
            }
            int iAddAndGet = 1;
            while (!this.d) {
                b bVarPoll = this.a.poll();
                if (bVarPoll == null) {
                    iAddAndGet = this.b.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return ur4.INSTANCE;
                    }
                } else if (!bVarPoll.d) {
                    bVarPoll.a.run();
                }
            }
            this.a.clear();
            return ur4.INSTANCE;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.d = true;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d;
        }

        @Override // e6e.c
        @iya
        public o84 schedule(@iya Runnable action) {
            return a(action, now(TimeUnit.MILLISECONDS));
        }

        @Override // e6e.c
        @iya
        public o84 schedule(@iya Runnable action, long delayTime, @iya TimeUnit unit) {
            long jNow = now(TimeUnit.MILLISECONDS) + unit.toMillis(delayTime);
            return a(new a(action, this, jNow), jNow);
        }
    }

    public static lhg instance() {
        return c;
    }

    @Override // defpackage.e6e
    @iya
    public e6e.c createWorker() {
        return new c();
    }

    @Override // defpackage.e6e
    @iya
    public o84 scheduleDirect(@iya Runnable run) {
        dxd.onSchedule(run).run();
        return ur4.INSTANCE;
    }

    @Override // defpackage.e6e
    @iya
    public o84 scheduleDirect(@iya Runnable run, long delay, TimeUnit unit) {
        try {
            unit.sleep(delay);
            dxd.onSchedule(run).run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            dxd.onError(e);
        }
        return ur4.INSTANCE;
    }
}
