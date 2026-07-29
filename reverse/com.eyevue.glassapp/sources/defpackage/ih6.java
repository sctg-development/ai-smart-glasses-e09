package defpackage;

import defpackage.xje;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ih6<T extends xje<T>> extends xje<T> {
    @ka4("Unsupported")
    public static xje<?> forPort(int i) {
        throw new UnsupportedOperationException("Subclass failed to hide static factory");
    }

    private T thisT() {
        return this;
    }

    public abstract xje<?> a();

    @Override // defpackage.xje
    public T addService(rke rkeVar) {
        a().addService(rkeVar);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T addStreamTracerFactory(xke.a aVar) {
        a().addStreamTracerFactory(aVar);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T addTransportFilter(cle cleVar) {
        a().addTransportFilter(cleVar);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public wje build() {
        return a().build();
    }

    @Override // defpackage.xje
    public T callExecutor(zje zjeVar) {
        a().callExecutor(zjeVar);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T compressorRegistry(@i1b no2 no2Var) {
        a().compressorRegistry(no2Var);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T decompressorRegistry(@i1b gk3 gk3Var) {
        a().decompressorRegistry(gk3Var);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T directExecutor() {
        a().directExecutor();
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T executor(@i1b Executor executor) {
        a().executor(executor);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T fallbackHandlerRegistry(@i1b e27 e27Var) {
        a().fallbackHandlerRegistry(e27Var);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T handshakeTimeout(long j, TimeUnit timeUnit) {
        a().handshakeTimeout(j, timeUnit);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T intercept(lke lkeVar) {
        a().intercept(lkeVar);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T keepAliveTime(long j, TimeUnit timeUnit) {
        a().keepAliveTime(j, timeUnit);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T keepAliveTimeout(long j, TimeUnit timeUnit) {
        a().keepAliveTimeout(j, timeUnit);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T maxConnectionAge(long j, TimeUnit timeUnit) {
        a().maxConnectionAge(j, timeUnit);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T maxConnectionAgeGrace(long j, TimeUnit timeUnit) {
        a().maxConnectionAgeGrace(j, timeUnit);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T maxConnectionIdle(long j, TimeUnit timeUnit) {
        a().maxConnectionIdle(j, timeUnit);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T maxInboundMessageSize(int i) {
        a().maxInboundMessageSize(i);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T maxInboundMetadataSize(int i) {
        a().maxInboundMetadataSize(i);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T permitKeepAliveTime(long j, TimeUnit timeUnit) {
        a().permitKeepAliveTime(j, timeUnit);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T permitKeepAliveWithoutCalls(boolean z) {
        a().permitKeepAliveWithoutCalls(z);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T setBinaryLog(zz0 zz0Var) {
        a().setBinaryLog(zz0Var);
        return (T) thisT();
    }

    public String toString() {
        return tia.toStringHelper(this).add("delegate", a()).toString();
    }

    @Override // defpackage.xje
    public T useTransportSecurity(File file, File file2) {
        a().useTransportSecurity(file, file2);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T addService(j01 j01Var) {
        a().addService(j01Var);
        return (T) thisT();
    }

    @Override // defpackage.xje
    public T useTransportSecurity(InputStream inputStream, InputStream inputStream2) {
        a().useTransportSecurity(inputStream, inputStream2);
        return (T) thisT();
    }
}
