package defpackage;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class vje implements Executor, Runnable {
    public static final Logger d = Logger.getLogger(vje.class.getName());
    public static final b e = getAtomicHelper();
    public static final int f = 0;
    public static final int m = -1;
    public Executor a;
    public final Queue<Runnable> b = new ConcurrentLinkedQueue();
    public volatile int c = 0;

    public static abstract class b {
        private b() {
        }

        public abstract boolean runStateCompareAndSet(vje vjeVar, int i, int i2);

        public abstract void runStateSet(vje vjeVar, int i);
    }

    public static final class c extends b {
        public final AtomicIntegerFieldUpdater<vje> a;

        @Override // vje.b
        public boolean runStateCompareAndSet(vje vjeVar, int i, int i2) {
            return this.a.compareAndSet(vjeVar, i, i2);
        }

        @Override // vje.b
        public void runStateSet(vje vjeVar, int i) {
            this.a.set(vjeVar, i);
        }

        private c(AtomicIntegerFieldUpdater<vje> atomicIntegerFieldUpdater) {
            super();
            this.a = atomicIntegerFieldUpdater;
        }
    }

    public static final class d extends b {
        private d() {
            super();
        }

        @Override // vje.b
        public boolean runStateCompareAndSet(vje vjeVar, int i, int i2) {
            synchronized (vjeVar) {
                try {
                    if (vjeVar.c != i) {
                        return false;
                    }
                    vjeVar.c = i2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // vje.b
        public void runStateSet(vje vjeVar, int i) {
            synchronized (vjeVar) {
                vjeVar.c = i;
            }
        }
    }

    public vje(Executor executor) {
        bqc.checkNotNull(executor, "'executor' must not be null.");
        this.a = executor;
    }

    private static b getAtomicHelper() {
        try {
            return new c(AtomicIntegerFieldUpdater.newUpdater(vje.class, "c"));
        } catch (Throwable th) {
            d.log(Level.SEVERE, "FieldUpdaterAtomicHelper failed", th);
            return new d();
        }
    }

    private void schedule(@i1b Runnable runnable) {
        if (e.runStateCompareAndSet(this, 0, -1)) {
            try {
                this.a.execute(this);
            } catch (Throwable th) {
                if (runnable != null) {
                    this.b.remove(runnable);
                }
                e.runStateSet(this, 0);
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.b.add((Runnable) bqc.checkNotNull(runnable, "'r' must not be null."));
        schedule(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnablePoll;
        try {
            Executor executor = this.a;
            while (executor == this.a && (runnablePoll = this.b.poll()) != null) {
                try {
                    runnablePoll.run();
                } catch (RuntimeException e2) {
                    d.log(Level.SEVERE, "Exception while executing runnable " + runnablePoll, (Throwable) e2);
                }
            }
            e.runStateSet(this, 0);
            if (this.b.isEmpty()) {
                return;
            }
            schedule(null);
        } catch (Throwable th) {
            e.runStateSet(this, 0);
            throw th;
        }
    }

    public void setExecutor(Executor executor) {
        bqc.checkNotNull(executor, "'executor' must not be null.");
        this.a = executor;
    }
}
