package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class l5 {
    public abstract long currentTimeMillis();

    public abstract long nanoTime();

    public abstract void parkNanos(@dza Object obj, long j);

    public abstract void registerTimeLoopThread();

    public abstract void trackTask();

    public abstract void unTrackTask();

    public abstract void unpark(@dza Thread thread);

    public abstract void unregisterTimeLoopThread();

    @dza
    public abstract Runnable wrapTask(@dza Runnable runnable);
}
