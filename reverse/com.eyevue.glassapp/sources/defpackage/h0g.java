package defpackage;

import java.util.Queue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class h0g extends e6e {
    public final Queue<b> c;
    public final boolean d;
    public long e;
    public volatile long f;

    public static final class b implements Comparable<b> {
        public final long a;
        public final Runnable b;
        public final a c;
        public final long d;

        public b(a scheduler, long time, Runnable run, long count) {
            this.a = time;
            this.b = run;
            this.c = scheduler;
            this.d = count;
        }

        public String toString() {
            return String.format("TimedRunnable(time = %d, run = %s)", Long.valueOf(this.a), this.b.toString());
        }

        @Override // java.lang.Comparable
        public int compareTo(b o) {
            long j = this.a;
            long j2 = o.a;
            return j == j2 ? Long.compare(this.d, o.d) : Long.compare(j, j2);
        }
    }

    public h0g() {
        this(false);
    }

    public void advanceTimeBy(long delayTime, TimeUnit unit) {
        advanceTimeTo(this.f + unit.toNanos(delayTime), TimeUnit.NANOSECONDS);
    }

    public void advanceTimeTo(long delayTime, TimeUnit unit) {
        triggerActions(unit.toNanos(delayTime));
    }

    @Override // defpackage.e6e
    @iya
    public e6e.c createWorker() {
        return new a();
    }

    @Override // defpackage.e6e
    public long now(@iya TimeUnit unit) {
        return unit.convert(this.f, TimeUnit.NANOSECONDS);
    }

    public void triggerActions() {
        triggerActions(this.f);
    }

    public h0g(boolean useOnScheduleHook) {
        this.c = new PriorityBlockingQueue(11);
        this.d = useOnScheduleHook;
    }

    private void triggerActions(long targetTimeInNanoseconds) {
        while (true) {
            b bVarPeek = this.c.peek();
            if (bVarPeek == null) {
                break;
            }
            long j = bVarPeek.a;
            if (j > targetTimeInNanoseconds) {
                break;
            }
            if (j == 0) {
                j = this.f;
            }
            this.f = j;
            this.c.remove(bVarPeek);
            if (!bVarPeek.c.a) {
                bVarPeek.b.run();
            }
        }
        this.f = targetTimeInNanoseconds;
    }

    public h0g(long delayTime, TimeUnit unit) {
        this(delayTime, unit, false);
    }

    public h0g(long delayTime, TimeUnit unit, boolean useOnScheduleHook) {
        this.c = new PriorityBlockingQueue(11);
        this.f = unit.toNanos(delayTime);
        this.d = useOnScheduleHook;
    }

    public final class a extends e6e.c {
        public volatile boolean a;

        /* JADX INFO: renamed from: h0g$a$a, reason: collision with other inner class name */
        public final class C0384a extends AtomicReference<b> implements o84 {
            private static final long serialVersionUID = -7874968252110604360L;

            public C0384a(b timedAction) {
                lazySet(timedAction);
            }

            @Override // defpackage.o84
            public void dispose() {
                b andSet = getAndSet(null);
                if (andSet != null) {
                    h0g.this.c.remove(andSet);
                }
            }

            @Override // defpackage.o84
            public boolean isDisposed() {
                return get() == null;
            }
        }

        public a() {
        }

        @Override // defpackage.o84
        public void dispose() {
            this.a = true;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.a;
        }

        @Override // e6e.c
        public long now(@iya TimeUnit unit) {
            return h0g.this.now(unit);
        }

        @Override // e6e.c
        @iya
        public o84 schedule(@iya Runnable run, long delayTime, @iya TimeUnit unit) {
            if (this.a) {
                return ur4.INSTANCE;
            }
            if (h0g.this.d) {
                run = dxd.onSchedule(run);
            }
            long nanos = h0g.this.f + unit.toNanos(delayTime);
            h0g h0gVar = h0g.this;
            long j = h0gVar.e;
            h0gVar.e = 1 + j;
            b bVar = new b(this, nanos, run, j);
            h0g.this.c.add(bVar);
            return new C0384a(bVar);
        }

        @Override // e6e.c
        @iya
        public o84 schedule(@iya Runnable run) {
            if (this.a) {
                return ur4.INSTANCE;
            }
            if (h0g.this.d) {
                run = dxd.onSchedule(run);
            }
            h0g h0gVar = h0g.this;
            long j = h0gVar.e;
            h0gVar.e = 1 + j;
            b bVar = new b(this, 0L, run, j);
            h0g.this.c.add(bVar);
            return new C0384a(bVar);
        }
    }
}
