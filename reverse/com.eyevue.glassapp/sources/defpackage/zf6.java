package defpackage;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
@d17
@kp4
public final class zf6<V> extends na6<V> {
    public final lx8<V> F;

    public zf6(lx8<V> delegate) {
        this.F = (lx8) bqc.checkNotNull(delegate);
    }

    @Override // defpackage.q1, defpackage.lx8
    public void addListener(Runnable listener, Executor executor) {
        this.F.addListener(listener, executor);
    }

    @Override // defpackage.q1, java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        return this.F.cancel(mayInterruptIfRunning);
    }

    @Override // defpackage.q1, java.util.concurrent.Future
    @hzb
    public V get() throws ExecutionException, InterruptedException {
        return this.F.get();
    }

    @Override // defpackage.q1, java.util.concurrent.Future
    public boolean isCancelled() {
        return this.F.isCancelled();
    }

    @Override // defpackage.q1, java.util.concurrent.Future
    public boolean isDone() {
        return this.F.isDone();
    }

    @Override // defpackage.q1
    public String toString() {
        return this.F.toString();
    }

    @Override // defpackage.q1, java.util.concurrent.Future
    @hzb
    public V get(long timeout, TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.F.get(timeout, unit);
    }
}
