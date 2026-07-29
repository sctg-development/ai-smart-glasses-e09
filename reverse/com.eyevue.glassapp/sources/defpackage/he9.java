package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@e9g
public abstract class he9 extends as1 {
    public abstract boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException;

    @h55("https://github.com/grpc/grpc-java/issues/4056")
    public void enterIdle() {
    }

    @h55("https://github.com/grpc/grpc-java/issues/4359")
    public ys2 getState(boolean z) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public abstract boolean isShutdown();

    public abstract boolean isTerminated();

    @h55("https://github.com/grpc/grpc-java/issues/4359")
    public void notifyWhenStateChanged(ys2 ys2Var, Runnable runnable) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @h55("https://github.com/grpc/grpc-java/issues/4056")
    public void resetConnectBackoff() {
    }

    public abstract he9 shutdown();

    public abstract he9 shutdownNow();
}
