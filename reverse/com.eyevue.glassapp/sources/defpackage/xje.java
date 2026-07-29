package defpackage;

import defpackage.xje;
import java.io.File;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class xje<T extends xje<T>> {
    public static xje<?> forPort(int i) {
        return pke.provider().a(i);
    }

    private T thisT() {
        return this;
    }

    public abstract T addService(j01 j01Var);

    public abstract T addService(rke rkeVar);

    @h55("https://github.com/grpc/grpc-java/issues/7925")
    public final T addServices(List<rke> list) {
        bqc.checkNotNull(list, "services");
        Iterator<rke> it = list.iterator();
        while (it.hasNext()) {
            addService(it.next());
        }
        return (T) thisT();
    }

    @h55("https://github.com/grpc/grpc-java/issues/2861")
    public T addStreamTracerFactory(xke.a aVar) {
        throw new UnsupportedOperationException();
    }

    @h55("https://github.com/grpc/grpc-java/issues/2132")
    public T addTransportFilter(cle cleVar) {
        throw new UnsupportedOperationException();
    }

    public abstract wje build();

    @h55("https://github.com/grpc/grpc-java/issues/8274")
    public T callExecutor(zje zjeVar) {
        return (T) thisT();
    }

    @h55("https://github.com/grpc/grpc-java/issues/1704")
    public abstract T compressorRegistry(@i1b no2 no2Var);

    @h55("https://github.com/grpc/grpc-java/issues/1704")
    public abstract T decompressorRegistry(@i1b gk3 gk3Var);

    public abstract T directExecutor();

    public abstract T executor(@i1b Executor executor);

    public abstract T fallbackHandlerRegistry(@i1b e27 e27Var);

    public T handshakeTimeout(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    public T intercept(lke lkeVar) {
        throw new UnsupportedOperationException();
    }

    @h55("https://github.com/grpc/grpc-java/issues/9009")
    public T keepAliveTime(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @h55("https://github.com/grpc/grpc-java/issues/9009")
    public T keepAliveTimeout(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @h55("https://github.com/grpc/grpc-java/issues/9009")
    public T maxConnectionAge(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @h55("https://github.com/grpc/grpc-java/issues/9009")
    public T maxConnectionAgeGrace(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @h55("https://github.com/grpc/grpc-java/issues/9009")
    public T maxConnectionIdle(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    public T maxInboundMessageSize(int i) {
        bqc.checkArgument(i >= 0, "bytes must be >= 0");
        return (T) thisT();
    }

    public T maxInboundMetadataSize(int i) {
        bqc.checkArgument(i > 0, "maxInboundMetadataSize must be > 0");
        return (T) thisT();
    }

    @h55("https://github.com/grpc/grpc-java/issues/9009")
    public T permitKeepAliveTime(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @h55("https://github.com/grpc/grpc-java/issues/9009")
    public T permitKeepAliveWithoutCalls(boolean z) {
        throw new UnsupportedOperationException();
    }

    @h55("https://github.com/grpc/grpc-java/issues/4017")
    public T setBinaryLog(zz0 zz0Var) {
        throw new UnsupportedOperationException();
    }

    public abstract T useTransportSecurity(File file, File file2);

    public T useTransportSecurity(InputStream inputStream, InputStream inputStream2) {
        throw new UnsupportedOperationException();
    }
}
