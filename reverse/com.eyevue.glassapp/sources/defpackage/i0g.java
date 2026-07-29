package defpackage;

import java.util.Queue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class i0g extends d6e {
    public final Queue<b> c = new PriorityBlockingQueue(11);
    public long d;
    public volatile long e;

    public static final class b implements Comparable<b> {
        public final long a;
        public final Runnable b;
        public final a c;
        public final long d;

        public b(a aVar, long j, Runnable runnable, long j2) {
            this.a = j;
            this.b = runnable;
            this.c = aVar;
            this.d = j2;
        }

        public String toString() {
            return String.format("TimedRunnable(time = %d, run = %s)", Long.valueOf(this.a), this.b.toString());
        }

        @Override // java.lang.Comparable
        public int compareTo(b bVar) {
            long j = this.a;
            long j2 = bVar.a;
            return j == j2 ? d3b.compare(this.d, bVar.d) : d3b.compare(j, j2);
        }
    }

    public i0g() {
    }

    public void advanceTimeBy(long j, TimeUnit timeUnit) {
        advanceTimeTo(this.e + timeUnit.toNanos(j), TimeUnit.NANOSECONDS);
    }

    public void advanceTimeTo(long j, TimeUnit timeUnit) {
        triggerActions(timeUnit.toNanos(j));
    }

    @Override // defpackage.d6e
    @hya
    public d6e.c createWorker() {
        return new a();
    }

    @Override // defpackage.d6e
    public long now(@hya TimeUnit timeUnit) {
        return timeUnit.convert(this.e, TimeUnit.NANOSECONDS);
    }

    public void triggerActions() {
        triggerActions(this.e);
    }

    private void triggerActions(long j) {
        while (true) {
            b bVarPeek = this.c.peek();
            if (bVarPeek == null) {
                break;
            }
            long j2 = bVarPeek.a;
            if (j2 > j) {
                break;
            }
            if (j2 == 0) {
                j2 = this.e;
            }
            this.e = j2;
            this.c.remove(bVarPeek);
            if (!bVarPeek.c.a) {
                bVarPeek.b.run();
            }
        }
        this.e = j;
    }

    public i0g(long j, TimeUnit timeUnit) {
        this.e = timeUnit.toNanos(j);
    }

    public final class a extends d6e.c {
        public volatile boolean a;

        /* JADX INFO: renamed from: i0g$a$a, reason: collision with other inner class name */
        public final class RunnableC0417a implements Runnable {
            public final b a;

            public RunnableC0417a(b bVar) {
                this.a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                i0g.this.c.remove(this.a);
            }
        }

        public a() {
        }

        @Override // defpackage.p84
        public void dispose() {
            this.a = true;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.a;
        }

        @Override // d6e.c
        public long now(@hya TimeUnit timeUnit) {
            return i0g.this.now(timeUnit);
        }

        @Override // d6e.c
        @hya
        public p84 schedule(@hya Runnable runnable, long j, @hya TimeUnit timeUnit) {
            if (this.a) {
                return vr4.INSTANCE;
            }
            long nanos = i0g.this.e + timeUnit.toNanos(j);
            i0g i0gVar = i0g.this;
            long j2 = i0gVar.d;
            i0gVar.d = 1 + j2;
            b bVar = new b(this, nanos, runnable, j2);
            i0g.this.c.add(bVar);
            return s94.fromRunnable(new RunnableC0417a(bVar));
        }

        @Override // d6e.c
        @hya
        public p84 schedule(@hya Runnable runnable) {
            if (this.a) {
                return vr4.INSTANCE;
            }
            i0g i0gVar = i0g.this;
            long j = i0gVar.d;
            i0gVar.d = 1 + j;
            b bVar = new b(this, 0L, runnable, j);
            i0g.this.c.add(bVar);
            return s94.fromRunnable(new RunnableC0417a(bVar));
        }
    }
}
