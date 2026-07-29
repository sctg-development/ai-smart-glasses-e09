package defpackage;

import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public class rm5 {

    public enum a implements Executor {
        INSTANCE;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    private rm5() {
    }

    public static Executor directExecutor() {
        return a.INSTANCE;
    }

    public static Executor newLimitedConcurrencyExecutor(Executor executor, int i) {
        return new at8(executor, i);
    }

    public static ExecutorService newLimitedConcurrencyExecutorService(ExecutorService executorService, int i) {
        return new dt8(executorService, i);
    }

    public static ScheduledExecutorService newLimitedConcurrencyScheduledExecutorService(ExecutorService executorService, int i) {
        return new sx3(newLimitedConcurrencyExecutorService(executorService, i), ExecutorsRegistrar.d.get());
    }

    public static y3c newPausableExecutor(Executor executor) {
        return new z3c(false, executor);
    }

    public static a4c newPausableExecutorService(ExecutorService executorService) {
        return new d4c(false, executorService);
    }

    public static f4c newPausableScheduledExecutorService(ScheduledExecutorService scheduledExecutorService) {
        return new g4c(newPausableExecutorService(scheduledExecutorService), ExecutorsRegistrar.d.get());
    }

    public static Executor newSequentialExecutor(Executor executor) {
        return new ehe(executor);
    }
}
