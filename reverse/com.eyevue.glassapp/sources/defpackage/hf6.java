package defpackage;

import defpackage.ie9;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class hf6<T extends ie9<T>> extends ie9<T> {
    @ka4("Unsupported")
    public static ie9<?> forAddress(String str, int i) {
        throw new UnsupportedOperationException("Subclass failed to hide static factory");
    }

    @ka4("Unsupported")
    public static ie9<?> forTarget(String str) {
        throw new UnsupportedOperationException("Subclass failed to hide static factory");
    }

    private T thisT() {
        return this;
    }

    public abstract ie9<?> a();

    @Override // defpackage.ie9
    public T addTransportFilter(i22 i22Var) {
        a().addTransportFilter(i22Var);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public he9 build() {
        return a().build();
    }

    @Override // defpackage.ie9
    public T compressorRegistry(no2 no2Var) {
        a().compressorRegistry(no2Var);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T decompressorRegistry(gk3 gk3Var) {
        a().decompressorRegistry(gk3Var);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T defaultLoadBalancingPolicy(String str) {
        a().defaultLoadBalancingPolicy(str);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T defaultServiceConfig(@i1b Map<String, ?> map) {
        a().defaultServiceConfig(map);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T directExecutor() {
        a().directExecutor();
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T disableRetry() {
        a().disableRetry();
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T disableServiceConfigLookUp() {
        a().disableServiceConfigLookUp();
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T enableRetry() {
        a().enableRetry();
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T executor(Executor executor) {
        a().executor(executor);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T idleTimeout(long j, TimeUnit timeUnit) {
        a().idleTimeout(j, timeUnit);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T intercept(List<s12> list) {
        a().intercept(list);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T keepAliveTime(long j, TimeUnit timeUnit) {
        a().keepAliveTime(j, timeUnit);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T keepAliveTimeout(long j, TimeUnit timeUnit) {
        a().keepAliveTimeout(j, timeUnit);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T keepAliveWithoutCalls(boolean z) {
        a().keepAliveWithoutCalls(z);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T maxHedgedAttempts(int i) {
        a().maxHedgedAttempts(i);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T maxInboundMessageSize(int i) {
        a().maxInboundMessageSize(i);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T maxInboundMetadataSize(int i) {
        a().maxInboundMetadataSize(i);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T maxRetryAttempts(int i) {
        a().maxRetryAttempts(i);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T maxTraceEvents(int i) {
        a().maxTraceEvents(i);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    @Deprecated
    public T nameResolverFactory(yra.d dVar) {
        a().nameResolverFactory(dVar);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T offloadExecutor(Executor executor) {
        a().offloadExecutor(executor);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T overrideAuthority(String str) {
        a().overrideAuthority(str);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T perRpcBufferLimit(long j) {
        a().perRpcBufferLimit(j);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T proxyDetector(m0d m0dVar) {
        a().proxyDetector(m0dVar);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T retryBufferSize(long j) {
        a().retryBufferSize(j);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T setBinaryLog(zz0 zz0Var) {
        a().setBinaryLog(zz0Var);
        return (T) thisT();
    }

    public String toString() {
        return tia.toStringHelper(this).add("delegate", a()).toString();
    }

    @Override // defpackage.ie9
    public T usePlaintext() {
        a().usePlaintext();
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T useTransportSecurity() {
        a().useTransportSecurity();
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T userAgent(String str) {
        a().userAgent(str);
        return (T) thisT();
    }

    @Override // defpackage.ie9
    public T intercept(s12... s12VarArr) {
        a().intercept(s12VarArr);
        return (T) thisT();
    }
}
