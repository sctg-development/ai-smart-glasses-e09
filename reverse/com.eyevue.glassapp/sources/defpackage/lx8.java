package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes5.dex */
@kp4
@ma4("Use the methods in Futures (like immediateFuture) or SettableFuture")
public interface lx8<V> extends Future<V> {
    void addListener(Runnable listener, Executor executor);
}
