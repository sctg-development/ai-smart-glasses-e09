package defpackage;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes5.dex */
public class yh5 {
    public static final String c = "FileLock";
    public static final long d = TimeUnit.MILLISECONDS.toNanos(100);

    @kya
    public final Map<String, AtomicInteger> a;

    @kya
    public final Map<String, Thread> b;

    public yh5(@kya Map<String, AtomicInteger> map, @kya Map<String, Thread> map2) {
        this.a = map;
        this.b = map2;
    }

    public boolean a(AtomicInteger atomicInteger) {
        return atomicInteger.get() <= 0;
    }

    public void b() {
        LockSupport.park(Long.valueOf(d));
    }

    public void c(@kya Thread thread) {
        LockSupport.unpark(thread);
    }

    public void decreaseLock(@kya String str) {
        AtomicInteger atomicInteger;
        Thread thread;
        synchronized (this.a) {
            atomicInteger = this.a.get(str);
        }
        if (atomicInteger == null || atomicInteger.decrementAndGet() != 0) {
            return;
        }
        u8h.d(c, "decreaseLock decrease lock-count to 0 " + str);
        synchronized (this.b) {
            try {
                thread = this.b.get(str);
                if (thread != null) {
                    this.b.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (thread != null) {
            u8h.d(c, "decreaseLock " + str + " unpark locked thread " + atomicInteger);
            c(thread);
        }
        synchronized (this.a) {
            this.a.remove(str);
        }
    }

    public void increaseLock(@kya String str) {
        AtomicInteger atomicInteger;
        synchronized (this.a) {
            atomicInteger = this.a.get(str);
        }
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
            synchronized (this.a) {
                this.a.put(str, atomicInteger);
            }
        }
        u8h.d(c, "increaseLock increase lock-count to " + atomicInteger.incrementAndGet() + str);
    }

    public void waitForRelease(@kya String str) {
        AtomicInteger atomicInteger;
        synchronized (this.a) {
            atomicInteger = this.a.get(str);
        }
        if (atomicInteger == null || atomicInteger.get() <= 0) {
            return;
        }
        synchronized (this.b) {
            this.b.put(str, Thread.currentThread());
        }
        u8h.d(c, "waitForRelease start " + str);
        while (!a(atomicInteger)) {
            b();
        }
        u8h.d(c, "waitForRelease finish " + str);
    }

    public yh5() {
        this(new HashMap(), new HashMap());
    }
}
