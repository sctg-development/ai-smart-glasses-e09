package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/8274")
public interface zje {
    @i1b
    <ReqT, RespT> Executor getExecutor(yje<ReqT, RespT> yjeVar, bda bdaVar);
}
