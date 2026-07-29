package okhttp3.internal.concurrent;

import defpackage.dza;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.t08;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Task {
    private final boolean cancelable;

    @dza
    private final String name;
    private long nextExecuteNanoTime;

    @k1b
    private TaskQueue queue;

    public Task(@dza String str, boolean z) {
        t08.checkNotNullParameter(str, "name");
        this.name = str;
        this.cancelable = z;
        this.nextExecuteNanoTime = -1L;
    }

    public final boolean getCancelable() {
        return this.cancelable;
    }

    @dza
    public final String getName() {
        return this.name;
    }

    public final long getNextExecuteNanoTime$okhttp() {
        return this.nextExecuteNanoTime;
    }

    @k1b
    public final TaskQueue getQueue$okhttp() {
        return this.queue;
    }

    public final void initQueue$okhttp(@dza TaskQueue taskQueue) {
        t08.checkNotNullParameter(taskQueue, "queue");
        TaskQueue taskQueue2 = this.queue;
        if (taskQueue2 == taskQueue) {
            return;
        }
        if (taskQueue2 != null) {
            throw new IllegalStateException("task is in multiple queues");
        }
        this.queue = taskQueue;
    }

    public abstract long runOnce();

    public final void setNextExecuteNanoTime$okhttp(long j) {
        this.nextExecuteNanoTime = j;
    }

    public final void setQueue$okhttp(@k1b TaskQueue taskQueue) {
        this.queue = taskQueue;
    }

    @dza
    public String toString() {
        return this.name;
    }

    public /* synthetic */ Task(String str, boolean z, int i, oo3 oo3Var) {
        this(str, (i & 2) != 0 ? true : z);
    }
}
