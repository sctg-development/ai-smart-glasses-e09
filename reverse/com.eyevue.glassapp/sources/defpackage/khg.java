package defpackage;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class khg extends d6e {
    public static final khg c = new khg();

    public static final class a implements Runnable {
        public final Runnable a;
        public final c b;
        public final long c;

        public a(Runnable runnable, c cVar, long j) {
            this.a = runnable;
            this.b = cVar;
            this.c = j;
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
                    exd.onError(e);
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

        public b(Runnable runnable, Long l, int i) {
            this.a = runnable;
            this.b = l.longValue();
            this.c = i;
        }

        @Override // java.lang.Comparable
        public int compareTo(b bVar) {
            int iCompare = d3b.compare(this.b, bVar.b);
            return iCompare == 0 ? d3b.compare(this.c, bVar.c) : iCompare;
        }
    }

    public static final class c extends d6e.c implements p84 {
        public final PriorityBlockingQueue<b> a = new PriorityBlockingQueue<>();
        public final AtomicInteger b = new AtomicInteger();
        public final AtomicInteger c = new AtomicInteger();
        public volatile boolean d;

        public final class a implements Runnable {
            public final b a;

            public a(b bVar) {
                this.a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d = true;
                c.this.a.remove(this.a);
            }
        }

        public p84 a(Runnable runnable, long j) {
            if (this.d) {
                return vr4.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j), this.c.incrementAndGet());
            this.a.add(bVar);
            if (this.b.getAndIncrement() != 0) {
                return s94.fromRunnable(new a(bVar));
            }
            int iAddAndGet = 1;
            while (!this.d) {
                b bVarPoll = this.a.poll();
                if (bVarPoll == null) {
                    iAddAndGet = this.b.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return vr4.INSTANCE;
                    }
                } else if (!bVarPoll.d) {
                    bVarPoll.a.run();
                }
            }
            this.a.clear();
            return vr4.INSTANCE;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.d = true;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d;
        }

        @Override // d6e.c
        @hya
        public p84 schedule(@hya Runnable runnable) {
            return a(runnable, now(TimeUnit.MILLISECONDS));
        }

        @Override // d6e.c
        @hya
        public p84 schedule(@hya Runnable runnable, long j, @hya TimeUnit timeUnit) {
            long jNow = now(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j);
            return a(new a(runnable, this, jNow), jNow);
        }
    }

    public static khg instance() {
        return c;
    }

    @Override // defpackage.d6e
    @hya
    public d6e.c createWorker() {
        return new c();
    }

    @Override // defpackage.d6e
    @hya
    public p84 scheduleDirect(@hya Runnable runnable) {
        exd.onSchedule(runnable).run();
        return vr4.INSTANCE;
    }

    @Override // defpackage.d6e
    @hya
    public p84 scheduleDirect(@hya Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            exd.onSchedule(runnable).run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            exd.onError(e);
        }
        return vr4.INSTANCE;
    }
}
