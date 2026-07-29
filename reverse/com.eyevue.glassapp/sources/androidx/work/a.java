package androidx.work;

import androidx.media3.exoplayer.d;
import defpackage.br7;
import defpackage.fpd;
import defpackage.gvd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nrf;
import defpackage.nu7;
import defpackage.us3;
import defpackage.yo7;
import defpackage.zxh;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    @nrf({"MinMaxConstant"})
    public static final int m = 20;

    @kya
    public final Executor a;

    @kya
    public final Executor b;

    @kya
    public final zxh c;

    @kya
    public final br7 d;

    @kya
    public final gvd e;

    @l1b
    public final yo7 f;

    @l1b
    public final String g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final boolean l;

    /* JADX INFO: renamed from: androidx.work.a$a, reason: collision with other inner class name */
    public class ThreadFactoryC0187a implements ThreadFactory {
        public final AtomicInteger a = new AtomicInteger(0);
        public final /* synthetic */ boolean b;

        public ThreadFactoryC0187a(final boolean val$isTaskExecutor) {
            this.b = val$isTaskExecutor;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, (this.b ? "WM.task-" : "androidx.work-") + this.a.incrementAndGet());
        }
    }

    public interface c {
        @kya
        a getWorkManagerConfiguration();
    }

    public a(@kya b builder) {
        Executor executor = builder.a;
        if (executor == null) {
            this.a = createDefaultExecutor(false);
        } else {
            this.a = executor;
        }
        Executor executor2 = builder.d;
        if (executor2 == null) {
            this.l = true;
            this.b = createDefaultExecutor(true);
        } else {
            this.l = false;
            this.b = executor2;
        }
        zxh zxhVar = builder.b;
        if (zxhVar == null) {
            this.c = zxh.getDefaultWorkerFactory();
        } else {
            this.c = zxhVar;
        }
        br7 br7Var = builder.c;
        if (br7Var == null) {
            this.d = br7.getDefaultInputMergerFactory();
        } else {
            this.d = br7Var;
        }
        gvd gvdVar = builder.e;
        if (gvdVar == null) {
            this.e = new us3();
        } else {
            this.e = gvdVar;
        }
        this.h = builder.h;
        this.i = builder.i;
        this.j = builder.j;
        this.k = builder.k;
        this.f = builder.f;
        this.g = builder.g;
    }

    @kya
    private Executor createDefaultExecutor(boolean isTaskExecutor) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), createDefaultThreadFactory(isTaskExecutor));
    }

    @kya
    private ThreadFactory createDefaultThreadFactory(boolean isTaskExecutor) {
        return new ThreadFactoryC0187a(isTaskExecutor);
    }

    @l1b
    public String getDefaultProcessName() {
        return this.g;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @l1b
    public yo7 getExceptionHandler() {
        return this.f;
    }

    @kya
    public Executor getExecutor() {
        return this.a;
    }

    @kya
    public br7 getInputMergerFactory() {
        return this.d;
    }

    public int getMaxJobSchedulerId() {
        return this.j;
    }

    @nu7(from = d.z, to = 50)
    @fpd({fpd.a.LIBRARY_GROUP})
    public int getMaxSchedulerLimit() {
        return this.k;
    }

    public int getMinJobSchedulerId() {
        return this.i;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public int getMinimumLoggingLevel() {
        return this.h;
    }

    @kya
    public gvd getRunnableScheduler() {
        return this.e;
    }

    @kya
    public Executor getTaskExecutor() {
        return this.b;
    }

    @kya
    public zxh getWorkerFactory() {
        return this.c;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean isUsingDefaultTaskExecutor() {
        return this.l;
    }

    public static final class b {
        public Executor a;
        public zxh b;
        public br7 c;
        public Executor d;
        public gvd e;

        @l1b
        public yo7 f;

        @l1b
        public String g;
        public int h;
        public int i;
        public int j;
        public int k;

        public b() {
            this.h = 4;
            this.i = 0;
            this.j = Integer.MAX_VALUE;
            this.k = 20;
        }

        @kya
        public a build() {
            return new a(this);
        }

        @kya
        public b setDefaultProcessName(@kya String processName) {
            this.g = processName;
            return this;
        }

        @kya
        public b setExecutor(@kya Executor executor) {
            this.a = executor;
            return this;
        }

        @kya
        @fpd({fpd.a.LIBRARY_GROUP})
        public b setInitializationExceptionHandler(@kya yo7 exceptionHandler) {
            this.f = exceptionHandler;
            return this;
        }

        @kya
        public b setInputMergerFactory(@kya br7 inputMergerFactory) {
            this.c = inputMergerFactory;
            return this;
        }

        @kya
        public b setJobSchedulerJobIdRange(int minJobSchedulerId, int maxJobSchedulerId) {
            if (maxJobSchedulerId - minJobSchedulerId < 1000) {
                throw new IllegalArgumentException("WorkManager needs a range of at least 1000 job ids.");
            }
            this.i = minJobSchedulerId;
            this.j = maxJobSchedulerId;
            return this;
        }

        @kya
        public b setMaxSchedulerLimit(int maxSchedulerLimit) {
            if (maxSchedulerLimit < 20) {
                throw new IllegalArgumentException("WorkManager needs to be able to schedule at least 20 jobs in JobScheduler.");
            }
            this.k = Math.min(maxSchedulerLimit, 50);
            return this;
        }

        @kya
        public b setMinimumLoggingLevel(int loggingLevel) {
            this.h = loggingLevel;
            return this;
        }

        @kya
        public b setRunnableScheduler(@kya gvd runnableScheduler) {
            this.e = runnableScheduler;
            return this;
        }

        @kya
        public b setTaskExecutor(@kya Executor taskExecutor) {
            this.d = taskExecutor;
            return this;
        }

        @kya
        public b setWorkerFactory(@kya zxh workerFactory) {
            this.b = workerFactory;
            return this;
        }

        @fpd({fpd.a.LIBRARY_GROUP})
        public b(@kya a configuration) {
            this.a = configuration.a;
            this.b = configuration.c;
            this.c = configuration.d;
            this.d = configuration.b;
            this.h = configuration.h;
            this.i = configuration.i;
            this.j = configuration.j;
            this.k = configuration.k;
            this.e = configuration.e;
            this.f = configuration.f;
            this.g = configuration.g;
        }
    }
}
