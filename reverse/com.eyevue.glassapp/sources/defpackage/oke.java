package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class oke<ReqT, RespT> {
    public final hea<ReqT, RespT> a;
    public final ake<ReqT, RespT> b;

    private oke(hea<ReqT, RespT> heaVar, ake<ReqT, RespT> akeVar) {
        this.a = heaVar;
        this.b = akeVar;
    }

    public static <ReqT, RespT> oke<ReqT, RespT> create(hea<ReqT, RespT> heaVar, ake<ReqT, RespT> akeVar) {
        return new oke<>(heaVar, akeVar);
    }

    public hea<ReqT, RespT> getMethodDescriptor() {
        return this.a;
    }

    public ake<ReqT, RespT> getServerCallHandler() {
        return this.b;
    }

    public oke<ReqT, RespT> withServerCallHandler(ake<ReqT, RespT> akeVar) {
        return new oke<>(this.a, akeVar);
    }
}
