package com.blankj.utilcode.util;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import defpackage.em1;
import defpackage.gy;
import defpackage.kya;
import defpackage.nu7;
import defpackage.wja;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
public final class k {
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static final Map<Integer, Map<Integer, ExecutorService>> b = new HashMap();
    public static final Map<g, ExecutorService> c = new ConcurrentHashMap();
    public static final int d = Runtime.getRuntime().availableProcessors();
    public static final Timer e = new Timer();
    public static final byte f = -1;
    public static final byte g = -2;
    public static final byte h = -4;
    public static final byte i = -8;
    public static Executor j;

    public static class a extends TimerTask {
        public final /* synthetic */ ExecutorService a;
        public final /* synthetic */ g b;

        public a(ExecutorService executorService, g gVar) {
            this.a = executorService;
            this.b = gVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.a.execute(this.b);
        }
    }

    public static class b extends TimerTask {
        public final /* synthetic */ ExecutorService a;
        public final /* synthetic */ g b;

        public b(ExecutorService executorService, g gVar) {
            this.a = executorService;
            this.b = gVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.a.execute(this.b);
        }
    }

    public static class c implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(@kya Runnable runnable) {
            if (runnable == null) {
                throw new NullPointerException("Argument 'command' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            k.runOnUiThread(runnable);
        }
    }

    public static final class d extends LinkedBlockingQueue<Runnable> {
        public volatile h a;
        public int b;

        public d() {
            this.b = Integer.MAX_VALUE;
        }

        @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
        public boolean offer(@kya Runnable runnable) {
            if (runnable == null) {
                throw new NullPointerException("Argument 'runnable' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            if (this.b > size() || this.a == null || this.a.getPoolSize() >= this.a.getMaximumPoolSize()) {
                return super.offer(runnable);
            }
            return false;
        }

        public d(boolean z) {
            this.b = Integer.MAX_VALUE;
            if (z) {
                this.b = 0;
            }
        }

        public d(int i) {
            this.b = i;
        }
    }

    public static abstract class e<T> extends g<T> {
        @Override // com.blankj.utilcode.util.k.g
        public void onCancel() {
            Log.e("ThreadUtils", "onCancel: " + Thread.currentThread());
        }

        @Override // com.blankj.utilcode.util.k.g
        public void onFail(Throwable th) {
            Log.e("ThreadUtils", "onFail: ", th);
        }
    }

    public static abstract class g<T> implements Runnable {
        public static final int C = 0;
        public static final int F = 1;
        public static final int H = 2;
        public static final int L = 3;
        public static final int M = 4;
        public static final int N = 5;
        public static final int Q = 6;
        public final AtomicInteger a = new AtomicInteger(0);
        public volatile boolean b;
        public volatile Thread c;
        public Timer d;
        public long e;
        public f f;
        public Executor m;

        public class a extends TimerTask {
            public a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (g.this.isDone() || g.this.f == null) {
                    return;
                }
                g.this.timeout();
                g.this.f.onTimeout();
                g.this.d();
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ Object a;

            public b(Object obj) {
                this.a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                g.this.onSuccess(this.a);
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ Object a;

            public c(Object obj) {
                this.a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                g.this.onSuccess(this.a);
                g.this.d();
            }
        }

        public class d implements Runnable {
            public final /* synthetic */ Throwable a;

            public d(Throwable th) {
                this.a = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.onFail(this.a);
                g.this.d();
            }
        }

        public class e implements Runnable {
            public e() {
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.onCancel();
                g.this.d();
            }
        }

        public interface f {
            void onTimeout();
        }

        private Executor getDeliver() {
            Executor executor = this.m;
            return executor == null ? k.getGlobalDeliver() : executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSchedule(boolean z) {
            this.b = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void timeout() {
            synchronized (this.a) {
                try {
                    if (this.a.get() > 1) {
                        return;
                    }
                    this.a.set(6);
                    if (this.c != null) {
                        this.c.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void cancel() {
            cancel(true);
        }

        @em1
        public void d() {
            k.c.remove(this);
            Timer timer = this.d;
            if (timer != null) {
                timer.cancel();
                this.d = null;
                this.f = null;
            }
        }

        public abstract T doInBackground() throws Throwable;

        public boolean isCanceled() {
            return this.a.get() >= 4;
        }

        public boolean isDone() {
            return this.a.get() > 1;
        }

        public abstract void onCancel();

        public abstract void onFail(Throwable th);

        public abstract void onSuccess(T t);

        @Override // java.lang.Runnable
        public void run() {
            if (this.b) {
                if (this.c == null) {
                    if (!this.a.compareAndSet(0, 1)) {
                        return;
                    }
                    this.c = Thread.currentThread();
                    if (this.f != null) {
                        Log.w("ThreadUtils", "Scheduled task doesn't support timeout.");
                    }
                } else if (this.a.get() != 1) {
                    return;
                }
            } else {
                if (!this.a.compareAndSet(0, 1)) {
                    return;
                }
                this.c = Thread.currentThread();
                if (this.f != null) {
                    Timer timer = new Timer();
                    this.d = timer;
                    timer.schedule(new a(), this.e);
                }
            }
            try {
                T tDoInBackground = doInBackground();
                if (this.b) {
                    if (this.a.get() != 1) {
                        return;
                    }
                    getDeliver().execute(new b(tDoInBackground));
                } else if (this.a.compareAndSet(1, 3)) {
                    getDeliver().execute(new c(tDoInBackground));
                }
            } catch (InterruptedException unused) {
                this.a.compareAndSet(4, 5);
            } catch (Throwable th) {
                if (this.a.compareAndSet(1, 2)) {
                    getDeliver().execute(new d(th));
                }
            }
        }

        public g<T> setDeliver(Executor executor) {
            this.m = executor;
            return this;
        }

        public g<T> setTimeout(long j, f fVar) {
            this.e = j;
            this.f = fVar;
            return this;
        }

        public void cancel(boolean z) {
            synchronized (this.a) {
                try {
                    if (this.a.get() > 1) {
                        return;
                    }
                    this.a.set(4);
                    if (z && this.c != null) {
                        this.c.interrupt();
                    }
                    getDeliver().execute(new e());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final class h extends ThreadPoolExecutor {
        public final AtomicInteger a;
        public d b;

        public h(int i, int i2, long j, TimeUnit timeUnit, d dVar, ThreadFactory threadFactory) {
            super(i, i2, j, timeUnit, dVar, threadFactory);
            this.a = new AtomicInteger();
            dVar.a = this;
            this.b = dVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static ExecutorService createPool(int i, int i2) {
            if (i == -8) {
                return new h(k.d + 1, (k.d * 2) + 1, 30L, TimeUnit.SECONDS, new d(true), new i("cpu", i2));
            }
            if (i == -4) {
                return new h((k.d * 2) + 1, (k.d * 2) + 1, 30L, TimeUnit.SECONDS, new d(), new i("io", i2));
            }
            if (i == -2) {
                return new h(0, 128, 60L, TimeUnit.SECONDS, new d(true), new i("cached", i2));
            }
            if (i == -1) {
                return new h(1, 1, 0L, TimeUnit.MILLISECONDS, new d(), new i("single", i2));
            }
            return new h(i, i, 0L, TimeUnit.MILLISECONDS, new d(), new i("fixed(" + i + wja.d, i2));
        }

        private int getSubmittedCount() {
            return this.a.get();
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void afterExecute(Runnable runnable, Throwable th) {
            this.a.decrementAndGet();
            super.afterExecute(runnable, th);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
        public void execute(@kya Runnable runnable) {
            if (runnable == null) {
                throw new NullPointerException("Argument 'command' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            if (isShutdown()) {
                return;
            }
            this.a.incrementAndGet();
            try {
                super.execute(runnable);
            } catch (RejectedExecutionException unused) {
                Log.e("ThreadUtils", "This will not happen!");
                this.b.offer(runnable);
            } catch (Throwable unused2) {
                this.a.decrementAndGet();
            }
        }
    }

    public static final class i extends AtomicLong implements ThreadFactory {
        public static final AtomicInteger d = new AtomicInteger(1);
        private static final long serialVersionUID = -9209200509960368598L;
        public final String a;
        public final int b;
        public final boolean c;

        public class a extends Thread {
            public a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    super.run();
                } catch (Throwable th) {
                    Log.e("ThreadUtils", "Request threw uncaught throwable", th);
                }
            }
        }

        public class b implements Thread.UncaughtExceptionHandler {
            public b() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                System.out.println(th);
            }
        }

        public i(String str, int i) {
            this(str, i, false);
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@kya Runnable runnable) {
            if (runnable == null) {
                throw new NullPointerException("Argument 'r' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            a aVar = new a(runnable, this.a + getAndIncrement());
            aVar.setDaemon(this.c);
            aVar.setUncaughtExceptionHandler(new b());
            aVar.setPriority(this.b);
            return aVar;
        }

        public i(String str, int i, boolean z) {
            this.a = str + "-pool-" + d.getAndIncrement() + "-thread-";
            this.b = i;
            this.c = z;
        }
    }

    public static void cancel(g gVar) {
        if (gVar == null) {
            return;
        }
        gVar.cancel();
    }

    private static <T> void execute(ExecutorService executorService, g<T> gVar) {
        execute(executorService, gVar, 0L, 0L, null);
    }

    private static <T> void executeAtFixedRate(ExecutorService executorService, g<T> gVar, long j2, long j3, TimeUnit timeUnit) {
        execute(executorService, gVar, j2, j3, timeUnit);
    }

    public static <T> void executeByCached(g<T> gVar) {
        execute(getPoolByTypeAndPriority(-2), gVar);
    }

    public static <T> void executeByCachedAtFixRate(g<T> gVar, long j2, TimeUnit timeUnit) {
        executeAtFixedRate(getPoolByTypeAndPriority(-2), gVar, 0L, j2, timeUnit);
    }

    public static <T> void executeByCachedWithDelay(g<T> gVar, long j2, TimeUnit timeUnit) {
        executeWithDelay(getPoolByTypeAndPriority(-2), gVar, j2, timeUnit);
    }

    public static <T> void executeByCpu(g<T> gVar) {
        execute(getPoolByTypeAndPriority(-8), gVar);
    }

    public static <T> void executeByCpuAtFixRate(g<T> gVar, long j2, TimeUnit timeUnit) {
        executeAtFixedRate(getPoolByTypeAndPriority(-8), gVar, 0L, j2, timeUnit);
    }

    public static <T> void executeByCpuWithDelay(g<T> gVar, long j2, TimeUnit timeUnit) {
        executeWithDelay(getPoolByTypeAndPriority(-8), gVar, j2, timeUnit);
    }

    public static <T> void executeByCustom(ExecutorService executorService, g<T> gVar) {
        execute(executorService, gVar);
    }

    public static <T> void executeByCustomAtFixRate(ExecutorService executorService, g<T> gVar, long j2, TimeUnit timeUnit) {
        executeAtFixedRate(executorService, gVar, 0L, j2, timeUnit);
    }

    public static <T> void executeByCustomWithDelay(ExecutorService executorService, g<T> gVar, long j2, TimeUnit timeUnit) {
        executeWithDelay(executorService, gVar, j2, timeUnit);
    }

    public static <T> void executeByFixed(@nu7(from = 1) int i2, g<T> gVar) {
        execute(getPoolByTypeAndPriority(i2), gVar);
    }

    public static <T> void executeByFixedAtFixRate(@nu7(from = 1) int i2, g<T> gVar, long j2, TimeUnit timeUnit) {
        executeAtFixedRate(getPoolByTypeAndPriority(i2), gVar, 0L, j2, timeUnit);
    }

    public static <T> void executeByFixedWithDelay(@nu7(from = 1) int i2, g<T> gVar, long j2, TimeUnit timeUnit) {
        executeWithDelay(getPoolByTypeAndPriority(i2), gVar, j2, timeUnit);
    }

    public static <T> void executeByIo(g<T> gVar) {
        execute(getPoolByTypeAndPriority(-4), gVar);
    }

    public static <T> void executeByIoAtFixRate(g<T> gVar, long j2, TimeUnit timeUnit) {
        executeAtFixedRate(getPoolByTypeAndPriority(-4), gVar, 0L, j2, timeUnit);
    }

    public static <T> void executeByIoWithDelay(g<T> gVar, long j2, TimeUnit timeUnit) {
        executeWithDelay(getPoolByTypeAndPriority(-4), gVar, j2, timeUnit);
    }

    public static <T> void executeBySingle(g<T> gVar) {
        execute(getPoolByTypeAndPriority(-1), gVar);
    }

    public static <T> void executeBySingleAtFixRate(g<T> gVar, long j2, TimeUnit timeUnit) {
        executeAtFixedRate(getPoolByTypeAndPriority(-1), gVar, 0L, j2, timeUnit);
    }

    public static <T> void executeBySingleWithDelay(g<T> gVar, long j2, TimeUnit timeUnit) {
        executeWithDelay(getPoolByTypeAndPriority(-1), gVar, j2, timeUnit);
    }

    private static <T> void executeWithDelay(ExecutorService executorService, g<T> gVar, long j2, TimeUnit timeUnit) {
        execute(executorService, gVar, j2, 0L, timeUnit);
    }

    public static ExecutorService getCachedPool() {
        return getPoolByTypeAndPriority(-2);
    }

    public static ExecutorService getCpuPool() {
        return getPoolByTypeAndPriority(-8);
    }

    public static ExecutorService getFixedPool(@nu7(from = 1) int i2) {
        return getPoolByTypeAndPriority(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Executor getGlobalDeliver() {
        if (j == null) {
            j = new c();
        }
        return j;
    }

    public static ExecutorService getIoPool() {
        return getPoolByTypeAndPriority(-4);
    }

    public static Handler getMainHandler() {
        return a;
    }

    private static ExecutorService getPoolByTypeAndPriority(int i2) {
        return getPoolByTypeAndPriority(i2, 5);
    }

    public static ExecutorService getSinglePool() {
        return getPoolByTypeAndPriority(-1);
    }

    public static boolean isMainThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static void runOnUiThread(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            a.post(runnable);
        }
    }

    public static void runOnUiThreadDelayed(Runnable runnable, long j2) {
        a.postDelayed(runnable, j2);
    }

    public static void setDeliver(Executor executor) {
        j = executor;
    }

    public static void cancel(g... gVarArr) {
        if (gVarArr == null || gVarArr.length == 0) {
            return;
        }
        for (g gVar : gVarArr) {
            if (gVar != null) {
                gVar.cancel();
            }
        }
    }

    private static <T> void execute(ExecutorService executorService, g<T> gVar, long j2, long j3, TimeUnit timeUnit) {
        Map<g, ExecutorService> map = c;
        synchronized (map) {
            try {
                if (map.get(gVar) != null) {
                    Log.e("ThreadUtils", "Task can only be executed once.");
                    return;
                }
                map.put(gVar, executorService);
                if (j3 != 0) {
                    gVar.setSchedule(true);
                    e.scheduleAtFixedRate(new b(executorService, gVar), timeUnit.toMillis(j2), timeUnit.toMillis(j3));
                } else if (j2 == 0) {
                    executorService.execute(gVar);
                } else {
                    e.schedule(new a(executorService, gVar), timeUnit.toMillis(j2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static <T> void executeByCached(g<T> gVar, @nu7(from = 1, to = gy.g) int i2) {
        execute(getPoolByTypeAndPriority(-2, i2), gVar);
    }

    public static <T> void executeByCachedAtFixRate(g<T> gVar, long j2, TimeUnit timeUnit, @nu7(from = 1, to = gy.g) int i2) {
        executeAtFixedRate(getPoolByTypeAndPriority(-2, i2), gVar, 0L, j2, timeUnit);
    }

    public static <T> void executeByCachedWithDelay(g<T> gVar, long j2, TimeUnit timeUnit, @nu7(from = 1, to = gy.g) int i2) {
        executeWithDelay(getPoolByTypeAndPriority(-2, i2), gVar, j2, timeUnit);
    }

    public static <T> void executeByCpu(g<T> gVar, @nu7(from = 1, to = gy.g) int i2) {
        execute(getPoolByTypeAndPriority(-8, i2), gVar);
    }

    public static <T> void executeByCpuAtFixRate(g<T> gVar, long j2, TimeUnit timeUnit, @nu7(from = 1, to = gy.g) int i2) {
        executeAtFixedRate(getPoolByTypeAndPriority(-8, i2), gVar, 0L, j2, timeUnit);
    }

    public static <T> void executeByCpuWithDelay(g<T> gVar, long j2, TimeUnit timeUnit, @nu7(from = 1, to = gy.g) int i2) {
        executeWithDelay(getPoolByTypeAndPriority(-8, i2), gVar, j2, timeUnit);
    }

    public static <T> void executeByCustomAtFixRate(ExecutorService executorService, g<T> gVar, long j2, long j3, TimeUnit timeUnit) {
        executeAtFixedRate(executorService, gVar, j2, j3, timeUnit);
    }

    public static <T> void executeByFixed(@nu7(from = 1) int i2, g<T> gVar, @nu7(from = 1, to = gy.g) int i3) {
        execute(getPoolByTypeAndPriority(i2, i3), gVar);
    }

    public static <T> void executeByFixedAtFixRate(@nu7(from = 1) int i2, g<T> gVar, long j2, TimeUnit timeUnit, @nu7(from = 1, to = gy.g) int i3) {
        executeAtFixedRate(getPoolByTypeAndPriority(i2, i3), gVar, 0L, j2, timeUnit);
    }

    public static <T> void executeByFixedWithDelay(@nu7(from = 1) int i2, g<T> gVar, long j2, TimeUnit timeUnit, @nu7(from = 1, to = gy.g) int i3) {
        executeWithDelay(getPoolByTypeAndPriority(i2, i3), gVar, j2, timeUnit);
    }

    public static <T> void executeByIo(g<T> gVar, @nu7(from = 1, to = gy.g) int i2) {
        execute(getPoolByTypeAndPriority(-4, i2), gVar);
    }

    public static <T> void executeByIoAtFixRate(g<T> gVar, long j2, TimeUnit timeUnit, @nu7(from = 1, to = gy.g) int i2) {
        executeAtFixedRate(getPoolByTypeAndPriority(-4, i2), gVar, 0L, j2, timeUnit);
    }

    public static <T> void executeByIoWithDelay(g<T> gVar, long j2, TimeUnit timeUnit, @nu7(from = 1, to = gy.g) int i2) {
        executeWithDelay(getPoolByTypeAndPriority(-4, i2), gVar, j2, timeUnit);
    }

    public static <T> void executeBySingle(g<T> gVar, @nu7(from = 1, to = gy.g) int i2) {
        execute(getPoolByTypeAndPriority(-1, i2), gVar);
    }

    public static <T> void executeBySingleAtFixRate(g<T> gVar, long j2, TimeUnit timeUnit, @nu7(from = 1, to = gy.g) int i2) {
        executeAtFixedRate(getPoolByTypeAndPriority(-1, i2), gVar, 0L, j2, timeUnit);
    }

    public static <T> void executeBySingleWithDelay(g<T> gVar, long j2, TimeUnit timeUnit, @nu7(from = 1, to = gy.g) int i2) {
        executeWithDelay(getPoolByTypeAndPriority(-1, i2), gVar, j2, timeUnit);
    }

    public static ExecutorService getCachedPool(@nu7(from = 1, to = gy.g) int i2) {
        return getPoolByTypeAndPriority(-2, i2);
    }

    public static ExecutorService getCpuPool(@nu7(from = 1, to = gy.g) int i2) {
        return getPoolByTypeAndPriority(-8, i2);
    }

    public static ExecutorService getFixedPool(@nu7(from = 1) int i2, @nu7(from = 1, to = gy.g) int i3) {
        return getPoolByTypeAndPriority(i2, i3);
    }

    public static ExecutorService getIoPool(@nu7(from = 1, to = gy.g) int i2) {
        return getPoolByTypeAndPriority(-4, i2);
    }

    private static ExecutorService getPoolByTypeAndPriority(int i2, int i3) {
        ExecutorService executorServiceCreatePool;
        Map<Integer, Map<Integer, ExecutorService>> map = b;
        synchronized (map) {
            try {
                Map<Integer, ExecutorService> map2 = map.get(Integer.valueOf(i2));
                if (map2 == null) {
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    executorServiceCreatePool = h.createPool(i2, i3);
                    concurrentHashMap.put(Integer.valueOf(i3), executorServiceCreatePool);
                    map.put(Integer.valueOf(i2), concurrentHashMap);
                } else {
                    executorServiceCreatePool = map2.get(Integer.valueOf(i3));
                    if (executorServiceCreatePool == null) {
                        executorServiceCreatePool = h.createPool(i2, i3);
                        map2.put(Integer.valueOf(i3), executorServiceCreatePool);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return executorServiceCreatePool;
    }

    public static ExecutorService getSinglePool(@nu7(from = 1, to = gy.g) int i2) {
        return getPoolByTypeAndPriority(-1, i2);
    }

    public static <T> void executeByCachedAtFixRate(g<T> gVar, long j2, long j3, TimeUnit timeUnit) {
        executeAtFixedRate(getPoolByTypeAndPriority(-2), gVar, j2, j3, timeUnit);
    }

    public static <T> void executeByCpuAtFixRate(g<T> gVar, long j2, long j3, TimeUnit timeUnit) {
        executeAtFixedRate(getPoolByTypeAndPriority(-8), gVar, j2, j3, timeUnit);
    }

    public static <T> void executeByFixedAtFixRate(@nu7(from = 1) int i2, g<T> gVar, long j2, long j3, TimeUnit timeUnit) {
        executeAtFixedRate(getPoolByTypeAndPriority(i2), gVar, j2, j3, timeUnit);
    }

    public static <T> void executeByIoAtFixRate(g<T> gVar, long j2, long j3, TimeUnit timeUnit) {
        executeAtFixedRate(getPoolByTypeAndPriority(-4), gVar, j2, j3, timeUnit);
    }

    public static <T> void executeBySingleAtFixRate(g<T> gVar, long j2, long j3, TimeUnit timeUnit) {
        executeAtFixedRate(getPoolByTypeAndPriority(-1), gVar, j2, j3, timeUnit);
    }

    public static class f<T> {
        public CountDownLatch a = new CountDownLatch(1);
        public AtomicBoolean b = new AtomicBoolean();
        public T c;

        public T getValue() {
            if (!this.b.get()) {
                try {
                    this.a.await();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            return this.c;
        }

        public void setValue(T t) {
            if (this.b.compareAndSet(false, true)) {
                this.c = t;
                this.a.countDown();
            }
        }

        public T getValue(long j, TimeUnit timeUnit, T t) {
            if (!this.b.get()) {
                try {
                    this.a.await(j, timeUnit);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    return t;
                }
            }
            return this.c;
        }
    }

    public static <T> void executeByCachedAtFixRate(g<T> gVar, long j2, long j3, TimeUnit timeUnit, @nu7(from = 1, to = gy.g) int i2) {
        executeAtFixedRate(getPoolByTypeAndPriority(-2, i2), gVar, j2, j3, timeUnit);
    }

    public static <T> void executeByCpuAtFixRate(g<T> gVar, long j2, long j3, TimeUnit timeUnit, @nu7(from = 1, to = gy.g) int i2) {
        executeAtFixedRate(getPoolByTypeAndPriority(-8, i2), gVar, j2, j3, timeUnit);
    }

    public static <T> void executeByFixedAtFixRate(@nu7(from = 1) int i2, g<T> gVar, long j2, long j3, TimeUnit timeUnit, @nu7(from = 1, to = gy.g) int i3) {
        executeAtFixedRate(getPoolByTypeAndPriority(i2, i3), gVar, j2, j3, timeUnit);
    }

    public static <T> void executeByIoAtFixRate(g<T> gVar, long j2, long j3, TimeUnit timeUnit, @nu7(from = 1, to = gy.g) int i2) {
        executeAtFixedRate(getPoolByTypeAndPriority(-4, i2), gVar, j2, j3, timeUnit);
    }

    public static <T> void executeBySingleAtFixRate(g<T> gVar, long j2, long j3, TimeUnit timeUnit, @nu7(from = 1, to = gy.g) int i2) {
        executeAtFixedRate(getPoolByTypeAndPriority(-1, i2), gVar, j2, j3, timeUnit);
    }

    public static void cancel(List<g> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        for (g gVar : list) {
            if (gVar != null) {
                gVar.cancel();
            }
        }
    }

    public static void cancel(ExecutorService executorService) {
        if (executorService instanceof h) {
            for (Map.Entry<g, ExecutorService> entry : c.entrySet()) {
                if (entry.getValue() == executorService) {
                    cancel(entry.getKey());
                }
            }
            return;
        }
        Log.e("ThreadUtils", "The executorService is not ThreadUtils's pool.");
    }
}
