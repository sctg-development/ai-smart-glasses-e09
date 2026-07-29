package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public class mx8<V> extends FutureTask<V> implements lx8<V> {
    public final c05 a;

    public mx8(Callable<V> callable) {
        super(callable);
        this.a = new c05();
    }

    public static <V> mx8<V> create(Callable<V> callable) {
        return new mx8<>(callable);
    }

    @Override // defpackage.lx8
    public void addListener(Runnable listener, Executor exec) {
        this.a.add(listener, exec);
    }

    @Override // java.util.concurrent.FutureTask
    public void done() {
        this.a.execute();
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    @vn1
    @hzb
    public V get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        return nanos <= tsb.a ? (V) super.get(j, timeUnit) : (V) super.get(Math.min(nanos, tsb.a), TimeUnit.NANOSECONDS);
    }

    public static <V> mx8<V> create(Runnable runnable, @hzb V result) {
        return new mx8<>(runnable, result);
    }

    public mx8(Runnable runnable, @hzb V result) {
        super(runnable, result);
        this.a = new c05();
    }
}
