package defpackage;

import defpackage.i5;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@aw1
@e9g
public abstract class i5<S extends i5<S>> {
    public final as1 a;
    public final bm1 b;

    public interface a<T extends i5<T>> {
        T newStub(as1 as1Var, bm1 bm1Var);
    }

    public i5(as1 as1Var) {
        this(as1Var, bm1.k);
    }

    public static <T extends i5<T>> T newStub(a<T> aVar, as1 as1Var) {
        return (T) newStub(aVar, as1Var, bm1.k);
    }

    public abstract S a(as1 as1Var, bm1 bm1Var);

    public final bm1 getCallOptions() {
        return this.b;
    }

    public final as1 getChannel() {
        return this.a;
    }

    public final S withCallCredentials(zl1 zl1Var) {
        return (S) a(this.a, this.b.withCallCredentials(zl1Var));
    }

    @Deprecated
    public final S withChannel(as1 as1Var) {
        return (S) a(as1Var, this.b);
    }

    public final S withCompression(String str) {
        return (S) a(this.a, this.b.withCompression(str));
    }

    public final S withDeadline(@i1b ii3 ii3Var) {
        return (S) a(this.a, this.b.withDeadline(ii3Var));
    }

    public final S withDeadlineAfter(long j, TimeUnit timeUnit) {
        return (S) a(this.a, this.b.withDeadlineAfter(j, timeUnit));
    }

    public final S withExecutor(Executor executor) {
        return (S) a(this.a, this.b.withExecutor(executor));
    }

    public final S withInterceptors(s12... s12VarArr) {
        return (S) a(t12.intercept(this.a, s12VarArr), this.b);
    }

    @h55("https://github.com/grpc/grpc-java/issues/2563")
    public final S withMaxInboundMessageSize(int i) {
        return (S) a(this.a, this.b.withMaxInboundMessageSize(i));
    }

    @h55("https://github.com/grpc/grpc-java/issues/2563")
    public final S withMaxOutboundMessageSize(int i) {
        return (S) a(this.a, this.b.withMaxOutboundMessageSize(i));
    }

    @h55("https://github.com/grpc/grpc-java/issues/1869")
    public final <T> S withOption(bm1.c<T> cVar, T t) {
        return (S) a(this.a, this.b.withOption(cVar, t));
    }

    public final S withWaitForReady() {
        return (S) a(this.a, this.b.withWaitForReady());
    }

    public i5(as1 as1Var, bm1 bm1Var) {
        this.a = (as1) bqc.checkNotNull(as1Var, "channel");
        this.b = (bm1) bqc.checkNotNull(bm1Var, "callOptions");
    }

    public static <T extends i5<T>> T newStub(a<T> aVar, as1 as1Var, bm1 bm1Var) {
        return (T) aVar.newStub(as1Var, bm1Var);
    }
}
