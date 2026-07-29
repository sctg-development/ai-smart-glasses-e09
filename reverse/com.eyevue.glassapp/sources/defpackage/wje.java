package defpackage;

import java.io.IOException;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@e9g
public abstract class wje {
    public static final ax2.k<wje> a = ax2.key("io.grpc.Server");

    public abstract void awaitTermination() throws InterruptedException;

    public abstract boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException;

    @h55("https://github.com/grpc/grpc-java/issues/2222")
    public List<rke> getImmutableServices() {
        return Collections.emptyList();
    }

    @h55("https://github.com/grpc/grpc-java/issues/5332")
    public List<? extends SocketAddress> getListenSockets() {
        throw new UnsupportedOperationException();
    }

    @h55("https://github.com/grpc/grpc-java/issues/2222")
    public List<rke> getMutableServices() {
        return Collections.emptyList();
    }

    public int getPort() {
        return -1;
    }

    @h55("https://github.com/grpc/grpc-java/issues/2222")
    public List<rke> getServices() {
        return Collections.emptyList();
    }

    public abstract boolean isShutdown();

    public abstract boolean isTerminated();

    public abstract wje shutdown();

    public abstract wje shutdownNow();

    public abstract wje start() throws IOException;
}
