package okhttp3.internal.concurrent;

import defpackage.dm6;
import defpackage.dza;
import defpackage.t08;
import defpackage.wp7;
import defpackage.yjf;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes7.dex */
public final class TaskLoggerKt {
    @dza
    public static final String formatDuration(long j) {
        String str;
        if (j <= -999500000) {
            str = ((j - ((long) 500000000)) / ((long) 1000000000)) + " s ";
        } else if (j <= -999500) {
            str = ((j - ((long) 500000)) / ((long) 1000000)) + " ms";
        } else if (j <= 0) {
            str = ((j - ((long) 500)) / ((long) 1000)) + " µs";
        } else if (j < 999500) {
            str = ((j + ((long) 500)) / ((long) 1000)) + " µs";
        } else if (j < 999500000) {
            str = ((j + ((long) 500000)) / ((long) 1000000)) + " ms";
        } else {
            str = ((j + ((long) 500000000)) / ((long) 1000000000)) + " s ";
        }
        yjf yjfVar = yjf.a;
        String str2 = String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
        t08.checkNotNullExpressionValue(str2, "format(format, *args)");
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void log(Task task, TaskQueue taskQueue, String str) {
        Logger logger = TaskRunner.Companion.getLogger();
        StringBuilder sb = new StringBuilder();
        sb.append(taskQueue.getName$okhttp());
        sb.append(' ');
        yjf yjfVar = yjf.a;
        String str2 = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        t08.checkNotNullExpressionValue(str2, "format(format, *args)");
        sb.append(str2);
        sb.append(": ");
        sb.append(task.getName());
        logger.fine(sb.toString());
    }

    public static final <T> T logElapsed(@dza Task task, @dza TaskQueue taskQueue, @dza dm6<? extends T> dm6Var) {
        long jNanoTime;
        t08.checkNotNullParameter(task, "task");
        t08.checkNotNullParameter(taskQueue, "queue");
        t08.checkNotNullParameter(dm6Var, "block");
        boolean zIsLoggable = TaskRunner.Companion.getLogger().isLoggable(Level.FINE);
        if (zIsLoggable) {
            jNanoTime = taskQueue.getTaskRunner$okhttp().getBackend().nanoTime();
            log(task, taskQueue, "starting");
        } else {
            jNanoTime = -1;
        }
        try {
            T tInvoke = dm6Var.invoke();
            wp7.finallyStart(1);
            if (zIsLoggable) {
                String strStringPlus = t08.stringPlus("finished run in ", formatDuration(taskQueue.getTaskRunner$okhttp().getBackend().nanoTime() - jNanoTime));
            }
            return tInvoke;
        } finally {
            wp7.finallyStart(1);
            if (zIsLoggable) {
                log(task, taskQueue, t08.stringPlus("failed a run in ", formatDuration(taskQueue.getTaskRunner$okhttp().getBackend().nanoTime() - jNanoTime)));
            }
            wp7.finallyEnd(1);
        }
    }

    public static final void taskLog(@dza Task task, @dza TaskQueue taskQueue, @dza dm6<String> dm6Var) {
        t08.checkNotNullParameter(task, "task");
        t08.checkNotNullParameter(taskQueue, "queue");
        t08.checkNotNullParameter(dm6Var, "messageBlock");
        if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
            log(task, taskQueue, dm6Var.invoke());
        }
    }
}
