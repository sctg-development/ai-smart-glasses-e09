package defpackage;

import java.io.Closeable;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/4017")
public abstract class zz0 implements Closeable {
    public abstract as1 wrapChannel(as1 as1Var);

    public abstract <ReqT, RespT> oke<?, ?> wrapMethodDefinition(oke<ReqT, RespT> okeVar);
}
