package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public final class je5 implements wag {
    @Override // defpackage.wag
    @vn1
    @hzb
    public <T> T callUninterruptiblyWithTimeout(Callable<T> callable, long j, TimeUnit timeUnit) throws ExecutionException {
        return (T) callWithTimeout(callable, j, timeUnit);
    }

    @Override // defpackage.wag
    @vn1
    @hzb
    public <T> T callWithTimeout(Callable<T> callable, long timeoutDuration, TimeUnit timeoutUnit) throws ExecutionException {
        bqc.checkNotNull(callable);
        bqc.checkNotNull(timeoutUnit);
        try {
            return callable.call();
        } catch (Error e) {
            throw new b05(e);
        } catch (RuntimeException e2) {
            throw new h0h(e2);
        } catch (Exception e3) {
            sfc.b(e3);
            throw new ExecutionException(e3);
        }
    }

    @Override // defpackage.wag
    @vn1
    public <T> T newProxy(T target, Class<T> interfaceType, long timeoutDuration, TimeUnit timeoutUnit) {
        bqc.checkNotNull(target);
        bqc.checkNotNull(interfaceType);
        bqc.checkNotNull(timeoutUnit);
        return target;
    }

    @Override // defpackage.wag
    public void runUninterruptiblyWithTimeout(Runnable runnable, long timeoutDuration, TimeUnit timeoutUnit) {
        runWithTimeout(runnable, timeoutDuration, timeoutUnit);
    }

    @Override // defpackage.wag
    public void runWithTimeout(Runnable runnable, long timeoutDuration, TimeUnit timeoutUnit) {
        bqc.checkNotNull(runnable);
        bqc.checkNotNull(timeoutUnit);
        try {
            runnable.run();
        } catch (Error e) {
            throw new b05(e);
        } catch (Exception e2) {
            throw new h0h(e2);
        }
    }
}
